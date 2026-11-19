# Tooling

The pipeline is adapted from `../sod-remastered` (itself following the gow-betrayal, Ratchet &
Clank and TES Travels workflows). All scripts resolve project paths relative to their own location.

| Command | Result |
|---|---|
| `python tools/bootstrap.py` | Verify/provision pinned tools, locate Java 17+ |
| `python tools/build_reference.py [--jar PATH]` | Extract (SHA-256 checked), decompile to `ww/decompiled`, rename to `ww/src`, apply asserting decompiler fixes, compile-check |
| `python tools/check_narrowing.py` | Narrowing-cast counts and call targets of `ww/src` vs. the original class files |
| `python tools/gen_port.py [--vanilla]` | Apply `port_patches.py` + `port_java`, translate to `ww/port/gen` (or the unpatched translation to ignored `ww/analysis/gen_vanilla`) |
| `python tools/check_engine.py` | Original class files vs. the built engine, tick by tick |
| `python tools/outline.py Game` | Member line ranges; `--big N` filters large methods; `--calls NAME` approximates callers/callees |
| `python tools/bytecode.py d` | Original instructions in ignored `ww/analysis/` |
| `python tools/make_art.py` | The launcher's banner and icon: drawn from scratch with Pillow, or `--image PATH --face X,Y,SIZE` from a supplied picture (the shipped art) |

`bootstrap.py` contains SHA-256 pins for the tool JARs. Matching copies in sibling projects
(`../sod-remastered`, the other Prince of Persia ports, gow/rac/tes) are used first; Vineflower
alone also has a pinned download fallback ([Vineflower 1.12.0](https://github.com/Vineflower/vineflower/releases/tag/1.12.0),
Apache-2.0). The API stub JARs (`midpapi20.jar`, `cldcapi11.jar`, `nokiaui.jar`) are compile-time
API definitions, not an emulator; provide them in `tools/midp-stubs/` on a machine without the
siblings. The native build and CI need no Java, stubs, Python or game data.

## Reference Java

Renames go in `ww/docs/names.map` with simple class names; members the obfuscator made
Java-illegal (several fields of one class sharing a name, told apart by type) are renamed
automatically by `build_reference.py` (`name_typecode`, keyed by descriptor); `renamer/ChRenamer.java` applies them on the class files' own symbol
tables through Vineflower's renamer hook. Decompiler artifacts are fixed in
`build_reference.py` as asserting entries (`PATCHES`, `WIDEN`, `OVERLOADS`) with their bytecode
evidence; never edit `ww/src` or `ww/decompiled` by hand.

`check_narrowing.py` recompiles `ww/src` and compares each method's narrowing casts and call
targets with the original class files. Calls are resolved to the class that declares the method,
since the 2003 compiler named the declaring class where javac 8 names the receiver's type.

## Translated engine (the playable game)

`gen_port.py` copies `ww/src`, applies `port_patches.py`, adds `port_java/*.java`, compile-checks and translates to C++17 with `j2cpp/J2Cpp.java` (javac's attributed trees).
Method names are mangled with their signature whenever a name is overloaded anywhere in a class's
inheritance family, so overrides keep one C++ name.

## Equivalence oracle

`check_engine.py` runs the original class files (`reference_checks/EngineOracle.java` on the
no-draw API in `reference_checks/engine_adapter/`) against `pop_ww_check.exe` with the same key
script, comparing fingerprints of all game statics, the canvas and every game object held in static
fields after every tick. The original classes read `System.currentTimeMillis()` and call
`Thread.yield()`; the oracle's copies have their `java/lang/System` and `java/lang/Thread` class
references rewritten to `oracle/OracleSyst` and `oracle/OracleThread` (constant pool only): the
clock and cooperative scheduler the native glue implements.

`pop_ww_check.exe` options: `--data DIR --ticks N --script FILE --trace FILE --width W
--options-menu --shot TICK FILE --mid-shot TICK FILE --verify-replay --describe --dump TICK FILE
--save-in FILE --save-out FILE --font-metrics FILE --trace-throws N --input-buffer
--describe-every N --black-sides` (`--input-buffer` turns on the PC input buffer, which changes play, so never
with check_engine; describe shows the prince's position, state `k`, animation and keys;
`--black-sides` reports wide play ticks, and with `--interpolation` in-between frames, whose side
strips are black).
