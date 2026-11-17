import com.nokia.mid.ui.DirectUtils;
import com.nokia.mid.ui.FullCanvas;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordStore;

// $VF: renamed from: d
public final class Game extends FullCanvas implements Runnable {
   // $VF: renamed from: a java.util.Random
   public static Random a_Random = new Random();
   // $VF: renamed from: a java.lang.String
   public static String a_String = "x.x.x";
   // $VF: renamed from: c java.lang.String
   private static String c_String = "MIDlet-Version";
   // $VF: renamed from: d java.lang.String
   private static String d_String = "POPWW";
   // $VF: renamed from: b java.lang.String[]
   private static String[] b_AString = new String[]{
      "© 2004 Gameloft.\nAll Rights Reserved.\nGameloft\nand the Gameloft logo\nare trademarks of Gameloft\nin the US\nand/or other countries.\nPOPWW is a registered\ntrademark of Ubisoft\nin the US\nand/or other countries.",
      "Prince Of Persia\nWarrior Within\n\nAlso available on\nPC,\nPS2,\nXbox\nand\nGameCube.",
      "www.princeofpersiagame.com"
   };
   // $VF: renamed from: a int
   public static int a_i;
   // $VF: renamed from: b int
   public static int b_i;
   // $VF: renamed from: c int
   public static int c_i = 0;
   // $VF: renamed from: a boolean
   public static boolean a_z = false;
   // $VF: renamed from: b boolean
   public static boolean b_z = false;
   // $VF: renamed from: a a
   public static Sprite a_a;
   // $VF: renamed from: b a
   public static Sprite b_a;
   // $VF: renamed from: c a
   public static Sprite c_a;
   // $VF: renamed from: a a[]
   public static Sprite[] a_Aa;
   // $VF: renamed from: b a[]
   public static Sprite[] b_Aa;
   // $VF: renamed from: c a[]
   public static Sprite[] c_Aa;
   // $VF: renamed from: a c
   public static Actor a_c;
   // $VF: renamed from: b c
   public static Actor b_c;
   // $VF: renamed from: z int[]
   private static int[] z_Ai = new int[]{262144, 524288, 2, 8};
   private static int by = 0;
   // $VF: renamed from: d long
   private static long d_j = 0L;
   // $VF: renamed from: s boolean
   private static boolean s_z = false;
   // $VF: renamed from: d int
   public static int d_i = 0;
   // $VF: renamed from: e int
   public static int e_i = 1;
   // $VF: renamed from: c c
   public static Actor c_c = null;
   // $VF: renamed from: c boolean
   public static boolean c_z = true;
   // $VF: renamed from: f int
   public static int f_i = -1;
   // $VF: renamed from: a int[][]
   public static int[][] a_AAi = new int[][]{
      {38, 1, 2, 3, 4, 5, 6, 7, 32, 38},
      {1, 9, 8, 32, 31},
      {2, 11, 10, 32, 31},
      {3, 12, 16, 32, 31},
      {5, 18, 19, 20, 32, 31},
      {38, 22, 3, 20, 23, 24, 7, 32, 31},
      {25, 26, 27, 32, 31},
      {28, 29, 30, 32, 38}
   };
   // $VF: renamed from: d boolean
   public static boolean d_z = false;
   // $VF: renamed from: b java.lang.String
   public static String b_String;
   // $VF: renamed from: g int
   public static int g_i;
   // $VF: renamed from: a int[]
   public static int[] a_Ai;
   // $VF: renamed from: a byte[][]
   public static byte[][] a_AAb;
   // $VF: renamed from: e boolean
   public static boolean e_z = false;
   // $VF: renamed from: f boolean
   public static boolean f_z = true;
   // $VF: renamed from: a javax.microedition.media.Player[]
   public static Player[] a_APlayer;
   // $VF: renamed from: a java.lang.String[]
   public static String[] a_AString = new String[]{"audio/amr", "audio/x-wav", "audio/midi"};
   // $VF: renamed from: h int
   public static int h_i;
   // $VF: renamed from: a long
   public static long a_j;
   // $VF: renamed from: g boolean
   public static boolean g_z;
   // $VF: renamed from: a javax.microedition.lcdui.Graphics
   public static Graphics a_Graphics;
   // $VF: renamed from: b long
   public static long b_j = 0L;
   // $VF: renamed from: i int
   public static int i_i = -1;
   // $VF: renamed from: b int[]
   public static int[] b_Ai = new int[]{3355392, 6697728, 13395456, 16737843, 16777215, 16777215, 16777215, 16777215};
   // $VF: renamed from: c int[]
   public static int[] c_Ai = new int[320];
   // $VF: renamed from: j int
   public static int j_i = -1;
   // $VF: renamed from: k int
   public static int k_i = 0;
   // $VF: renamed from: d int[]
   public static int[] d_Ai = new int[8];
   // $VF: renamed from: e int[]
   public static int[] e_Ai = new int[8];
   // $VF: renamed from: f int[]
   public static int[] f_Ai = new int[8];
   // $VF: renamed from: l int
   public static int l_i = -1;
   // $VF: renamed from: m int
   public static int m_i;
   // $VF: renamed from: n int
   public static int n_i;
   // $VF: renamed from: g int[]
   public static int[] g_Ai;
   // $VF: renamed from: o int
   public static int o_i;
   // $VF: renamed from: p int
   public static int p_i;
   // $VF: renamed from: q int
   public static int q_i = 0;
   // $VF: renamed from: r int
   public static int r_i = 0;
   // $VF: renamed from: s int
   public static int s_i = 1;
   // $VF: renamed from: t int
   public static int t_i;
   // $VF: renamed from: t boolean
   private static boolean t_z;
   // $VF: renamed from: h int[]
   public static int[] h_Ai;
   // $VF: renamed from: u int
   public static int u_i;
   // $VF: renamed from: v int
   public static int v_i;
   // $VF: renamed from: w int
   public static int w_i;
   // $VF: renamed from: x int
   public static int x_i;
   // $VF: renamed from: y int
   public static int y_i;
   // $VF: renamed from: z int
   public static int z_i = 1;
   public static int A = 0;
   public static int B;
   public static int C;
   public static int D;
   public static int E;
   public static int F;
   public static int G;
   public static int H;
   // $VF: renamed from: i int[]
   public static int[] i_Ai = new int[10];
   // $VF: renamed from: a short[]
   public static short[] a_As = new short[]{110, 1670, 2630, 4040, 5450, 6110, 7070, 8330, 9490, 8750};
   // $VF: renamed from: b short[]
   public static short[] b_As = new short[]{610, 2170, 3130, 4540, 5950, 6610, 7570, 8830, 9990, 9250};
   // $VF: renamed from: h boolean
   public static boolean h_z = false;
   public static int I = 1;
   public static int J = 0;
   public static int K = 0;
   public static int L = 0;
   public static int M = 0;
   public static int N = 0;
   public static int O = 0;
   public static int P = 0;
   public static int Q = 0;
   public static int R = 0;
   public static int S = 0;
   public static int T = 0;
   public static int U = 0;
   public static int V = 0;
   // $VF: renamed from: i boolean
   public static boolean i_z = false;
   public static int W = 0;
   public static int X = 0;
   // $VF: renamed from: j int[]
   public static final int[] j_Ai = new int[]{22, 26, 28, 30, 32, 36, 40};
   // $VF: renamed from: k int[]
   public static final int[] k_Ai = new int[]{4, 2, 2, 2, 4, 4, 3};
   // $VF: renamed from: l int[]
   public static final int[] l_Ai = new int[]{0, 1, 3, 0, 1, 2, 0};
   // $VF: renamed from: j boolean
   public static boolean j_z;
   // $VF: renamed from: e java.lang.String
   private static String e_String;
   // $VF: renamed from: e long
   private static long e_j;
   // $VF: renamed from: f long
   private static long f_j;
   public static int Y = -1;
   // $VF: renamed from: m int[]
   public static int[] m_Ai = new int[]{0, 0, 0};
   public static int Z = 0;
   public static int aa = -1;
   public static int ab = -1;
   public static int ac = 0;
   public static int ad = -1;
   public static int ae = 0;
   public static int af;
   public static int ag;
   public static int ah = -1;
   public static int ai = 0;
   public static int aj;
   public static int ak;
   // $VF: renamed from: k boolean
   public static boolean k_z = false;
   public static int al = 0;
   public static int am = 0;
   public static int an = -1;
   // $VF: renamed from: l boolean
   public static boolean l_z = false;
   // $VF: renamed from: a c[]
   public static Actor[] a_Ac;
   public static int ao;
   // $VF: renamed from: b c[]
   public static Actor[] b_Ac;
   public static int ap;
   // $VF: renamed from: c c[]
   public static Actor[] c_Ac;
   public static int aq;
   // $VF: renamed from: d c[]
   public static Actor[] d_Ac;
   public static int ar;
   // $VF: renamed from: e c[]
   public static Actor[] e_Ac;
   public static int as;
   public static int at;
   // $VF: renamed from: f c[]
   public static Actor[] f_Ac;
   public static int au;
   // $VF: renamed from: a byte[]
   public static byte[] a_Ab = null;
   public static int av = 0;
   public static int aw = 0;
   public static int ax = 0;
   // $VF: renamed from: c short[]
   public static short[] c_As = null;
   // $VF: renamed from: b byte[]
   public static byte[] b_Ab = null;
   // $VF: renamed from: d short[]
   public static short[] d_As = null;
   // $VF: renamed from: c byte[]
   public static byte[] c_Ab = null;
   // $VF: renamed from: e short[]
   public static short[] e_As = null;
   // $VF: renamed from: d byte[]
   public static byte[] d_Ab = null;
   // $VF: renamed from: f short[]
   public static short[] f_As = null;
   // $VF: renamed from: e byte[]
   public static byte[] e_Ab = null;
   public static int ay;
   // $VF: renamed from: n int[]
   public static int[] n_Ai;
   // $VF: renamed from: a short[][]
   public static short[][] a_AAs;
   // $VF: renamed from: a javax.microedition.lcdui.Image[]
   public static Image[] a_AImage;
   public static int az = -1;
   // $VF: renamed from: b int[][]
   public static int[][] b_AAi;
   public static int aA;
   public static int aB = -1;
   public static int aC;
   public static int aD = -1;
   public static int aE = -1;
   // $VF: renamed from: m boolean
   public static boolean m_z = false;
   public static int aF = 0;
   // $VF: renamed from: n boolean
   public static boolean n_z;
   public static int aG;
   public static int aH;
   // $VF: renamed from: o int[]
   public static int[] o_Ai = new int[128];
   public static int aI;
   // $VF: renamed from: p int[]
   public static int[] p_Ai = new int[128];
   public static int aJ = 0;
   // $VF: renamed from: f byte[]
   public static byte[] f_Ab = null;
   // $VF: renamed from: g byte[]
   public static byte[] g_Ab;
   // $VF: renamed from: o boolean
   public static boolean o_z = false;
   public static int aK;
   public static int aL;
   public static int aM;
   public static int aN;
   public static int aO;
   public static int aP;
   public static int aQ;
   public static int aR;
   public static int aS;
   public static int aT;
   public static int aU;
   public static int aV;
   // $VF: renamed from: g c[]
   public static Actor[] g_Ac;
   // $VF: renamed from: q int[]
   public static int[] q_Ai;
   public static int aW;
   public static int aX;
   // $VF: renamed from: p boolean
   public static boolean p_z = false;
   public static int aY;
   public static int aZ;
   public static int ba = 0;
   public static int bb = 0;
   public static int bc = 0;
   public static int bd = 0;
   public static int be;
   public static int bf;
   public static int bg = 0;
   public static int bh = 0;
   public static int bi = 0;
   public static int bj = 0;
   public static int bk = 0;
   public static int bl = 0;
   // $VF: renamed from: q boolean
   public static boolean q_z = false;
   // $VF: renamed from: a javax.microedition.lcdui.Image
   public static Image a_Image = null;
   // $VF: renamed from: b javax.microedition.lcdui.Graphics
   public static Graphics b_Graphics = null;
   // $VF: renamed from: b short[][]
   public static short[][] b_AAs;
   // $VF: renamed from: h byte[]
   public static byte[] h_Ab = new byte[528];
   public static int bm = 0;
   public static int bn = -1;
   public static int bo = -1;
   // $VF: renamed from: r boolean
   public static boolean r_z = true;
   // $VF: renamed from: r int[]
   public static int[] r_Ai = new int[32];
   // $VF: renamed from: s int[]
   public static int[] s_Ai = new int[32];
   public static int bp = 0;
   // $VF: renamed from: t int[]
   public static int[] t_Ai = new int[40];
   // $VF: renamed from: u int[]
   public static int[] u_Ai = new int[40];
   // $VF: renamed from: v int[]
   public static int[] v_Ai = new int[40];
   public static int bq = 0;
   // $VF: renamed from: w int[]
   public static int[] w_Ai = new int[40];
   // $VF: renamed from: x int[]
   public static int[] x_Ai = new int[40];
   // $VF: renamed from: y int[]
   public static int[] y_Ai = new int[40];
   public static int br = 0;
   public static int bs = 0;
   public static int bt = 0;
   public static int bu = 0;
   public static int bv = 0;
   public static int bw = 0;
   public static int bx = 0;
   // $VF: renamed from: c long
   public static long c_j = 0L;

   public Game() {
      try {
         Display.getDisplay(cMIDlet.a_cMIDlet).setCurrent(this);
         new Thread(this).start();
      } catch (Exception var2) {
         System.out.println("BOOOOOO");
         var2.printStackTrace();
      }
   }

   // $VF: renamed from: a () void
   public final void a_v() {
      this.repaint();
   }

   public final void b() {
      d_v();
      Display.getDisplay(cMIDlet.a_cMIDlet).setCurrent(null);
   }

   public final void hideNotify() {
      System.gc();
      a_z = true;
      d_v();
      f_i = -1;
      Y = -1;
      switch (a_i) {
         case 4:
            B();
            return;
         case 10:
            bs = 0;
            bt = 0;
            bu = 0;
         default:
            return;
         case 16:
            if (d_i != 0) {
               return;
            } else {
               if (h_z && K != 1) {
                  return;
               }

               g();
               a_i = 17;
               e(5, 1);
               return;
            }
         case 17:
            e(5, 1);
      }
   }

   public final void showNotify() {
      System.gc();
      a_z = false;
      bs = 0;
      bt = 0;
      bu = 0;
   }

   private static boolean a(String var0, boolean var1) {
      u();
      b_String = var0;

      try {
         System.gc();
         InputStream var2 = "a".getClass().getResourceAsStream(var0);
         System.gc();
         g_i = var2.read() & 0xFF;
         g_i = g_i + ((var2.read() & 0xFF) << 8);
         a_Ai = new int[g_i];

         for (int var3 = 0; var3 < g_i; var3++) {
            a_Ai[var3] = var2.read() & 0xFF;
            a_Ai[var3] = a_Ai[var3] + ((var2.read() & 0xFF) << 8);
            a_Ai[var3] = a_Ai[var3] + ((var2.read() & 0xFF) << 16);
            a_Ai[var3] = a_Ai[var3] + ((var2.read() & 0xFF) << 24);
         }

         if (var1) {
            a_AAb = new byte[g_i][];

            for (int var6 = 0; var6 < g_i - 1; var6++) {
               int var4;
               if ((var4 = a_Ai[var6 + 1] - a_Ai[var6]) > 0) {
                  a_AAb[var6] = new byte[var4];
                  var2.read(a_AAb[var6]);
               }
            }
         }

         var2.close();
         System.gc();
         return true;
      } catch (Exception var5) {
         return false;
      }
   }

   private static void u() {
      b_String = null;
      a_Ai = null;
      a_AAb = (byte[][])null;
      g_i = 0;
      System.gc();
   }

   private static void g(int var0) {
      if (var0 >= 0 && var0 < g_i - 1 && a_AAb != null) {
         a_AAb[var0] = null;
      }
   }

   private static byte[] a(int var0, boolean var1) {
      if (var0 >= 0 && var0 < g_i - 1) {
         int var2;
         if ((var2 = a_Ai[var0 + 1] - a_Ai[var0]) == 0) {
            return null;
         }

         if (a_AAb == null) {
            byte[] var6 = null;

            try {
               InputStream var4 = null;
               (var4 = "a".getClass().getResourceAsStream(b_String)).skip(2 + 4 * g_i + a_Ai[var0]);
               var6 = new byte[var2];
               var4.read(var6);
               var4.close();
            } catch (Exception var5) {
            }

            System.gc();
            return var6;
         } else if (var1) {
            byte[] var3 = new byte[var2];
            System.arraycopy(a_AAb, var0, var3, 0, var2);
            return var3;
         } else {
            return a_AAb[var0];
         }
      } else {
         System.out.println("_lib_nChunks !!!!  " + g_i);
         return null;
      }
   }

   public static final void c() {
      a_APlayer = new Player[23];

      for (int var0 = 0; var0 < 23; var0++) {
         int var1 = var0 >= 15 ? 0 : 2;

         try {
            a_APlayer[var0] = Manager.createPlayer(new ByteArrayInputStream(a(6 + var0, false)), a_AString[var1]);
            a_APlayer[var0].realize();
            a_APlayer[var0].prefetch();
         } catch (Exception var3) {
         }

         System.gc();
      }
   }

   // $VF: renamed from: a () boolean
   public static final boolean a_z() {
      if (a_APlayer != null) {
         for (int var0 = 0; var0 < 23; var0++) {
            try {
               if (a_APlayer[var0].getState() == 400) {
                  return true;
               }
            } catch (Exception var2) {
            }
         }
      }

      return false;
   }

