# Prince of Persia: Warrior Within Remastered

Decompilation and Windows port of Gameloft's **Prince of Persia: Warrior Within** for J2ME (2004, the Nokia N90 build (352x416, MIDlet 1.0.5)).
Follows the approach of `../sod-remastered`, `../tes-travels-decomp`, `../shadowkey-decomp`,
gow-betrayal-remastered and rac-j2me-remastered: recover the Java, verify it against the original
bytecode, then build a native C++17 port with CMake, Ninja and MSVC.

**`pop_ww.exe` plays the game natively** — the verified reference Java translated to C++ on a small
Java/MIDP runtime, not an emulator — with widescreen, display-rate frame interpolation, keyboard
and XInput gamepad, and a PC options screen inside the game's own menus, drawn in the game's style.
The shipped Release engine at the original 352 width matches the original class files field for field over 22,591 fuzzed ticks in ten scenarios (boot, menus, options, the opening cutscene, the first level and the pause menu); state under random input, not pixels. See [ww/docs/ROADMAP.md](ww/docs/ROADMAP.md).

```powershell
.\setup.ps1 -Jar <POPWW_NOKIA_N90_EN_105.jar>   # once: tools, reference Java, C++, build, check
python tools/gen_port.py              # regenerate ww/port/gen after Java or patch changes
.\ww\port\build_dist.bat             # Release build, tests, package in ww/port/dist
python tools/check_engine.py          # original bytecode vs. the built engine
.\ww\port\dist\PrinceOfPersiaWW.exe   # the launcher
```

`PrinceOfPersiaWW.exe` is the launcher: it shows the banner, takes your JAR (picked, or found next to it), checks
it with the game's SHA-256 and resource rules, keeps a copy in `game\`, offers a window size or
fullscreen, and starts `bin\pop_ww.exe`. It updates the install from this repository's GitHub releases.
Options > PC OPTIONS in the game's main menu or pause menu covers display, audio, keyboard and gamepad; F1 shows controls, F8 cycles
width (auto, 352, 554, 666, 740, 970), F9 frame rate, F10 interpolation, F11 fullscreen. See
[ww/port/dist_readme.txt](ww/port/dist_readme.txt).

## Releases

Pushing a tag `vX.Y.Z` runs [.github/workflows/release.yml](.github/workflows/release.yml): it builds
with that version, runs the data-free tests, checks the package and publishes
`PrinceOfPersiaWWRemastered-vX.Y.Z-win64.zip`. Installed launchers then offer it as an update (the check
is an unauthenticated GitHub API call, so it only sees releases of a public repository). Local
builds carry a `-dev` version and never offer updates.

## Layout

| Path | Contents |
|---|---|
| `roms/` | The supplied JAR (ignored) |
| `ww/extracted/` | JAR contents (ignored) |
| `ww/decompiled/` | Raw Vineflower output (generated) |
| `ww/src/` | Renamed reference Java with bytecode-verified decompiler fixes (generated) |
| `ww/docs/` | [ROADMAP.md](ww/docs/ROADMAP.md), [NATIVE_ENGINE.md](ww/docs/NATIVE_ENGINE.md), `names.map` |
| `ww/port/gen/` | The reference Java translated to C++ (generated, tracked) |
| `ww/port/engine/` | Hand-written Java/MIDP runtime, glue and Win32 host |
| `ww/port/launcher/` | The launcher (`PrinceOfPersiaWW.exe`) and its original artwork |
| `tools/` | Pipeline and checks; see [tools/README.md](tools/README.md) |

## Pipeline

1. `python tools/build_reference.py` extracts the JAR (SHA-256 checked), decompiles it, renames it
   with `ww/docs/names.map` (plus automatic names for members the obfuscator made Java-illegal),
   applies the asserting decompiler-artifact fixes and compile-checks `ww/src`.
   `python tools/check_narrowing.py` must report 0 findings.
2. `python tools/gen_port.py` applies the desktop patches (`tools/port_patches.py`), adds
   `tools/port_java`, and translates the result to `ww/port/gen` with `tools/j2cpp`.
3. `ww\port\build.bat [Debug|Release]` builds and runs the data-free tests;
   `ww\port\build_dist.bat [version]` packages the Release build (launcher at the top, game in
   `bin\`).
4. `python tools/check_engine.py` runs the original class files on a JVM and the built engine side
   by side and fails on the first tick whose state differs.

CI builds without any game data.
