import javax.microedition.lcdui.Graphics;

/**
 * Desktop configuration and the wide view, read by the patched game (tools/port_patches.py).
 *
 * The N90 screen is 352x416; the port's logical screen is screenWidth x 416. Every frame is drawn
 * with the original 352-wide layout translated to the centre of the screen (ui), so menus, the
 * HUD and every interface screen keep their look; the side strips are cleared. Only the level is
 * drawn at full width: the camera clamp, the look-ahead target, the actor visibility box and the
 * tile ring buffer use the view width (view) instead of 352, so the wider screen shows more of the
 * level and enemies wake at its real edges. A level narrower than the screen is shown whole,
 * centred (worldOffset).
 *
 * The world is drawn at a scale of 5/4 (16-unit tiles are 20 pixels); camera values are world
 * units times 256.
 *
 * At screenWidth 352 with the original menus every helper returns the original value, the
 * configuration tools/check_engine.py compares with the original class files.
 */
final class PortConfig {
   static final int BASE = 352;
   static final int HEIGHT = 416;
   /** The widest logical screen the host offers (21:9). */
   static final int MAX = 970;

   static int screenWidth = BASE;
   static boolean directTiles;
   /** The host installed the desktop menus; the configuration is not the phone's. */
   static boolean desktop;
   /** The side strips hold the full-width level drawn this frame or kept from it. */
   static boolean worldOnSides;

   /** Desktop menus: "PC OPTIONS" (PortMenu) joins the game's Options menu, before the softkeys. */
   static void desktopMenus() {
      desktop = true;
      Game.a_AAi[3] = new int[]{3, 12, 16, PortMenu.ENTRY_ID, 32, 31};
   }

   static boolean wide() {
      return screenWidth > BASE;
   }

   /** Width of the world view: the screen, or the whole level when it is narrower. */
   static int view() {
      if (!wide()) {
         return BASE;
      }

      int level = Game.av * 20;
      return level < screenWidth ? (level < BASE ? BASE : level) : screenWidth;
   }

   static int worldOffset() {
      return (screenWidth - view()) / 2;
   }

   /** Where the 352-wide layout starts on the screen. */
   static int ui() {
      return (screenWidth - BASE) / 2;
   }

   /** Columns of the tile ring buffer (19 on the phone: 380 pixels, the screen plus 28). */
   static int ring() {
      if (!wide()) {
         return 19;
      }

      int cols = (view() + 28 + 19) / 20;
      return cols > Game.av ? Game.av : cols;
   }

   /** Width the tile ring buffer image is created with. */
   static int bufferWidth() {
      return desktop || wide() ? (MAX + 28 + 19) / 20 * 20 : 380;
   }

   /** The view's width in world units x 256 (71936 on the phone: 281 x 256). */
   static int span() {
      return view() * 4 / 5 << 8;
   }

   /** How far the camera target moves so the prince stays centred in a wider view. */
   static int lead() {
      return (view() - BASE) / 2 * 4 / 5 << 8;
   }

   /** The screen width changed: the ring buffer is refilled next frame. */
   static void widthChanged() {
      Game.q_z = true;
   }

   /**
    * Input buffer (PC option, off unless the host turns it on). Game.paint latches a press into bt
    * (new this tick) and bs (held) once per tick, and the prince acts on a jump or attack only in the
    * tick it is new, and only while he stands (state k 1), starts a run (2, attack only) or runs (3);
    * his jump (8) reads Up itself, landing included. A press made during a turn, a stop or the run's
    * first step is lost, and so is Right+Jump from standing: the run start does not read the jump,
    * and the jump key replaces Right as the one key the game tracks. While the key is still held, a
    * press that no state reading it has seen is put back in bt once, when he can act on it, at most
    * BUFFER_TICKS ticks after the press. A press he could act on is never repeated. Not used in a
    * fight (the sword drawn, flag 524288) or outside play.
    */
   static boolean inputBuffer;
   static final int BUFFER_TICKS = 5;
   /** Up or 2, 1 and 3 (the diagonal jumps); FIRE or 5. */
   static final int[] BUFFER_KEYS = new int[]{1028 | 2 | 8, 16416};
   /** Per buffered action: ticks since the press (0 none), the key bit, whether a state that reads it saw it. */
   static int[] bufferAge = new int[2];
   static int[] bufferBit = new int[2];
   static boolean[] bufferSeen = new boolean[2];

   /** The prince's state for the buffer: -1 outside play, -2 in a fight. */
   static int bufferState() {
      Actor p = Game.b_c;
      if (Game.a_i != 16 || Game.h_z || Game.o_z || Game.d_i != 0 || p == null) {
         return -1;
      }

      return (p.g & 524288) != 0 ? -2 : p.k;
   }

   static boolean bufferReads(int action, int state) {
      return state == 1 || state == 3 || action == 1 && state == 2;
   }