   // $VF: renamed from: a (int) void
   public static final void a_v(int var0) {
      if (var0 != -1) {
         if (e_z && var0 >= 0) {
            if (var0 >= 8 && var0 != 13) {
               if (a_z()) {
                  return;
               }
            } else {
               d_v();
            }

            try {
               if (a_APlayer[var0].getState() == 100) {
                  a_APlayer[var0].realize();
               }

               if (a_APlayer[var0].getState() == 200) {
                  a_APlayer[var0].prefetch();
               }

               ((VolumeControl)a_APlayer[var0].getControl("VolumeControl")).setLevel(30);
               a_APlayer[var0].start();
               a_APlayer[var0].setMediaTime(0L);
               a_APlayer[var0].start();
            } catch (Exception var2) {
            }
         }
      }
   }

   // $VF: renamed from: d () void
   public static final void d_v() {
      if (a_APlayer != null) {
         for (int var0 = 0; var0 < 23; var0++) {
            try {
               a_APlayer[var0].stop();
            } catch (Exception var2) {
            }
         }
      }
   }

   private static void v() {
      try {
         Sprite.a_As[0] = 0;
         Actor.c_c = null;
         System.gc();
         Display.getDisplay(cMIDlet.a_cMIDlet).numAlphaLevels();
         a("/d1", true);
         System.gc();
         Sprite.h_Ab = a(0, false);
         System.gc();
         a_a = new Sprite();
         a_a.a(a(1, false), 0);
         b_a = new Sprite();
         b_a.a(a(2, false), 0);
         System.gc();
         c_a = new Sprite();
         c_a.a(a(3, false), 0);
         c_a.a_v();
         c_a.a(0, 0, -1, -1);
         c_a.a(8, 0, -1, -1);
         c_a.a(9, 0, -1, -1);
         System.gc();
         u();
      } catch (Exception var1) {
      }
   }

   public final void e() {
      this.setFullScreenMode(true);
      v();
      long var1 = System.currentTimeMillis();

      for (a_i = 1; i_i < 128; var1 = System.currentTimeMillis()) {
         this.x();
         i_i++;

         do {
            Thread.yield();
         } while (System.currentTimeMillis() - var1 < 20L);
      }

      a_a = null;
      System.gc();
      a_i = 2;
      var1 = System.currentTimeMillis();
      t_i = 0;
      this.x();

      while (System.currentTimeMillis() - var1 < 3500L) {
         Thread.yield();
      }

      var1 = System.currentTimeMillis();
      t_i = 1;
      this.x();

      while (System.currentTimeMillis() - var1 < 3500L) {
         Thread.yield();
      }

      var1 = System.currentTimeMillis();
      t_i = 2;
      this.x();

      while (System.currentTimeMillis() - var1 < 2500L) {
         Thread.yield();
      }

      System.currentTimeMillis();
      a_i = 4;
      this.w();
      a_i = 6;
      int var3 = e_z ? 1 : 2;
      e_z = false;
      e(7, var3);
      f(10);
   }

   private void w() {
      a(false);
      a_String = cMIDlet.a_cMIDlet.getAppProperty(c_String);
      System.gc();
      j_i = 0;

      try {
         a("/s0", true);
         a_Aa = new Sprite[4];

         for (int var1 = 0; var1 < 4; var1++) {
            if (var1 != 3) {
               a_Aa[var1] = new Sprite();
               a_Aa[var1].a(a(var1, false), 0);
               g(var1);
               if (var1 == 0) {
                  a_Aa[0].a_AAs[1] = Sprite.a(4, a_Aa[0].a_AAs[0]);
                  a_Aa[0].b_i = 2;
                  f_i = -1;
               }

               if (var1 == 2) {
                  f_i = -1;
               }

               this.f();
            }
         }

         u();
      } catch (Exception var5) {
      }

      this.f();
      a_Aa[1].a(0, 0, 12, -1);
      System.gc();

      try {
         a("/s2", true);
         c_Aa = new Sprite[18];

         for (int var6 = 0; var6 < 18; var6++) {
            c_Aa[var6] = new Sprite();
            c_Aa[var6].a(a(var6, false), 0);
            g(var6);
            this.f();
         }

         byte[][] var7 = new byte[8][];

         for (int var2 = 0; var2 < 8; var2++) {
            var7[var2] = a(18 + var2, false);
         }

         u();
         Sprite var9;
         (var9 = c_Aa[0]).b_i = 9;

         for (int var3 = 1; var3 <= 8; var3++) {
            var9.a_AAs[var3] = Sprite.a(4, var9.a_AAs[0]);
         }

         var9.a(0, 0, -1, -1);

         for (int var11 = 0; var11 < 8; var11++) {
            var9.a(var11, var7[var11]);
         }

         var9.g_Ab = null;
         var9.a_Ai = null;
         var9.a_AAs = (short[][])null;
         System.gc();
         this.f();

         for (int var12 = 1; var12 < 18; var12++) {
            c_Aa[var12].a(0, 0, -1, -1);
            c_Aa[var12].g_Ab = null;
            c_Aa[var12].a_Ai = null;
            c_Aa[var12].a_AAs = (short[][])null;
            System.gc();
            this.f();
         }
      } catch (Exception var4) {
      }

      a("/d2", true);
      this.f();
      Actor.a_As = new short[181];
      byte[] var8 = a(0, false);

      for (int var10 = 0; var10 <= 180; var10++) {
         Actor.a_As[var10] = (short)((var8[2 * var10 + 1] & 255) << 8 | var8[2 * var10] & 0xFF);
      }

      this.f();
      Pack.a(0, a(1, false), a(2, false));
      g(1);
      g(2);
      this.f();
      Pack.a(1, a(3, false), a(4, false));
      g(3);
      g(4);
      this.f();
      a_Ab = a(5, false);
      c();
      this.f();
      u();
      this.f();
      a_Ac = new Actor[48];
      b_Ac = new Actor[48];
      c_Ac = new Actor[128];
      d_Ac = new Actor[128];
      e_Ac = new Actor[128];
      f_Ac = new Actor[128];
      a_c = new Actor();
      Actor.b_c = a_c;
      b_c = new Actor(262145, 0, 0, 0, null);
      Actor.c_c = b_c;
      ad();
      this.f();
      a(b_Graphics);
      this.f();
      j_i = -1;
      a_j = System.currentTimeMillis();
      System.gc();
      a(400L);
   }

   private static void a(long var0) {
      while (System.currentTimeMillis() - a_j < var0) {
         Thread.yield();
      }
   }

   public final void run() {
      Thread.yield();
      this.e();
      h_i = 0;

      while (a_i != 0) {
         if (d_z) {
            if (a_i == 16) {
               a_i = 17;
            }

            d_z = false;
         }

         if (!a_z) {
            Thread.yield();
            if (bw > 0) {
               bw--;
            }

            long var1 = System.currentTimeMillis();
            if (g_z) {
               boolean var3 = false;
               g_z = false;
            }

            a_j = var1;
            this.x();

            while (System.currentTimeMillis() - var1 < e_i * 1000 / 14) {
               Thread.yield();
            }
         }
      }

      a(true);
      cMIDlet.a_cMIDlet.destroyApp(true);
   }

   private void x() {
      System.gc();
      this.repaint();
      this.serviceRepaints();
   }

   public final void paint(Graphics var1) {
      if (System.currentTimeMillis() - b_j > 2000L) {
         d_z = true;
      }

      b_j = System.currentTimeMillis();
      if (!b_z) {
         b_z = true;
         bt = ~bs & bu;
         bs = bu;
         if (a_z) {
            b_z = false;
         } else {
            a_Graphics = var1;
            DirectUtils.getDirectGraphics(var1);
            b(0, 0, 352, 416);
            switch (a_i) {
               case 1:
                  z();
                  break;
               case 2:
                  A();
               case 3:
               case 13:
               default:
                  break;
               case 4:
                  B();
                  break;
               case 5:
                  C();
                  break;
               case 6:
                  F();
                  break;
               case 7:
                  H();
                  break;
               case 8:
                  I();
                  break;
               case 9:
                  J();
                  break;
               case 10:
                  L();
                  break;
               case 11:
                  M();
                  break;
               case 12:
                  N();
                  break;
               case 14:
                  O();
                  break;
               case 15:
                  P();
                  break;
               case 16:
                  V();
                  break;
               case 17:
                  X();
                  break;
               case 18:
                  Y();
                  break;
               case 19:
                  Z();
                  break;
               case 20:
                  aa();
                  break;
               case 21:
                  ab();
                  break;
               case 22:
                  if (I < 15) {
                     c_i = 0;
                     I = 15;
                     a(a_String(1, 70), -1L, 22);
                  } else {
                     c_i = 0;
                     a_i = 6;
                     g();
                     i();
                  }
            }

            if (bv != 0) {
               bu = 0;
            }

            bv = 0;
            a_Graphics = null;
            b_z = false;
         }
      }
   }

   private static void y() {
      int var0 = 0;

      for (int var1 = 0; var1 < 8; var1++) {
         for (int var2 = 0; var2 < 20; var2++) {
            int var3;
            if ((var3 = var2 - 10) < 0) {
               var3 = -var3;
            }

            var3 *= var3;
            c_Ai[var0++] = Math.abs(a_Random.nextInt() % 50) + var1 * 20 + var3;
            c_Ai[var0++] = Math.abs(a_Random.nextInt() % 50) + var1 * 20 + var3;
         }
      }
   }

