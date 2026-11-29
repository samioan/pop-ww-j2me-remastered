Prince of Persia: Warrior Within Remastered - unofficial PC port
=================================================================

This package contains no game data. You need your own copy of Gameloft's
"Prince of Persia: Warrior Within" for J2ME (a .jar file).

Which JAR
---------
This port plays the Nokia N90 build (352x416, MIDlet 1.0.5)
(POPWW_NOKIA_N90_EN_105.jar), in English.
    SHA-256 519999af2e67ee316992345b7360907585edae703ba51a1798a2498590bae413

Other builds with the same resource layout are offered with a warning and are
untested.

Starting
--------
1. Run PrinceOfPersiaWW.exe (the launcher).
2. Choose your .jar when it asks -- or put the .jar next to PrinceOfPersiaWW.exe before
   starting it, and the supported build is picked up by itself. The launcher
   checks it and keeps a copy in game\, so the original can be moved or
   deleted.
3. Pick a window size or fullscreen, and press Play.

The launcher also updates this folder when a new release is published: an
Update button appears beside the version number. Your JAR (game\), the
launcher's choices (launcher.cfg), settings and saves are never touched.

bin\pop_ww.exe is the game itself and can be started directly too (--jar FILE, or a
.jar next to it).

Settings
--------
Options > PC OPTIONS in the game's main menu or pause menu:
  Display   width (auto, 352 original, 554, 666, 740, 970), frame rate,
            smooth motion, fullscreen, scaling, fps counter, pause in background
  Audio     volume, mute
  Keyboard  select an action, press Enter, then the new key; INPUT BUFFER
            (on: a jump or attack held while the prince is busy turning,
            stopping or starting to run still happens once he can act)
  Gamepad   select an action, press Enter, then the new button
Up/Down choose, Left/Right change a value, Enter activates, Back returns.

Default controls
----------------
Move               arrows or A / D           d-pad or left stick
Jump               Space or Up (W)           A
  (with a direction held: a diagonal jump)
Attack             J, E, Z or Ctrl           X or RT
Time stop (#)      K, X or Q                 B, Y or LT
Sheathe sword (0)  C                         RB
Select (menus)     Enter                     A
Pause / back       Esc or Backspace          Start / Back
After a death      Enter, Space or Attack: TRY AGAIN; Esc: MAIN MENU
Left softkey       Tab
Phone keypad       0-9 and the numpad still work as the phone's keys

Shortcuts: F1 help, F3 fps counter, F6 mute, F8 width, F9 frame rate,
F10 smooth motion, F11 or Alt+Enter fullscreen.

The game always simulates at its original rate (about 14 frames a second, paced by the game's own thread); higher frame
rates only add in-between frames. Width 352 with smooth motion off is the
original presentation.

Files
-----
Settings and the save (POPWW) live in %LOCALAPPDATA%\PrinceOfPersiaWW.
A settings.ini placed next to bin\pop_ww.exe takes precedence. Run the game with
--help for command line options.

bin\pop_ww_check.exe is the project's verification tool; it is not needed to
play.

Problems: https://github.com/samioan/pop-ww-j2me-remastered/issues