   /** Game.paint, right after the keys are latched (bt new this tick, bs held). */
   static void inputTick() {
      if (!inputBuffer) {
         return;
      }

      int state = bufferState();
      for (int n = 0; n < 2; n++) {
         int held = Game.bs & BUFFER_KEYS[n];
         if (state == -1 || held == 0) {
            bufferAge[n] = 0;
            continue;
         }

         if (bufferAge[n] == 0) {
            if ((Game.bt & held) == 0) {
               continue;
            }

            // new this tick: the game offers it itself
            bufferAge[n] = 1;
            bufferBit[n] = held;
            bufferSeen[n] = bufferReads(n, state);
            continue;
         }

         if ((held & bufferBit[n]) == 0) {
            bufferAge[n] = 0;
            continue;
         }

         bufferAge[n]++;
         if (!bufferReads(n, state)) {
            if (bufferSeen[n]) {
               bufferAge[n] = 0;
            }
         } else if (bufferAge[n] - 1 <= BUFFER_TICKS && !bufferSeen[n]) {
            Game.bt |= bufferBit[n];
            bufferSeen[n] = true;
         } else {
            bufferAge[n] = 0;
         }
      }
   }

   /** The level was drawn in this paint (beginWorld ran). */
   static boolean worldDrawn;

   /** Start of Game.paint: the 352 layout goes to the middle of the screen. */
   static void beginFrame(Graphics g) {
      int u = ui();
      worldDrawn = false;
      if (u > 0) {
         g.translate(u, 0);
         g.setClip(-u, 0, screenWidth, HEIGHT);
      } else {
         worldOnSides = false;
      }

      if (directTiles) {
         PortNative.layerScreen();
      }
   }

   /**
    * End of Game.paint: the side strips are cleared only when they would otherwise show something
    * stale. A paint that drew the level covered them; while the level is still on them in play (16),
    * the pause menu (17) or a message over it (20, 21) they keep it, as the 352 centre keeps the
    * game's own last picture. That includes the ticks that draw nothing, such as the one that
    * switches to the pause menu, which would otherwise show black strips for a tick. Every other
    * screen (menus, chapter titles, PC OPTIONS) gets black strips.
    */
   static void endFrame(Graphics g) {
      int u = ui();
      if (u <= 0 || worldDrawn) {
         return;
      }

      int s = Game.a_i;
      if (worldOnSides && (s == 16 || s == 17 || s == 20 || s == 21)) {
         return;
      }

      g.setClip(-u, 0, screenWidth, HEIGHT);
      g.setColor(0);
      g.fillRect(-u, 0, u, HEIGHT);
      g.fillRect(BASE, 0, screenWidth - BASE - u, HEIGHT);
      worldOnSides = false;
   }

   /**
    * Game.V's one-tick blackout (a level starting): the 352 fill, across the screen when its clip
    * spans the layout, so the level is not left standing on the side strips around a black centre.
    */
   static void fillScreen(Graphics g) {
      int u = ui();
      int cx = g.getClipX();
      int cy = g.getClipY();
      int cw = g.getClipWidth();
      int ch = g.getClipHeight();
      if (u <= 0 || cx > 0 || cx + cw < BASE) {
         g.fillRect(0, 0, BASE, HEIGHT);
         return;
      }

      g.setClip(-u, cy, screenWidth, ch);
      g.fillRect(-u, 0, screenWidth, HEIGHT);
      g.setClip(cx, cy, cw, ch);
      worldOnSides = false;
   }

   /** The level is drawn at full width: from the layout origin to the view's left edge. */
   static void beginWorld(Graphics g) {
      g.translate(worldOffset() - ui(), 0);
      if (directTiles) {
         PortNative.tileBuffer(Game.a_Image, ring() * 20, 420);
         // where world (0,0) lands: the camera is <= 0 and actors are drawn at x + camera (Actor.b)
         PortNative.layerWorld((Game.a_c.a_i >> 8) * 5 >> 2, (Game.a_c.b_i >> 8) * 5 >> 2);
      }

      worldOnSides = wide();
      worldDrawn = true;
   }

   /**
    * The view's clip is set (after the tile blits): sprites that set their own clip are kept inside
    * it when in-between frames move them, rather than inside the 352 layout clip of beginFrame.
    */
   static void worldClip() {
      if (directTiles) {
         PortNative.layerClip();
      }
   }

   static void endWorld(Graphics g) {
      g.translate(ui() - worldOffset(), 0);
      if (directTiles) {
         PortNative.layerScreen();
      }
   }

   /** Left edge of the screen in layout coordinates (full-width bands). */
   static int left() {
      return -ui();
   }

   /** Left edge of a full-screen overlay (the pause hatching): the screen while the level fills it, else 0. */
   static int coverLeft() {
      return worldOnSides ? -((ui() + 1) & ~1) : 0;
   }

   /** Right edge of a full-screen overlay: the screen while the level fills it, else 352. */
   static int coverRight() {
      return worldOnSides ? screenWidth - ui() : BASE;
   }
}
