#!/usr/bin/env python3
"""Reference pipeline for Prince of Persia: Warrior Within 1.0.5 (Nokia N90 build, 352x416).

    python tools/build_reference.py              # extract (if needed), decompile, rename, compile-check
    python tools/build_reference.py --jar PATH   # use this JAR instead of roms/

Output:
    ww/extracted/   JAR contents (ignored)
    ww/decompiled/  raw Vineflower output
    ww/src/         renamed reference Java (ww/docs/names.map + PATCHES), compile-checked

PATCHES are decompiler artifacts fixed textually after renaming: (file, old, new), each must match
exactly once and carries its bytecode evidence in the comment. tools/check_engine.py is what
finds them: it compares the translated source with the original class files tick by tick.
"""
import hashlib
import shutil
import subprocess
import sys
import tempfile
import zipfile
from pathlib import Path, PurePosixPath

sys.path.insert(0, str(Path(__file__).resolve().parent))
from decompile import VINEFLOWER, find_java  # noqa: E402

ROOT = Path(__file__).resolve().parent.parent
GAME = ROOT / "ww"
JAR = ROOT / "roms" / "POPWW_NOKIA_N90_EN_105.jar"
SHA256 = "519999af2e67ee316992345b7360907585edae703ba51a1798a2498590bae413"
STUBS = ROOT / "tools" / "midp-stubs"
RENAMER_SRC = ROOT / "tools" / "renamer" / "ChRenamer.java"

PATCHES: list[tuple[str, str, str]] = [
    # Save writer d.a(boolean): the flags are stored with iconst/bastore, no i2b; the decompiler's
    # (byte)(flag ? 1 : 0) recompiles with one (same values, but tools/check_narrowing.py counts it).
    ("Game.java", "            var3[0] = (byte)(e_z ? 1 : 0);\n            var3[1] = (byte)(c_z ? 1 : 0);\n            var3[2] = (byte)(f_z ? 1 : 0);\n",
     "            var3[0] = e_z ? (byte)1 : (byte)0;\n            var3[1] = c_z ? (byte)1 : (byte)0;\n            var3[2] = f_z ? (byte)1 : (byte)0;\n"),
]

# Locals the decompiler declared narrower than the bytecode treats them (tools/check_narrowing.py).
# (file, first line of the method, declaration to widen)
WIDEN: list[tuple[str, str, str]] = [
    # Map/sprite loader: the running offset (var55 += length) is an int; as a short it wraps past 32 KB.
    ("Sprite.java", "   public final void a(byte[] var1, int var2) {", "short var55"),
    # Layout offset accumulated with += (no i2b in the bytecode).
    ("Game.java", "   public static final void i() {", "byte var0"),
    # Full-screen wipe loops from -416 to 352 step 2: int counters (no i2s in the bytecode).
    ("Game.java", "   private static void X() {", "short var0"),
    ("Game.java", "   private static void aa() {", "short var0"),
    # Font text layout and drawing: the character local is an int (it is stored from both charAt and
    # the int-returning glyph lookup c(int)); declared char, the lookup's result does not compile.
    ("Sprite.java", "   public final void a(String var1) {", "char var6"),
    ("Sprite.java", "   public final void a(Graphics var1, String var2, int var3, int var4, int var5) {", "char var12"),
]

# Calls whose Java overload resolution differs from the bytecode's target. (file, regex, replacement, count)
OVERLOADS: list[tuple[str, str, str, int]] = [
]


def widen(text: str, fname: str, method: str, decl: str) -> str:
    if text.count(method + "\n") != 1:
        sys.exit(f"widen: method line not unique in {fname}: {method.strip()!r}")
    start = text.index(method + "\n")
    end = text.find("\n   }\n", start)
    body = text[start:end]
    import re
    hits = re.findall(r"\b" + re.escape(decl) + r"\b", body)
    if len(hits) != 1:
        sys.exit(f"widen: expected one {decl!r} in {fname} {method.strip()!r}, found {len(hits)}")
    body = re.sub(r"\b" + re.escape(decl) + r"\b", "int " + decl.split()[1], body)
    return text[:start] + body + text[end:]


def type_code(desc: str) -> str:
    """A short readable code for a field type: I -> i, [B -> Ab, Lfoo; -> foo."""
    arrays = len(desc) - len(desc.lstrip("["))
    base = desc[arrays:]
    code = base[1:-1].rsplit("/", 1)[-1] if base.startswith("L") else base.lower()
    return "A" * arrays + code


