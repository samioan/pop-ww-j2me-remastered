# Prince of Persia: Warrior Within Remastered

![Prince of Persia: Warrior Within Remastered](.github/social-preview.jpg)

A native Windows port of *Prince of Persia: Warrior Within*, Gameloft's 2004 action platformer for
J2ME (mobile Java) phones. It is the original game's own code, decompiled and translated to C++,
not emulated, and adds widescreen, high frame rates and modern controls.

**Status: 1.0.0.** The menus, chapters, cutscenes, the arena and saving all run natively. The
shipped Release engine at the original 352 width matches the original class files field for field
over 13,619 fuzzed ticks in six scenarios (boot, menus, help, the opening cutscene, the first level,
the pause menu and a message screen); state under random input, not pixels. A complete human
playthrough has not been recorded, so please
[open an issue](https://github.com/samioan/pop-ww-j2me-remastered/issues) if anything goes wrong;
the launcher picks up fixes automatically.

| Original | Launcher | You supply |
|---|---|---|
| Nokia N90 build, 352x416, MIDlet 1.0.5 | `PrinceOfPersiaWW.exe` | `POPWW_NOKIA_N90_EN_105.jar` (that build) |

## Download and play

**The game is not included.** It belongs to its rights holders, so you need your own copy of the
Nokia N90 `.jar` (SHA-256 `519999af2e67...`). Other builds with the same layout are offered with a
warning and are untested.

1. Download the zip from the
   [Releases page](https://github.com/samioan/pop-ww-j2me-remastered/releases) and unzip it
   anywhere.
2. Run **PrinceOfPersiaWW.exe** and choose your `.jar`, or put the `.jar` next to the launcher
   first and it is picked up by itself. The launcher checks it and keeps a copy in `game\`.
3. Pick a window size or fullscreen and press **Play**.

There is no installer, and no Visual C++ redistributable is needed. The launcher checks GitHub for
newer builds on start-up, offers an **Update** button when there is one, and keeps your JAR,
settings and saves.

### What the port adds

| | |
|---|---|
| Widescreen | Original 352, Auto, 4:3, 16:10, 16:9, 21:9: you see more of every level, the Prince, the enemies and the HUD are never stretched, and the menus, messages and HUD reach the screen's edges |
| Frame rate | Original, your display's rate, 30, 60, 120, 144, 240 or unlimited, with interpolated in-between frames |
| Game speed | Stays at the original rate (about 14 ticks a second) |
| Controls | Keyboard and XInput gamepad, rebindable; an optional input buffer keeps a jump or attack pressed while the Prince is still turning or landing |
| Fullscreen | F11 or Alt+Enter toggles it |
| Fixes | The HIGHSCORES screen can be left with Back, the arena's RESTART and MAIN MENU do what they say (on the phone both were swapped) |

The options are under **OPTIONS > PC OPTIONS**, in the main menu and the pause menu: width, frame
rate, smooth motion, fullscreen, scaling, audio, keyboard and gamepad. F1 in the game shows the
controls; the zip's `README.txt` lists them and every shortcut.

### Controls

| Action | Keyboard | Gamepad | Phone key |
|---|---|---|---|
| Move | Arrows / A, D | Left stick / D-pad | 4, 6 |
| Jump (with a direction: a diagonal jump) | Space / Up / W | A | 2 (1, 3) |
| Attack | J / E / Z / Ctrl | X / RT | 5 |
| Time stop (the sand power) | K / X / Q | B / Y / LT | # |
| Sheathe the sword | C | RB | 0 |
| Confirm | Enter | A | Fire |
| Pause / back | Esc / Backspace | Start / Back | Right softkey |
| Left softkey | Tab | | Left softkey |

After a death, Enter, Space or Attack picks TRY AGAIN and Esc MAIN MENU. The digits and the numpad
still work as the phone's keypad (numpad `*` and `/` are `*` and `#`).

### Troubleshooting

The music is the phone's MIDI played through the Windows synthesizer, so it sounds different from
the handset; that is expected.

Settings and the save live in `%LOCALAPPDATA%\PrinceOfPersiaWW\`; the game files stay in `game\`
next to the launcher. To uninstall, delete the game's folder, and that one too if you want to
remove your save.

## How it was made

The JAR is plain JVM bytecode with obfuscated names, so a decompiler (Vineflower) recovers
close-to-original Java. Decompiler artifacts are checked against the original bytecode
(`tools/check_narrowing.py`, 0 findings), names go in `ww/docs/names.map`, and the result
compile-checks.

`tools/j2cpp` turns that Java into C++ on a small Java/MIDP runtime (`ww/port/engine`). The game
runs on its own thread, which the port runs as a fiber on a deterministic clock, so every tick is
reproducible. Desktop changes (widescreen, the PC options, the softkey fixes) are exact-text
patches applied during translation (`tools/port_patches.py`, `tools/port_java`), so the reference
Java stays a plain decompile. Every patch returns the original value at the original width with the
original menus, and `tools/check_engine.py` runs the original class files on a JVM beside the built
engine and fails on the first tick whose state differs. Replaying each tick's recorded draw calls
reproduces its frame exactly at 352 and 740 (`pop_ww_check --verify-replay`), which is what the
in-between frames are built from. Design and limits: [ww/docs/NATIVE_ENGINE.md](ww/docs/NATIVE_ENGINE.md);
remaining work: [ww/docs/ROADMAP.md](ww/docs/ROADMAP.md).

## Repository layout

| Path | Contents |
|---|---|
| `roms/`, `ww/extracted/` | Your JAR and its contents (gitignored, never commit) |
| `ww/decompiled/` | Raw Vineflower output (generated) |
| `ww/src/` | Renamed reference Java with bytecode-verified decompiler fixes (generated) |
| `ww/docs/` | [ROADMAP.md](ww/docs/ROADMAP.md), [NATIVE_ENGINE.md](ww/docs/NATIVE_ENGINE.md), `names.map` |
| `ww/port/gen/` | The reference Java translated to C++ (generated, tracked) |
| `ww/port/engine/` | Hand-written Java/MIDP runtime, glue and Win32 host |
| `ww/port/launcher/` | The launcher (`PrinceOfPersiaWW.exe`) and its artwork |
| `tools/` | Pipeline, desktop patches and checks, `make_art.py`; see [tools/README.md](tools/README.md) |

## Building from source

You need Windows, Visual Studio or the VS Build Tools with the C++ workload, CMake, Ninja,
Python 3.10+ and a JDK 17+.

```powershell
git clone https://github.com/samioan/pop-ww-j2me-remastered
.\setup.ps1 -Jar <POPWW_NOKIA_N90_EN_105.jar>   # once: tools, reference Java, C++, build, check
python tools/gen_port.py              # regenerate ww/port/gen after Java or patch changes
.\ww\port\build.bat Release           # build and run the data-free tests
python tools/check_engine.py          # original bytecode vs. the built engine
.\ww\port\build_dist.bat 1.0.0        # the release package in ww\port\dist
```

1. `python tools/build_reference.py` extracts the JAR (SHA-256 checked), decompiles it, renames it
   with `ww/docs/names.map` (plus automatic names for members the obfuscator made Java-illegal),
   applies the asserting decompiler-artifact fixes and compile-checks `ww/src`.
   `python tools/check_narrowing.py` must report 0 findings.
2. `python tools/gen_port.py` applies the desktop patches, adds `tools/port_java`, and translates
   the result to `ww/port/gen`.
3. `ww\port\build.bat [Debug|Release]` builds and runs the data-free tests;
   `ww\port\build_dist.bat [version]` packages the Release build (launcher at the top, game in
   `bin\`).
4. `python tools/check_engine.py` runs the original class files and the built engine side by side.

CI builds without any game data.

## Releases and updates

Pushing a tag `vX.Y.Z` runs [.github/workflows/release.yml](.github/workflows/release.yml): it builds
with that version, runs the data-free tests, checks the package and publishes
`PrinceOfPersiaWWRemastered-vX.Y.Z-win64.zip` with the notes in
[.github/release_notes_template.md](.github/release_notes_template.md). Installed launchers then
offer it as an update (the check is an unauthenticated GitHub API call, so it only sees releases of
a public repository). Local builds carry a `-dev` version and never offer updates.

## Legal

Prince of Persia is a trademark of Ubisoft Entertainment. The J2ME game and its code, data and
artwork belong to their rights holders, including Ubisoft and Gameloft. This is an unofficial fan
project, not affiliated with or endorsed by them, and it ships no game data. See
[NOTICE.md](NOTICE.md) for attribution.
