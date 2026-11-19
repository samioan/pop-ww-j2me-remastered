/**
 * The desktop options screen, drawn with the game's bitmap font (title, normal and selected
 * colours), its gradient divider, menu sound and softkey bar, so it reads as part of the original
 * interface.
 *
 * Reached from a "PC OPTIONS" entry (menu id 99) that PortConfig.desktopMenus() adds to the game's
 * Options menu, which both the main menu and the pause menu lead to; headless equivalence runs
 * never install it. It runs as game state 40 inside Game.paint (where the game does all its logic)
 * and returns to the Options menu. Settings live in the host (PortNative.setting*).
 *
 * Game members used: a_i state, c_i menu redraw counter, bt keys pressed this frame (1028 up,
 * 2304 down, 4112 left, 8256 right, 16416 fire/5, 32768 left softkey, 65536 right softkey), and the
 * helpers patched into Game (portText, portWidth, portDivider, portSoftkeys, portSound).
 */
final class PortMenu {
   static final int STATE = 40;
   static final int ENTRY_ID = 99;
   static final String ENTRY = "PC OPTIONS";
   private static final String[] PAGES = new String[]{"DISPLAY", "AUDIO", "KEYBOARD", "GAMEPAD"};
   private static final int TITLE = 6;
   private static final int NORMAL = 8;
   private static final int SELECTED = 9;
   private static final int ROW = 24;
   private static final int VISIBLE = 12;

   static int returnState;
   static int page = -1;
   static int row;
   static int topRow;
   static int scroll;

   static void open() {
      returnState = Game.a_i;
      page = -1;
      row = 0;
      topRow = 0;
      scroll = 0;
      Game.a_i = STATE;
   }

   private static void close() {
      PortNative.settingsClosed();
      Game.a_i = returnState;
      Game.c_i = 0;
      if (returnState == 17) {
         // the pause menu redraws the level and its hatching (Game.X) over this screen
         Game.f_i = -1;
      }
   }

   private static int count() {
      return page < 0 ? PAGES.length : PortNative.settingCount(page);
   }

   /** Game.paint for state 40: input, then the screen. */
   static void paint(javax.microedition.lcdui.Graphics g) {
      update();
      int n = count();
      if (row >= n) {
         row = n > 0 ? n - 1 : 0;
      }

      if (row < scroll) {
         scroll = row;
      }

      if (row >= scroll + VISIBLE) {
         scroll = row - VISIBLE + 1;
      }

      g.setClip(PortConfig.left(), 0, PortConfig.screenWidth, PortConfig.HEIGHT);
      g.setColor(0);
      g.fillRect(PortConfig.left(), 0, PortConfig.screenWidth, PortConfig.HEIGHT);
      Game.portText(page < 0 ? ENTRY : PAGES[page], 176, 30, TITLE, 17);
      Game.portDivider(58);
      for (int i = scroll; i < n && i < scroll + VISIBLE; i++) {
         int y = 72 + (i - scroll) * ROW;
         int color = i == row ? SELECTED : NORMAL;
         if (page < 0) {
            Game.portText(PAGES[i], 176, y, color, 17);
         } else {
            Game.portText(PortNative.settingName(page, i), 16, y, color, 20);
            Game.portText(PortNative.settingValue(page, i), 336, y, color, 24);
         }
      }

      if (scroll > 0) {
         Game.portText("-", 176, 62, NORMAL, 17);
      }

      if (scroll + VISIBLE < n) {
         Game.portText("-", 176, 72 + VISIBLE * ROW, NORMAL, 17);
      }

      if (!PortNative.settingCapturing()) {
         Game.portSoftkeys(32, 31);
      }
   }

   private static void update() {
      int n = count();
      int keys = Game.bt;
      if (PortNative.settingCapturing()) {
         return;
      }

      if (n > 0 && (keys & 1028) != 0) {
         row = (row + n - 1) % n;
         Game.portSound();
      } else if (n > 0 && (keys & 2304) != 0) {
         row = (row + 1) % n;
         Game.portSound();
      } else if ((keys & 65536) != 0) {
         Game.portSound();
         if (page < 0) {
            close();
         } else {
            page = -1;
            row = topRow;
            scroll = 0;
         }
      } else if (page < 0) {
         if ((keys & (16416 | 32768 | 8256)) != 0) {
            Game.portSound();
            topRow = row;
            page = row;
            row = 0;
            scroll = 0;
         }
      } else if (n > 0) {
         if ((keys & 4112) != 0) {
            PortNative.settingChange(page, row, -1);
            Game.portSound();
         } else if ((keys & 8256) != 0) {
            PortNative.settingChange(page, row, 1);
            Game.portSound();
         } else if ((keys & (16416 | 32768)) != 0) {
            PortNative.settingChange(page, row, 0);
            Game.portSound();
         }
      }
   }
}