def auto_names(classes: Path, javap: Path) -> list[str]:
    """Rename map lines for members the obfuscator made Java-illegal.

    Bytecode may give several fields of one class the same name (told apart by type), and several
    methods the same name and parameters (told apart by return type). Java source cannot; each such
    member gets the name plus its type code, keyed by descriptor (tools/renamer/ChRenamer.java).
    """
    import re
    from collections import defaultdict
    lines = []
    parents, declared = {}, {}
    for c in sorted(classes.rglob("*.class")):
        name = c.relative_to(classes).with_suffix("").as_posix()
        out = subprocess.run([str(javap), "-p", "-s", "-cp", str(classes), name.replace("/", ".")],
                             capture_output=True, text=True, check=True).stdout.splitlines()
        sup = re.search(r"class [\w.$]+ extends ([\w.$]+)", "\n".join(out[:3]))
        parents[name] = sup.group(1).replace(".", "/") if sup else None
        fields, methods = defaultdict(list), defaultdict(list)
        declared[name] = methods
        pending = None
        for line in out:
            m = re.match(r"^  (?:[\w$.\[\]<>, ]+ )?([\w$]+)(\(.*\))?(?: throws .*)?;$", line)
            if m:
                pending = (m.group(1), m.group(2) is not None)
                continue
            m = re.match(r"^    descriptor: (\S+)$", line)
            if m and pending:
                member, is_method = pending
                if is_method:
                    d = m.group(1)
                    methods[(member, d[:d.index(")") + 1])].append(d)
                else:
                    fields[member].append(m.group(1))
                pending = None
        simple = name.rsplit("/", 1)[-1]
        for member, descs in fields.items():
            if len(descs) > 1:
                lines += [f"field {simple}.{member}:{d} {member}_{type_code(d)}" for d in descs]
        for (member, params), descs in methods.items():
            if len(descs) > 1:
                lines += [f"method {simple}.{member}{d} {member}_{type_code(d[d.index(')') + 1:])}" for d in descs]
    # A subclass method with the parameters of an inherited one but another return type (it does not
    # override it in the bytecode; Java would require it to) is renamed the same way. And a subclass
    # method that overrides a renamed one (same name and descriptor) must take the same new name, or
    # it would stop overriding it.
    renamed = {}
    for line in lines:
        kind, key, new = line.split()
        if kind == "method":
            renamed[key] = new
    done = set(lines)

    def add(line):
        if line not in done:
            lines.append(line)
            done.add(line)
            kind, key, new = line.split()
            renamed[key] = new

    # base classes first, so a rename propagates down whole chains
    def depth(n):
        d = 0
        while parents.get(n) in declared:
            n, d = parents[n], d + 1
        return d

    for name in sorted(declared, key=depth):
        methods = declared[name]
        simple = name.rsplit("/", 1)[-1]
        for (member, params), descs in methods.items():
            if len(descs) > 1:
                continue
            p = parents.get(name)
            while p in declared:
                psimple = p.rsplit("/", 1)[-1]
                inherited = declared[p].get((member, params), [])
                if descs[0] in inherited and f"{psimple}.{member}{descs[0]}" in renamed:
                    add(f"method {simple}.{member}{descs[0]} {renamed[f'{psimple}.{member}{descs[0]}']}")
                    break
                if inherited and descs[0] not in inherited:
                    add(f"method {simple}.{member}{descs[0]} {member}_{type_code(descs[0][descs[0].index(')') + 1:])}")
                    break
                p = parents.get(p)
    # Override groups: every class in an inheritance chain that declares the same name and
    # descriptor as a renamed method takes the same new name (upwards too: a subclass may be the one
    # whose overloads forced the rename).
    def chain(n):
        out = []
        while n in declared:
            out.append(n)
            n = parents.get(n)
        return out

    changed = True
    while changed:
        changed = False
        for name in declared:
            for anc in chain(name)[1:]:
                for (member, params), descs in declared[name].items():
                    for d in descs:
                        if d not in declared[anc].get((member, params), []):
                            continue
                        a_key = f"{anc.rsplit('/', 1)[-1]}.{member}{d}"
                        s_key = f"{name.rsplit('/', 1)[-1]}.{member}{d}"
                        if a_key in renamed and s_key not in renamed:
                            add(f"method {s_key} {renamed[a_key]}")
                            changed = True
                        elif s_key in renamed and a_key not in renamed:
                            add(f"method {a_key} {renamed[s_key]}")
                            changed = True
    return lines


def run(cmd, **kw):
    return subprocess.run([str(c) for c in cmd], check=True, **kw)


