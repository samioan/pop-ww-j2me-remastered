<!--
The body of every GitHub release, with {{TAG}} substituted by .github/workflows/release.yml.
-->
## Prince of Persia: Warrior Within Remastered {{TAG}}

A Windows port of Gameloft's *Prince of Persia: Warrior Within* (2004, J2ME, Nokia N90, 352x416),
the original game's own code translated to native C++, with widescreen, smooth frame rates,
keyboard and gamepad. The menus, chapters, cutscenes, the arena and saving all run natively.

### Getting it running

1. Download `PrinceOfPersiaWWRemastered-{{TAG}}-win64.zip` below and unzip it anywhere.
2. Run **PrinceOfPersiaWW.exe**.
3. Point it at your own copy of the Nokia N90 (352x416, MIDlet 1.0.5) `POPWW_NOKIA_N90_EN_105.jar`,
   or put the `.jar` next to `PrinceOfPersiaWW.exe` before starting it.
4. Press **Play**.

Installed copies update themselves: the launcher offers each new release.

### This download does not include the game

It cannot: the game belongs to its rights holders. You supply your own copy.

### PC options

**OPTIONS > PC OPTIONS**, in the main menu and the pause menu, has **Width** (352 original, Auto,
4:3, 16:10, 16:9, 21:9: widescreen shows more of every level, nothing is stretched, and the menus,
messages and HUD reach the screen's edges), **Frame rate** (your display's rate, 30 to 240 or
unlimited, with interpolated in-between frames; the game keeps its original speed), smooth motion,
fullscreen and scaling, audio, and rebindable keyboard and gamepad controls with an optional input
buffer. Time stop (the phone's # key) is K, X or Q, or B, Y or LT on a gamepad. F1 in the game
lists the controls.

### Notes

- Windows 64-bit. No installer and no Visual C++ redistributable: unzip and run.
- Your JAR is copied into `game\` beside the launcher. Settings and saves live in
  `%LOCALAPPDATA%\PrinceOfPersiaWW`.
- No complete human playthrough has been recorded; please report anything that goes wrong at
  https://github.com/samioan/pop-ww-j2me-remastered/issues.

*Prince of Persia* is a trademark of Ubisoft; the J2ME game was made by Gameloft. This project is
not affiliated with or endorsed by either.
