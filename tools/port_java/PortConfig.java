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

   /** Start of Game.paint: the 352 layout goes to the middle of the screen, the sides are cleared. */
   static void beginFrame(Graphics g) {
      int u = ui();
      if (u > 0) {
         g.translate(u, 0);
         g.setClip(-u, 0, screenWidth, HEIGHT);
         g.setColor(0);
         g.fillRect(-u, 0, u, HEIGHT);
         g.fillRect(BASE, 0, screenWidth - BASE - u, HEIGHT);
      }

      if (directTiles) {
         PortNative.layerScreen();
      }
   }

   /** The level is drawn at full width: from the layout origin to the view's left edge. */
   static void beginWorld(Graphics g) {
      g.translate(worldOffset() - ui(), 0);
      if (directTiles) {
         PortNative.tileBuffer(Game.a_Image, ring() * 20, 420);
         PortNative.layerWorld(-(Game.a_c.a_i >> 8) * 5 >> 2, -(Game.a_c.b_i >> 8) * 5 >> 2);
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
}