def extract(jar: Path) -> None:
    data = jar.read_bytes()
    digest = hashlib.sha256(data).hexdigest()
    if digest != SHA256:
        sys.exit(f"{jar.name}: SHA-256 {digest} is not the supported N90 build ({SHA256})")
    out = GAME / "extracted"
    with zipfile.ZipFile(jar) as archive:
        for entry in archive.infolist():
            path = PurePosixPath(entry.filename)
            if path.is_absolute() or ".." in path.parts or "\\" in entry.filename or ":" in entry.filename:
                sys.exit(f"unsafe archive entry: {entry.filename}")
        if archive.testzip() is not None:
            sys.exit("archive CRC check failed")
        out.mkdir(parents=True, exist_ok=True)
        for old in out.rglob("*"):
            if old.is_file():
                old.unlink()
        archive.extractall(out)
    print(f"extracted {jar.name} -> {out.relative_to(ROOT)}", flush=True)


def main() -> None:
    jar = JAR
    if "--jar" in sys.argv:
        jar = Path(sys.argv[sys.argv.index("--jar") + 1])
        JAR.parent.mkdir(exist_ok=True)
        if jar.resolve() != JAR.resolve():
            shutil.copyfile(jar, JAR)
    extracted = GAME / "extracted"
    if "--jar" in sys.argv or not (extracted / "d.class").exists():
        if not JAR.exists():
            sys.exit(f"missing {JAR}; pass --jar PATH")
        extract(JAR)

    java = Path(find_java())
    javac = java.with_name("javac.exe" if java.suffix == ".exe" else "javac")
    sep = ";" if sys.platform == "win32" else ":"
    names = GAME / "docs" / "names.map"
    with tempfile.TemporaryDirectory(prefix="ww_ref_") as tmp:
        tmp = Path(tmp)
        classes, raw, renamed, tool = tmp / "classes", tmp / "raw", tmp / "renamed", tmp / "tool"
        for d in (classes, raw, renamed, tool):
            d.mkdir()
        for c in extracted.rglob("*.class"):
            dest = classes / c.relative_to(extracted)
            dest.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(c, dest)
        run([java, "-jar", VINEFLOWER, "-log=WARN", classes, raw])
        run([javac, "-d", tool, "-cp", VINEFLOWER, RENAMER_SRC])
        javap = java.with_name("javap.exe" if java.suffix == ".exe" else "javap")
        merged = tmp / "names.map"
        auto = auto_names(classes, javap)
        merged.write_text(names.read_text(encoding="utf-8") + "\n# automatic (build_reference.auto_names)\n" + "\n".join(auto) + "\n", encoding="utf-8")
        if auto:
            print(f"renamed {len(auto)} same-named members by type", flush=True)
        (GAME / "analysis").mkdir(exist_ok=True)
        (GAME / "analysis" / "names.merged.map").write_text(merged.read_text(encoding="utf-8"), encoding="utf-8")
        run([java, f"-Dch.map={merged}", "-cp", f"{VINEFLOWER}{sep}{tool}",
             "org.jetbrains.java.decompiler.main.decompiler.ConsoleDecompiler",
             "-log=WARN", "-ren=1", "-urc=ChRenamer", classes, renamed])
        for sub, source in (("decompiled", raw), ("src", renamed)):
            out = GAME / sub
            out.mkdir(exist_ok=True)
            texts = {p.name: p.read_text(encoding="utf-8") for p in sorted(source.rglob("*.java"))}
            if not texts:
                sys.exit("Vineflower produced no sources")
            if sub == "src":
                for fname, old, new in PATCHES:
                    if texts[fname].count(old) != 1:
                        sys.exit(f"patch does not match exactly once in {fname}: {old[:60]!r}")
                    texts[fname] = texts[fname].replace(old, new)
                for fname, method, decl in WIDEN:
                    texts[fname] = widen(texts[fname], fname, method, decl)
                import re
                for fname, pattern, replacement, count in OVERLOADS:
                    texts[fname], done = re.subn(pattern, replacement, texts[fname])
                    if done != count:
                        sys.exit(f"overload fix expected {count} substitution(s) in {fname}, made {done}: {pattern}")
            for old in out.rglob("*.java"):
                old.unlink()
            for name, text in texts.items():
                (out / name).write_text(text, encoding="utf-8", newline="\n")
            print(f"wrote {len(texts)} files -> {out.relative_to(ROOT)}", flush=True)
        classpath = sep.join(str(j) for j in sorted(STUBS.glob("*.jar")))
        build = tmp / "build"
        build.mkdir()
        run([javac, "-nowarn", "-proc:none", "-encoding", "UTF-8", "--release", "8", "-cp", classpath, "-d", build,
             *sorted((GAME / "src").rglob("*.java"))])
        print("compile check: OK (0 errors)", flush=True)


if __name__ == "__main__":
    main()
