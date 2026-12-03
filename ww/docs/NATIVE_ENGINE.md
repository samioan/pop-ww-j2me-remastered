# Translated engine: the game as native code

`pop_ww.exe` runs the original game as native C++. It is not an emulator: the verified reference Java in
`ww/src` is translated to C++ mechanically and linked against a small runtime.

## Pipeline

```
ww/src/*.java  (generated reference, unchanged)
   + tools/port_patches.py   asserting desktop patches (exact text, exact match counts)
   + tools/port_java/*.java  PortConfig (wide view), PortMenu (PC options), PortNative (stub)
   -> tools/j2cpp/J2Cpp.java  Java -> C++17, driven by javac's attributed syntax trees
   -> ww/port/gen/          generated C++ (tracked, do not edit)
ww/port/engine/   jrt (Java core), midp (Graphics/Image/Font/RMS/Sound/Player), engine_glue, host_win32
```

The translator makes Java semantics explicit (left-to-right evaluation, wrapping arithmetic, masked
shifts, Java exceptions for bounds/null/division and array stores, interned literals, reference
counting) and names methods consistently across inheritance families; see `tools/j2cpp/J2Cpp.java`.
The runtime (`engine/midp.*`) implements the MIDP 1.0/2.0 and Nokia UI slice the Prince of Persia
games use, shared by the four ports.

### Game loop and clock

Warrior Within runs everything on its own thread (`Game.run`): it loads behind splash screens timed by busy-waits, then loops "repaint + serviceRepaints, then `Thread.yield()` until 1000/14 ms have passed"; all game logic is inside `Game.paint`. The port runs that thread as a fiber (`engine_glue.cpp`) on a deterministic game clock: `Thread.yield()` advances it 1 ms, `Thread.sleep(n)` n ms; `serviceRepaints()` paints and ends the tick, a pending `repaint()` is painted at the next yield/sleep and ends the tick, and 100 ms of clock without a paint also ends one so input keeps flowing. A tick is therefore one frame of the original (about 71 ms of game clock in play), and the host shows it after that much real time. Key events are delivered between ticks, as the phone's event thread did.

The game seeds `java.util.Random` from the clock; the port seeds it once per run (fixed for the checks).

One original quirk is reproduced on purpose: a loader copies from a `byte[][]` into a `byte[]` with `System.arraycopy`, which throws `ArrayStoreException` on a JVM; the runtime's `arraycopy` checks element types the same way.

## Equivalence with the original bytecode

`python tools/check_engine.py` runs the **original class files** on a JVM
(`tools/reference_checks/EngineOracle.java`, drawing stubbed out by `engine_adapter/`) and the
built `pop_ww_check.exe` side by side with the same key script, clock and random seed, and after
every tick compares a fingerprint of every static field of the game's classes, the canvas and every
game object held in static fields. The oracle's copies of the original classes have their
`java/lang/System` and `java/lang/Thread` references rewritten to `oracle/OracleSyst` and
`oracle/OracleThread` (constant pool only): the clock and scheduler the native glue implements.

The shipped Release engine at the original 352 width matches the original class files field for field over 13,619 fuzzed ticks in six scenarios (boot, menus, help, the opening cutscene, the first level, the pause menu and a message screen); state under random input, not pixels.

Limits, stated plainly: it compares state, not pixels; fuzzed input explores the first parts of the
game well and deeper parts only by chance; no playthrough is recorded and replayed.

## Desktop changes

All in `tools/port_patches.py` and `tools/port_java`; no field is added to the game's classes and
every helper returns the original value at width 352 with the original menus.

### Widescreen

Every frame is drawn with the original 352-pixel layout translated to the centre of the screen, so menus, the HUD and every interface screen keep their look. Only the level is drawn at full width: the camera clamp (`level - 352`), the camera's look-ahead target (shifted so the prince stays centred), the actor visibility box (281 world units, the screen at the 5/4 world scale), the right edge of the box a camera-locked fight keeps the prince and the enemies in (`Game.p_z`, the "kill them before they get to the switches" traps; 4096 and 8192 units inside the screen, measured from the view's right edge, since the camera lead moves the view's left edge `-be` left), the tile ring buffer (19 columns of 20 pixels on the phone, enough for the view plus 28 pixels in a wide view) and its four wrapped blits use the view width. Levels narrower than the screen are shown whole, centred. The cinematic letterbox bands span the screen. The side strips are settled at the end of each paint (`PortConfig.endFrame`): a paint that drew the level covered them, and while the level is still on them in play, the pause menu or a message over it they keep it, as the centre keeps the game's last picture (ticks that draw nothing, such as the one that opens the pause menu, no longer flash black strips); every other screen gets black strips. The pause menu draws the level once and then only its box, and its hatching spans the screen; leaving PC OPTIONS for the pause menu redraws it. The one-tick blackout at the start of a level covers the screen.