   private static void d(int var0, int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var0; var3++) {
         a_Graphics.setColor(b_Ai[var3]);

         for (int var4 = 0; var4 < 20; var4++) {
            int var5 = c_Ai[var2++] - var1 * 10;
            int var6 = 352 - c_Ai[var2++] + var1 * 10;
            if (var5 < var6) {
               a_Graphics.drawLine(var5, 198 + var4, var6, 198 + var4);
            }
         }
      }
   }

   private static void z() {
      if (i_i == 10) {
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 0, 352, 416);
      }

      if (i_i == 10) {
         y();
      }

      if (i_i >= 11 && i_i <= 19) {
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 188, 352, 40);
      }

      if (i_i >= 11 && i_i <= 14) {
         int var0;
         d(var0 = (i_i - 10) * 2, 2 * (9 - var0));
      }

      if (i_i >= 15 && i_i <= 18) {
         int var1;
         d(var1 = (i_i - 14) * 2, var1);
      }

      if (i_i == 19) {
         a_a.a(a_Graphics, 0, 176, 208, 0, 0, 0);
      }
   }

   private static void A() {
      a_Graphics.setColor(-16777216);
      a_Graphics.fillRect(0, 0, 352, 416);
      c_a.c_i = 3;
      if (t_i == 2) {
         b_a.a(a_Graphics, 0, 176, 228, 0, 0, 0);
         c_a.b(a_Graphics, b_AString[t_i], 176, 240, 17);
      } else {
         c_a.b(a_Graphics, b_AString[t_i], 176, 208, 3);
      }
   }

   public final void f() {
      if (j_i >= 0) {
         j_i++;
         this.x();
      }
   }

   private static void B() {
      int var0;
      if ((var0 = 31 * j_i / 48) < 0) {
         var0 = 0;
      }

      if (var0 > 31) {
         var0 = 31;
      }

      if (k_i != var0) {
         f_i |= 2;
      }

      if ((f_i & 1) != 0) {
         b(0, 0, 352, 416);
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 0, 352, 416);
         if (a_Aa != null) {
            if (a_Aa[0] != null) {
               a_Aa[0].c_i = 1;
               a_Aa[0].a(a_Graphics, 0, 176, 188, 0, 0, 0);
               a_Aa[0].c_i = 0;
            }

            if (a_Aa[2] != null) {
               a_Aa[2].a(a_Graphics, 0, 176, 0, 0, 0, 0);
               a_Aa[2].a(a_Graphics, 2, 0, 0, 0, 0, 0);
               a_Aa[2].a(a_Graphics, 2, 352, 0, 1, 0, 0);
               a_Aa[2].a(a_Graphics, 1, 176, 416, 0, 0, 0);
            }
         }

         a_Graphics.setColor(7798784);
         a_Graphics.drawRect(97, 375, 157, 7);
         a_Graphics.setColor(3342336);

         for (int var1 = 0; var1 < 31; var1++) {
            a_Graphics.fillRect(99 + var1 * 5, 377, 4, 4);
         }

         k_i = 0;
      }

      if ((f_i & 2) != 0) {
         if (a_Aa != null && a_Aa[0] != null) {
            b(0, 188, 352, 48 * j_i / 48);
            a_Aa[0].a(a_Graphics, 0, 176, 188, 0, 0, 0);
            b(0, 0, 352, 416);
         }

         a_Graphics.setColor(13369344);

         for (int var2 = k_i; var2 < var0; var2++) {
            a_Graphics.fillRect(99 + var2 * 5, 377, 4, 4);
         }

         k_i = var0;
      }

      f_i = 0;
   }

   private static void C() {
      if (f_i != 0) {
         f_i = 0;
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 0, 352, 416);
         a_Aa[0].a(a_Graphics, 0, 176, 188, 0, 0, 0);
         a_Aa[2].a(a_Graphics, 0, 176, 0, 0, 0, 0);
         a_Aa[2].a(a_Graphics, 2, 0, 0, 0, 0, 0);
         a_Aa[2].a(a_Graphics, 2, 352, 0, 1, 0, 0);
         a_Aa[2].a(a_Graphics, 1, 176, 416, 0, 0, 0);
      }

      c_a.c_i = 0;
      c_a.a(a_Graphics, a_String(1, 159), 176, 384, 33);
      if (bs != 0) {
         a_i = 6;
         e(0, 1);
         c_i = 0;
         f_i = -1;
         f(10);
      }
   }

   private static void a(Graphics var0, int var1, int var2) {
      if (var1 != 38) {
         c_a.c_i = 0;
         c_a.a(var0, a_String(0, var1), 2, 415, 36);
      }

      if (var2 != 38) {
         c_a.c_i = 0;
         c_a.a(var0, a_String(0, var2), 350, 415, 40);
      }
   }

   public static final void g() {
      l_i++;
      d_Ai[l_i] = a_i;
      e_Ai[l_i] = m_i;
      f_Ai[l_i] = n_i;
      n_i = 1;
      c_i = 0;
   }

   public static final void h() {
      a_i = d_Ai[l_i];
      e(e_Ai[l_i], f_Ai[l_i]);
      l_i--;
      c_i = 0;
   }

   private static void h(int var0) {
      g();
      e(var0, 1);
   }

   private static void e(int var0, int var1) {
      m_i = var0;
      n_i = var1;
      g_Ai = a_AAi[var0];
      o_i = 0;
      p_i = 0;

      for (int var2 = 1; var2 <= g_Ai.length - 3; var2++) {
         if ((g_Ai[var2] & 131072) == 0) {
            o_i++;
            if ((g_Ai[var2] & 65536) == 0) {
               p_i++;
            }
         }
      }

      if (p_i > 0) {
         while ((g_Ai[n_i] & 196608) != 0) {
            n_i++;
            if (n_i > g_Ai.length - 3) {
               n_i = 1;
            }
         }
      }
   }

   // $VF: renamed from: a (int) java.lang.String
   public static final String a_String(int var0) {
      if (var0 == 12) {
         return a_String(0, e_z ? var0 : var0 + 1);
      } else if (var0 == 14) {
         return a_String(0, f_z ? var0 : var0 + 1);
      } else {
         return var0 == 16 ? a_String(0, c_z ? var0 : var0 + 1) : a_String(0, var0);
      }
   }

   private static void a(Graphics var0, int var1) {
      for (int var2 = 0; var2 < 16; var2++) {
         int var3 = 15 + (var2 << 4);
         var0.setColor(var3, var3, var3);
         int var4 = 176 - (var2 * 176 >> 4);
         var0.drawLine(176 - var4, var1, 176 + var4 - 1, var1);
      }
   }

   private static void b(Graphics var0, int var1) {
      a(var0, 0, 0, 352, 416);
      int var2 = o_i * 24;
      int var3 = var1 - var2 / 2;
      if ((g_Ai[0] & 65535) != 38) {
         var3 += 15;
         c_a.c_i = 6;
         c_a.a(var0, a_String(g_Ai[0] & 65535), 176, var3 - 30, 17);
         a(var0, var3 - 4);
      }

      var3 -= 21;
      c_a.c_i = 8;
      int var4 = 1;
      int var5 = 1;

      while (var4 <= g_Ai.length - 3) {
         int var6;
         if (((var6 = g_Ai[var4]) & 131072) == 0) {
            if ((var6 & 65536) != 0) {
               c_a.c_i = 7;
            }

            c_a.a(var0, a_String(var6 & 65535), 176, var3 + var5 * 24, 17);
            if ((var6 & 65536) != 0) {
               c_a.c_i = 8;
            }

            var5++;
         }

         var4++;
      }
   }

   private static void c(Graphics var0, int var1) {
      if (p_i > 0) {
         int var2 = o_i * 24;
         int var3 = var1 - var2 / 2 - 21;
         if ((g_Ai[0] & 65535) != 38) {
            var3 += 15;
         }

         int var4 = n_i;

         for (int var5 = 1; var5 < n_i; var5++) {
            if ((g_Ai[var5] & 131072) != 0) {
               var4--;
            }
         }

         c_a.c_i = 9;
         c_a.a(var0, a_String(g_Ai[n_i] & 65535), 176, var3 + var4 * 24, 17);
         q_i++;
         a(var0, 0, 0, 352, 416);
      }
   }

   private static void D() {
      if (p_i > 0) {
         if ((bt & 1028) != 0) {
            a_v(-2);

            do {
               n_i--;
               if (n_i <= 0) {
                  n_i = g_Ai.length - 3;
               }
            } while ((g_Ai[n_i] & 196608) != 0);

            q_i = 0;
         } else if ((bt & 2304) != 0) {
            a_v(-2);

            do {
               n_i++;
               if (n_i > g_Ai.length - 3) {
                  n_i = 1;
               }
            } while ((g_Ai[n_i] & 196608) != 0);

            q_i = 0;
         }
      }

      if ((bt & 32768) != 0) {
         if (g_Ai[g_Ai.length - 2] != 38) {
            a_v(-2);
            i(g_Ai[g_Ai.length - 2]);
         }
      } else if ((bt & 65536) != 0) {
         if (g_Ai[g_Ai.length - 1] != 38) {
            a_v(-2);
            i(g_Ai[g_Ai.length - 1]);
         }
      } else if ((bt & 16416) != 0 && p_i > 0) {
         a_v(-2);
         i(g_Ai[n_i]);
      }

      if (m_i == 0 || m_i == 5) {
         long var0;
         if ((var0 = System.currentTimeMillis()) - d_j > 2000L) {
            d_j = var0;
            by = 0;
         }

         if (bt != 0) {
            if ((bt & z_Ai[by]) != 0) {
               d_j = var0;
               by++;
               if (by == z_Ai.length) {
                  by = 0;
                  G();
                  if (s_z) {
                     a(a_String(1, 73), 3000L, a_i);
                  } else {
                     a(a_String(1, 74), 3000L, a_i);
                  }

                  e(m_i, 1);
                  c_i = 0;
                  return;
               }
            } else {
               d_j = var0;
               by = 0;
            }
         }
      }
   }

   private static void i(int var0) {
      if ((var0 & 65536) == 0) {
         switch (var0 = var0 & 65535) {
            case 0:
            case 36:
               h(0);
               return;
            case 1:
               E();
               h(1);
               return;
            case 2:
               E();
               h(2);
               return;
            case 3:
               h(3);
               return;
            case 4:
               g();
               a_i = 7;
               return;
            case 5:
               h(4);
               return;
            case 6:
               g();
               i();
               return;
            case 7:
               h(6);
               n_i = 2;
               return;
            case 8:
               g();
               h_z = false;
               a_i = 11;
               return;
            case 9:
               g();
               h_z = false;
               a_i = 15;
               return;
            case 10:
               g();
               h_z = true;
               j(1);
               a_i = 14;
               return;
            case 11:
               g();
               h_z = true;
               a_i = 14;
               return;
            case 12:
               e_z = !e_z;
               if (e_z) {
                  a_v(-2);
               }

               a(true);
               c_i = 0;
               return;
            case 13:
            case 15:
            case 17:
            case 21:
            case 25:
            case 28:
            case 33:
            case 34:
            case 35:
            default:
               break;
            case 14:
               f_z = !f_z;
               if (f_z) {
                  a_v(-1);
               }

               a(true);
               c_i = 0;
               return;
            case 16:
               c_z = !c_z;
               a(true);
               c_i = 0;
               if (!c_z) {
                  j();
                  return;
               }
               break;
            case 18:
               g();
               f(0, -1);
               return;
            case 19:
               g();
               f(1, -1);
               return;
            case 20:
               g();
               a_i = 9;
               r_i = 0;
               s_i = 2;
               t_i = 0;
               return;
            case 22:
               f(10);
               f_i = -1;
               Y = -1;
               h();
               return;
            case 23:
               f(10);
               h();
               if (h_z) {
                  j(255);
                  return;
               }

               k(255);
               return;
            case 24:
               ad();
               E();
               if (a_i == 17) {
                  h();
               }

               if (a_i == 16) {
                  h();
               }

               if (a_i == 12 && A == 9) {
                  h();
               }

               f(10);
               a(a_String(1, 75), 0L, a_i);
               return;
            case 26:
               a_i = 0;
               return;
            case 27:
            case 31:
               h();
               return;
            case 29:
               e_z = true;
               a_v(2);
               a(true);
               a_i = 5;
               f_i = -1;
               f(10);
               return;
            case 30:
               e_z = false;
               a(true);
               a_i = 5;
               f_i = -1;
               f(10);
               break;
            case 32:
               if (p_i > 0) {
                  i(g_Ai[n_i]);
                  return;
               }
         }
      }
   }

   private static void E() {
      if (J <= 1) {
         a_AAi[2][1] = a_AAi[2][1] | 65536;
      } else {
         a_AAi[2][1] = a_AAi[2][1] & -65537;
      }

      if (z_i <= 1) {
         a_AAi[1][1] = a_AAi[1][1] | 65536;
      } else {
         a_AAi[1][1] = a_AAi[1][1] & -65537;
      }
   }

   private static void a(Graphics var0) {
      a(var0, 0, 0, 352, 416);
      if (az != 11) {
         ad();
         m(11);
      }

      if (az == 11) {
         for (int var1 = 1; var1 < aw; var1++) {
            int var2 = var1 * av;
            int var3 = var1 * 20;

            for (int var4 = 0; var4 < av; var4++) {
               int var5 = var4 * 20;
               b(var0, var2, var5, var3);
               var2++;
            }
         }
      }

      var0.setColor(0);
      var0.fillRect(0, 0, 352, 70);
      var0.fillRect(0, 386, 352, 30);
      if (a_Aa != null && a_Aa[0] != null) {
         a_Aa[0].a(var0, 0, 176, 4, 0, 0, 0);
      }
   }

   private static void F() {
      c_i++;
      if (c_i == 1) {
         System.gc();
         a(b_Graphics);
         b(b_Graphics, 210);
         c(0, 0, 352, 416);
         a(b_Graphics, g_Ai[g_Ai.length - 2], g_Ai[g_Ai.length - 1]);
      }

      b(0, 0, 352, 416);
      a_Graphics.drawImage(a_Image, 0, 0, 20);
      c(a_Graphics, 210);
      D();
   }

   private static void G() {
      if (s_z) {
         s_z = false;
         Actor.r = 1;
         Z = 0;
         z_i = 1;
         I = 1;
         j(1);
      } else {
         s_z = true;
         Actor.r = 65535;
         Z = 65535;
         z_i = 10;
         if (0 + z_i >= 12) {
            z_i = 11;
         }

         I = 15;
      }

      a(true);
   }

   private static void H() {
      c_i++;
      if ((bt & 32768) != 0) {
         a_v(-2);
         h();
         f_i = -1;
      } else {
         if (c_i == 1) {
            c(0, 0, 352, 416);
            b_Graphics.setColor(-16777216);
            b_Graphics.fillRect(0, 0, 352, 416);
            a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
            a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
            a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
            a(b_Graphics, 90);
            c_a.c_i = 1;
            c_a.a(b_Graphics, a_String(0, 4), 176, 52, 17);
            c_a.c_i = 0;

            for (int var0 = 0; var0 < 10; var0++) {
               c_a.a(b_Graphics, "" + (var0 / 3 + 1), 35, 100 + var0 * 24, 17);
               c_a.a(b_Graphics, ".", 45, 100 + var0 * 24, 17);
               c_a.a(b_Graphics, "" + (var0 % 3 + 1), 53, 100 + var0 * 24, 17);
               c_a.a(b_Graphics, "" + i_Ai[var0], 165, 100 + var0 * 16, 24);
               byte var1;
               if (i_Ai[var0] < a_As[var0]) {
                  var1 = 107;
               } else if (i_Ai[var0] < b_As[var0]) {
                  var1 = 108;
               } else {
                  var1 = 109;
               }

               c_a.a(b_Graphics, a_String(1, var1), 280, 100 + var0 * 24, 17);
            }

            a(b_Graphics, 350);
            c_a.a(b_Graphics, a_String(1, 55) + S, 176, 370, 17);
            a(b_Graphics, 38, 31);
         }

         a_Graphics.drawImage(a_Image, 0, 0, 20);
      }
   }

   private static void f(int var0, int var1) {
      if (az != 11) {
         ad();
         a("/l0b", false);
         g_Ab = a(23, false);
         u();
      }

      be = 0;
      bf = -5939;
      a_c.a_i = be;
      a_c.b_i = bf;
      if (var0 == 0) {
         r_i = 0;
         s_i = 6;
      } else {
         r_i = 7;
         s_i = 15;
      }

      if (var1 != -1) {
         r_i = var1;
         s_i = var1;
         a_v(7);
      }

      t_i = r_i;
      a_i = 8;
      c_i = 0;
      d(t_i);
   }

   private static void I() {
      c_i++;
      if (!o_z) {
         d(t_i);
      }

      if (r_i == s_i) {
         if ((bt & 65536) != 0) {
            a_v(-2);
            o();
            if (r_i == 15) {
               ad();

               while (m_i != 0) {
                  h();
               }
            } else {
               A++;
               a_i = 15;
               c_i = 0;
            }

            return;
         }
      } else {
         if ((bt & 65536) != 0) {
            a_v(-2);
            o();
            h();
            return;
         }

         if ((bt & 4112) != 0) {
            a_v(-2);
            o();
            t_i--;
            if (t_i < r_i) {
               t_i = s_i;
            }

            d(t_i);
            c_i = 1;
         } else if ((bt & 8256) != 0) {
            a_v(-2);
            o();
            t_i++;
            if (t_i > s_i) {
               t_i = r_i;
            }

            d(t_i);
            c_i = 1;
         }
      }

      if (o_z) {
         aK = 0;
         p();
      }

      if (c_i == 1) {
         t_z = true;
         c(0, 0, 352, 416);
         b_Graphics.setColor(-16777216);
         b_Graphics.fillRect(0, 0, 352, 416);
         if (az == 11) {
            for (int var0 = 4; var0 < aw; var0++) {
               int var1 = var0 * av;
               int var2 = var0 * 20;

               for (int var3 = 0; var3 < av; var3++) {
                  int var4 = var3 * 20;
                  b(b_Graphics, var1, var4, var2);
                  var1++;
               }
            }
         }

         b_Graphics.setColor(0);
         b_Graphics.fillRect(0, 386, 352, 30);
         a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
         a(b_Graphics, 74);
         a(b_Graphics, 388);
         if (t_i >= 0 && t_i < 7) {
            c_a.a_v(1);
            c_a.c_i = 0;
            c_a.b(b_Graphics, a_String(1, 80 + t_i), 176, 40, 3);
            c_a.a_v();
         } else if (t_i >= 7 && t_i <= 15) {
            short var5 = 0;
            switch (t_i) {
               case 7:
                  var5 = 1;
                  break;
               case 8:
                  var5 = 2;
                  break;
               case 9:
                  var5 = 4;
                  break;
               case 10:
                  var5 = 8;
                  break;
               case 11:
                  var5 = 16;
                  break;
               case 12:
                  var5 = 32;
                  break;
               case 13:
                  var5 = 64;
                  break;
               case 14:
                  var5 = 128;
                  break;
               case 15:
                  var5 = 256;
            }

            if ((Actor.r & var5) == 0) {
               t_z = false;
            } else {
               c_a.c_i = 0;
               c_a.c_i = 0;
               c_a.b(b_Graphics, a_String(1, 96 + t_i - 7), 176, 40, 3);
            }
         }

         if (!t_z) {
            c_a.c_i = 2;
            c_a.b(b_Graphics, a_String(1, 105), 176, 40, 3);
         }

         if (r_i == s_i) {
            c_a.c_i = 2;
            c_a.a(b_Graphics, a_String(1, 106), 176, 80, 17);
            a(b_Graphics, 38, 34);
         } else {
            K();
         }
      }

      a_Graphics.drawImage(a_Image, 0, 0, 20);
      if (o_z && t_z) {
         b(0, 65, 352, 339);
         q();
         if (t_i == 12 && aP > 30) {
            b_c.a_i = 31488;
            b_c.b_i = 53760;
            ap();
         }

         b(0, 0, 352, 416);
      }
   }

   private static void J() {
      c_i++;
      if ((bt & 65536) != 0) {
         a_v(-2);
         h();
         f_i = -1;
      } else {
         if ((bt & 4112) != 0) {
            a_v(-2);
            t_i--;
            if (t_i < r_i) {
               t_i = s_i;
            }

            c_i = 1;
         } else if ((bt & 8256) != 0) {
            a_v(-2);
            t_i++;
            if (t_i > s_i) {
               t_i = r_i;
            }

            c_i = 1;
         }

         if (c_i == 1) {
            c(0, 0, 352, 416);
            b_Graphics.setColor(-16777216);
            b_Graphics.fillRect(0, 0, 352, 416);
            a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
            a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
            a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
            c_a.b(b_Graphics, a_String(1, 77 + t_i), 176, 48, 17);
            K();
         }

         a_Graphics.drawImage(a_Image, 0, 0, 20);
      }
   }

   private static void K() {
      c_Aa[9].a(b_Graphics, 4, 152, 402, 0, 0, 0);
      c_Aa[9].a(b_Graphics, 0, 200, 402, 0, 0, 0);
      b_Graphics.setColor(-16777216);
      b_Graphics.fillRect(152, 399, 49, 17);
      c_a.c_i = 0;
      c_a.a(b_Graphics, "" + (t_i - r_i + 1) + " / " + (s_i - r_i + 1), 176, 410, 33);
      a(b_Graphics, 38, 31);
   }

   public static final void i() {
      h_Ai = new int[49];
      int var0 = 0;

      for (int var1 = 0; var1 < 49; var1++) {
         h_Ai[var1] = -1;
         String var2;
         if ((var2 = a_String(1, 110 + var1)).length() == 0) {
            var0 += 18;
         } else if (var2.charAt(0) == '*') {
            var0 += 30;
         } else if (var2.charAt(0) == '-') {
            var0 += 6;
         } else {
            h_Ai[var1] = var0;
            var0 += 18;
         }
      }

      u_i = var0 + 100 & -16;
      v_i = 0;
      w_i = -1;
      x_i = 0;
      y_i = 512;
      c_i = 0;
      f_i = -1;
      a_i = 10;
      c(0, 0, 380, 420);
      b_Graphics.setColor(-16777216);
      b_Graphics.fillRect(0, 0, 380, 420);
   }

   private static void L() {
      c_i++;
      if ((bt & 65536) != 0) {
         h_Ai = null;
         a_v(-2);
         h();
      } else {
         if (f_i != 0) {
            f_i = 0;
            b(0, 0, 352, 416);
            a_Graphics.setColor(-16777216);
            a_Graphics.fillRect(0, 0, 352, 416);
            a(a_Graphics, 72);
            a(a_Graphics, 343);
            a(a_Graphics, 38, 31);
         }

         int var0 = bs == 0 ? 512 : 2048;
         y_i = (3 * y_i + var0) / 4;
         int var1 = 0;
         v_i = v_i + (y_i >> 8);
         if (v_i >= u_i) {
            w_i = -1;
            v_i = 0;
         }

         int var2 = v_i / 10;
         int var3 = v_i % 10;
         if (var2 != w_i) {
            w_i = var2;
            x_i++;
            if (x_i == 28) {
               x_i = 0;
            }

            int var4;
            if ((var4 = (x_i - 1) * 10) < 0) {
               var4 += 280;
            }

            c(0, var4, 352, 10);
            b_Graphics.setColor(-16777216);
            b_Graphics.fillRect(0, var4, 352, 10);
            int var5 = var2 * 10;
            boolean var6 = false;

            for (int var7 = 0; var7 < 49; var7++) {
               int var8;
               if ((var8 = h_Ai[var7]) >= 0 && var8 + 18 >= var5) {
                  if (var8 > var5 + 10) {
                     break;
                  }

                  String var9 = a_String(1, 110 + var7);
                  if (var7 == 2) {
                     var9 = var9 + a_String;
                  }

                  c_a.c_i = 0;
                  c_a.a(b_Graphics, var9, 176, var4 + var8 - var5, 17);
                  var1++;
               }
            }
         }

         if (var1 == 0) {
            c_a.c_i = 0;
            c_a.a(a_Graphics, "Prince of Persia", 176, 208, 17);
         }

         int var10 = x_i * 10;
         int var11;
         int var12;
         if ((var12 = (var11 = 280 - var10) - var3) > 0) {
            if (var12 > 270) {
               var12 = 270;
            }

            b(0, 73, 352, var12);
            a_Graphics.drawImage(a_Image, 0, 73 - var3 - var10, 20);
         }

         if (var12 < 270) {
            b(0, 73 + var12, 352, 270 - var12);
            a_Graphics.drawImage(a_Image, 0, 73 + var12, 20);
         }

         b(0, 0, 352, 416);
      }
   }

   private static void M() {
      if (c_i == 0) {
         B = (z_i - 1) / 3;
         C = A / 3;
      }

      if (z_i < 2) {
         a_i = 12;
         N();
      } else if ((bt & 49184) != 0) {
         a_v(-2);
         g();
         a_i = 12;
      } else if ((bt & 65536) != 0) {
         a_v(-2);
         h();
      } else {
         if ((bt & 1028) != 0) {
            a_v(-2);
            C--;
            if (C < 0) {
               C = B;
            }
         }

         if ((bt & 2304) != 0) {
            a_v(-2);
            C++;
            if (C > B) {
               C = 0;
            }
         }

         c_i++;
         if (c_i == 1) {
            a(b_Graphics);
            c_a.c_i = 6;
            c_a.a(b_Graphics, a_String(1, 0), 176, 86, 17);
            a(b_Graphics, 110);

            for (int var0 = 0; var0 < 4; var0++) {
               a(b_Graphics, 125 + 45 * var0, var0, var0 > B ? 7 : 8);
            }
         }

         a_Graphics.drawImage(a_Image, 0, 0, 20);
         a(a_Graphics, 125 + 45 * C, C, 9);
         q_i++;
         a(a_Graphics, 32, 31);
      }
   }

   private static void a(Graphics var0, int var1, int var2, int var3) {
      c_a.c_i = var3;
      c_a.a(var0, a_String(1, 1 + var2), 176, var1, 17);
      c_a.a(var0, a_String(1, 5 + var2), 176, var1 + 12, 17);
   }

   private static void N() {
      h_z = false;
      int var0 = C * 3;
      int var1;
      if ((var1 = (C + 1) * 3 - 1) > z_i - 1) {
         var1 = z_i - 1;
      }

      if (c_i == 0) {
         if (A < var0) {
            A = var0;
         }

         if (A > var1) {
            A = var1;
         }
      }

      if (C == 3 || z_i < 2) {
         aB = -1;
         a_i = 15;
         P();
      } else if ((bt & 49184) != 0) {
         a_v(-2);
         g();
         aB = -1;
         a_i = 15;
      } else if ((bt & 65536) != 0) {
         a_v(-2);
         h();
      } else {
         if ((bt & 1028) != 0) {
            a_v(-2);
            A--;
            if (A < var0) {
               A = var1;
            }
         }

         if ((bt & 2304) != 0) {
            a_v(-2);
            A++;
            if (A > var1) {
               A = var0;
            }
         }

         c_i++;
         if (c_i == 1) {
            a(b_Graphics);
            a(b_Graphics, 99, C, 6);
            c_a.c_i = 6;
            c_a.a(b_Graphics, a_String(1, 9), 176, 146, 17);
            a(b_Graphics, 173);

            for (int var2 = 0; var2 < 3; var2++) {
               c_a.c_i = var2 + var0 > var1 ? 7 : 8;
               c_a.a(b_Graphics, a_String(1, 10 + var2 + var0), 176, 184 + 22 * var2, 17);
            }
         }

         a_Graphics.drawImage(a_Image, 0, 0, 20);
         int var3 = A - var0;
         c_a.c_i = 9;
         c_a.a(a_Graphics, a_String(1, 10 + A), 176, 184 + 22 * var3, 17);
         q_i++;
         a(a_Graphics, 32, 31);
      }
   }

   private static void O() {
      c_i++;
      if (c_i == 1) {
         ad();
         System.gc();
      }

      if (c_i == 1 || f_i != 0) {
         b(0, 0, 352, 416);
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 0, 352, 416);
         c_a.c_i = 0;
         c_a.a(a_Graphics, a_String(1, 68), 347, 411, 40);
         c_a.c_i = 8;
         c_a.a(a_Graphics, a_String(1, 44), 176, 208, 17);
      }

      if (c_i == 2) {
         a_j = System.currentTimeMillis();
         m(10);
         a(true);
         f(10);
      }

      if (c_i > 2) {
         a_Graphics.setColor(-16777216);
         a_Graphics.fillRect(0, 386, 352, 30);
         if (c_i % 8 > 4) {
            c_a.c_i = 0;
            c_a.a(a_Graphics, a_String(1, 159), 176, 411, 33);
         }

         if (bs != 0) {
            j(2);
         }
      }
   }

   private static void j(int var0) {
      if ((var0 & 1) != 0) {
         J = 1;
         M = 100;
         N = 100;
         O = 600;
         P = 0;
      }

      if ((var0 & 2) != 0) {
         f(10);
         q_z = true;
         i_z = true;
         a_i = 16;
         K = 0;
         L = 0;
         a_v(3);
      }
   }

   private static void P() {
      c_i++;
      if (c_i == 1) {
         ad();
         System.gc();
      }

      if (c_i == 1 || f_i != 0) {
         b(0, 0, 352, 416);
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 0, 352, 416);
         c_a.c_i = 0;
         c_a.a(a_Graphics, a_String(1, 68), 347, 411, 40);
         C = A / 3;
         a(a_Graphics, 56, C, 8);
         c_a.c_i = 8;
         c_a.a(a_Graphics, a_String(1, 10 + A), 176, 220, 17);
      }

      if (c_i == 2) {
         a_j = System.currentTimeMillis();
         m(0 + A);
         k(2);
         a(true);
         f(10);
      }

      if (c_i > 2) {
         a_Graphics.setColor(-16777216);
         a_Graphics.fillRect(0, 389, 352, 27);
         if (c_i % 8 > 4) {
            c_a.c_i = 0;
            c_a.a(a_Graphics, a_String(1, 159), 176, 411, 33);
         }

         if (bs != 0) {
            k(4);
         }
      }
   }

   private static void k(int var0) {
      if ((var0 & 1) != 0) {
         k();
         ae();
      }

      if ((var0 & 2) != 0) {
         n();
         G = 0;
         E = 0;
         F = 0;
         D = 0;
      }

      if ((var0 & 4) != 0) {
         f(10);
         q_z = true;
         i_z = true;
         a_i = 16;
         switch (A) {
            case 0:
            case 1:
               a_v(5);
               return;
            case 2:
            case 3:
            case 5:
            case 6:
            default:
               a_v(3);
               break;
            case 4:
            case 7:
               a_v(4);
               return;
         }
      }
   }

   private static void Q() {
      switch (K) {
         case 0:
            R();
            return;
         case 1:
            S();
            return;
         case 2:
            T();
            return;
         case 3:
            U();
      }
   }

   private static void R() {
      L++;
      if (L == 1) {
         k();
         ae();
         int var0 = J;
         J = 0;
         n();
         J = var0;
         n();
         if (M <= 0) {
            M = 1;
         }

         b_c.m = M;
         b_c.b_Ai[5] = N;
         Q = O;
         R = P;
         a(true);
      }

      s();
      an();
      ac();
      if (L < 20) {
         if ((bt & 16416) != 0) {
            L = 20;
         }

         c_a.c_i = 0;
         c_a.a(a_Graphics, a_String(1, 44), 176, 183, 17);
         c_a.a(a_Graphics, a_String(1, 45) + " " + J + "/" + 15, 176, 198, 17);
         int var2 = Q / 10 / 60;
         int var1 = Q / 10 % 60;
         c_a.a(a_Graphics, a_String(1, 60) + var2 + ":" + var1 / 10 + var1 % 10, 176, 213, 17);
      } else if (L < 30) {
         if ((bt & 16416) != 0) {
            L = 30;
         }

         c_a.c_i = 0;
         c_a.a(a_Graphics, a_String(1, 62), 176, 198, 17);
      } else {
         K = 1;
         T = 0;
         U = 0;
         V = 0;
         d_i = 0;
         L = 0;
      }
   }

   private static void S() {
      if (!o_z && d_i == 0 && (bt & 65536) != 0) {
         a_v(-2);
         g();
         a_i = 17;
         e(5, 1);
         f_i = -1;
      } else {
         U++;
         if (Q > 0) {
            Q--;
         }

         al();
         s();
         an();
         ac();
         W();
         if (d_i == 0) {
            if (b_c.k == 9 && b_c.a_z()) {
               d_i = 1;
               a_v(6);
            }

            if (Q == 0) {
               d_i = 2;
               a_v(6);
            }
         }

         if (d_i != 0) {
            a_Graphics.setColor(0);
            a_Graphics.fillRect(0, 358, 352, 58);
            a_Graphics.setColor(7829367);
            a_Graphics.drawLine(0, 357, 352, 357);
            a_Graphics.setColor(16777215);
            a_Graphics.drawLine(0, 356, 352, 356);
            c_a.c_i = 0;
            c_a.b(a_Graphics, a_String(1, 63 + d_i - 1), 176, 383, 3);
            a(a_Graphics, 23, 24);
            if ((bt & 32768) != 0) {
               j(1);
               a_v(-2);
               i(24);
            } else {
               if ((bt & 65536) != 0) {
                  j(255);
               }
            }
         } else {
            if (L == 0 && (as == 0 && at == 0 || s_z && (bt & 128) != 0)) {
               L = 10;
            }

            if (L > 0) {
               c_a.c_i = 0;
               c_a.a(a_Graphics, a_String(1, 57) + J + a_String(1, 58), 176, 198, 17);
               L--;
               if (L == 0) {
                  K = 2;
                  f(10);
               }
            }
         }
      }
   }

   private static void T() {
      if (L == 0) {
         L = 1;
         U = Q / 10;
         V = 1000 * J + 100 * U + 100 * T;
         Q += 400;
         R = R + V;
         if (S < R) {
            S = R;
            a(true);
         }

         M = b_c.m;
         N = b_c.b_Ai[5];
         O = Q;
         P = R;
         c(0, 0, 352, 416);
         b_Graphics.setColor(0);
         b_Graphics.fillRect(0, 0, 352, 416);
         a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
         a_Aa[2].a(b_Graphics, 1, 176, 416, 0, 0, 0);
         c_a.c_i = 12;
         c_a.a(b_Graphics, a_String(1, 57) + J + a_String(1, 58), 176, 70, 17);
         c_a.c_i = 0;
         a(b_Graphics, 95, a_String(1, 59), 1000 * J);
         a(b_Graphics, 110, a_String(1, 49) + T, 100 * T);
         a(b_Graphics, 125, a_String(1, 60) + U + a_String(1, 51), 100 * U);
         a(b_Graphics, 140);
         a(b_Graphics, 145, a_String(1, 53), V);
         c_a.a(b_Graphics, a_String(1, 61) + 40 + a_String(1, 51), 176, 170, 17);
         c_a.a(b_Graphics, a_String(1, 56) + ": " + R, 176, 195, 17);
         if (S == R) {
            c_a.c_i = 12;
            c_a.a(b_Graphics, a_String(1, 54), 176, 210, 17);
         }

         a(b_Graphics, 38, 34);
         f_i = -1;
      }

      if (f_i != 0) {
         f_i = 0;
         a_Graphics.drawImage(a_Image, 0, 0, 20);
      }

      if ((bt & 81952) != 0) {
         f(10);
         if (J == 15) {
            j(1);
            L = 0;
            K = 3;
            return;
         }

         if (J >= I) {
            j(1);
            aB = -1;
            ad();

            while (m_i != 0) {
               h();
            }

            a(a_String(1, 69), 5000L, a_i);
            return;
         }

         J++;
         K = 0;
         L = 0;
         Y = -1;
      }
   }

   private static void U() {
      if (L == 0) {
         L = 1;
         c(0, 0, 352, 416);
         b_Graphics.setColor(0);
         b_Graphics.fillRect(0, 0, 352, 416);
         a("/s0", false);
         byte[] var0 = a(3, false);
         u();
         a_Aa[3] = new Sprite();
         a_Aa[3].a(var0, 0);
         a_Aa[3].a(b_Graphics, 0, 176, 208, 0, 0, 0);
         a_Aa[3] = null;
         System.gc();
         a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
         a_Aa[2].a(b_Graphics, 1, 176, 416, 0, 0, 0);
         c_a.c_i = 0;
         c_a.b(b_Graphics, a_String(1, 72), 176, 392, 33);
         a(b_Graphics, 38, 34);
         f_i = -1;
      }

      if (f_i != 0) {
         f_i = 0;
         a_Graphics.drawImage(a_Image, 0, 0, 20);
      }

      if ((bt & 81952) != 0) {
         a_v(-2);
         Actor.r |= 256;
         if ((Z & 256) == 0) {
            Z |= 256;
            a(true);
            f(1, 15);
         } else {
            a(true);
            ad();

            while (m_i != 0) {
               h();
            }

            a(a_String(1, 75), 0L, a_i);
         }

         f(10);
         f_i = -1;
      }
   }

   private static void V() {
      if (s_z && d_i == 0 && (bt & 262144) != 0) {
         b_c.m = 100;
         b_c.b_Ai[5] = 100;
         Actor.b_z = true;
      }

      if (h_z) {
         Q();
      } else if (!o_z && d_i == 0 && (bt & 65536) != 0) {
         a_v(-2);
         g();
         a_i = 17;
         e(5, 1);
         f_i = -1;
      } else {
         al();
         if (a_i == 16) {
            s();
            an();
            if (o_z) {
               r();
            } else {
               ac();
               if (d_i == 0) {
                  D++;
               }
            }

            W();
            if (i_z) {
               i_z = false;
               a_Graphics.setColor(0);
               a_Graphics.fillRect(0, 0, 352, 416);
               Y = -1;
            }

            if (d_i == 0 && b_c.k == 9 && b_c.a_z()) {
               d_i = 1;
               a_v(6);
            }

            if (d_i == 1) {
               a_Graphics.setColor(0);
               a_Graphics.fillRect(0, 358, 352, 58);
               a_Graphics.setColor(7829367);
               a_Graphics.drawLine(0, 357, 352, 357);
               a_Graphics.setColor(16777215);
               a_Graphics.drawLine(0, 356, 352, 356);
               c_a.c_i = 0;
               c_a.b(a_Graphics, a_String(1, 76), 176, 380, 3);
               a(a_Graphics, 37, 24);
               if ((bt & 65536) != 0) {
                  a_v(-2);
                  i(24);
               } else {
                  if ((bt & 32768) != 0) {
                     G++;
                     ae();
                     n();
                     k(4);
                     if (A == 9 && G == 2) {
                        d(1);
                     }
                  }
               }
            } else if (s_z && (bt & 128) != 0) {
               l(0);
            }
         }
      }
   }

   private static void W() {
      if (Actor.a_z) {
         b_c.b_v();
      } else {
         for (int var0 = 0; var0 < ap; var0++) {
            if (b_Ac[var0].a_z(1)) {
               b_Ac[var0].b_v();
            }
         }

         for (int var1 = 0; var1 < aq; var1++) {
            if ((c_Ac[var1].g & 1073741824) != 0 || c_Ac[var1].a_z(1)) {
               c_Ac[var1].b_v();
            }
         }

         for (int var2 = 0; var2 < ar; var2++) {
            if (d_Ac[var2].a_z(1)) {
               d_Ac[var2].b_v();
            }
         }
      }
   }

   private static void X() {
      c_i++;
      if (c_i == 1 || f_i != 0) {
         System.gc();
         if (f_i != 0) {
            an();
            if (o_z) {
               r();
            } else {
               ac();
            }

            b(0, 0, 352, 416);
            a_Graphics.setColor(0);

            for (int var0 = -416; var0 < 352; var0 += 2) {
               a_Graphics.drawLine(var0, 0, var0 + 416, 416);
            }

            a_Aa[2].a(a_Graphics, 3, 176, 208, 0, 0, 0);
            a(a_Graphics, g_Ai[g_Ai.length - 2], g_Ai[g_Ai.length - 1]);
            f_i = 0;
         }

         b_Graphics.setColor(2826511);
         b_Graphics.fillRect(76, 118, 200, 180);
         b(b_Graphics, 208);
         b_Graphics.setColor(4207126);
         b_Graphics.drawRect(76, 118, 199, 179);
         a_Aa[2].a(b_Graphics, 3, 176, 208, 0, 0, 0);
         q_z = true;
         Y = -1;
      }

      b(76, 118, 200, 180);
      a_Graphics.drawImage(a_Image, 0, 0, 20);
      c(a_Graphics, 208);
      D();
   }

   private static void l(int var0) {
      if (o_z) {
         o();
      }

      short var1 = 0;
      switch (A) {
         case 0:
            var1 = 2;
            break;
         case 1:
            var1 = 4;
            break;
         case 2:
            var1 = 8;
            break;
         case 3:
            var1 = 16;
            break;
         case 4:
            var1 = 32;
            break;
         case 5:
            var1 = 64;
            break;
         case 6:
            var1 = 128;
      }

      Actor.r |= var1;
      a(true);
      a_i = 18;
      c_i = -1;
   }

   private static void Y() {
      c_i++;
      System.gc();
      if (c_i == 0) {
         W = -1;
         X = 0;
         if (A == 0) {
            W = 0;
         }

         if (A == 1) {
            W = 1;
         }

         if (A == 2) {
            W = 2;
         }

         if (A == 4) {
            W = 3;
         }

         if (A == 5) {
            W = 4;
         }

         if (A == 8) {
            W = 5;
         }

         if (A == 9) {
            W = 6;
         }

         if (W < 0) {
            a_i = 19;
            c_i = -1;
            return;
         }

         c(0, 0, 352, 416);
         b_Graphics.setColor(-16777216);
         b_Graphics.fillRect(0, 0, 352, 416);
         ad();
         a("/s0", false);
         byte[] var0 = a(3, false);
         u();
         a_Aa[3] = new Sprite();
         a_Aa[3].a(var0, 0);
         a_Aa[3].a(b_Graphics, l_Ai[W], 176, 192, 0, 0, 0);
         a_Aa[3] = null;
         System.gc();
         a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
         a_Aa[2].a(b_Graphics, 1, 176, 416, 0, 0, 0);
      }

      if (c_i == 1) {
         a_v(2);
      }

      if (bt != 0) {
         X++;
         if (X >= k_Ai[W]) {
            a_i = 19;
            c_i = -1;
            return;
         }

         c_i = 1;
      }

      if (c_i == 1 || f_i != 0) {
         a_Graphics.drawImage(a_Image, 0, 0, 20);
         c_a.c_i = 8;
         c_a.b(a_Graphics, a_String(1, j_Ai[W] + X), 176, 382, 33);
         a(a_Graphics, 38, 34);
      }
   }

   private static void a(Graphics var0, int var1, String var2, int var3) {
      c_a.a(var0, var2, 10, var1, 20);
      c_a.a(var0, "" + var3, 342, var1, 24);
   }

   private static void Z() {
      c_i++;
      if (c_i == 0) {
         H = 1000 * (1 + A) + 50 * E + 100 * F - D / 10 - 500 * G;
         if (H < 0) {
            H = 0;
         }

         j_z = false;
         if (H > i_Ai[A]) {
            i_Ai[A] = H;
            j_z = true;
            a(true);
         }

         if (z_i <= A + 1) {
            z_i = A + 2;
         }

         if (z_i > 10) {
            z_i = 10;
         }

         c(0, 0, 352, 416);
         b_Graphics.setColor(0);
         b_Graphics.fillRect(0, 0, 352, 416);
         a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
         a_Aa[2].a(b_Graphics, 1, 176, 416, 0, 0, 0);
         c_a.c_i = 12;
         c_a.a(b_Graphics, a_String(1, 46), 176, 55, 17);
         c_a.c_i = 0;
         a(b_Graphics, 110, a_String(1, 47), 1000 * (1 + A));
         a(b_Graphics, 135, a_String(1, 48) + E, 50 * E);
         a(b_Graphics, 160, a_String(1, 49) + F, 100 * F);
         int var0 = D / 10;
         a(b_Graphics, 185, a_String(1, 50) + var0 + a_String(1, 51), -var0);
         a(b_Graphics, 210, a_String(1, 52) + G, -500 * G);
         a(b_Graphics, 245);
         a(b_Graphics, 260, a_String(1, 53), H);
         c_a.c_i = 12;
         short var1 = 285;
         if (j_z) {
            c_a.a(b_Graphics, a_String(1, 54), 176, 285, 17);
            var1 = 310;
         }

         byte var2;
         if (H < a_As[A]) {
            var2 = 107;
         } else if (H < b_As[A]) {
            var2 = 108;
         } else {
            var2 = 109;
         }

         c_a.a(b_Graphics, a_String(1, var2), 176, var1, 17);
         a(b_Graphics, 38, 34);
         f_i = -1;
      }

      if (f_i != 0) {
         f_i = 0;
         a_Graphics.drawImage(a_Image, 0, 0, 20);
      }

      if ((bt & 81952) != 0) {
         short var3 = 0;
         byte var4 = 0;
         switch (A) {
            case 0:
               var3 = 2;
               var4 = 8;
               break;
            case 1:
               var3 = 4;
               var4 = 9;
               break;
            case 2:
               var3 = 8;
               var4 = 10;
               break;
            case 3:
               var3 = 16;
               var4 = 11;
               break;
            case 4:
               var3 = 32;
               var4 = 12;
               break;
            case 5:
               var3 = 64;
               var4 = 13;
               break;
            case 6:
               var3 = 128;
               var4 = 14;
         }

         if ((Z & var3) != 0) {
            var3 = 0;
         }

         Z |= var3;
         a(true);
         if (var3 != 0) {
            f(1, var4);
            return;
         }

         if (A == 9) {
            while (m_i != 0) {
               h();
            }

            c_i = -1;
            a(a_String(1, 71), -1L, 22);
            return;
         }

         A++;
         a_i = 15;
         c_i = 0;
      }
   }

   private static void a(String var0, long var1, int var3) {
      e_String = var0;
      e_j = var1;
      f_j = -1L;
      b_i = var3;
      if (var1 < 0L) {
         a_i = 21;
         f_i = -1;
      } else {
         a_i = 20;
         f_i = 1;
      }
   }

   private static void g(int var0, int var1) {
      a_Graphics.setColor(-61167);
      a_Graphics.fillRect(0, var0, 352, var1 - var0);
      a_Graphics.setColor(-16777216);
      a_Graphics.drawLine(0, var0, 352, var0);
      a_Graphics.drawLine(0, var1, 352, var1);
   }

   private static void aa() {
      if ((f_i & 2) != 0) {
         f_i &= -3;
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 0, 352, 416);
      }

      if (f_j < 0L) {
         a_Graphics.setColor(11154227);

         for (int var0 = -416; var0 < 352; var0 += 2) {
            a_Graphics.drawLine(var0, 0, var0 + 416, 416);
         }
      }

      if ((f_i & 1) != 0) {
         f_i &= -2;
         c_a.a(e_String);
         g(208 - Sprite.e_i / 2 - 20, 208 + Sprite.e_i / 2 + 20);
         c_a.c_i = 0;
         c_a.b(a_Graphics, e_String, 176, 208, 3);
      }

      long var2 = System.currentTimeMillis();
      if (f_j < 0L) {
         f_j = var2;
      }

      if (bt != 0 && var2 - f_j >= 1000L || var2 - f_j >= e_j) {
         a_i = b_i;
         f_i = -1;
      }
   }

   private static void ab() {
      if (f_i != 0) {
         c(0, 0, 352, 416);
         b_Graphics.setColor(-16777216);
         b_Graphics.fillRect(0, 0, 352, 416);
         a_Aa[2].a(b_Graphics, 0, 176, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 0, 0, 0, 0, 0);
         a_Aa[2].a(b_Graphics, 2, 352, 0, 1, 0, 0);
         a_Aa[2].a(b_Graphics, 1, 176, 416, 0, 0, 0);
         c_a.c_i = 12;
         c_a.b(b_Graphics, e_String, 176, 208, 3);
         a(b_Graphics, 38, 34);
      }

      if (f_i != 0) {
         f_i = 0;
         a_Graphics.drawImage(a_Image, 0, 0, 20);
      }

      if ((bt & 81952) != 0) {
         a_v(-2);
         a_i = b_i;
         f_i = -1;
      }
   }

   public static final void b(int var0) {
      if (h_z) {
         T++;
      } else {
         F++;
      }

      a_v(13);
      a_v(var0, 30);
   }

   // $VF: renamed from: a (int, int) void
   public static final void a_v(int var0, int var1) {
      aa = var0;
      ac = var1;
   }

   public static final void c(int var0) {
      an = var0;
      Y |= -65536;
   }

   public static final void j() {
      an = -1;
      Y |= -65536;
   }

   private static void ac() {
      if (ac > 0) {
         ac--;
      } else {
         aa = -1;
      }

      if (ab != aa) {
         Y |= 3;
      }

      int var0;
      if ((var0 = b_c.m * 212 / 100) < 0) {
         var0 = 0;
      }

      if (var0 > 212) {
         var0 = 212;
      }

      if (ad != var0) {
         Y |= 131072;
         if (ad >= 0) {
            if ((ae & 1) != 0) {
               ae = 5;
            } else {
               ae = 6;
            }

            af = 0;
            ag = var0;
         }
      }

      if (ae > 0) {
         ae--;
         Y |= 131072;
      }

      int var1;
      if ((var1 = b_c.b_Ai[5] * 212 / 100) < 0) {
         var1 = 0;
      }

      if (var1 > 212) {
         var1 = 212;
      }

      if (ah != var1) {
         Y |= 262144;
         if (ah >= 0 && Math.abs(ah - var1) > 4) {
            if ((ai & 1) != 0) {
               ai = 5;
            } else {
               ai = 6;
            }

            aj = 0;
            ak = var1;
         }
      }

      if (ai > 0) {
         ai--;
         Y |= 262144;
      }

      if (k_z != Actor.b_z) {
         Y |= 524288;
      }

      b(0, 0, 352, 416);
      if (am != 0) {
         if (am == 1) {
            al++;
            if (al >= 4) {
               am = 2;
            }
         }

         if (am == 3) {
            al--;
            if (al <= 0) {
               am = 0;
               Y |= -65536;
            }
         }

         if (al > 0) {
            int var2 = al * 8;
            int var3 = 387 - var2;
            a_Graphics.setColor(0);
            a_Graphics.fillRect(0, 29, 352, var2);
            if (an >= 0) {
               var2 = 352 - var3;
            }

            if (var2 > 0) {
               a_Graphics.fillRect(0, var3, 352, var2);
            }
         }
      } else {
         l_z = true;
      }

      Sprite var9 = a_Aa[1];
      if ((Y & 1) != 0) {
         var9.a(a_Graphics, 1, 60, 0, 0, 0, 0);
         var9.a(a_Graphics, 2, 197, 0, 0, 0, 0);
      }

      for (int var10 = 0; var10 < 3; var10++) {
         int var4 = 0;
         if (Actor.q >= var10) {
            var4 = Actor.c_Ai[var10];
         }

         if ((Y & 1) != 0) {
            m_Ai[var10] = -1;
         }

         if (var4 != m_Ai[var10]) {
            var9.a(a_Graphics, 1, 9 + var10 * 32, 0, 0);
            if (var10 == 0) {
               var9.a(a_Graphics, 0, 0, 0, 0);
            }

            Sprite var5 = c_Aa[9];
            int var6 = (var10 << 5) + 30;
            boolean var7 = false;
            switch (var4) {
               case 0:
               case 3:
               case 7:
               default:
                  break;
               case 1:
                  var4 = -1;
                  int var8;
                  if ((var8 = h_i % 4) > 2) {
                     var8 = 4 - var8;
                  }

                  c_Aa[15].a(a_Graphics, var8, var6, 17, 0, 0, 0);
                  break;
               case 2:
                  var5.a(a_Graphics, 2, var6, 17, 0, 0, 0);
                  break;
               case 4:
                  var5.a(a_Graphics, 4, var6, 17, 0, 0, 0);
                  break;
               case 5:
                  var5.a(a_Graphics, 8, var6, 17, 0, 0, 0);
                  break;
               case 6:
                  var5.a(a_Graphics, 0, var6, 17, 0, 0, 0);
                  break;
               case 8:
                  var5.a(a_Graphics, 6, var6, 17, 0, 0, 0);
                  break;
               case 9:
                  var5.a(a_Graphics, 3, var6, 17, 0, 0, 0);
                  break;
               case 10:
                  var5.a(a_Graphics, 1, var6, 17, 0, 0, 0);
            }

            m_Ai[var10] = var4;
         }
      }

      if ((Y & 2) != 0) {
         if ((Y & 1) == 0) {
            a_Graphics.setColor(2826511);
            a_Graphics.fillRect(66, 0, 102, 11);
         }

         if (aa >= 0) {
            c_a.c_i = 13;
            c_a.a(a_Graphics, a_String(1, aa), 239, 3, 17);
         }

         ab = aa;
      }

      var9.a(a_Graphics, 0, 60, 0, 0, 0, 0);
      if (h_z) {
         a_Graphics.setFont(Font.getFont(0, 1, 8));
         a_Graphics.setColor(16777215);
         int var11 = Q / 10 / 60;
         int var12 = Q / 10 % 60;
         a_Graphics.drawString("" + var11 + ":" + var12 / 10 + var12 % 10, 348, 30, 24);
      }

      if (an >= 0) {
         if ((Y & 65536) != 0) {
            a_Graphics.setColor(2826511);
            a_Graphics.fillRect(0, 352, 352, 64);
            a_Graphics.setColor(6112796);
            a_Graphics.drawLine(0, 353, 352, 353);
            a_Graphics.setColor(0);
            a_Graphics.drawLine(0, 352, 352, 352);
            c_a.c_i = 0;
            c_a.b(a_Graphics, a_String(3, an), 176, 384, 3);
         }
      } else {
         if ((Y & 65536) != 0) {
            if (l_z) {
               a_Graphics.setColor(0);
               a_Graphics.fillRect(0, 358, 352, 416);
               l_z = false;
            }

            var9.a(a_Graphics, 4, 0, 416, 0, 0, 0);
            var9.a(a_Graphics, 5, 234, 416, 0, 0, 0);
         }

         if ((Y & 131072) != 0) {
            if (var0 > 0) {
               a_Graphics.setColor(12255232);
               a_Graphics.drawLine(78, 397, 78 + var0, 397);
               a_Graphics.drawLine(78, 402, 78 + var0, 402);
               a_Graphics.setColor(16056320);
               a_Graphics.drawLine(78, 398, 78 + var0, 398);
               a_Graphics.drawLine(78, 399, 78 + var0, 399);
               a_Graphics.drawLine(78, 400, 78 + var0, 400);
               a_Graphics.drawLine(78, 401, 78 + var0, 401);
            }

            a_Graphics.setColor(5177344);
            a_Graphics.drawLine(78 + var0, 397, 294, 397);
            a_Graphics.drawLine(78 + var0, 402, 294, 402);
            a_Graphics.setColor(8781824);
            a_Graphics.drawLine(78 + var0, 398, 294, 398);
            a_Graphics.drawLine(78 + var0, 399, 294, 399);
            a_Graphics.drawLine(78 + var0, 400, 294, 400);
            a_Graphics.drawLine(78 + var0, 401, 294, 401);
            if (ae % 2 == 1) {
               a_Graphics.setColor(13421772);
               a_Graphics.drawLine(78 + af, 397, 78 + ag + 4, 397);
               a_Graphics.drawLine(78 + af, 402, 78 + ag + 4, 402);
               a_Graphics.setColor(16777215);
               a_Graphics.drawLine(78 + af, 398, 78 + ag + 4, 398);
               a_Graphics.drawLine(78 + af, 399, 78 + ag + 4, 399);
               a_Graphics.drawLine(78 + af, 400, 78 + ag + 4, 400);
               a_Graphics.drawLine(78 + af, 401, 78 + ag + 4, 401);
            }

            if (var0 > 0) {
               var9.a(a_Graphics, 7, 78 + var0, 397, 0, 0, 0);
            }

            ad = var0;
         }

         if ((Y & 262144) != 0) {
            if (var1 > 0) {
               a_Graphics.setColor(47093);
               a_Graphics.drawLine(78, 406, 78 + var1, 406);
               a_Graphics.drawLine(78, 411, 78 + var1, 411);
               a_Graphics.setColor(36027);
               a_Graphics.drawLine(78, 407, 78 + var1, 407);
               a_Graphics.drawLine(78, 408, 78 + var1, 408);
               a_Graphics.drawLine(78, 409, 78 + var1, 409);
               a_Graphics.drawLine(78, 410, 78 + var1, 410);
            }

            a_Graphics.setColor(18822);
            a_Graphics.drawLine(78 + var1, 406, 294, 406);
            a_Graphics.drawLine(78 + var1, 411, 294, 411);
            a_Graphics.setColor(11087);
            a_Graphics.drawLine(78 + var1, 407, 294, 407);
            a_Graphics.drawLine(78 + var1, 408, 294, 408);
            a_Graphics.drawLine(78 + var1, 409, 294, 409);
            a_Graphics.drawLine(78 + var1, 410, 294, 410);
            if (ai % 2 == 1) {
               a_Graphics.setColor(13421772);
               a_Graphics.drawLine(78 + aj, 406, 78 + ak + 4, 406);
               a_Graphics.drawLine(78 + aj, 411, 78 + ak + 4, 411);
               a_Graphics.setColor(16777215);
               a_Graphics.drawLine(78 + aj, 407, 78 + ak + 4, 407);
               a_Graphics.drawLine(78 + aj, 408, 78 + ak + 4, 408);
               a_Graphics.drawLine(78 + aj, 409, 78 + ak + 4, 409);
               a_Graphics.drawLine(78 + aj, 410, 78 + ak + 4, 410);
            }

            if (var1 > 0) {
               var9.a(a_Graphics, 9, 78 + var1, 406, 0, 0, 0);
            }

            ah = var1;
         }

         if ((Y & 524288) != 0) {
            var9.a(a_Graphics, Actor.b_z ? 10 : 11, 234, 416, 0, 0, 0);
            k_z = Actor.b_z;
         }

         var9.a(a_Graphics, 3, 0, 416, 0, 0, 0);
      }

      Y = 0;
   }

   private static int a(byte[] var0, int var1, short var2) {
      var0[var1++] = (byte)(var2 & 0xFF);
      var0[var1++] = (byte)(var2 >>> 8 & 0xFF);
      return var1;
   }

   private static int a(byte[] var0, int var1, int var2) {
      var0[var1++] = (byte)(var2 & 0xFF);
      var0[var1++] = (byte)(var2 >>> 8 & 0xFF);
      var0[var1++] = (byte)(var2 >>> 16 & 0xFF);
      var0[var1++] = (byte)(var2 >>> 24 & 0xFF);
      return var1;
   }

   // $VF: renamed from: a (byte[], int) short
   private static short a_s(byte[] var0, int var1) {
      return (short)(var0[var1++] & 0xFF | (var0[var1] & 255) << 8);
   }

   // $VF: renamed from: a (byte[], int) int
   private static int a_i(byte[] var0, int var1) {
      return var0[var1++] & 0xFF | (var0[var1++] & 0xFF) << 8 | (var0[var1++] & 0xFF) << 16 | (var0[var1] & 0xFF) << 24;
   }

   private static void a(boolean var0) {
      RecordStore var1 = null;

      try {
         RecordEnumeration var2 = (var1 = RecordStore.openRecordStore(d_String, true)).enumerateRecords(null, null, false);
         if (!var0) {
            if (var2.hasNextElement()) {
               int var9 = var2.nextRecordId();
               byte[] var22 = var1.getRecord(var9);
               int var24 = 0;
               var24++;
               e_z = var22[0] != 0;
               var24++;
               c_z = var22[1] != 0;
               var24++;
               f_z = var22[2] != 0;
               Actor.r = a_s(var22, 3);
               var24 += 2;
               Z = a_s(var22, 5);
               var24 += 2;
               var24++;
               J = var22[7] & 255;
               var24++;
               I = var22[8] & 255;
               var24++;
               M = var22[9] & 255;
               var24++;
               N = var22[10] & 255;
               O = a_s(var22, 11);
               var24 += 2;
               P = a_i(var22, 13);
               var24 += 4;
               S = a_i(var22, 17);
               var24 += 4;
               var24++;
               C = var22[21] & 255;
               var24++;
               z_i = var22[22] & 255;
               var24++;
               A = var22[23] & 255;

               for (int var6 = 0; var6 < 10; var6++) {
                  i_Ai[var6] = a_i(var22, var24);
                  var24 += 4;
               }
            }
         } else {
            byte[] var3 = new byte[65];
            int var4 = 0;
            var3[0] = e_z ? (byte)1 : (byte)0;
            var3[1] = c_z ? (byte)1 : (byte)0;
            var3[2] = f_z ? (byte)1 : (byte)0;
            var4 = a(var3, 3, (short)Actor.r);
            var4 = a(var3, var4, (short)Z);
            var3[var4++] = (byte)J;
            var3[var4++] = (byte)I;
            var3[var4++] = (byte)M;
            var3[var4++] = (byte)N;
            var4 = a(var3, var4, (short)O);
            var4 = a(var3, var4, P);
            var4 = a(var3, var4, S);
            var3[var4++] = (byte)C;
            var3[var4++] = (byte)z_i;
            var3[var4++] = (byte)A;

            for (int var5 = 0; var5 < 10; var5++) {
               var4 = a(var3, var4, i_Ai[var5]);
            }

            if (var2.hasNextElement()) {
               int var23 = var2.nextRecordId();
               var1.setRecord(var23, var3, 0, var3.length);
            } else {
               var1.addRecord(var3, 0, var3.length);
            }
         }

         var2.destroy();
      } catch (Exception var8) {
      }

      if (I < 1) {
         I = 1;
      }

      if (I > 15) {
         I = 15;
      }

      if (z_i < 1) {
         z_i = 1;
      }

      if (z_i > 10) {
         z_i = 10;
      }

      try {
         if (var1 != null) {
            var1.closeRecordStore();
         }
      } catch (Exception var7) {
      }

      System.gc();
   }

   public static final void a(Actor var0) {
      if (n_z) {
         var0.j = aG++;

         for (int var1 = 0; var1 < aI; var1++) {
            if (var0.j == p_Ai[var1]) {
               return;
            }
         }
      } else {
         var0.j = -1;
      }

      if (var0.e_i == -1) {
         if (ao < 48) {
            a_Ac[ao] = var0;
            ao++;
            return;
         }
      } else if (var0.e_i == 0) {
         if (ap < 48) {
            b_Ac[ap] = var0;
            ap++;
            return;
         }
      } else if (var0.e_i == 3) {
         if (ar < 128) {
            d_Ac[ar] = var0;
            ar++;
            return;
         }
      } else if (aq < 128) {
         c_Ac[aq] = var0;
         aq++;
         if (var0.f == 458754) {
            e_Ac[as] = var0;
            as++;
         }

         if (var0.f == 196621) {
            at++;
         }

         if (var0.f == 10) {
            f_Ac[au] = var0;
            au++;
         }
      }
   }

   public static final void b(Actor var0) {
      if (var0 != null) {
         if (var0.j != -1 && aH < o_Ai.length) {
            o_Ai[aH++] = var0.j;
         }

         if (var0.e_i == -1) {
            ao = a(var0, a_Ac, ao);
         } else if (var0.e_i == 0) {
            ap = a(var0, b_Ac, ap);
         } else if (var0.e_i == 3) {
            ar = a(var0, d_Ac, ar);
         } else {
            if (var0.f == 458754) {
               for (int var1 = 0; var1 < as; var1++) {
                  if (e_Ac[var1] == var0) {
                     e_Ac[var1] = e_Ac[as - 1];
                     e_Ac[as - 1] = null;
                     as--;
                     break;
                  }
               }
            }

            if (var0.f == 196621) {
               at--;
            }

            if (var0.f == 10) {
               for (int var2 = 0; var2 < au; var2++) {
                  if (f_Ac[var2] == var0) {
                     f_Ac[var2] = f_Ac[au - 1];
                     f_Ac[au - 1] = null;
                     au--;
                     break;
                  }
               }
            }

            aq = a(var0, c_Ac, aq);
         }
      }
   }

   public static final int a(Actor var0, Actor[] var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         if (var1[var3] == var0) {
            var1[var3] = null;

            for (int var4 = var3 + 1; var4 < var2; var4++) {
               var1[var4 - 1] = var1[var4];
            }

            var1[--var2] = null;
            var3--;
         }
      }

      return var2;
   }

   private static void ad() {
      a_c.a_i = 0;
      a_c.b_i = 0;
      be = 0;
      bf = 0;
      c_As = null;
      b_Ab = null;
      d_As = null;
      c_Ab = null;
      e_As = null;
      d_Ab = null;
      f_As = null;
      e_Ab = null;
      n_Ai = null;
      a_AAs = (short[][])null;
      a_AImage = null;
      g_Ab = null;
      f_Ab = null;
      Pack.a_z(3);
      az = -1;
      if (h_z || aB != A) {
         k();
      }

      System.gc();
      ae();
   }

   private static void ae() {
      for (int var0 = 0; var0 < 48; var0++) {
         a_Ac[var0] = null;
      }

      ao = 0;

      for (int var1 = 0; var1 < 48; var1++) {
         b_Ac[var1] = null;
      }

      ap = 0;

      for (int var2 = 0; var2 < 128; var2++) {
         c_Ac[var2] = null;
      }

      aq = 0;

      for (int var3 = 0; var3 < 128; var3++) {
         d_Ac[var3] = null;
      }

      ar = 0;

      for (int var4 = 0; var4 < 128; var4++) {
         e_Ac[var4] = null;
      }

      as = 0;
      at = 0;

      for (int var5 = 0; var5 < 128; var5++) {
         f_Ac[var5] = null;
      }

      au = 0;
      af();
   }

   private static void af() {
      d_i = 0;
      e_i = 1;
      c_c = null;
      al = 0;
      am = 0;
      Y = -1;
      q_z = true;
      g_z = false;
      o_z = false;
      ac = 0;
      aa = -1;
      aX = -1;
      an = -1;
      p_z = false;
      System.gc();
   }

   private static void m(int var0) {
      az = var0;
      System.gc();
      a("/l0a", true);
      b_Ab = a(12 + var0, false);
      c_Ab = a(36 + var0, false);
      d_Ab = a(60 + var0, false);
      byte[] var1 = a(0 + var0, false);
      byte[] var2 = a(24 + var0, false);
      byte[] var3 = a(48 + var0, false);
      u();
      System.gc();
      av = var2[0] & 255;
      aw = var2[1] & 255;
      ax = av * aw;
      b_Ab = a_Ab(b_Ab, ax);
      c_Ab = a_Ab(c_Ab, ax);
      d_Ab = a_Ab(d_Ab, ax);
      System.gc();
      a("/l0b", true);
      g_Ab = a(12 + var0, false);
      f_Ab = a(0 + var0, false);
      Pack.a(3, a(24 + var0, false), a(36 + var0, false));
      u();
      System.gc();

      try {
         av = var2[0] & 255;
         aw = var2[1] & 255;
         ax = av * aw;
         int var4;
         c_As = new short[var4 = var1[2] & 0xFF];
         int var5 = 0;
         int var6 = 3;

         while (var5 < var4) {
            c_As[var5] = (short)((var1[var6++] & 255) + ((var1[var6++] & 255) << 8));
            var5++;
         }

         System.gc();
         d_As = new short[var5 = var2[2] & 0xFF];
         var6 = 0;
         int var7 = 3;

         while (var6 < var5) {
            d_As[var6] = (short)((var2[var7++] & 255) + ((var2[var7++] & 255) << 8));
            var6++;
         }

         System.gc();
         e_As = new short[var6 = var3[2] & 0xFF];
         var7 = 0;
         int var8 = 3;

         while (var7 < var6) {
            e_As[var7] = (short)((var3[var8++] & 255) + ((var3[var8++] & 255) << 8));
            var7++;
         }

         System.gc();
      } catch (Exception var9) {
      }

      a_c.a_i = 0;
      a_c.b_i = 0;
      j_i++;
      b_Aa = new Sprite[3];
      System.gc();
      ah();
      ai();
      System.gc();
      am();
      ak();
      ag();
      aj();
   }

   // $VF: renamed from: a (byte[], int) byte[]
   private static byte[] a_Ab(byte[] var0, int var1) {
      byte[] var2 = new byte[var1];
      int var3 = var0.length;
      int var4 = 0;
      int var5 = 0;

      while (var4 < var3) {
         int var6;
         if (((var6 = var0[var4++] & 255) & 128) != 0) {
            var6 &= 127;

            while (var6-- > 0) {
               var2[var5++] = var0[var4++];
            }
         } else {
            var6 &= 127;
            byte var7 = var0[var4++];

            while (var6-- > 0) {
               var2[var5++] = var7;
            }
         }
      }

      return var2;
   }

   private static void ag() {
      try {
         a("/s1sk", true);
         b_Aa[0] = new Sprite();
         b_Aa[0].a(a(0, false), 0);
         u();
      } catch (Exception var1) {
      }
   }

   private static void ah() {
      try {
         a("/s1bk", true);
         b_Aa[1] = new Sprite();
         b_Aa[1].a(a(0, false), 0);
         u();
      } catch (Exception var1) {
      }
   }

   private static void ai() {
      try {
         a("/s1lm", true);
         b_Aa[2] = new Sprite();
         b_Aa[2].a(a(0, false), 0);
         u();
      } catch (Exception var1) {
      }
   }

   private static void aj() {
      try {
         a_AImage = new Image[c_As.length];
         if (az == 11) {
            b_Aa[0].c_i = 1;
         } else {
            b_Aa[0].c_i = 0;
         }

         for (int var0 = 0; var0 < c_As.length; var0++) {
            if (c_As[var0] >= 0) {
               a_AImage[var0] = Image.createImage(20, 20);
               b_Aa[0].a(a_AImage[var0].getGraphics(), c_As[var0], 0, 0, 0);
               System.gc();
            }
         }
      } catch (Exception var1) {
      }

      b_Aa[0] = null;
      System.gc();
   }

   private static void ak() {
      short[] var0 = new short[ax];
      short[] var1 = new short[ax];
      short[] var2 = new short[ax];
      int var3 = 0;

      for (int var4 = 0; var4 < aw; var4++) {
         for (int var5 = 0; var5 < av; var5++) {
            int var6 = var5 + var4 * av;
            short var7 = d_As[c_Ab[var6] & 0xFF];
            short var8 = e_As[d_Ab[var6] & 0xFF];
            int var9 = -1;

            for (int var10 = 0; var10 < var3; var10++) {
               if (var0[var10] == var7 && var1[var10] == var8) {
                  var9 = var10;
                  break;
               }
            }

            if (var9 < 0) {
               var9 = var3++;
               var0[var9] = var7;
               var1[var9] = var8;
            }

            var2[var9]++;
         }
      }

      System.gc();

      for (int var14 = 0; var14 < var3; var14++) {
         int var15 = var14;

         for (int var21 = var14; var21 < var3; var21++) {
            if (var2[var21] > var2[var15]) {
               var15 = var21;
            }
         }

         if (var15 != var14) {
            short var22 = var2[var14];
            var2[var14] = var2[var15];
            var2[var15] = var22;
            var22 = var0[var14];
            var0[var14] = var0[var15];
            var0[var15] = var22;
            var22 = var1[var14];
            var1[var14] = var1[var15];
            var1[var15] = var22;
         }
      }

      System.gc();
      ay = var3;

      for (int var16 = 0; var16 < var3; var16++) {
         if (var16 >= 256) {
            ay = var16;
            break;
         }
      }

      try {
         System.gc();
         n_Ai = new int[var3];

         for (int var17 = 0; var17 < var3; var17++) {
            n_Ai[var17] = var0[var17] | var1[var17] << 16;
         }

         System.gc();

         for (int var18 = 0; var18 < ay; var18++) {
            int var25 = var18;

            for (int var28 = var18; var28 < ay; var28++) {
               if (n_Ai[var28] < n_Ai[var25]) {
                  var25 = var28;
               }
            }

            if (var25 != var18) {
               int var29 = n_Ai[var18];
               n_Ai[var18] = n_Ai[var25];
               n_Ai[var25] = var29;
            }
         }

         a_AAs = new short[var3][];
      } catch (Exception var13) {
      }

      try {
         f_As = new short[ax];
         e_Ab = new byte[var3];
         System.gc();

         for (int var19 = 0; var19 < ax; var19++) {
            short var26 = d_As[c_Ab[var19] & 0xFF];
            short var30 = e_As[d_Ab[var19] & 0xFF];
            int var32 = var26 | var30 << 16;
            int var33 = -1;

            for (int var34 = 0; var34 < var3; var34++) {
               if (n_Ai[var34] == var32) {
                  var33 = var34;
                  if (var26 >= 0) {
                     e_Ab[var34] = a_Ab[var26];
                  }
                  break;
               }
            }

            f_As[var19] = (short)var33;
         }

         c_Ab = null;
         d_Ab = null;
         d_As = null;
         e_As = null;
         System.gc();
      } catch (Exception var12) {
      }

      try {
         for (int var20 = 0; var20 < ay; var20++) {
            short var27 = (short)(n_Ai[var20] & 65535);
            short var31 = (short)(n_Ai[var20] >> 16);
            if (var27 < 0) {
               a_AAs[var20] = null;
            } else {
               if (var31 < 0) {
                  var31 = 0;
               }

               a_AAs[var20] = a_As(var27, var31);
            }

            System.gc();
         }

         n_Ai = null;
      } catch (Exception var11) {
      }

      b_Aa[1] = null;
      b_Aa[2] = null;
      System.gc();
   }

   // $VF: renamed from: a (int, int) int
   public static final int a_i(int var0, int var1) {
      if (var0 >= 0 && var0 < av && var1 >= 0 && var1 < aw) {
         short var2;
         return (var2 = f_As[var0 + var1 * av]) < 0 ? 0 : e_Ab[var2];
      } else {
         return -1;
      }
   }

   public static final void k() {
      aD = -1;
      aE = -1;
      m_z = false;
      aF = 0;
      b_AAi = (int[][])null;
      aH = 0;
      aA = 0;
      aI = 0;
   }

   public static final void l() {
      aB = A;
      aA = 0;
      b_AAi = new int[128][];
      System.gc();

      for (int var0 = 0; var0 < aq; var0++) {
         if (c_Ac[var0].f != 458754 && c_Ac[var0].f != 10 && c_Ac[var0].f != 262145 && c_Ac[var0].f != 196622) {
            b_AAi[aA] = c_Ac[var0].b_Ai();
            aA++;
         }
      }

      for (int var1 = 0; var1 < aH; var1++) {
         p_Ai[var1] = o_Ai[var1];
      }

      aI = aH;
      aC = h_i;
   }

   public static final void m() {
      if (aB == A) {
         for (int var0 = 0; var0 < aI; var0++) {
            o_Ai[var0] = p_Ai[var0];
         }

         aH = aI;

         for (int var2 = 0; var2 < aq; var2++) {
            for (int var1 = 0; var1 < aA; var1++) {
               if (b_AAi[var1][0] == c_Ac[var2].j) {
                  c_Ac[var2].a(b_AAi[var1]);
               }
            }
         }

         h_i = aC;
      }
   }

   public static final void a(int var0, int var1, boolean var2, int var3) {
      aD = var0 << 8;
      aE = var1 << 8;
      m_z = var2;
      aF = var3;
      l();
   }

   public static final void n() {
      aG = 0;
      n_z = true;
      int var5 = 0;
      int[] var6 = new int[17];
      int[] var7 = new int[14];
      byte[] var8 = f_Ab;
      aJ = 0;
      int var9 = 0;

      while (var5 < var8.length) {
         for (int var3 = 0; var3 < 17; var3++) {
            var6[var3] = 0;
         }

         int var4 = var8[var5++] & 255;

         for (int var12 = 0; var12 < var4; var12++) {
            var6[var12] = (short)((var8[var5++] & 255) + ((var8[var5++] & 255) << 8));
         }

         int var0 = var6[0];
         int var1 = (var6[1] << 2) / 5;
         int var2 = (var6[2] << 2) / 5;

         for (int var13 = 0; var13 < 14; var13++) {
            var7[var13] = var6[var13 + 3];
         }

         int var10 = -1;
         byte var11 = -1;
         if (h_z) {
            if (var9 < J && var0 != 17) {
               continue;
            }

            if (var9 > J) {
               break;
            }
         }

         switch (var0) {
            case 0:
               aJ = 1;
               if (aD == -1 && aE == -1) {
                  aD = var1 << 8;
                  aE = var2 << 8;
                  m_z = var7[0] != 0;
               }

               a(b_c);
               b_c.a(aD, aE, m_z);
               s();
               a_c.a_i = be;
               a_c.b_i = bf;
               q_z = true;
               break;
            case 1:
               var10 = 458754;
               var11 = 0;
            case 2:
            case 3:
            default:
               break;
            case 4:
               var10 = 5;
               var11 = -1;
               break;
            case 5:
               var10 = 131079;
               var11 = 3;
               break;
            case 6:
               var10 = 6;
               var11 = 4;
               break;
            case 7:
               var10 = 131080;
               var11 = 5;
               break;
            case 8:
               var10 = 9;
               var11 = 11;
               break;
            case 9:
               var10 = 10;
               var11 = 10;
               break;
            case 10:
               var10 = 11;
               var11 = -1;
               break;
            case 11:
               var10 = 524304;
               var11 = -1;
               break;
            case 12:
               var10 = 524305;
               var11 = -1;
               break;
            case 13:
               var10 = 524306;
               var11 = 9;
               break;
            case 14:
               var10 = 19;
               var11 = 9;
               break;
            case 15:
               var10 = 196621;
               var11 = 17;
               break;
            case 16:
               var10 = 15;
               var11 = 16;
               break;
            case 17:
               var9 = var7[0];
         }

         if (var10 >= 0) {
            new Actor(var10, var11, var1, var2, var7);
         }
      }

      n_z = false;
      m();
      if (aF != 0) {
         b_v(aF, 1);
      }

      System.gc();
   }

   public static final void d(int var0) {
      o_z = true;
      aK = 19;
      aL = 0;
      aM = 1;

      for (aN = (g_Ab[aM] & 255) + ((g_Ab[aM + 1] & 255) << 8); aL < var0; aN = (g_Ab[aM] & 255) + ((g_Ab[aM + 1] & 255) << 8)) {
         aL++;
         aM = aM + 2 + aN;
      }

      aM += 2;
      aN = aN + aM;
      aO = aM;
      aP = 0;
      aQ = 0;
      b_c.g |= 536870912;
      aR = a_c.a_i & -256;
      aS = a_c.b_i & -256;
      aT = 0;
      aU = 0;
      aV = 0;
      g_Ac = new Actor[16];
      q_Ai = new int[32];
      Y = -1;
      if (var0 == 0 && (az == 0 || az == 2 || az == 8)) {
         aK = 9;
         p();
         aK = 8;
         p();
      }
   }

   public static final void o() {
      if (o_z) {
         o_z = false;
         aX = -1;
         Actor.q = -1;
         b_c.g |= Integer.MIN_VALUE;
         b_c.g &= -536870913;
         b_c.g &= -8388609;
         b_c.g &= -524289;
         b_c.k = 1;
         if ((b_c.g & 262144) != 0) {
            b_c.a_v(47);
         } else {
            b_c.a_v(0);
         }

         for (int var0 = 0; var0 < as; var0++) {
            e_Ac[var0].g &= -8388609;
         }

         if (g_Ac != null && g_Ac[0] != null) {
            if ((g_Ac[0].g & 1) != 0) {
               b_c.g |= 1;
            } else {
               b_c.g &= -2;
            }

            b_c.a_i = g_Ac[0].a_i;
            b_c.b_i = g_Ac[0].b_i - 2048;
            int var1 = g_Ac[0].n;
            if (g_Ac[0].n == 63 || var1 == 107 || var1 == 65) {
               b_c.g |= 524288;
               b_c.k = 27;
               b_c.l = 63;
               b_c.b_Ai[7] = -1;
               b_c.b_Ai[6] = -1;
               b_c.b_Ai[11] = -1;
               b_c.b_Ai[12] = -1;
               b_c.a_v(b_c.l);
            }
         }

         g_Ac = null;
         q_Ai = null;
      }
   }

   public static final void p() {
      if (aK == 9) {
         b_c.g &= Integer.MAX_VALUE;
         b_c.g |= 8388608;

         for (int var0 = 0; var0 < as; var0++) {
            e_Ac[var0].g |= 8388608;
         }

         for (int var8 = 0; var8 < aq; var8++) {
            if (c_Ac[var8].f == 10) {
               c_Ac[var8].b_Ai[2] = 0;
               c_Ac[var8].b_Ai[3] = 0;
            }
         }
      }

      if (aK < 9) {
         if (aK == 0 && aW > 0) {
            aW--;
            if (aW == 0) {
               aX = -1;
               f_i |= 2;
            }
         }

         if ((aO != aN || aQ != 0) && ((bs & 65568) == 0 || g_Ac[0] == null)) {
            if (aV > 0) {
               aR = ((aV - 1) * aR + aT) / aV;
               aS = ((aV - 1) * aS + aU) / aV;
               aV--;
            }

            for (int var9 = 0; var9 < 16; var9++) {
               Actor var1;
               if ((var1 = g_Ac[var9]) != null && (var1.g & 536870912) == 0) {
                  if ((var1.g & 134217728) != 0 && var1.a_z()) {
                     var1.a_v();
                     var1.c_i = 0;
                     var1.d_i = 0;
                  }

                  var1.b_v();
               }
            }

            while (aQ <= 0) {
               if (aO >= aN) {
                  return;
               }

               int var10 = aO;
               byte var11 = g_Ab[aO++];
               aP++;
               switch (var11) {
                  case 11:
                     int var24 = ((g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) << 2) / 5;
                     int var34 = ((g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) << 2) / 5;
                     int var38 = g_Ab[aO++] & 255;
                     aT = -(var24 << 8);
                     aU = -(var34 << 8);
                     if (var38 == 0) {
                        aR = aT;
                        aS = aU;
                     }

                     aV = var38;
                  case 12:
                  case 13:
                  case 14:
                  case 15:
                  case 16:
                  case 17:
                  case 18:
                  case 19:
                  case 20:
                  case 28:
                  case 31:
                  case 32:
                  case 34:
                  case 35:
                  case 36:
                  case 37:
                  case 38:
                  case 39:
                  case 40:
                  case 44:
                  case 45:
                  default:
                     break;
                  case 21:
                     int var23 = g_Ab[aO++] & 255;
                     int var33 = g_Ab[aO++] & 255;
                     int var37 = g_Ab[aO++] & 255;
                     int var5 = ((g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) << 2) / 5;
                     int var6 = ((g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) << 2) / 5;
                     int var7 = g_Ab[aO++] & 255;
                     g_Ac[var23] = new Actor(var33, var37, var5, var6, var7);
                     if (var37 == 0) {
                        g_Ac[var23].g |= 67108864;
                     }
                     break;
                  case 22:
                     int var22 = g_Ab[aO++] & 255;
                     g_Ac[var22] = null;
                     break;
                  case 23:
                     int var21 = g_Ab[aO++] & 255;
                     int var32 = (g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) + ((g_Ab[aO++] & 255) << 16) + ((g_Ab[aO++] & 255) << 24);
                     g_Ac[var21].g |= var32;
                     break;
                  case 24:
                     int var20 = g_Ab[aO++] & 255;
                     int var31 = (g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) + ((g_Ab[aO++] & 255) << 16) + ((g_Ab[aO++] & 255) << 24);
                     g_Ac[var20].g &= ~var31;
                     break;
                  case 25:
                     int var19 = g_Ab[aO++] & 255;
                     int var30;
                     if ((var30 = g_Ab[aO++] & 255) == 255) {
                        var30 = -1;
                     }

                     int var36;
                     if ((var36 = g_Ab[aO++] & 255) == 255) {
                        var36 = -1;
                     }

                     if (var30 < 0 && var36 < 0) {
                        g_Ac[var19].p = 0;
                     } else {
                        g_Ac[var19].n = var30;
                        g_Ac[var19].o = var36;
                        g_Ac[var19].p = -1;
                     }
                     break;
                  case 26:
                     int var18 = g_Ab[aO++] & 255;
                     int var29 = g_Ab[aO++] & 255;
                     g_Ac[var18].a_v(var29);
                     break;
                  case 27:
                     int var17 = g_Ab[aO++] & 255;
                     int var28 = g_Ab[aO++] & 255;
                     int var35 = g_Ab[aO++] & 255;
                     g_Ac[var17].a_v(var28 + q_Ai[var35]);
                     break;
                  case 29:
                     int var16 = g_Ab[aO++] & 255;
                     g_Ac[var16].a_v();
                     break;
                  case 30:
                     int var15 = g_Ab[aO++] & 255;
                     int var27 = ((g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) << 2) / 5;
                     int var4 = ((g_Ab[aO++] & 255) + ((g_Ab[aO++] & 255) << 8) << 2) / 5;
                     g_Ac[var15].a_i = var27 << 8;
                     g_Ac[var15].b_i = var4 << 8;
                     break;
                  case 33:
                     int var14 = g_Ab[aO++] & 255;
                     int var26 = g_Ab[aO++] & 255;
                     g_Ac[var14].l = var26;
                     break;
                  case 41:
                     int var13 = g_Ab[aO++] & 255;
                     if (!g_Ac[var13].a_z()) {
                        aO = var10;
                        aP--;
                        return;
                     }
                     break;
                  case 42:
                     aQ = g_Ab[aO++] & 255;
                     break;
                  case 43:
                     int var12 = g_Ab[aO++] & 255;
                     int var25 = g_Ab[aO++] & 255;
                     b_v(var12, var25);
                     break;
                  case 46:
                     int var2 = g_Ab[aO++] & 255;
                     int var3 = g_Ab[aO++] & 255;
                     q_Ai[var2] = var3;
               }

               if (aO == aN) {
                  return;
               }
            }

            aQ--;
         } else {
            o();
            if ((A == 1 && aL == 0 || A == 3 && aL == 0 || A == 4 && aL == 2 || A == 9 && aL == 0) && az != 11) {
               b_v(255, 0);
            }
         }
      }
   }

   public static final void q() {
      if (aK < 9) {
         int var0 = 0;

         try {
            for (var0 = 15; var0 >= 0; var0--) {
               if (g_Ac[var0] != null) {
                  g_Ac[var0].a(a_Graphics);
               }
            }
         } catch (Exception var2) {
            System.out.println("_aSprInstances[i]._type " + g_Ac[var0].f);
            var2.printStackTrace();
         }
      }
   }

   public static final void r() {
      b(0, 0, 352, 416);
      int var0 = 16;
      int var1 = 72;
      if (aK > 0) {
         aK -= 2;
         if (aK < 0) {
            aK = 0;
         }

         int var2 = (aK >= 9 ? 20 - aK : aK + 2) * 8;
         if (aK >= 9) {
            var0 = var2;
            var1 = var2;
         } else {
            if (var2 > 16) {
               var0 = var2;
            }

            if (var2 > 72) {
               var1 = var2;
            }
         }

         f_i |= 1;
         f_i |= 2;
      }

      if ((f_i & 1) != 0) {
         f_i &= -2;
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 0, 352, 29 + var0);
         a_Graphics.setColor(-3407872);
         a_Graphics.drawLine(0, 28 + var0, 352, 28 + var0);
         a_Graphics.setColor(-8978432);
         a_Graphics.fillRect(0, 26 + var0, 352, 2);
      }

      if ((f_i & 2) != 0) {
         f_i &= -3;
         a_Graphics.setColor(0);
         a_Graphics.fillRect(0, 387 - var1, 352, var1 + 29);
         a_Graphics.setColor(-3407872);
         a_Graphics.drawLine(0, 387 - var1, 352, 387 - var1);
         a_Graphics.setColor(-8978432);
         a_Graphics.fillRect(0, 388 - var1, 352, 2);
         if (aX != -1) {
            c_a.c_i = 0;
            c_a.c_i = 2;
            c_a.b(a_Graphics, a_String(3, aX), 176, 359, 3);
         }
      }

      if (g_Ac != null && g_Ac[0] != null) {
         a(a_Graphics, 38, 35);
      }
   }

   // $VF: renamed from: b (int, int) void
   public static final void b_v(int var0, int var1) {
      if (var0 == 1) {
         f_i |= 2;
      } else if (var0 == 2) {
         aW = var1;
      } else if (var0 == 3) {
         aX = var1;
         f_i |= 2;
      } else if (var0 >= 100 && var0 <= 199) {
         for (int var2 = 0; var2 < aq; var2++) {
            if (c_Ac[var2].h == var0) {
               c_Ac[var2].c_v(var1);
            }
         }

         for (int var3 = 0; var3 < ar; var3++) {
            if (d_Ac[var3].h == var0) {
               d_Ac[var3].c_v(var1);
            }
         }
      } else if (var0 == 241) {
         b_c.m -= var1;
         if (b_c.m < 0) {
            b_c.m = 0;
         }
      } else if (var0 == 242) {
         b_c.m += var1;
         if (b_c.m > 100) {
            b_c.m = 100;
         }
      } else if (var0 == 243) {
         b_c.b_Ai[5] = b_c.b_Ai[5] - var1;
         if (b_c.b_Ai[5] < 0) {
            b_c.b_Ai[5] = 0;
         }
      } else if (var0 == 244) {
         b_c.b_Ai[5] = b_c.b_Ai[5] + var1;
         if (b_c.b_Ai[5] > 100) {
            b_c.b_Ai[5] = 100;
         }
      } else if (var0 == 250) {
         a_v(var1);
      } else if (var0 == 251) {
         d(var1);
      } else if (var0 == 255) {
         l(var1);
      } else if (var0 == 254) {
         p_z = var1 == 1;
      }

      if (var0 >= 400 && var0 <= 450) {
         d(var0 - 400);
      }

      if (var0 == 500) {
         l(0);
      }
   }

   private static void al() {
      try {
         if (!Actor.a_z) {
            h_i++;
         }

         if (o_z) {
            p();
         } else {
            b_c.g &= -1048577;
            b_c.b_Ai[0] = 0;

            for (int var0 = 0; var0 < as; var0++) {
               e_Ac[var0].b_Ai[0] = 0;
            }

            for (int var2 = 0; var2 < aq; var2++) {
               if ((c_Ac[var2].g & 1073741824) != 0 || c_Ac[var2].a_z(1)) {
                  c_Ac[var2].d_v();
               }
            }
         }
      } catch (Exception var1) {
      }
   }

   public static final void s() {
      if (p_z) {
         if (Math.abs(be + aY) > 1024) {
            if (be < -aY) {
               be += 1024;
            } else {
               be -= 1024;
            }
         } else {
            be = -aY;
         }

         if (Math.abs(bf + aZ) > 1024) {
            if (bf < -aZ) {
               bf += 1024;
            } else {
               bf -= 1024;
            }
         } else {
            bf = -aZ;
         }
      } else {
         Actor var0 = b_c;
         if (c_c != null) {
            var0 = c_c;
         }

         if (c_c == null && ((var0.g & 524288) == 0 || Actor.d_c == null || Actor.e_c == null)) {
            be = -var0.a_i + ((var0.g & 1) == 0 ? 23808 : 47872);
         } else {
            be = -var0.a_i + 35840;
         }

         bf = -var0.b_i + 48640;
         if (c_c == null && (var0.g & 131072) != 0) {
            bf -= 8192;
         }

         if (!p_z && b_c.m <= 0) {
            be = -var0.a_i + 35840;
            bf -= 12288;
         }

         if ((bs & 4112) != 0) {
            ba++;
         } else {
            ba = 0;
         }

         if ((bs & 8256) != 0) {
            bb++;
         } else {
            bb = 0;
         }

         if ((bs & 1028) != 0) {
            bc++;
         } else {
            bc = 0;
         }

         if ((bs & 2304) != 0) {
            bd++;
         } else {
            bd = 0;
         }

         be = be + (ba < 6 ? 12288 * ba / 6 : 12288);
         be = be - (bb < 6 ? 12288 * bb / 6 : 12288);
         bf = bf + (bc < 6 ? 4096 * bc / 6 : 4096);
         bf = bf - (bd < 6 ? 12288 * bd / 6 : 12288);
      }
   }

   public static final void c(int var0, int var1) {
      boolean var2 = q_z;
      if (!q_z) {
         int var3;
         if ((var3 = var0 - bi * 16) < 0) {
            int var4;
            if ((var4 = (-var3 + 15) / 16) >= 19) {
               var2 = true;
            } else {
               bi -= var4;
               bk -= var4;
               if (bk < 0) {
                  bk += 19;
               }

               a(bi, bj, var4, 21);
            }
         } else if (var3 > 23) {
            int var6;
            if ((var6 = (var3 - 1) / 16) >= 19) {
               var2 = true;
            } else {
               bi += var6;
               bk += var6;
               if (bk >= 19) {
                  bk -= 19;
               }

               a(bi + 19 - var6, bj, var6, 21);
            }
         }
      }

      if (!var2) {
         int var5;
         if ((var5 = var1 - bj * 16) < 0) {
            int var7;
            if ((var7 = (-var5 + 15) / 16) >= 21) {
               var2 = true;
            } else {
               bj -= var7;
               bl -= var7;
               if (bl < 0) {
                  bl += 21;
               }

               a(bi, bj, 19, var7);
            }
         } else if (var5 > 50) {
            int var8;
            if ((var8 = (var5 - 33) / 16) >= 21) {
               var2 = true;
            } else {
               bj += var8;
               bl += var8;
               if (bl >= 21) {
                  bl -= 21;
               }

               a(bi, bj + 21 - var8, 19, var8);
            }
         }
      }

      if (var2) {
         bi = var0 / 16;
         bj = var1 / 16;
         bk = 0;
         bl = 0;
         if (bi > av - 19) {
            bk = bi - (av - 19);
            bi = av - 19;
         }

         if (bj > aw - 21) {
            bl = bj - (aw - 21);
            bj = aw - 21;
         }

         a(bi, bj, 19, 21);
      }

      q_z = false;
      bg = var0;
      bh = var1;
   }

   public static final void a(int var0, int var1, int var2, int var3) {
      int var4 = var0 + var2;
      int var5 = var1 + var3;
      if (var0 < bi) {
         var0 = bi;
      }

      if (var4 > bi + 19) {
         var4 = bi + 19;
      }

      if (var1 < bj) {
         var1 = bj;
      }

      if (var5 > bj + 21) {
         var5 = bj + 21;
      }

      if (var0 < var4 && var1 < var5) {
         c(0, 0, 380, 420);
         int var6 = var1 * av;
         int var7 = (var0 + (bk - bi)) % 19 * 20;
         int var8 = (var1 + (bl - bj)) % 21 * 20;
         if (var2 == 1) {
            int var9 = var8;

            for (int var10 = var1; var10 < var5; var10++) {
               if (var9 >= 420) {
                  var9 -= 420;
               }

               b(b_Graphics, var0 + var6, var7, var9);
               var6 += av;
               var9 += 20;
            }
         } else if (var3 == 1) {
            int var14 = var7;

            for (int var16 = var0; var16 < var4; var16++) {
               if (var14 >= 380) {
                  var14 -= 380;
               }

               b(b_Graphics, var16 + var6, var14, var8);
               var14 += 20;
            }
         } else {
            int var15 = var7;

            for (int var17 = var0; var17 < var4; var17++) {
               if (var15 >= 380) {
                  var15 -= 380;
               }

               int var11 = var6;
               int var12 = var8;

               for (int var13 = var1; var13 < var5; var13++) {
                  if (var12 >= 420) {
                     var12 -= 420;
                  }

                  b(b_Graphics, var17 + var11, var15, var12);
                  var11 += av;
                  var12 += 20;
               }

               var15 += 20;
            }
         }
      }
   }

   public static final void t() {
      int var0 = bk * 20;
      int var1 = bl * 20;
      int var2 = bk * 20 + ((bg - bi * 16) * 5 >> 2);
      int var3 = bl * 20 + ((bh - bj * 16) * 5 >> 2);
      if (var2 > 380) {
         var2 -= 380;
      }

      if (var3 > 420) {
         var3 -= 420;
      }

      boolean var4 = var2 < var0 || var2 <= 28;
      boolean var5 = var3 < var1 || var3 <= 62;
      if (var4) {
         if (var5) {
            a(0, 29, 352, 358, 0 - var2, 29 - var3);
         } else {
            int var9 = 420 - var3;
            a(0, 29, 352, var9, 0 - var2, 29 - var3);
            a(0, 29 + var9, 352, 358 - var9, 0 - var2, 29 + var9);
         }
      } else if (var5) {
         int var8 = 380 - var2;
         a(0, 29, var8, 358, 0 - var2, 29 - var3);
         a(0 + var8, 29, 352 - var8, 358, 0 + var8, 29 - var3);
      } else {
         int var6 = 380 - var2;
         int var7 = 420 - var3;
         a(0, 29, var6, var7, 0 - var2, 29 - var3);
         a(0 + var6, 29, 352 - var6, var7, 0 + var6, 29 - var3);
         a(0, 29 + var7, var6, 358 - var7, 0 - var2, 29 + var7);
         a(0 + var6, 29 + var7, 352 - var6, 358 - var7, 0 + var6, 29 + var7);
      }
   }

   public static final void a(int var0, int var1, int var2, int var3, int var4, int var5) {
      if (o_z && aK == 0) {
         if (var1 + var3 < 45) {
            return;
         }

         if (var1 < 45) {
            var3 -= 45 - var1;
            var1 = 45;
         }

         if (var1 > 315) {
            return;
         }

         if (var1 + var3 > 315) {
            var3 = 315 - var1;
         }
      }

      if (an >= 0) {
         if (var1 > 352) {
            return;
         }

         if (var1 + var3 > 352) {
            var3 = 352 - var1;
         }
      }

      b(var0, var1, var2, var3);
      a_Graphics.drawImage(a_Image, var4, var5, 0);
   }

   // $VF: renamed from: b (int, int) int
   private static int b_i(int var0, int var1) {
      if (var1 == 255) {
         return 255;
      }

      int var2;
      return (var2 = (var0 << 8) / (255 - var1)) > 255 ? 255 : var2;
   }

   private static void am() {
      if (b_AAs == null) {
         short[] var0 = b_Aa[1].a_AAs[0];
         short[] var1 = b_Aa[2].a_AAs[0];
         int var2 = var0.length;
         int var3;
         b_AAs = new short[var3 = var1.length][];

         for (int var4 = 0; var4 < var3; var4++) {
            b_AAs[var4] = new short[var2];
         }

         for (int var11 = 0; var11 < var3; var11++) {
            for (int var5 = 0; var5 < var2; var5++) {
               short var6 = var0[var5];
               short var7 = var1[var11];
               int var8 = b_i((var6 & 3840) >> 4, (var7 & 3840) >> 4);
               int var9 = b_i(var6 & 240, var7 & 240);
               int var10 = b_i((var6 & 15) << 4, (var7 & 15) << 4);
               if ((var8 & 8) == 8) {
                  var8 |= 16;
               }

               if ((var9 & 8) == 8) {
                  var9 |= 16;
               }

               if ((var10 & 8) == 8) {
                  var10 |= 16;
               }

               b_AAs[var11][var5] = (short)(var6 & 61440 | (var8 & 240) << 4 | var9 & 240 | (var10 & 240) >> 4);
            }
         }
      }
   }

   // $VF: renamed from: a (int, int) short[]
   private static short[] a_As(int var0, int var1) {
      short[] var2 = new short[528];
      byte[] var3 = b_Aa[1].g_Ab;
      int var4 = b_Aa[1].a_Ai[var0];
      int var5 = 0;

      while (var5 < 400) {
         int var6;
         if ((var6 = var3[var4++] & 255) > 127) {
            byte var7 = var3[var4++];
            var6 -= 128;

            while (var6-- > 0) {
               h_Ab[var5++] = var7;
            }
         } else {
            h_Ab[var5++] = (byte)var6;
         }
      }

      var3 = b_Aa[2].g_Ab;
      var4 = b_Aa[2].a_Ai[var1];

      for (int var12 = 0; var12 < 400; var4++) {
         var2[var12] = b_AAs[var3[var4] >> 4 & 15][h_Ab[var12] & 0xFF];
         var2[++var12] = b_AAs[var3[var4] & 15][h_Ab[var12] & 0xFF];
         var12++;
      }

      if (az == 11) {
         for (int var14 = 0; var14 < 400; var14++) {
            int var16 = (var2[var14] & 3840) >> 8;
            int var17 = (var2[var14] & 240) >> 4;
            int var8 = var2[var14] & 15;
            int var9 = (var16 + var17 + var8) / 3;
            var2[var14] = (short)(var2[var14] & 61440 | var9 << 8);
         }
      }

      return var2;
   }

   private static void b(Graphics var0, int var1, int var2, int var3) {
      if (var1 >= 0 && var1 <= ax) {
         Image var4;
         if (b_Ab != null && (var4 = a_AImage[b_Ab[var1] & 0xFF]) != null) {
            var0.drawImage(var4, var2, var3, 0);
         }

         short var6;
         if ((var6 = f_As[var1]) >= 0 && a_AAs[var6] != null) {
            DirectUtils.getDirectGraphics(var0).drawPixels(a_AAs[var6], true, 0, 20, var2, var3, 20, 20, 0, 4444);
         }
      }
   }

   public static final void e(int var0) {
      bm = var0;
   }

   private static void an() {
      int var0 = -(av * 20 - 352 << 8) * 4 / 5;
      int var1 = -(aw * 20 - 358 << 8) * 4 / 5;
      if (o_z) {
         a_c.a_i = aR;
         a_c.b_i = aS;
      } else {
         if (be > 0) {
            be = 0;
         }

         if (be < var0) {
            be = var0;
         }

         if (bf > 0) {
            bf = 0;
         }

         if (bf < var1) {
            bf = var1;
         }

         a_c.a_i = 3 * a_c.a_i + be >> 2;
         a_c.b_i = 3 * a_c.b_i + bf >> 2;
         if (bm > 0) {
            a_c.b_i = a_c.b_i + (bm % 2 == 0 ? bm << 7 : -(bm << 7));
            bm--;
         }
      }

      a_c.a_i = a_c.a_i * 5 >> 2;
      a_c.a_i &= -256;
      a_c.a_i = (a_c.a_i << 2) / 5;
      a_c.b_i = a_c.b_i * 5 >> 2;
      a_c.b_i &= -256;
      a_c.b_i = (a_c.b_i << 2) / 5;
      if (a_c.a_i > 0) {
         a_c.a_i = 0;
      }

      if (a_c.a_i < var0) {
         a_c.a_i = var0;
      }

      if (a_c.b_i > 0) {
         a_c.b_i = 0;
      }

      if (a_c.b_i < var1) {
         a_c.b_i = var1;
      }

      r_z = a_c.a_i >> 8 != bn || a_c.b_i >> 8 != bo;
      if (r_z) {
         bn = a_c.a_i >> 8;
         bo = a_c.b_i >> 8;
      }

      try {
         if (r_z) {
            for (int var2 = 0; var2 < ao; var2++) {
               a_Ac[var2].c_v();
            }
         }

         if (r_z) {
            for (int var11 = 0; var11 < ap; var11++) {
               b_Ac[var11].c_v();
            }
         }

         for (int var12 = 0; var12 < aq; var12++) {
            c_Ac[var12].c_v();
         }

         if (r_z) {
            for (int var13 = 0; var13 < ar; var13++) {
               d_Ac[var13].c_v();
            }
         }
      } catch (Exception var10) {
      }

      try {
         c(-(a_c.a_i >> 8), -(a_c.b_i >> 8));
         t();
      } catch (Exception var8) {
      }

      try {
         boolean var14 = false;
         byte var3 = 29;
         boolean var4 = false;
         int var5 = 358;
         if (o_z && aK == 0) {
            var3 = 45;
            var5 = 270;
         }

         if (an >= 0 && var3 + var5 > 352) {
            var5 = 352 - var3;
         }

         b(0, var3, 352, var5);

         for (int var6 = 0; var6 < ao; var6++) {
            if (a_Ac[var6].a_z(4)) {
               a_Ac[var6].a(a_Graphics);
            }
         }

         for (int var15 = 0; var15 < ap; var15++) {
            if ((b_Ac[var15].g & -2147483648) != 0 || b_Ac[var15].a_z(4)) {
               b_Ac[var15].a(a_Graphics);
            }
         }

         for (int var16 = 1; var16 <= 2; var16++) {
            for (int var7 = 0; var7 < aq; var7++) {
               if (c_Ac[var7].e_i == var16 && ((c_Ac[var7].g & -2147483648) != 0 || c_Ac[var7].a_z(4))) {
                  c_Ac[var7].a(a_Graphics);
               }
            }
         }

         if (o_z) {
            q();
         }

         for (int var17 = 0; var17 < ar; var17++) {
            if ((d_Ac[var17].g & -2147483648) != 0 || d_Ac[var17].a_z(4)) {
               d_Ac[var17].a(a_Graphics);
            }
         }

         if (!h_z && A == 1) {
            ao();
         }

         if (Actor.a_z) {
            ap();
         }

         if (!h_z && (A == 4 || A == 7)) {
            aq();
         }
      } catch (Exception var9) {
      }
   }

   private static void ao() {
      if (bp == 0) {
         bp = 1;

         for (int var0 = 0; var0 < 32; var0++) {
            r_Ai[var0] = 0 + Math.abs(a_Random.nextInt()) % 704;
            s_Ai[var0] = 29 + Math.abs(a_Random.nextInt()) % 358;
         }
      }

      a_Graphics.setColor(3355511);

      for (int var1 = 0; var1 < 16; var1++) {
         a_Graphics.drawLine(r_Ai[var1], s_Ai[var1], r_Ai[var1] - 2, s_Ai[var1] + 4);
      }

      a_Graphics.setColor(5592473);

      for (int var2 = 0; var2 < 16; var2++) {
         a_Graphics.drawLine(r_Ai[var2] - 2, s_Ai[var2] + 4, r_Ai[var2] - 4, s_Ai[var2] + 8);
      }

      a_Graphics.setColor(2237030);

      for (int var3 = 16; var3 < 32; var3++) {
         a_Graphics.drawLine(r_Ai[var3], s_Ai[var3], r_Ai[var3] - 6, s_Ai[var3] + 12);
      }

      a_Graphics.setColor(4473992);

      for (int var4 = 16; var4 < 32; var4++) {
         a_Graphics.drawLine(r_Ai[var4] - 6, s_Ai[var4] + 12, r_Ai[var4] - 8, s_Ai[var4] + 16);
      }

      a_Graphics.setColor(6710954);

      for (int var5 = 16; var5 < 32; var5++) {
         a_Graphics.drawLine(r_Ai[var5] - 8, s_Ai[var5] + 16, r_Ai[var5] - 10, s_Ai[var5] + 20);
      }

      if (!Actor.a_z) {
         for (int var6 = 0; var6 < 32; var6++) {
            r_Ai[var6] = r_Ai[var6] - 10;
            s_Ai[var6] = s_Ai[var6] + 20;
            if (r_Ai[var6] < 0 || s_Ai[var6] > 387) {
               r_Ai[var6] = 0 + Math.abs(a_Random.nextInt()) % 704;
               s_Ai[var6] = 29 + Math.abs(a_Random.nextInt()) % 16 - 16;
            }
         }
      }
   }

   private static void ap() {
      int var0 = 0 + ((a_c.a_i + b_c.a_i >> 8) * 5 >> 2);
      int var1 = 29 + (((a_c.b_i + b_c.b_i >> 8) - 8 - 8) * 5 >> 2);
      if (bq == 0) {
         bq = 1;

         for (int var2 = 0; var2 < 40; var2++) {
            int var3 = Math.abs(a_Random.nextInt()) % 360;
            u_Ai[var2] = 10 * Actor.b_i(var3);
            v_Ai[var2] = 10 * Actor.a_i(var3);
            t_Ai[var2] = Math.abs(a_Random.nextInt()) % 200;
         }
      }

      for (int var9 = 0; var9 < 40; var9++) {
         t_Ai[var9]--;
         if (t_Ai[var9] <= 0) {
            int var11 = Math.abs(a_Random.nextInt()) % 360;
            u_Ai[var9] = 10 * Actor.b_i(var11);
            v_Ai[var9] = 10 * Actor.a_i(var11);
            t_Ai[var9] = 200;
         }
      }

      a_Graphics.setColor(0);

      for (int var10 = 0; var10 < 40; var10++) {
         int var12 = t_Ai[var10];
         int var4 = u_Ai[var10] + var12 * Actor.b_i(var12 * 10) >> 9;
         int var5 = v_Ai[var10] + var12 * Actor.a_i(var12 * 10) >> 9;
         int var6 = t_Ai[var10] + 1;
         int var7 = u_Ai[var10] + var6 * Actor.b_i(var6 * 10) >> 9;
         int var8 = v_Ai[var10] + var6 * Actor.a_i(var6 * 10) >> 9;
         a_Graphics.drawLine(var0 + var4, var1 + var5, var0 + var7, var1 + var8);
      }
   }

   private static void aq() {
      int var0 = 0;
      int var1 = 0;
      if (A == 4) {
         var0 = 800;
         var1 = 110;
      }

      if (A == 7) {
         var0 = 36;
         var1 = 1154;
      }

      var0 = ((var0 + (a_c.a_i >> 8)) * 5 >> 2) + 0;
      var1 = ((var1 + (a_c.b_i >> 8)) * 5 >> 2) + 29;
      if (var0 >= -352 && var0 <= 704 && var1 >= -329 && var1 <= 745) {
         if (br == 0) {
            br = 1;

            for (int var2 = 0; var2 < 40; var2++) {
               int var3 = Math.abs(a_Random.nextInt()) % 360;
               x_Ai[var2] = 2 * Actor.b_i(var3);
               y_Ai[var2] = 2 * Actor.a_i(var3);
               w_Ai[var2] = Math.abs(a_Random.nextInt()) % 20;
            }
         }

         if (!Actor.a_z) {
            for (int var8 = 0; var8 < 40; var8++) {
               w_Ai[var8]--;
               if (w_Ai[var8] <= 0) {
                  int var13 = Math.abs(a_Random.nextInt()) % 360;
                  x_Ai[var8] = 2 * Actor.b_i(var13);
                  y_Ai[var8] = 2 * Actor.a_i(var13);
                  w_Ai[var8] = 20;
               }
            }
         }

         a_Graphics.setColor(0);

         for (int var9 = 0; var9 < 10; var9++) {
            int var14;
            int var4 = (var14 = w_Ai[var9]) * x_Ai[var9] >> 8;
            int var5 = var14 * y_Ai[var9] >> 8;
            a_Graphics.drawLine(var0 + var4, var1 + var5, var0 + var4 + (var4 >> 1), var1 + var5 + (var5 >> 1));
         }

         a_Graphics.setColor(51);

         for (int var10 = 10; var10 < 20; var10++) {
            int var15;
            int var18 = (var15 = w_Ai[var10]) * x_Ai[var10] >> 8;
            int var21 = var15 * y_Ai[var10] >> 8;
            a_Graphics.drawLine(var0 + var18, var1 + var21, var0 + var18 + (var18 >> 1), var1 + var21 + (var21 >> 1));
         }

         a_Graphics.setColor(13421823);

         for (int var11 = 20; var11 < 30; var11++) {
            int var16;
            int var19 = (var16 = 20 - w_Ai[var11]) * x_Ai[var11] >> 8;
            int var22 = var16 * y_Ai[var11] >> 8;
            a_Graphics.drawLine(var0 + var19, var1 + var22, var0 + var19 + (var19 >> 1), var1 + var22 + (var22 >> 1));
         }

         a_Graphics.setColor(16777215);

         for (int var12 = 30; var12 < 40; var12++) {
            int var17;
            int var20 = (var17 = 20 - w_Ai[var12]) * x_Ai[var12] >> 8;
            int var23 = var17 * y_Ai[var12] >> 8;
            a_Graphics.drawLine(var0 + var20, var1 + var23, var0 + var20 + (var20 >> 1), var1 + var23 + (var23 >> 1));
         }
      }
   }

   public static final void f(int var0) {
      bw = var0;
      bs = 0;
      bt = 0;
      bu = 0;
   }

   public final void keyPressed(int var1) {
      if (bw <= 0) {
         bu = a_i(var1);
         if ((bu & 1028) != 0) {
            long var2 = System.currentTimeMillis();
            if (bx == 1 && var2 - c_j < 500L) {
               bx = 2;
               c_j = 0L;
            } else {
               bx = 1;
               c_j = var2;
            }
         }

         if ((bu & 4112) != 0) {
            long var4 = System.currentTimeMillis();
            if (bx == 3 && var4 - c_j < 500L) {
               bx = 4;
               c_j = 0L;
            } else {
               bx = 3;
               c_j = var4;
            }
         }

         if ((bu & 8256) != 0) {
            long var5 = System.currentTimeMillis();
            if (bx == 5 && var5 - c_j < 500L) {
               bx = 6;
               c_j = 0L;
               return;
            }

            bx = 5;
            c_j = var5;
         }
      }
   }

   public final void keyRepeated(int var1) {
      if (bw <= 0) {
         bu = a_i(var1);
      }
   }

   public final void keyReleased(int var1) {
      int var2 = a_i(var1);
      if ((bs & var2) != 0) {
         bu &= ~var2;
      } else {
         bv |= var2;
      }
   }

   // $VF: renamed from: a (int) int
   private static int a_i(int var0) {
      switch (var0) {
         case -7:
            return 65536;
         case -6:
            return 32768;
         case -5:
            return 16384;
         case -4:
            return 8192;
         case -3:
            return 4096;
         case -2:
            return 2048;
         case -1:
            return 1024;
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         default:
            return 0;
         case 10:
            return 1048576;
         case 11:
            return 2097152;
         case 23:
            return 131072;
         case 35:
            return 524288;
         case 42:
            return 262144;
         case 48:
            return 1;
         case 49:
            return 2;
         case 50:
            return 4;
         case 51:
            return 8;
         case 52:
            return 16;
         case 53:
            return 32;
         case 54:
            return 64;
         case 55:
            return 128;
         case 56:
            return 256;
         case 57:
            return 512;
      }
   }

   // $VF: renamed from: a (int, int) java.lang.String
   public static final String a_String(int var0, int var1) {
      return Pack.a(var0, var1);
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4) {
      var0.setClip(var1, var2, var3, var4);
   }

   private static void b(int var0, int var1, int var2, int var3) {
      a_Graphics.setClip(var0, var1, var2, var3);
   }

   private static void c(int var0, int var1, int var2, int var3) {
      b_Graphics.setClip(var0, var1, var2, var3);
   }

   static {
      a_Image = Image.createImage(380, 420);
      b_Graphics = a_Image.getGraphics();
   }
}
