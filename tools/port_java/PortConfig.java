import javax.microedition.lcdui.Graphics;

/**
 * Desktop configuration and the wide view, read by the patched game (tools/port_patches.py).
 *
 * The N90 screen is 352x416; the port's logical screen is screenWidth x 416. Every frame is drawn
 * with the original 352-wide layout translated to the centre of the screen (ui), so menus, the
 * HUD and every interface screen keep their look, and the interface's frame (softkeys, ornaments,
 * bands, the menus' wall, the HUD rails) is spread to the screen's edges. Only the level is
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

   /** Keys that leave HIGHSCORES (Game.H): the left softkey on the phone, either softkey (BACK is drawn right) on the desktop. */
   static int highscoresBack() {
      return desktop ? 32768 | 65536 : 32768;
   }

   /** Key of the arena prompt's MAIN MENU (drawn right): the left softkey on the phone, the right one on the desktop. */
   static int arenaMenuKey() {
      return desktop ? 65536 : 32768;
   }

   /** Key of the arena prompt's RESTART (drawn left): the right softkey on the phone, the left one on the desktop. */
   static int arenaRestartKey() {
      return desktop ? 32768 : 65536;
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

   /** The screen width changed: the moons are thinned for the new view and the ring buffer is refilled next frame. */
   static void widthChanged() {
      if (sky != null && Game.b_Ab != null) {
         Game.b_Ab = thinMoons(sky);
      }

      Game.q_z = true;
   }

   /**
    * The moon in a wide view. The night sky of the ship levels is plain background tiles (Game.b_Ab,
    * one byte per cell, drawn 1:1 with the level), and the moon is a 4x4 block of tiles the level
    * repeats along its length (level 1: columns 8, 36, 77, 96 and 112) so that the phone's 352-pixel
    * view usually has one. A wider view shows two at once. In a wide view the map is drawn from a
    * copy without the moons that would share the view with the last one kept, nor their reflections;
    * the phone's width draws the map as loaded.
    */
   static byte[] sky;

   /** The level's background map was loaded (Game.m): the map to draw, the same array at the phone's width. */
   static byte[] skyLoaded(byte[] map) {
      sky = map;
      return thinMoons(map);
   }

   /**
    * A moon is a 4x4 block of 16 different tiles that the map repeats, each tile appearing nowhere
    * else; its reflection is every tile found only in moon columns. Left to right, a moon that starts
    * within the view's width (plus its own) of the last one kept is removed: its columns, in each row
    * holding moon or reflection tiles, are copied from the moonless 4 columns whose neighbours best
    * match its own, so the stars and the waves continue.
    */
   static byte[] thinMoons(byte[] map) {
      int av = Game.av;
      int aw = Game.aw;
      if (!wide() || map == null || av < 8 || aw < 4 || map.length < av * aw) {
         return map;
      }

      int[] count = new int[256];
      for (int i = 0; i < av * aw; i++) {
         count[map[i] & 255]++;
      }

      // moons, scanned row by row, then ordered by column
      int[] mx = new int[32];
      int[] my = new int[32];
      int moons = 0;
      boolean[] moonTile = new boolean[256];
      int[] seen = new int[256];
      int stamp = 0;
      for (int y = 0; y + 4 <= aw && moons < 32; y++) {
         for (int x = 0; x + 4 <= av && moons < 32; x++) {
            int c = count[map[y * av + x] & 255];
            if (c < 2) {
               continue;
            }

            stamp++;
            boolean block = true;
            for (int k = 0; k < 16 && block; k++) {
               int t = map[(y + k / 4) * av + x + k % 4] & 255;
               block = seen[t] != stamp && count[t] == c;
               seen[t] = stamp;
            }

            if (block && blockRepeats(map, av, aw, x, y) == c) {
               mx[moons] = x;
               my[moons] = y;
               moons++;
               for (int k = 0; k < 16; k++) {
                  moonTile[map[(y + k / 4) * av + x + k % 4] & 255] = true;
               }
            }
         }
      }

      if (moons < 2) {
         return map;
      }

      for (int i = 1; i < moons; i++) {
         for (int j = i; j > 0 && (mx[j] < mx[j - 1] || mx[j] == mx[j - 1] && my[j] < my[j - 1]); j--) {
            int t = mx[j];
            mx[j] = mx[j - 1];
            mx[j - 1] = t;
            t = my[j];
            my[j] = my[j - 1];
            my[j - 1] = t;
         }
      }

      boolean[] moonColumn = new boolean[av];
      for (int i = 0; i < moons; i++) {
         for (int k = 0; k < 4; k++) {
            moonColumn[mx[i] + k] = true;
         }
      }

      boolean[] elsewhere = new boolean[256];
      for (int i = 0; i < av * aw; i++) {
         if (!moonColumn[i % av]) {
            elsewhere[map[i] & 255] = true;
         }
      }

      boolean[] marked = new boolean[av * aw];
      for (int i = 0; i < av * aw; i++) {
         int t = map[i] & 255;
         marked[i] = moonTile[t] || !elsewhere[t];
      }

      int viewColumns = (view() + 19) / 20;
      byte[] out = null;
      int last = mx[0];
      for (int m = 1; m < moons; m++) {
         int x = mx[m];
         if (x - last >= viewColumns + 4) {
            last = x;
            continue;
         }

         if (out == null) {
            out = new byte[map.length];
            System.arraycopy(map, 0, out, 0, map.length);
         }

         patchMoon(map, out, marked, av, aw, x);
      }

      return out == null ? map : out;
   }

   /** How often the 4x4 block at (x, y) appears in the map. */
   private static int blockRepeats(byte[] map, int av, int aw, int x, int y) {
      int n = 0;
      for (int v = 0; v + 4 <= aw; v++) {
         for (int u = 0; u + 4 <= av; u++) {
            boolean same = true;
            for (int k = 0; k < 16 && same; k++) {
               same = map[(v + k / 4) * av + u + k % 4] == map[(y + k / 4) * av + x + k % 4];
            }

            if (same) {
               n++;
            }
         }
      }

      return n;
   }

   /** Replaces the moon in columns x..x+3 (and its reflection) with the best matching moonless columns. */
   private static void patchMoon(byte[] map, byte[] out, boolean[] marked, int av, int aw, int x) {
      boolean[] rows = new boolean[aw];
      for (int r = 0; r < aw; r++) {
         for (int k = 0; k < 4; k++) {
            if (marked[r * av + x + k]) {
               rows[r] = true;
            }
         }
      }

      int best = -1;
      int bestScore = -1;
      int bestDistance = 0;
      for (int c = 0; c + 4 <= av; c++) {
         boolean clean = true;
         int score = 0;
         for (int r = 0; r < aw && clean; r++) {
            if (!rows[r]) {
               continue;
            }

            for (int k = 0; k < 4; k++) {
               if (marked[r * av + c + k]) {
                  clean = false;
               }
            }

            if (x > 0 && c > 0 && map[r * av + c - 1] == map[r * av + x - 1]) {
               score++;
            }

            if (x + 4 < av && c + 4 < av && map[r * av + c + 4] == map[r * av + x + 4]) {
               score++;
            }
         }

         int distance = c > x ? c - x : x - c;
         if (clean && (score > bestScore || score == bestScore && distance < bestDistance)) {
            best = c;
            bestScore = score;
            bestDistance = distance;
         }
      }

      if (best < 0) {
         return;
      }

      for (int r = 0; r < aw; r++) {
         if (rows[r]) {
            System.arraycopy(map, r * av + best, out, r * av + x, 4);
         }
      }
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
      frameState = Game.a_i;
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
      Graphics b = Game.b_Graphics;
      if (b != null && (b.getTranslateX() != 0 || b.getTranslateY() != 0)) {
         // an interface composed across the screen: the buffer's other users draw from its origin
         b.translate(-b.getTranslateX(), -b.getTranslateY());
      }

      int u = ui();
      if (u <= 0) {
         return;
      }

      if (worldDrawn) {
         uiSides = -1;
         return;
      }

      int s = Game.a_i;
      if (worldOnSides && (s == 16 || s == 17 || s == 20 || s == 21)) {
         return;
      }

      // A paint that switched state (a menu choice, a key on the title) leaves the centre showing the
      // screen it came from, so the sides stay as they are; the next screen's own paint decides.
      if (s != frameState) {
         return;
      }

      // an interface screen that spread to the sides keeps them while it is shown
      if (uiSides == s) {
         return;
      }

      g.setClip(-u, 0, screenWidth, HEIGHT);
      g.setColor(0);
      g.fillRect(-u, 0, u, HEIGHT);
      g.fillRect(BASE, 0, screenWidth - BASE - u, HEIGHT);
      worldOnSides = false;
      uiSides = -1;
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
      // the buffer is the level's tile ring again
      bufferShifted = false;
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

   /** Left edge of a full-screen overlay (the pause hatching): the screen while the level or an interface fills it, else 0. */
   static int coverLeft() {
      return worldOnSides || uiSides >= 0 ? -((ui() + 1) & ~1) : 0;
   }

   /** Right edge of a full-screen overlay: the screen while the level or an interface fills it, else 352. */
   static int coverRight() {
      return worldOnSides || uiSides >= 0 ? screenWidth - ui() : BASE;
   }

   // ------------------------------------------------------------------ the interface across the screen
   //
   // Interface screens keep the 352 layout in the middle and spread what belongs to the screen's
   // frame to its edges: the softkeys and the corner ornaments go to the screen corners, divider
   // lines, message bands and black bars span the screen, the menus' tiled wall continues to both
   // sides and the HUD's top and bottom rails run out to the edges. Screens the game composes in the
   // scroll buffer are composed there with the layout at ui() (shiftBuffer), so the buffer holds the
   // whole screen and is blitted from the screen's left edge (blit).

   /** The game state whose interface was drawn on the side strips (-1: they are black or hold the level). */
   static int uiSides = -1;
   /** The game state when this paint began. */
   static int frameState;
   /** The scroll buffer holds an interface composed across the screen (buffer x 0 is screen x 0). */
   static boolean bufferShifted;

   private static int clipX, clipY, clipW, clipH;
   private static boolean opened;

   /** Right edge of the screen in layout coordinates. */
   static int right() {
      return screenWidth - ui();
   }

   /**
    * Left edge of the interface on g, in layout coordinates: the screen's on the screen and on the
    * shifted scroll buffer, 0 (the layout's) at 352 or on the buffer composed the phone's way.
    */
   static int lx(Graphics g) {
      if (!wide() || g == Game.b_Graphics && g.getTranslateX() == 0) {
         return 0;
      }

      return -ui();
   }

   /** Right edge of the interface on g (352 where lx is 0). */
   static int rx(Graphics g) {
      return lx(g) == 0 ? BASE : right();
   }

   /** Half the interface width on g (176 at 352): divider lines are centred on 176 and span it. */
   static int half(Graphics g) {
      return (rx(g) - lx(g)) / 2;
   }

   /** Lets g draw across the interface width until closeSides; nothing at 352. */
   static void openSides(Graphics g) {
      if (opened || lx(g) == 0) {
         return;
      }

      opened = true;
      clipX = g.getClipX();
      clipY = g.getClipY();
      clipW = g.getClipWidth();
      clipH = g.getClipHeight();
      g.setClip(lx(g), 0, rx(g) - lx(g), HEIGHT);
      if (g != Game.b_Graphics && !worldDrawn) {
         // over the level its own rules keep the sides (endFrame)
         uiSides = Game.a_i;
         worldOnSides = false;
      }
   }

   static void closeSides(Graphics g) {
      if (opened) {
         opened = false;
         g.setClip(clipX, clipY, clipW, clipH);
      }
   }

   /** fillRect(0, y, 352, h) across the interface width, in the current colour. */
   static void fillWide(Graphics g, int y, int h) {
      openSides(g);
      g.fillRect(lx(g), y, rx(g) - lx(g), h);
      closeSides(g);
   }

   /** drawLine(0, y, 352, y) across the interface width, in the current colour. */
   static void lineWide(Graphics g, int y) {
      openSides(g);
      g.drawLine(lx(g), y, rx(g), y);
      closeSides(g);
   }

   /** A corner ornament (Game.a_Aa[2] frame 2) at the left edge, or mirrored at the right one. */
   static void corner(Graphics g, boolean rightSide) {
      openSides(g);
      Game.a_Aa[2].a(g, 2, rightSide ? rx(g) : lx(g), 0, rightSide ? 1 : 0, 0, 0);
      closeSides(g);
   }

   /** The scroll buffer is about to receive an interface screen: in a wide view it is composed across the screen. */
   static void shiftBuffer() {
      Graphics b = Game.b_Graphics;
      if (!wide() || b == null) {
         return;
      }

      b.translate(ui() - b.getTranslateX(), -b.getTranslateY());
      bufferShifted = true;
   }

   /** c(0, 0, 352, 416) and a fill of it in colour: the start of an interface screen composed in the buffer. */
   static void uiBuffer(int color) {
      Graphics b = Game.b_Graphics;
      shiftBuffer();
      b.setClip(lx(b), 0, rx(b) - lx(b), HEIGHT);
      b.setColor(color);
      b.fillRect(lx(b), 0, rx(b) - lx(b), HEIGHT);
   }

   /** drawImage(a_Image, 0, 0, 20) of an interface screen composed in the buffer. */
   static void blit(Graphics g) {
      if (!bufferShifted || !wide()) {
         g.drawImage(Game.a_Image, 0, 0, 20);
         return;
      }

      openSides(g);
      g.drawImage(Game.a_Image, lx(g), 0, 20);
      closeSides(g);
   }

   /** First column of a menu wall row (the tiled background of the menus): 0, or the screen's left edge. */
   static int wallFrom(Graphics g) {
      int x = lx(g);
      return x >= 0 ? 0 : -((-x + 19) / 20);
   }

   /** End column of a menu wall row: the map's width (av), or past the screen's right edge. */
   static int wallTo(Graphics g) {
      return lx(g) == 0 ? Game.av : (rx(g) + 19) / 20;
   }

   /** Map column drawn at wall column c: the wall repeats beside itself. */
   static int wallColumn(int c) {
      int av = Game.av;
      return (c % av + av) % av;
   }

   /** Colours of the HUD's top rail (rows 0-28) and bottom rail (rows 387-415) beside the 352 HUD. */
   static final int[] TOP_RAIL = new int[]{
      0x222200, 0x111100, 0x443311, 0x886622, 0x554411, 0x443311, 0x222200, 0x222200, 0x222200, 0x222200,
      0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x111100,
      0x222200, 0x886622, 0x554411, 0x443311, 0x443311, 0x222200, 0x222200, 0x000000, 0x443311};
   static final int[] BOTTOM_RAIL = new int[]{
      0x000000, 0x111100, 0x443311, 0x886622, 0x554411, 0x443311, 0x222200, 0x222200, 0x222200, 0x222200,
      0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200, 0x222200,
      0x222200, 0x222200, 0x222200, 0x111100, 0x443311, 0x886622, 0x554411, 0x443311, 0x111100};

   /**
    * End of the HUD (Game.ac): its rails continue on the side strips, the bottom one unless a
    * message box (Game.an >= 0) spans the bottom of the screen.
    */
   static void hudSides(Graphics g) {
      int u = ui();
      if (!wide() || u <= 0) {
         return;
      }

      int cx = g.getClipX();
      int cy = g.getClipY();
      int cw = g.getClipWidth();
      int ch = g.getClipHeight();
      g.setClip(-u, 0, screenWidth, HEIGHT);
      rail(g, TOP_RAIL, 0);
      if (Game.an < 0) {
         rail(g, BOTTOM_RAIL, 387);
      }

      g.setClip(cx, cy, cw, ch);
   }

   private static void rail(Graphics g, int[] colors, int y) {
      int u = ui();
      for (int n = 0; n < colors.length; n++) {
         g.setColor(colors[n]);
         g.drawLine(-u, y + n, -1, y + n);
         g.drawLine(BASE, y + n, right() - 1, y + n);
      }
   }
}
