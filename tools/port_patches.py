"""Desktop-port changes for Warrior Within, applied to ww/src before translation (see gen_port.py).

Each entry is (file, old, new, expected_match_count); tools/gen_port.py refuses to run when a count
differs. ww/src itself is never modified. Rules:

  * No field is added to the game's classes (port state lives in tools/port_java).
  * Every helper returns the original value at PortConfig.screenWidth == 352 with the original
    menus; that configuration must stay state-identical to the original bytecode
    (tools/check_engine.py).
  * 352 is never replaced globally. The frame is drawn with the original layout centred
    (PortConfig.beginFrame); only the level sites below use the view width: camera clamp and
    target, actor visibility, the tile ring buffer and its blits, and the full-width bands.
"""

V = "PortConfig.view()"
R = "PortConfig.ring()"
RW = "PortConfig.ring() * 20"
L = "PortConfig.lead()"

PORT_PATCHES: list[tuple[str, str, str, int]] = [
    # ------------------------------------------------------------------ frame: layout centred
    ("Game.java",
     "            a_Graphics = var1;\n            DirectUtils.getDirectGraphics(var1);\n            b(0, 0, 352, 416);\n",
     "            a_Graphics = var1;\n            DirectUtils.getDirectGraphics(var1);\n            PortConfig.beginFrame(var1);\n            b(0, 0, 352, 416);\n", 1),

    # end of the frame: the side strips are cleared unless the level drawn on them still stands
    ("Game.java", "            bv = 0;\n            a_Graphics = null;\n", "            bv = 0;\n            PortConfig.endFrame(var1);\n            a_Graphics = null;\n", 1),
    # the one-tick blackout at the start of a level covers the screen, not only the 352 centre
    ("Game.java", "               i_z = false;\n               a_Graphics.setColor(0);\n               a_Graphics.fillRect(0, 0, 352, 416);\n",
     "               i_z = false;\n               a_Graphics.setColor(0);\n               PortConfig.fillScreen(a_Graphics);\n", 1),

    # ------------------------------------------------------------------ PC input buffer (PortConfig.inputTick)
    # a jump or attack press still held is offered again once the prince can act on it
    ("Game.java", "         bt = ~bs & bu;\n         bs = bu;\n", "         bt = ~bs & bu;\n         bs = bu;\n         PortConfig.inputTick();\n", 1),

    # ------------------------------------------------------------------ camera
    ("Game.java", "      int var0 = -(av * 20 - 352 << 8) * 4 / 5;\n", f"      int var0 = -(av * 20 - {V} << 8) * 4 / 5;\n", 1),
    ("Game.java", "      if (o_z) {\n         a_c.a_i = aR;\n", f"      if (o_z) {{\n         a_c.a_i = aR + {L};\n", 1),
    ("Game.java",
     "         if (Math.abs(be + aY) > 1024) {\n            if (be < -aY) {\n               be += 1024;\n            } else {\n"
     "               be -= 1024;\n            }\n         } else {\n            be = -aY;\n         }\n",
     f"         if (Math.abs(be + aY - {L}) > 1024) {{\n            if (be < -aY + {L}) {{\n               be += 1024;\n            }} else {{\n"
     f"               be -= 1024;\n            }}\n         }} else {{\n            be = -aY + {L};\n         }}\n", 1),
    ("Game.java", "         if ((bs & 4112) != 0) {\n            ba++;\n",
     f"         be += {L};\n         if ((bs & 4112) != 0) {{\n            ba++;\n", 1),

    # ------------------------------------------------------------------ the level at full width
    ("Game.java", "      try {\n         c(-(a_c.a_i >> 8), -(a_c.b_i >> 8));\n         t();\n",
     "      PortConfig.beginWorld(a_Graphics);\n\n      try {\n         c(-(a_c.a_i >> 8), -(a_c.b_i >> 8));\n         t();\n", 1),
    ("Game.java", "         if (!h_z && (A == 4 || A == 7)) {\n            aq();\n         }\n      } catch (Exception var9) {\n      }\n   }\n",
     "         if (!h_z && (A == 4 || A == 7)) {\n            aq();\n         }\n      } catch (Exception var9) {\n      }\n\n"
     "      PortConfig.endWorld(a_Graphics);\n   }\n", 1),
    ("Game.java", "         b(0, var3, 352, var5);\n", f"         b(0, var3, {V}, var5);\n         PortConfig.worldClip();\n", 1),
    ("Actor.java", "      var1[0] += b_c.a_i - 71936;\n", "      var1[0] += b_c.a_i - PortConfig.span();\n", 1),
    ("Actor.java", "if (Math.abs(c_c.a_i - this.a_i) < 71936 && ", "if (Math.abs(c_c.a_i - this.a_i) < PortConfig.span() && ", 1),
    # a fight that locks the camera (Game.p_z, the "kill them before they reach the switches" traps)
    # keeps the prince and the enemies inside the view: its right edge is the view's, not 352's
    # (-be is the view's left edge, which the camera lead moves left in a wide view)
    ("Actor.java", "         if (this.a_i > 63744 - Game.be) {\n            this.a_i = 63744 - Game.be;\n",
     "         if (this.a_i > PortConfig.span() - 8192 - Game.be) {\n            this.a_i = PortConfig.span() - 8192 - Game.be;\n", 1),
    ("Actor.java", "            if (this.a_i > 67840 - Game.be) {\n               this.a_i = 67840 - Game.be;\n",
     "            if (this.a_i > PortConfig.span() - 4096 - Game.be) {\n               this.a_i = PortConfig.span() - 4096 - Game.be;\n", 1),

    # the background map's repeated moons are thinned so a wide view shows one (PortConfig.thinMoons)
    ("Game.java", "      b_Ab = a_Ab(b_Ab, ax);\n", "      b_Ab = PortConfig.skyLoaded(a_Ab(b_Ab, ax));\n", 1),

    # tile ring buffer: 19 columns (380 px) on the phone, ring() columns in a wide view
    ("Game.java", "            if ((var4 = (-var3 + 15) / 16) >= 19) {\n", f"            if ((var4 = (-var3 + 15) / 16) >= {R}) {{\n", 1),
    ("Game.java", "               if (bk < 0) {\n                  bk += 19;\n", f"               if (bk < 0) {{\n                  bk += {R};\n", 1),
    ("Game.java", "            if ((var6 = (var3 - 1) / 16) >= 19) {\n", f"            if ((var6 = (var3 - 1) / 16) >= {R}) {{\n", 1),
    ("Game.java", "               if (bk >= 19) {\n                  bk -= 19;\n", f"               if (bk >= {R}) {{\n                  bk -= {R};\n", 1),
    ("Game.java", "               a(bi + 19 - var6, bj, var6, 21);\n", f"               a(bi + {R} - var6, bj, var6, 21);\n", 1),
    ("Game.java", "               a(bi, bj, 19, var7);\n", f"               a(bi, bj, {R}, var7);\n", 1),
    ("Game.java", "               a(bi, bj + 21 - var8, 19, var8);\n", f"               a(bi, bj + 21 - var8, {R}, var8);\n", 1),
    ("Game.java", "         if (bi > av - 19) {\n            bk = bi - (av - 19);\n            bi = av - 19;\n",
     f"         if (bi > av - {R}) {{\n            bk = bi - (av - {R});\n            bi = av - {R};\n", 1),
    ("Game.java", "         a(bi, bj, 19, 21);\n", f"         a(bi, bj, {R}, 21);\n", 1),
    ("Game.java", "      if (var4 > bi + 19) {\n         var4 = bi + 19;\n", f"      if (var4 > bi + {R}) {{\n         var4 = bi + {R};\n", 1),
    ("Game.java", "      if (var0 < var4 && var1 < var5) {\n         c(0, 0, 380, 420);\n",
     "      if (var0 < var4 && var1 < var5) {\n         c(0, 0, PortConfig.bufferWidth(), 420);\n", 1),
    ("Game.java", "         int var7 = (var0 + (bk - bi)) % 19 * 20;\n", f"         int var7 = (var0 + (bk - bi)) % {R} * 20;\n", 1),
    ("Game.java", "               if (var14 >= 380) {\n                  var14 -= 380;\n", f"               if (var14 >= {RW}) {{\n                  var14 -= {RW};\n", 1),
    ("Game.java", "               if (var15 >= 380) {\n                  var15 -= 380;\n", f"               if (var15 >= {RW}) {{\n                  var15 -= {RW};\n", 1),
    ("Game.java", "      c(0, 0, 380, 420);\n      b_Graphics.setColor(-16777216);\n      b_Graphics.fillRect(0, 0, 380, 420);\n",
     "      c(0, 0, PortConfig.bufferWidth(), 420);\n      b_Graphics.setColor(-16777216);\n      b_Graphics.fillRect(0, 0, PortConfig.bufferWidth(), 420);\n", 1),
    ("Game.java", "      a_Image = Image.createImage(380, 420);\n", "      a_Image = Image.createImage(PortConfig.bufferWidth(), 420);\n", 1),
    # the four wrapped blits of the view
    ("Game.java", "      if (var2 > 380) {\n         var2 -= 380;\n", f"      if (var2 > {RW}) {{\n         var2 -= {RW};\n", 1),
    ("Game.java", "            a(0, 29, 352, 358, 0 - var2, 29 - var3);\n         } else {\n            int var9 = 420 - var3;\n"
                  "            a(0, 29, 352, var9, 0 - var2, 29 - var3);\n            a(0, 29 + var9, 352, 358 - var9, 0 - var2, 29 + var9);\n",
     f"            a(0, 29, {V}, 358, 0 - var2, 29 - var3);\n         }} else {{\n            int var9 = 420 - var3;\n"
     f"            a(0, 29, {V}, var9, 0 - var2, 29 - var3);\n            a(0, 29 + var9, {V}, 358 - var9, 0 - var2, 29 + var9);\n", 1),
    ("Game.java", "         int var8 = 380 - var2;\n         a(0, 29, var8, 358, 0 - var2, 29 - var3);\n         a(0 + var8, 29, 352 - var8, 358, 0 + var8, 29 - var3);\n",
     f"         int var8 = {RW} - var2;\n         a(0, 29, var8, 358, 0 - var2, 29 - var3);\n         a(0 + var8, 29, {V} - var8, 358, 0 + var8, 29 - var3);\n", 1),
    ("Game.java", "         int var6 = 380 - var2;\n         int var7 = 420 - var3;\n         a(0, 29, var6, var7, 0 - var2, 29 - var3);\n"
                  "         a(0 + var6, 29, 352 - var6, var7, 0 + var6, 29 - var3);\n         a(0, 29 + var7, var6, 358 - var7, 0 - var2, 29 + var7);\n"
                  "         a(0 + var6, 29 + var7, 352 - var6, 358 - var7, 0 + var6, 29 + var7);\n",
     f"         int var6 = {RW} - var2;\n         int var7 = 420 - var3;\n         a(0, 29, var6, var7, 0 - var2, 29 - var3);\n"
     f"         a(0 + var6, 29, {V} - var6, var7, 0 + var6, 29 - var3);\n         a(0, 29 + var7, var6, 358 - var7, 0 - var2, 29 + var7);\n"
     f"         a(0 + var6, 29 + var7, {V} - var6, 358 - var7, 0 + var6, 29 + var7);\n", 1),

    # ------------------------------------------------------------------ cinematic bands across the screen
    ("Game.java", "   public static final void r() {\n      b(0, 0, 352, 416);\n",
     "   public static final void r() {\n      b(PortConfig.left(), 0, PortConfig.screenWidth, 416);\n", 1),
    ("Game.java", "         a_Graphics.fillRect(0, 0, 352, 29 + var0);\n         a_Graphics.setColor(-3407872);\n         a_Graphics.drawLine(0, 28 + var0, 352, 28 + var0);\n"
                  "         a_Graphics.setColor(-8978432);\n         a_Graphics.fillRect(0, 26 + var0, 352, 2);\n",
     "         a_Graphics.fillRect(PortConfig.left(), 0, PortConfig.screenWidth, 29 + var0);\n         a_Graphics.setColor(-3407872);\n"
     "         a_Graphics.drawLine(PortConfig.left(), 28 + var0, PortConfig.left() + PortConfig.screenWidth, 28 + var0);\n"
     "         a_Graphics.setColor(-8978432);\n         a_Graphics.fillRect(PortConfig.left(), 26 + var0, PortConfig.screenWidth, 2);\n", 1),
    ("Game.java", "         a_Graphics.fillRect(0, 387 - var1, 352, var1 + 29);\n         a_Graphics.setColor(-3407872);\n         a_Graphics.drawLine(0, 387 - var1, 352, 387 - var1);\n"
                  "         a_Graphics.setColor(-8978432);\n         a_Graphics.fillRect(0, 388 - var1, 352, 2);\n",
     "         a_Graphics.fillRect(PortConfig.left(), 387 - var1, PortConfig.screenWidth, var1 + 29);\n         a_Graphics.setColor(-3407872);\n"
     "         a_Graphics.drawLine(PortConfig.left(), 387 - var1, PortConfig.left() + PortConfig.screenWidth, 387 - var1);\n"
     "         a_Graphics.setColor(-8978432);\n         a_Graphics.fillRect(PortConfig.left(), 388 - var1, PortConfig.screenWidth, 2);\n", 1),

    # ------------------------------------------------------------------ pause menu over the full-width level
    # The pause menu (and a message over it) draws the level once, hatches it and then redraws only its
    # box; the level stays on the side strips (PortConfig.keepSides) and the hatching covers them too.
    ("Game.java",
     "            b(0, 0, 352, 416);\n            a_Graphics.setColor(0);\n\n            for (int var0 = -416; var0 < 352; var0 += 2) {\n",
     "            b(PortConfig.coverLeft(), 0, PortConfig.coverRight() - PortConfig.coverLeft(), 416);\n            a_Graphics.setColor(0);\n\n"
     "            for (int var0 = PortConfig.coverLeft() - 416; var0 < PortConfig.coverRight(); var0 += 2) {\n", 1),
    ("Game.java",
     "            a_Aa[2].a(a_Graphics, 3, 176, 208, 0, 0, 0);\n            a(a_Graphics, g_Ai[g_Ai.length - 2], g_Ai[g_Ai.length - 1]);\n            f_i = 0;\n",
     "            b(0, 0, 352, 416);\n            a_Aa[2].a(a_Graphics, 3, 176, 208, 0, 0, 0);\n"
     "            a(a_Graphics, g_Ai[g_Ai.length - 2], g_Ai[g_Ai.length - 1]);\n            f_i = 0;\n", 1),
    ("Game.java",
     "      if ((f_i & 2) != 0) {\n         f_i &= -3;\n         a_Graphics.setColor(0);\n         a_Graphics.fillRect(0, 0, 352, 416);\n      }\n\n"
     "      if (f_j < 0L) {\n         a_Graphics.setColor(11154227);\n\n         for (int var0 = -416; var0 < 352; var0 += 2) {\n"
     "            a_Graphics.drawLine(var0, 0, var0 + 416, 416);\n         }\n      }\n",
     "      b(PortConfig.coverLeft(), 0, PortConfig.coverRight() - PortConfig.coverLeft(), 416);\n"
     "      if ((f_i & 2) != 0) {\n         f_i &= -3;\n         a_Graphics.setColor(0);\n"
     "         a_Graphics.fillRect(PortConfig.coverLeft(), 0, PortConfig.coverRight() - PortConfig.coverLeft(), 416);\n      }\n\n"
     "      if (f_j < 0L) {\n         a_Graphics.setColor(11154227);\n\n"
     "         for (int var0 = PortConfig.coverLeft() - 416; var0 < PortConfig.coverRight(); var0 += 2) {\n"
     "            a_Graphics.drawLine(var0, 0, var0 + 416, 416);\n         }\n      }\n\n      b(0, 0, 352, 416);\n", 1),

    # ------------------------------------------------------------------ the interface across the screen
    # The 352 layout stays centred; the screen's frame spreads to its edges (PortConfig.lx/rx, which are
    # 0 and 352 at the phone's width): softkeys and corner ornaments at the screen corners, divider lines,
    # bands and black bars across it, the menus' tiled wall continued to both sides, the HUD's rails out
    # to the edges. Screens composed in the scroll buffer are composed with the layout at ui() and
    # blitted from the screen's left edge (PortConfig.shiftBuffer, uiBuffer, blit).
    ("Game.java",
     "      if (var1 != 38) {\n         c_a.c_i = 0;\n         c_a.a(var0, a_String(0, var1), 2, 415, 36);\n      }\n\n"
     "      if (var2 != 38) {\n         c_a.c_i = 0;\n         c_a.a(var0, a_String(0, var2), 350, 415, 40);\n      }\n",
     "      PortConfig.openSides(var0);\n"
     "      if (var1 != 38) {\n         c_a.c_i = 0;\n         c_a.a(var0, a_String(0, var1), PortConfig.lx(var0) + 2, 415, 36);\n      }\n\n"
     "      if (var2 != 38) {\n         c_a.c_i = 0;\n         c_a.a(var0, a_String(0, var2), PortConfig.rx(var0) - 2, 415, 40);\n      }\n\n"
     "      PortConfig.closeSides(var0);\n", 1),
    # divider lines: the same fade from the edges, across the interface
    ("Game.java",
     "      for (int var2 = 0; var2 < 16; var2++) {\n         int var3 = 15 + (var2 << 4);\n         var0.setColor(var3, var3, var3);\n"
     "         int var4 = 176 - (var2 * 176 >> 4);\n         var0.drawLine(176 - var4, var1, 176 + var4 - 1, var1);\n      }\n",
     "      PortConfig.openSides(var0);\n"
     "      for (int var2 = 0; var2 < 16; var2++) {\n         int var3 = 15 + (var2 << 4);\n         var0.setColor(var3, var3, var3);\n"
     "         int var4 = PortConfig.half(var0) - (var2 * PortConfig.half(var0) >> 4);\n"
     "         var0.drawLine(176 - var4, var1, 176 + var4 - 1, var1);\n      }\n\n      PortConfig.closeSides(var0);\n", 1),
    ("Game.java", "a_Aa[2].a(a_Graphics, 2, 0, 0, 0, 0, 0);", "PortConfig.corner(a_Graphics, false);", 2),
    ("Game.java", "a_Aa[2].a(a_Graphics, 2, 352, 0, 1, 0, 0);", "PortConfig.corner(a_Graphics, true);", 2),
    ("Game.java", "a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);", "PortConfig.corner(b_Graphics, false);", 8),
    ("Game.java", "a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);", "PortConfig.corner(b_Graphics, true);", 8),
    # screens composed in the buffer: across the screen, and blitted from its left edge (not the pause box)
    *[("Game.java", f"c(0, 0, 352, 416);\n{ws}b_Graphics.setColor({c});\n{ws}b_Graphics.fillRect(0, 0, 352, 416);\n",
       f"PortConfig.uiBuffer({c});\n", n)
      for ws, c, n in ((" " * 12, "-16777216", 2), (" " * 9, "-16777216", 3), (" " * 9, "0", 3))],
    ("Game.java", "a(b_Graphics);", "PortConfig.shiftBuffer();\n      a(b_Graphics);", 4),
    ("Game.java", "      b(76, 118, 200, 180);\n      a_Graphics.drawImage(a_Image, 0, 0, 20);\n",
     "      b(76, 118, 200, 180);\n      a_Graphics.drawImage(a_Image, 0, 0, Graphics.TOP | Graphics.LEFT);\n", 1),
    ("Game.java", "a_Graphics.drawImage(a_Image, 0, 0, 20);", "PortConfig.blit(a_Graphics);", 11),
    # the menus' wall (a tile map) repeats beside itself; the black bands above and below span the screen
    ("Game.java", "   private static void a(Graphics var0) {\n      a(var0, 0, 0, 352, 416);\n",
     "   private static void a(Graphics var0) {\n      a(var0, PortConfig.lx(var0), 0, PortConfig.rx(var0) - PortConfig.lx(var0), 416);\n", 1),
    ("Game.java",
     "            for (int var4 = 0; var4 < av; var4++) {\n               int var5 = var4 * 20;\n               b(var0, var2, var5, var3);\n               var2++;\n            }\n",
     "            for (int var4 = PortConfig.wallFrom(var0); var4 < PortConfig.wallTo(var0); var4++) {\n"
     "               int var5 = var4 * 20;\n               b(var0, var2 + PortConfig.wallColumn(var4), var5, var3);\n            }\n", 1),
    ("Game.java", "      var0.setColor(0);\n      var0.fillRect(0, 0, 352, 70);\n      var0.fillRect(0, 386, 352, 30);\n",
     "      var0.setColor(0);\n      PortConfig.fillWide(var0, 0, 70);\n      PortConfig.fillWide(var0, 386, 30);\n", 1),
    ("Game.java",
     "               for (int var3 = 0; var3 < av; var3++) {\n                  int var4 = var3 * 20;\n                  b(b_Graphics, var1, var4, var2);\n                  var1++;\n               }\n",
     "               for (int var3 = PortConfig.wallFrom(b_Graphics); var3 < PortConfig.wallTo(b_Graphics); var3++) {\n"
     "                  int var4 = var3 * 20;\n                  b(b_Graphics, var1 + PortConfig.wallColumn(var3), var4, var2);\n               }\n", 1),
    ("Game.java", "b_Graphics.setColor(0);\n         b_Graphics.fillRect(0, 386, 352, 30);\n",
     "b_Graphics.setColor(0);\n         PortConfig.fillWide(b_Graphics, 386, 30);\n", 1),
    # screens drawn on the screen itself clear it whole before putting things at its edges
    ("Game.java", "a_Graphics.setColor(0);\n         a_Graphics.fillRect(0, 0, 352, 416);\n         if (a_Aa != null) {",
     "a_Graphics.setColor(0);\n         PortConfig.fillScreen(a_Graphics);\n         if (a_Aa != null) {", 1),
    ("Game.java", "a_Graphics.setColor(0);\n         a_Graphics.fillRect(0, 0, 352, 416);\n         a_Aa[0].a(a_Graphics, 0, 176, 188, 0, 0, 0);\n",
     "a_Graphics.setColor(0);\n         PortConfig.fillScreen(a_Graphics);\n         a_Aa[0].a(a_Graphics, 0, 176, 188, 0, 0, 0);\n", 1),
    ("Game.java", "            a_Graphics.setColor(-16777216);\n            a_Graphics.fillRect(0, 0, 352, 416);\n            a(a_Graphics, 72);",
     "            a_Graphics.setColor(-16777216);\n            PortConfig.fillScreen(a_Graphics);\n            a(a_Graphics, 72);", 1),
    ("Game.java",
     "         a_Graphics.setColor(0);\n         a_Graphics.fillRect(0, 0, 352, 416);\n         c_a.c_i = 0;\n         c_a.a(a_Graphics, a_String(1, 68), 347, 411, 40);\n",
     "         a_Graphics.setColor(0);\n         PortConfig.fillScreen(a_Graphics);\n         c_a.c_i = 0;\n         PortConfig.openSides(a_Graphics);\n"
     "         c_a.a(a_Graphics, a_String(1, 68), PortConfig.rx(a_Graphics) - 5, 411, 40);\n         PortConfig.closeSides(a_Graphics);\n", 2),
    ("Game.java", "a_Graphics.fillRect(0, 386, 352, 30);", "PortConfig.fillWide(a_Graphics, 386, 30);", 1),
    ("Game.java", "a_Graphics.fillRect(0, 389, 352, 27);", "PortConfig.fillWide(a_Graphics, 389, 27);", 1),
    # HUD: the message box's black bars and box, its clearing, and the rails on the sides
    ("Game.java", "a_Graphics.fillRect(0, 29, 352, var2);", "PortConfig.fillWide(a_Graphics, 29, var2);", 1),
    ("Game.java", "a_Graphics.fillRect(0, var3, 352, var2);", "PortConfig.fillWide(a_Graphics, var3, var2);", 1),
    ("Game.java",
     "a_Graphics.fillRect(0, 352, 352, 64);\n            a_Graphics.setColor(6112796);\n            a_Graphics.drawLine(0, 353, 352, 353);\n"
     "            a_Graphics.setColor(0);\n            a_Graphics.drawLine(0, 352, 352, 352);\n",
     "PortConfig.fillWide(a_Graphics, 352, 64);\n            a_Graphics.setColor(6112796);\n            PortConfig.lineWide(a_Graphics, 353);\n"
     "            a_Graphics.setColor(0);\n            PortConfig.lineWide(a_Graphics, 352);\n", 1),
    ("Game.java", "a_Graphics.fillRect(0, 358, 352, 416);", "PortConfig.fillWide(a_Graphics, 358, 416);", 1),
    ("Game.java", "      Y = 0;\n   }\n", "      PortConfig.hudSides(a_Graphics);\n      Y = 0;\n   }\n", 1),
    # the prompt after a death, and the message band (Game.g)
    ("Game.java", "a_Graphics.fillRect(0, 358, 352, 58);", "PortConfig.fillWide(a_Graphics, 358, 58);", 2),
    ("Game.java", "a_Graphics.drawLine(0, 357, 352, 357);", "PortConfig.lineWide(a_Graphics, 357);", 2),
    ("Game.java", "a_Graphics.drawLine(0, 356, 352, 356);", "PortConfig.lineWide(a_Graphics, 356);", 2),
    ("Game.java", "a_Graphics.fillRect(0, var0, 352, var1 - var0);", "PortConfig.fillWide(a_Graphics, var0, var1 - var0);", 1),
    ("Game.java", "a_Graphics.drawLine(0, var0, 352, var0);", "PortConfig.lineWide(a_Graphics, var0);", 1),
    ("Game.java", "a_Graphics.drawLine(0, var1, 352, var1);", "PortConfig.lineWide(a_Graphics, var1);", 1),

    # ------------------------------------------------------------------ softkeys that do what their labels say
    # Two screens of the original read the other softkey than the one labelled. HIGHSCORES draws BACK on
    # the right but leaves only on the left softkey; the arena's prompt after a death draws RESTART left
    # and MAIN MENU right but does the opposite. With the desktop menus (PortConfig.desktop, the shipped
    # configuration; the phone's otherwise) the keys follow the labels, as on every other screen.
    ("Game.java", "      if ((bt & 32768) != 0) {\n         a_v(-2);\n         h();\n         f_i = -1;\n",
     "      if ((bt & PortConfig.highscoresBack()) != 0) {\n         a_v(-2);\n         h();\n         f_i = -1;\n", 1),
    ("Game.java", "            if ((bt & 32768) != 0) {\n               j(1);\n               a_v(-2);\n               i(24);\n",
     "            if ((bt & PortConfig.arenaMenuKey()) != 0) {\n               j(1);\n               a_v(-2);\n               i(24);\n", 1),
    ("Game.java", "               if ((bt & 65536) != 0) {\n                  j(255);\n",
     "               if ((bt & PortConfig.arenaRestartKey()) != 0) {\n                  j(255);\n", 1),

    # ------------------------------------------------------------------ PC OPTIONS (tools/port_java/PortMenu.java)
    # menu id 99: its label, its action, and state 40 in Game.paint (where the game's logic runs)
    ("Game.java", "   public static final String a_String(int var0) {\n      if (var0 == 12) {\n",
     "   public static final String a_String(int var0) {\n      if (var0 == PortMenu.ENTRY_ID) {\n         return PortMenu.ENTRY;\n      } else if (var0 == 12) {\n", 1),
    ("Game.java", "         switch (var0 = var0 & 65535) {\n            case 0:\n            case 36:\n               h(0);\n               return;\n",
     "         switch (var0 = var0 & 65535) {\n            case PortMenu.ENTRY_ID:\n               PortMenu.open();\n               return;\n"
     "            case 0:\n            case 36:\n               h(0);\n               return;\n", 1),
    ("Game.java", "            switch (a_i) {\n               case 1:\n                  z();\n                  break;\n",
     "            switch (a_i) {\n               case PortMenu.STATE:\n                  PortMenu.paint(a_Graphics);\n                  break;\n"
     "               case 1:\n                  z();\n                  break;\n", 1),
    # helpers PortMenu draws with (the game's own private routines)
    ("Game.java", "   private static void h(int var0) {\n      g();\n      e(var0, 1);\n   }\n",
     "   private static void h(int var0) {\n      g();\n      e(var0, 1);\n   }\n\n"
     "   static void portText(String var0, int var1, int var2, int var3, int var4) {\n      c_a.c_i = var3;\n      c_a.a(a_Graphics, var0, var1, var2, var4);\n   }\n\n"
     "   static void portDivider(int var0) {\n      a(a_Graphics, var0);\n   }\n\n"
     "   static void portSoftkeys(int var0, int var1) {\n      a(a_Graphics, var0, var1);\n   }\n\n"
     "   static void portSound() {\n      a_v(-2);\n   }\n", 1),
]