The night sky of the ship levels (levels 0 and 1) is plain background tiles drawn 1:1 with the level, and the moon is a 4x4 block the map repeats (level 1: columns 8, 36, 77, 96 and 112) so the phone's view usually shows one. A wide view would show two, so when a level loads (`PortConfig.skyLoaded`, and again on a width change) a wide view draws a copy of the background map without every moon that starts within the view's width plus 4 columns of the last moon kept, left to right. A moon is a 4x4 block of 16 different tiles that repeats and whose tiles appear nowhere else; its reflection is the tiles found only in moon columns. A removed moon's columns, in the rows holding moon or reflection tiles, are copied from the moonless 4 columns whose neighbours match best, so the stars and waves continue. At 352 the map is the array as loaded.

The interface spreads to the screen where its frame belongs to the screen (`PortConfig.lx`/`rx`, which are 0 and 352 at the phone's width): the softkeys and the corner ornaments sit at the screen corners; divider lines keep their fade from the edges, now the screen's; the hint box, its black bars, the death prompt and the message band span the screen; the menus' wall (a tile map) repeats beside itself; the HUD's top and bottom rails continue on the side strips in the panel's colours (`PortConfig.hudSides`, the bottom one unless a hint box covers it). Screens the game composes in the scroll buffer are composed there with the layout at the screen's centre (`shiftBuffer`, `uiBuffer`) and blitted from the screen's left edge (`blit`); the buffer's translation is undone at the end of every paint and `bufferShifted` is dropped when the level uses it again. An interface screen that drew on the side strips keeps them while its state lasts (`uiSides`), a paint that switches state (a menu choice) leaves them as they are for the next screen's first paint to decide, so menu transitions do not flash black strips, and a message over an interface hatches them too. Text, lists and pictures stay in the centred 352 layout.

### Frame rate and interpolation

Presentation is independent of the tick. Draw calls of level frames are recorded and tagged by layer;
in-between frames replay them, starting from the screen as it was before the tick painted (the game
repaints some parts incrementally), with the world layer moved part of the way back to where it was
drawn on the previous tick. The level is blitted from a wrapped scroll buffer, so its blits replay
shifted inside their own, unmoved clips together with the buffer's wrapped copies. The world layer's
anchor is where world (0,0) lands on screen (the camera offset the actors are drawn with), and its clip
is the view's clip once the game sets it (`PortNative.layerClip`), so actors anywhere in a wide view
stay visible in in-between frames.
`pop_ww_check --verify-replay` confirms that replaying at alpha 1 reproduces each tick's frame
exactly.

### Input, saves, data

Keyboard and XInput gamepad map to the phone keys by context (`popapi::inputContext`): Jump is Up in play (with Left/Right held it sends keypad 1/3, the diagonal jumps) and Select in menus. The prompt after a death (or when the arena ends) only reads the softkeys, so there Jump, Attack and Confirm send the left one (TRY AGAIN) and Pause/Back the right one (MAIN MENU). The N90 build tracks one key at a time, so after a key is released the host re-presses the most recent key still held (a direction after a jump or an attack), as a player on the phone would.

The game latches keys once per tick in `Game.paint` (`bt` new this tick, `bs` held) and the prince acts on a jump or attack only in the tick it is new, and only while he stands (state `k` 1), starts a run (2, attack only) or runs (3); his jump reads Up throughout, landing included. A press during a turn, a stop or the run's first step is lost, and so is Right+Jump from standing (the run start ignores the jump, and the jump key replaces Right as the one tracked key). The INPUT BUFFER option (on by default, keyboard page; `input_buffer` in the ini) runs `PortConfig.inputTick` right after the latch: a jump or attack key still held that no reading state has seen yet is put back in `bt` once, at most 5 ticks after the press, when he can act on it. A tap released earlier, a press he already acted on, a fight (sword drawn) and anything outside play are left alone. Off, and in `pop_ww_check` without `--input-buffer`, nothing changes. The stick has a radial deadzone with hysteresis (engage at the deadzone, let go at 60% of it; a flickering stick otherwise double-taps, which turns the prince on a chain) and a wider Left/Right sector (Up/Down from 40 degrees above horizontal, held down to 30), so running with the stick tilted a little up does not jump.

Two screens of the original read a different softkey from the one their label is drawn on: HIGHSCORES draws BACK on the right but only the left softkey left it (so Back on the PC did nothing), and the arena's prompt after a death draws RESTART left and MAIN MENU right but did the opposite. With the desktop menus (`PortConfig.desktop`) the keys follow the labels (`highscoresBack`, `arenaMenuKey`, `arenaRestartKey`); every other screen already reads the softkey it labels. The phone configuration that `check_engine.py` compares keeps the original keys.

The save is the original record store `POPWW` in
`%LOCALAPPDATA%\PrinceOfPersiaWW`. Game data is read from the user's JAR (SHA-256 checked, other builds
with the same layout offered with a warning).
