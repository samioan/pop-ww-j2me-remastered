# Prince of Persia: Warrior Within roadmap

The current remaining-work list. Update it in place when work lands.

## Target and current status

- **Prince of Persia: Warrior Within, the Nokia N90 build (352x416, MIDlet 1.0.5)**, `roms/POPWW_NOKIA_N90_EN_105.jar`, SHA-256 `519999af2e67ee316992345b7360907585edae703ba51a1798a2498590bae413`. Five classes in the default package, 12k lines decompiled; the obfuscator gives many fields of one class the same name (281 members renamed by type automatically).
- **Version 1.0.0** (CMake project version; releases come from a pushed tag, the first is `v1.0.0`;
  updates from samioan/pop-ww-j2me-remastered).
- `pop_ww.exe` plays it natively with widescreen, interpolated frame rates, keyboard/gamepad and a PC
  options screen in the game's own menus. Design and limits: [NATIVE_ENGINE.md](NATIVE_ENGINE.md).
- The shipped Release engine at the original 352 width matches the original class files field for field over 13,619 fuzzed ticks in six scenarios (boot, menus, help, the opening cutscene, the first level, the pause menu and a message screen); state under random input, not pixels.

## Done

- [x] Decompile; rename classes (Game, Sprite, Pack, Actor) and, automatically, the 281 same-named members; fix two char locals, four narrowed locals and three casts that `tools/check_narrowing.py` found (0 findings remain).
- [x] Translate to C++ and run natively on the shared runtime; the game's thread as a fiber on a deterministic clock; tick-by-tick oracle with the same scheduler on the JVM (`tools/check_engine.py`).
- [x] Widescreen (auto, 352, 554, 666, 740, 970): layout centred, the level at full width.
- [x] Interface across a wide screen: softkeys and corner ornaments at the screen corners, dividers,
  message boxes, bands and the death prompt full width, the menus' wall continued, the HUD rails
  extended (checked by screenshots at 740 and 970; replay exact at alpha 1).
- [x] One moon in a wide view: the ship levels repeat the moon in the background map for the phone's
  view; a wide view draws a copy without the moons (and reflections) that would share the view
  (`PortConfig.thinMoons`; in-engine map checked at 554, 740 and 970, screenshots of level 1 at 740;
  a width change mid-level re-thins but is not covered by a scripted check).
- [x] Render-only interpolation from recorded draw calls; replay at alpha 1 verified at 352 and 740.
- [x] Keyboard and XInput gamepad (jump with a direction uses the diagonal jumps); PC OPTIONS in the game's Options menu.
- [x] Smoother input: stick hysteresis and wider horizontal sector; optional input buffer for held jump/attack presses (scripted checks, no playtest yet).
- [x] Release 1.0.0: README, release notes and social preview; `PrinceOfPersiaWWRemastered-v1.0.0-win64.zip`
  published on GitHub (built and package-checked locally: the account's Actions runs are blocked by billing).
- [x] MIDI music and sound through the system synthesizer; RMS saves; launcher with the Remastered poster art (tools/make_art.py); data-free CI and package check.

## Remaining

- [ ] Play the game start to finish on the desktop build (no human playthrough yet), in each
  display mode and at native/60/144 fps.
- [ ] Human check of the PC options flows (rebinding by capture, gamepad page) and of gamepad and
  audio output on real hardware; both were only exercised by unattended runs.
- [ ] Per-actor interpolation layers (actors currently move with the world layer between ticks).
- [ ] Oracle scenarios that reach later levels (a save with levels unlocked, or the arena).
- [ ] The launcher's self-update against a published release (v1.0.0 is published; the update
  check is an unauthenticated API call, so it sees releases only once the repository is public).
- [ ] A scripted, replayable playthrough checked against the original.

## Verification

- `python tools/build_reference.py` then `python tools/check_narrowing.py` (0 findings).
- `python tools/gen_port.py`, `ww\port\build.bat`, `ww\port\build_dist.bat` (Release, tests,
  package validation). CI needs no game data.
- `python tools/check_engine.py` after any change to the translator, runtime, port patches or port
  Java; it must stay identical.
- `pop_ww_check --verify-replay --width 740 --options-menu` after touching recording or drawing.
