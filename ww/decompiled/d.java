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

public final class d extends FullCanvas implements Runnable {
   public static Random a = new Random();
   public static String a = "x.x.x";
   private static String c = "MIDlet-Version";
   private static String d = "POPWW";
   private static String[] b = new String[]{
      "© 2004 Gameloft.\nAll Rights Reserved.\nGameloft\nand the Gameloft logo\nare trademarks of Gameloft\nin the US\nand/or other countries.\nPOPWW is a registered\ntrademark of Ubisoft\nin the US\nand/or other countries.",
      "Prince Of Persia\nWarrior Within\n\nAlso available on\nPC,\nPS2,\nXbox\nand\nGameCube.",
      "www.princeofpersiagame.com"
   };
   public static int a;
   public static int b;
   public static int c = 0;
   public static boolean a = false;
   public static boolean b = false;
   public static a a;
   public static a b;
   public static a c;
   public static a[] a;
   public static a[] b;
   public static a[] c;
   public static c a;
   public static c b;
   private static int[] z = new int[]{262144, 524288, 2, 8};
   private static int by = 0;
   private static long d = 0L;
   private static boolean s = false;
   public static int d = 0;
   public static int e = 1;
   public static c c = null;
   public static boolean c = true;
   public static int f = -1;
   public static int[][] a = new int[][]{
      {38, 1, 2, 3, 4, 5, 6, 7, 32, 38},
      {1, 9, 8, 32, 31},
      {2, 11, 10, 32, 31},
      {3, 12, 16, 32, 31},
      {5, 18, 19, 20, 32, 31},
      {38, 22, 3, 20, 23, 24, 7, 32, 31},
      {25, 26, 27, 32, 31},
      {28, 29, 30, 32, 38}
   };
   public static boolean d = false;
   public static String b;
   public static int g;
   public static int[] a;
   public static byte[][] a;
   public static boolean e = false;
   public static boolean f = true;
   public static Player[] a;
   public static String[] a = new String[]{"audio/amr", "audio/x-wav", "audio/midi"};
   public static int h;
   public static long a;
   public static boolean g;
   public static Graphics a;
   public static long b = 0L;
   public static int i = -1;
   public static int[] b = new int[]{3355392, 6697728, 13395456, 16737843, 16777215, 16777215, 16777215, 16777215};
   public static int[] c = new int[320];
   public static int j = -1;
   public static int k = 0;
   public static int[] d = new int[8];
   public static int[] e = new int[8];
   public static int[] f = new int[8];
   public static int l = -1;
   public static int m;
   public static int n;
   public static int[] g;
   public static int o;
   public static int p;
   public static int q = 0;
   public static int r = 0;
   public static int s = 1;
   public static int t;
   private static boolean t;
   public static int[] h;
   public static int u;
   public static int v;
   public static int w;
   public static int x;
   public static int y;
   public static int z = 1;
   public static int A = 0;
   public static int B;
   public static int C;
   public static int D;
   public static int E;
   public static int F;
   public static int G;
   public static int H;
   public static int[] i = new int[10];
   public static short[] a = new short[]{110, 1670, 2630, 4040, 5450, 6110, 7070, 8330, 9490, 8750};
   public static short[] b = new short[]{610, 2170, 3130, 4540, 5950, 6610, 7570, 8830, 9990, 9250};
   public static boolean h = false;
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
   public static boolean i = false;
   public static int W = 0;
   public static int X = 0;
   public static final int[] j = new int[]{22, 26, 28, 30, 32, 36, 40};
   public static final int[] k = new int[]{4, 2, 2, 2, 4, 4, 3};
   public static final int[] l = new int[]{0, 1, 3, 0, 1, 2, 0};
   public static boolean j;
   private static String e;
   private static long e;
   private static long f;
   public static int Y = -1;
   public static int[] m = new int[]{0, 0, 0};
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
   public static boolean k = false;
   public static int al = 0;
   public static int am = 0;
   public static int an = -1;
   public static boolean l = false;
   public static c[] a;
   public static int ao;
   public static c[] b;
   public static int ap;
   public static c[] c;
   public static int aq;
   public static c[] d;
   public static int ar;
   public static c[] e;
   public static int as;
   public static int at;
   public static c[] f;
   public static int au;
   public static byte[] a = null;
   public static int av = 0;
   public static int aw = 0;
   public static int ax = 0;
   public static short[] c = null;
   public static byte[] b = null;
   public static short[] d = null;
   public static byte[] c = null;
   public static short[] e = null;
   public static byte[] d = null;
   public static short[] f = null;
   public static byte[] e = null;
   public static int ay;
   public static int[] n;
   public static short[][] a;
   public static Image[] a;
   public static int az = -1;
   public static int[][] b;
   public static int aA;
   public static int aB = -1;
   public static int aC;
   public static int aD = -1;
   public static int aE = -1;
   public static boolean m = false;
   public static int aF = 0;
   public static boolean n;
   public static int aG;
   public static int aH;
   public static int[] o = new int[128];
   public static int aI;
   public static int[] p = new int[128];
   public static int aJ = 0;
   public static byte[] f = null;
   public static byte[] g;
   public static boolean o = false;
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
   public static c[] g;
   public static int[] q;
   public static int aW;
   public static int aX;
   public static boolean p = false;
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
   public static boolean q = false;
   public static Image a = null;
   public static Graphics b = null;
   public static short[][] b;
   public static byte[] h = new byte[528];
   public static int bm = 0;
   public static int bn = -1;
   public static int bo = -1;
   public static boolean r = true;
   public static int[] r = new int[32];
   public static int[] s = new int[32];
   public static int bp = 0;
   public static int[] t = new int[40];
   public static int[] u = new int[40];
   public static int[] v = new int[40];
   public static int bq = 0;
   public static int[] w = new int[40];
   public static int[] x = new int[40];
   public static int[] y = new int[40];
   public static int br = 0;
   public static int bs = 0;
   public static int bt = 0;
   public static int bu = 0;
   public static int bv = 0;
   public static int bw = 0;
   public static int bx = 0;
   public static long c = 0L;

   public d() {
      try {
         Display.getDisplay(cMIDlet.a).setCurrent(this);
         new Thread(this).start();
      } catch (Exception var2) {
         System.out.println("BOOOOOO");
         var2.printStackTrace();
      }
   }

   public final void a() {
      this.repaint();
   }

   public final void b() {
      d();
      Display.getDisplay(cMIDlet.a).setCurrent(null);
   }

   public final void hideNotify() {
      System.gc();
      a = true;
      d();
      f = -1;
      Y = -1;
      switch (a) {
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
            if (d != 0) {
               return;
            } else {
               if (h && K != 1) {
                  return;
               }

               g();
               a = 17;
               e(5, 1);
               return;
            }
         case 17:
            e(5, 1);
      }
   }

   public final void showNotify() {
      System.gc();
      a = false;
      bs = 0;
      bt = 0;
      bu = 0;
   }

   private static boolean a(String var0, boolean var1) {
      u();
      b = var0;

      try {
         System.gc();
         InputStream var2 = "a".getClass().getResourceAsStream(var0);
         System.gc();
         g = var2.read() & 0xFF;
         g = g + ((var2.read() & 0xFF) << 8);
         a = new int[g];

         for (int var3 = 0; var3 < g; var3++) {
            a[var3] = var2.read() & 0xFF;
            a[var3] = a[var3] + ((var2.read() & 0xFF) << 8);
            a[var3] = a[var3] + ((var2.read() & 0xFF) << 16);
            a[var3] = a[var3] + ((var2.read() & 0xFF) << 24);
         }

         if (var1) {
            a = new byte[g][];

            for (int var6 = 0; var6 < g - 1; var6++) {
               int var4;
               if ((var4 = a[var6 + 1] - a[var6]) > 0) {
                  a[var6] = new byte[var4];
                  var2.read(a[var6]);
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
      b = null;
      a = null;
      a = (byte[][])null;
      g = 0;
      System.gc();
   }

   private static void g(int var0) {
      if (var0 >= 0 && var0 < g - 1 && a != null) {
         a[var0] = null;
      }
   }

   private static byte[] a(int var0, boolean var1) {
      if (var0 >= 0 && var0 < g - 1) {
         int var2;
         if ((var2 = a[var0 + 1] - a[var0]) == 0) {
            return null;
         }

         if (a == null) {
            byte[] var6 = null;

            try {
               InputStream var4 = null;
               (var4 = "a".getClass().getResourceAsStream(b)).skip(2 + 4 * g + a[var0]);
               var6 = new byte[var2];
               var4.read(var6);
               var4.close();
            } catch (Exception var5) {
            }

            System.gc();
            return var6;
         } else if (var1) {
            byte[] var3 = new byte[var2];
            System.arraycopy(a, var0, var3, 0, var2);
            return var3;
         } else {
            return a[var0];
         }
      } else {
         System.out.println("_lib_nChunks !!!!  " + g);
         return null;
      }
   }

   public static final void c() {
      a = new Player[23];

      for (int var0 = 0; var0 < 23; var0++) {
         int var1 = var0 >= 15 ? 0 : 2;

         try {
            a[var0] = Manager.createPlayer(new ByteArrayInputStream(a(6 + var0, false)), a[var1]);
            a[var0].realize();
            a[var0].prefetch();
         } catch (Exception var3) {
         }

         System.gc();
      }
   }

   public static final boolean a() {
      if (a != null) {
         for (int var0 = 0; var0 < 23; var0++) {
            try {
               if (a[var0].getState() == 400) {
                  return true;
               }
            } catch (Exception var2) {
            }
         }
      }

      return false;
   }

   public static final void a(int var0) {
      if (var0 != -1) {
         if (e && var0 >= 0) {
            if (var0 >= 8 && var0 != 13) {
               if (a()) {
                  return;
               }
            } else {
               d();
            }

            try {
               if (a[var0].getState() == 100) {
                  a[var0].realize();
               }

               if (a[var0].getState() == 200) {
                  a[var0].prefetch();
               }

               ((VolumeControl)a[var0].getControl("VolumeControl")).setLevel(30);
               a[var0].start();
               a[var0].setMediaTime(0L);
               a[var0].start();
            } catch (Exception var2) {
            }
         }
      }
   }

   public static final void d() {
      if (a != null) {
         for (int var0 = 0; var0 < 23; var0++) {
            try {
               a[var0].stop();
            } catch (Exception var2) {
            }
         }
      }
   }

   private static void v() {
      try {
         a.a[0] = 0;
         c.c = null;
         System.gc();
         Display.getDisplay(cMIDlet.a).numAlphaLevels();
         a("/d1", true);
         System.gc();
         a.h = a(0, false);
         System.gc();
         a = new a();
         a.a(a(1, false), 0);
         b = new a();
         b.a(a(2, false), 0);
         System.gc();
         c = new a();
         c.a(a(3, false), 0);
         c.a();
         c.a(0, 0, -1, -1);
         c.a(8, 0, -1, -1);
         c.a(9, 0, -1, -1);
         System.gc();
         u();
      } catch (Exception var1) {
      }
   }

   public final void e() {
      this.setFullScreenMode(true);
      v();
      long var1 = System.currentTimeMillis();

      for (a = 1; i < 128; var1 = System.currentTimeMillis()) {
         this.x();
         i++;

         do {
            Thread.yield();
         } while (System.currentTimeMillis() - var1 < 20L);
      }

      a = null;
      System.gc();
      a = 2;
      var1 = System.currentTimeMillis();
      t = 0;
      this.x();

      while (System.currentTimeMillis() - var1 < 3500L) {
         Thread.yield();
      }

      var1 = System.currentTimeMillis();
      t = 1;
      this.x();

      while (System.currentTimeMillis() - var1 < 3500L) {
         Thread.yield();
      }

      var1 = System.currentTimeMillis();
      t = 2;
      this.x();

      while (System.currentTimeMillis() - var1 < 2500L) {
         Thread.yield();
      }

      System.currentTimeMillis();
      a = 4;
      this.w();
      a = 6;
      int var3 = e ? 1 : 2;
      e = false;
      e(7, var3);
      f(10);
   }

   private void w() {
      a(false);
      a = cMIDlet.a.getAppProperty(c);
      System.gc();
      j = 0;

      try {
         a("/s0", true);
         a = new a[4];

         for (int var1 = 0; var1 < 4; var1++) {
            if (var1 != 3) {
               a[var1] = new a();
               a[var1].a(a(var1, false), 0);
               g(var1);
               if (var1 == 0) {
                  a[0].a[1] = a.a(4, a[0].a[0]);
                  a[0].b = 2;
                  f = -1;
               }

               if (var1 == 2) {
                  f = -1;
               }

               this.f();
            }
         }

         u();
      } catch (Exception var5) {
      }

      this.f();
      a[1].a(0, 0, 12, -1);
      System.gc();

      try {
         a("/s2", true);
         c = new a[18];

         for (int var6 = 0; var6 < 18; var6++) {
            c[var6] = new a();
            c[var6].a(a(var6, false), 0);
            g(var6);
            this.f();
         }

         byte[][] var7 = new byte[8][];

         for (int var2 = 0; var2 < 8; var2++) {
            var7[var2] = a(18 + var2, false);
         }

         u();
         a var9;
         (var9 = c[0]).b = 9;

         for (int var3 = 1; var3 <= 8; var3++) {
            var9.a[var3] = a.a(4, var9.a[0]);
         }

         var9.a(0, 0, -1, -1);

         for (int var11 = 0; var11 < 8; var11++) {
            var9.a(var11, var7[var11]);
         }

         var9.g = null;
         var9.a = null;
         var9.a = (short[][])null;
         System.gc();
         this.f();

         for (int var12 = 1; var12 < 18; var12++) {
            c[var12].a(0, 0, -1, -1);
            c[var12].g = null;
            c[var12].a = null;
            c[var12].a = (short[][])null;
            System.gc();
            this.f();
         }
      } catch (Exception var4) {
      }

      a("/d2", true);
      this.f();
      c.a = new short[181];
      byte[] var8 = a(0, false);

      for (int var10 = 0; var10 <= 180; var10++) {
         c.a[var10] = (short)((var8[2 * var10 + 1] & 255) << 8 | var8[2 * var10] & 0xFF);
      }

      this.f();
      b.a(0, a(1, false), a(2, false));
      g(1);
      g(2);
      this.f();
      b.a(1, a(3, false), a(4, false));
      g(3);
      g(4);
      this.f();
      a = a(5, false);
      c();
      this.f();
      u();
      this.f();
      a = new c[48];
      b = new c[48];
      c = new c[128];
      d = new c[128];
      e = new c[128];
      f = new c[128];
      a = new c();
      c.b = a;
      b = new c(262145, 0, 0, 0, null);
      c.c = b;
      ad();
      this.f();
      a(b);
      this.f();
      j = -1;
      a = System.currentTimeMillis();
      System.gc();
      a(400L);
   }

   private static void a(long var0) {
      while (System.currentTimeMillis() - a < var0) {
         Thread.yield();
      }
   }

   public final void run() {
      Thread.yield();
      this.e();
      h = 0;

      while (a != 0) {
         if (d) {
            if (a == 16) {
               a = 17;
            }

            d = false;
         }

         if (!a) {
            Thread.yield();
            if (bw > 0) {
               bw--;
            }

            long var1 = System.currentTimeMillis();
            if (g) {
               boolean var3 = false;
               g = false;
            }

            a = var1;
            this.x();

            while (System.currentTimeMillis() - var1 < e * 1000 / 14) {
               Thread.yield();
            }
         }
      }

      a(true);
      cMIDlet.a.destroyApp(true);
   }

   private void x() {
      System.gc();
      this.repaint();
      this.serviceRepaints();
   }

   public final void paint(Graphics var1) {
      if (System.currentTimeMillis() - b > 2000L) {
         d = true;
      }

      b = System.currentTimeMillis();
      if (!b) {
         b = true;
         bt = ~bs & bu;
         bs = bu;
         if (a) {
            b = false;
         } else {
            a = var1;
            DirectUtils.getDirectGraphics(var1);
            b(0, 0, 352, 416);
            switch (a) {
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
                     c = 0;
                     I = 15;
                     a(a(1, 70), -1L, 22);
                  } else {
                     c = 0;
                     a = 6;
                     g();
                     i();
                  }
            }

            if (bv != 0) {
               bu = 0;
            }

            bv = 0;
            a = null;
            b = false;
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
            c[var0++] = Math.abs(a.nextInt() % 50) + var1 * 20 + var3;
            c[var0++] = Math.abs(a.nextInt() % 50) + var1 * 20 + var3;
         }
      }
   }

   private static void d(int var0, int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var0; var3++) {
         a.setColor(b[var3]);

         for (int var4 = 0; var4 < 20; var4++) {
            int var5 = c[var2++] - var1 * 10;
            int var6 = 352 - c[var2++] + var1 * 10;
            if (var5 < var6) {
               a.drawLine(var5, 198 + var4, var6, 198 + var4);
            }
         }
      }
   }

   private static void z() {
      if (i == 10) {
         a.setColor(0);
         a.fillRect(0, 0, 352, 416);
      }

      if (i == 10) {
         y();
      }

      if (i >= 11 && i <= 19) {
         a.setColor(0);
         a.fillRect(0, 188, 352, 40);
      }

      if (i >= 11 && i <= 14) {
         int var0;
         d(var0 = (i - 10) * 2, 2 * (9 - var0));
      }

      if (i >= 15 && i <= 18) {
         int var1;
         d(var1 = (i - 14) * 2, var1);
      }

      if (i == 19) {
         a.a(a, 0, 176, 208, 0, 0, 0);
      }
   }

   private static void A() {
      a.setColor(-16777216);
      a.fillRect(0, 0, 352, 416);
      c.c = 3;
      if (t == 2) {
         b.a(a, 0, 176, 228, 0, 0, 0);
         c.b(a, b[t], 176, 240, 17);
      } else {
         c.b(a, b[t], 176, 208, 3);
      }
   }

   public final void f() {
      if (j >= 0) {
         j++;
         this.x();
      }
   }

   private static void B() {
      int var0;
      if ((var0 = 31 * j / 48) < 0) {
         var0 = 0;
      }

      if (var0 > 31) {
         var0 = 31;
      }

      if (k != var0) {
         f |= 2;
      }

      if ((f & 1) != 0) {
         b(0, 0, 352, 416);
         a.setColor(0);
         a.fillRect(0, 0, 352, 416);
         if (a != null) {
            if (a[0] != null) {
               a[0].c = 1;
               a[0].a(a, 0, 176, 188, 0, 0, 0);
               a[0].c = 0;
            }

            if (a[2] != null) {
               a[2].a(a, 0, 176, 0, 0, 0, 0);
               a[2].a(a, 2, 0, 0, 0, 0, 0);
               a[2].a(a, 2, 352, 0, 1, 0, 0);
               a[2].a(a, 1, 176, 416, 0, 0, 0);
            }
         }

         a.setColor(7798784);
         a.drawRect(97, 375, 157, 7);
         a.setColor(3342336);

         for (int var1 = 0; var1 < 31; var1++) {
            a.fillRect(99 + var1 * 5, 377, 4, 4);
         }

         k = 0;
      }

      if ((f & 2) != 0) {
         if (a != null && a[0] != null) {
            b(0, 188, 352, 48 * j / 48);
            a[0].a(a, 0, 176, 188, 0, 0, 0);
            b(0, 0, 352, 416);
         }

         a.setColor(13369344);

         for (int var2 = k; var2 < var0; var2++) {
            a.fillRect(99 + var2 * 5, 377, 4, 4);
         }

         k = var0;
      }

      f = 0;
   }

   private static void C() {
      if (f != 0) {
         f = 0;
         a.setColor(0);
         a.fillRect(0, 0, 352, 416);
         a[0].a(a, 0, 176, 188, 0, 0, 0);
         a[2].a(a, 0, 176, 0, 0, 0, 0);
         a[2].a(a, 2, 0, 0, 0, 0, 0);
         a[2].a(a, 2, 352, 0, 1, 0, 0);
         a[2].a(a, 1, 176, 416, 0, 0, 0);
      }

      c.c = 0;
      c.a(a, a(1, 159), 176, 384, 33);
      if (bs != 0) {
         a = 6;
         e(0, 1);
         c = 0;
         f = -1;
         f(10);
      }
   }

   private static void a(Graphics var0, int var1, int var2) {
      if (var1 != 38) {
         c.c = 0;
         c.a(var0, a(0, var1), 2, 415, 36);
      }

      if (var2 != 38) {
         c.c = 0;
         c.a(var0, a(0, var2), 350, 415, 40);
      }
   }

   public static final void g() {
      l++;
      d[l] = a;
      e[l] = m;
      f[l] = n;
      n = 1;
      c = 0;
   }

   public static final void h() {
      a = d[l];
      e(e[l], f[l]);
      l--;
      c = 0;
   }

   private static void h(int var0) {
      g();
      e(var0, 1);
   }

   private static void e(int var0, int var1) {
      m = var0;
      n = var1;
      g = a[var0];
      o = 0;
      p = 0;

      for (int var2 = 1; var2 <= g.length - 3; var2++) {
         if ((g[var2] & 131072) == 0) {
            o++;
            if ((g[var2] & 65536) == 0) {
               p++;
            }
         }
      }

      if (p > 0) {
         while ((g[n] & 196608) != 0) {
            n++;
            if (n > g.length - 3) {
               n = 1;
            }
         }
      }
   }

   public static final String a(int var0) {
      if (var0 == 12) {
         return a(0, e ? var0 : var0 + 1);
      } else if (var0 == 14) {
         return a(0, f ? var0 : var0 + 1);
      } else {
         return var0 == 16 ? a(0, c ? var0 : var0 + 1) : a(0, var0);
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
      int var2 = o * 24;
      int var3 = var1 - var2 / 2;
      if ((g[0] & 65535) != 38) {
         var3 += 15;
         c.c = 6;
         c.a(var0, a(g[0] & 65535), 176, var3 - 30, 17);
         a(var0, var3 - 4);
      }

      var3 -= 21;
      c.c = 8;
      int var4 = 1;
      int var5 = 1;

      while (var4 <= g.length - 3) {
         int var6;
         if (((var6 = g[var4]) & 131072) == 0) {
            if ((var6 & 65536) != 0) {
               c.c = 7;
            }

            c.a(var0, a(var6 & 65535), 176, var3 + var5 * 24, 17);
            if ((var6 & 65536) != 0) {
               c.c = 8;
            }

            var5++;
         }

         var4++;
      }
   }

   private static void c(Graphics var0, int var1) {
      if (p > 0) {
         int var2 = o * 24;
         int var3 = var1 - var2 / 2 - 21;
         if ((g[0] & 65535) != 38) {
            var3 += 15;
         }

         int var4 = n;

         for (int var5 = 1; var5 < n; var5++) {
            if ((g[var5] & 131072) != 0) {
               var4--;
            }
         }

         c.c = 9;
         c.a(var0, a(g[n] & 65535), 176, var3 + var4 * 24, 17);
         q++;
         a(var0, 0, 0, 352, 416);
      }
   }

   private static void D() {
      if (p > 0) {
         if ((bt & 1028) != 0) {
            a(-2);

            do {
               n--;
               if (n <= 0) {
                  n = g.length - 3;
               }
            } while ((g[n] & 196608) != 0);

            q = 0;
         } else if ((bt & 2304) != 0) {
            a(-2);

            do {
               n++;
               if (n > g.length - 3) {
                  n = 1;
               }
            } while ((g[n] & 196608) != 0);

            q = 0;
         }
      }

      if ((bt & 32768) != 0) {
         if (g[g.length - 2] != 38) {
            a(-2);
            i(g[g.length - 2]);
         }
      } else if ((bt & 65536) != 0) {
         if (g[g.length - 1] != 38) {
            a(-2);
            i(g[g.length - 1]);
         }
      } else if ((bt & 16416) != 0 && p > 0) {
         a(-2);
         i(g[n]);
      }

      if (m == 0 || m == 5) {
         long var0;
         if ((var0 = System.currentTimeMillis()) - d > 2000L) {
            d = var0;
            by = 0;
         }

         if (bt != 0) {
            if ((bt & z[by]) != 0) {
               d = var0;
               by++;
               if (by == z.length) {
                  by = 0;
                  G();
                  if (s) {
                     a(a(1, 73), 3000L, a);
                  } else {
                     a(a(1, 74), 3000L, a);
                  }

                  e(m, 1);
                  c = 0;
                  return;
               }
            } else {
               d = var0;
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
               a = 7;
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
               n = 2;
               return;
            case 8:
               g();
               h = false;
               a = 11;
               return;
            case 9:
               g();
               h = false;
               a = 15;
               return;
            case 10:
               g();
               h = true;
               j(1);
               a = 14;
               return;
            case 11:
               g();
               h = true;
               a = 14;
               return;
            case 12:
               e = !e;
               if (e) {
                  a(-2);
               }

               a(true);
               c = 0;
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
               f = !f;
               if (f) {
                  a(-1);
               }

               a(true);
               c = 0;
               return;
            case 16:
               c = !c;
               a(true);
               c = 0;
               if (!c) {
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
               a = 9;
               r = 0;
               s = 2;
               t = 0;
               return;
            case 22:
               f(10);
               f = -1;
               Y = -1;
               h();
               return;
            case 23:
               f(10);
               h();
               if (h) {
                  j(255);
                  return;
               }

               k(255);
               return;
            case 24:
               ad();
               E();
               if (a == 17) {
                  h();
               }

               if (a == 16) {
                  h();
               }

               if (a == 12 && A == 9) {
                  h();
               }

               f(10);
               a(a(1, 75), 0L, a);
               return;
            case 26:
               a = 0;
               return;
            case 27:
            case 31:
               h();
               return;
            case 29:
               e = true;
               a(2);
               a(true);
               a = 5;
               f = -1;
               f(10);
               return;
            case 30:
               e = false;
               a(true);
               a = 5;
               f = -1;
               f(10);
               break;
            case 32:
               if (p > 0) {
                  i(g[n]);
                  return;
               }
         }
      }
   }

   private static void E() {
      if (J <= 1) {
         a[2][1] = a[2][1] | 65536;
      } else {
         a[2][1] = a[2][1] & -65537;
      }

      if (z <= 1) {
         a[1][1] = a[1][1] | 65536;
      } else {
         a[1][1] = a[1][1] & -65537;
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
      if (a != null && a[0] != null) {
         a[0].a(var0, 0, 176, 4, 0, 0, 0);
      }
   }

   private static void F() {
      c++;
      if (c == 1) {
         System.gc();
         a(b);
         b(b, 210);
         c(0, 0, 352, 416);
         a(b, g[g.length - 2], g[g.length - 1]);
      }

      b(0, 0, 352, 416);
      a.drawImage(a, 0, 0, 20);
      c(a, 210);
      D();
   }

   private static void G() {
      if (s) {
         s = false;
         c.r = 1;
         Z = 0;
         z = 1;
         I = 1;
         j(1);
      } else {
         s = true;
         c.r = 65535;
         Z = 65535;
         z = 10;
         if (0 + z >= 12) {
            z = 11;
         }

         I = 15;
      }

      a(true);
   }

   private static void H() {
      c++;
      if ((bt & 32768) != 0) {
         a(-2);
         h();
         f = -1;
      } else {
         if (c == 1) {
            c(0, 0, 352, 416);
            b.setColor(-16777216);
            b.fillRect(0, 0, 352, 416);
            a[2].a(b, 0, 176, 0, 0, 0, 0);
            a[2].a(b, 2, 0, 0, 0, 0, 0);
            a[2].a(b, 2, 352, 0, 1, 0, 0);
            a(b, 90);
            c.c = 1;
            c.a(b, a(0, 4), 176, 52, 17);
            c.c = 0;

            for (int var0 = 0; var0 < 10; var0++) {
               c.a(b, "" + (var0 / 3 + 1), 35, 100 + var0 * 24, 17);
               c.a(b, ".", 45, 100 + var0 * 24, 17);
               c.a(b, "" + (var0 % 3 + 1), 53, 100 + var0 * 24, 17);
               c.a(b, "" + i[var0], 165, 100 + var0 * 16, 24);
               byte var1;
               if (i[var0] < a[var0]) {
                  var1 = 107;
               } else if (i[var0] < b[var0]) {
                  var1 = 108;
               } else {
                  var1 = 109;
               }

               c.a(b, a(1, var1), 280, 100 + var0 * 24, 17);
            }

            a(b, 350);
            c.a(b, a(1, 55) + S, 176, 370, 17);
            a(b, 38, 31);
         }

         a.drawImage(a, 0, 0, 20);
      }
   }

   private static void f(int var0, int var1) {
      if (az != 11) {
         ad();
         a("/l0b", false);
         g = a(23, false);
         u();
      }

      be = 0;
      bf = -5939;
      a.a = be;
      a.b = bf;
      if (var0 == 0) {
         r = 0;
         s = 6;
      } else {
         r = 7;
         s = 15;
      }

      if (var1 != -1) {
         r = var1;
         s = var1;
         a(7);
      }

      t = r;
      a = 8;
      c = 0;
      d(t);
   }

   private static void I() {
      c++;
      if (!o) {
         d(t);
      }

      if (r == s) {
         if ((bt & 65536) != 0) {
            a(-2);
            o();
            if (r == 15) {
               ad();

               while (m != 0) {
                  h();
               }
            } else {
               A++;
               a = 15;
               c = 0;
            }

            return;
         }
      } else {
         if ((bt & 65536) != 0) {
            a(-2);
            o();
            h();
            return;
         }

         if ((bt & 4112) != 0) {
            a(-2);
            o();
            t--;
            if (t < r) {
               t = s;
            }

            d(t);
            c = 1;
         } else if ((bt & 8256) != 0) {
            a(-2);
            o();
            t++;
            if (t > s) {
               t = r;
            }

            d(t);
            c = 1;
         }
      }

      if (o) {
         aK = 0;
         p();
      }

      if (c == 1) {
         t = true;
         c(0, 0, 352, 416);
         b.setColor(-16777216);
         b.fillRect(0, 0, 352, 416);
         if (az == 11) {
            for (int var0 = 4; var0 < aw; var0++) {
               int var1 = var0 * av;
               int var2 = var0 * 20;

               for (int var3 = 0; var3 < av; var3++) {
                  int var4 = var3 * 20;
                  b(b, var1, var4, var2);
                  var1++;
               }
            }
         }

         b.setColor(0);
         b.fillRect(0, 386, 352, 30);
         a[2].a(b, 0, 176, 0, 0, 0, 0);
         a[2].a(b, 2, 0, 0, 0, 0, 0);
         a[2].a(b, 2, 352, 0, 1, 0, 0);
         a(b, 74);
         a(b, 388);
         if (t >= 0 && t < 7) {
            c.a(1);
            c.c = 0;
            c.b(b, a(1, 80 + t), 176, 40, 3);
            c.a();
         } else if (t >= 7 && t <= 15) {
            short var5 = 0;
            switch (t) {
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

            if ((c.r & var5) == 0) {
               t = false;
            } else {
               c.c = 0;
               c.c = 0;
               c.b(b, a(1, 96 + t - 7), 176, 40, 3);
            }
         }

         if (!t) {
            c.c = 2;
            c.b(b, a(1, 105), 176, 40, 3);
         }

         if (r == s) {
            c.c = 2;
            c.a(b, a(1, 106), 176, 80, 17);
            a(b, 38, 34);
         } else {
            K();
         }
      }

      a.drawImage(a, 0, 0, 20);
      if (o && t) {
         b(0, 65, 352, 339);
         q();
         if (t == 12 && aP > 30) {
            b.a = 31488;
            b.b = 53760;
            ap();
         }

         b(0, 0, 352, 416);
      }
   }

   private static void J() {
      c++;
      if ((bt & 65536) != 0) {
         a(-2);
         h();
         f = -1;
      } else {
         if ((bt & 4112) != 0) {
            a(-2);
            t--;
            if (t < r) {
               t = s;
            }

            c = 1;
         } else if ((bt & 8256) != 0) {
            a(-2);
            t++;
            if (t > s) {
               t = r;
            }

            c = 1;
         }

         if (c == 1) {
            c(0, 0, 352, 416);
            b.setColor(-16777216);
            b.fillRect(0, 0, 352, 416);
            a[2].a(b, 0, 176, 0, 0, 0, 0);
            a[2].a(b, 2, 0, 0, 0, 0, 0);
            a[2].a(b, 2, 352, 0, 1, 0, 0);
            c.b(b, a(1, 77 + t), 176, 48, 17);
            K();
         }

         a.drawImage(a, 0, 0, 20);
      }
   }

   private static void K() {
      c[9].a(b, 4, 152, 402, 0, 0, 0);
      c[9].a(b, 0, 200, 402, 0, 0, 0);
      b.setColor(-16777216);
      b.fillRect(152, 399, 49, 17);
      c.c = 0;
      c.a(b, "" + (t - r + 1) + " / " + (s - r + 1), 176, 410, 33);
      a(b, 38, 31);
   }

   public static final void i() {
      h = new int[49];
      byte var0 = 0;

      for (int var1 = 0; var1 < 49; var1++) {
         h[var1] = -1;
         String var2;
         if ((var2 = a(1, 110 + var1)).length() == 0) {
            var0 += 18;
         } else if (var2.charAt(0) == '*') {
            var0 += 30;
         } else if (var2.charAt(0) == '-') {
            var0 += 6;
         } else {
            h[var1] = var0;
            var0 += 18;
         }
      }

      u = var0 + 100 & -16;
      v = 0;
      w = -1;
      x = 0;
      y = 512;
      c = 0;
      f = -1;
      a = 10;
      c(0, 0, 380, 420);
      b.setColor(-16777216);
      b.fillRect(0, 0, 380, 420);
   }

   private static void L() {
      c++;
      if ((bt & 65536) != 0) {
         h = null;
         a(-2);
         h();
      } else {
         if (f != 0) {
            f = 0;
            b(0, 0, 352, 416);
            a.setColor(-16777216);
            a.fillRect(0, 0, 352, 416);
            a(a, 72);
            a(a, 343);
            a(a, 38, 31);
         }

         int var0 = bs == 0 ? 512 : 2048;
         y = (3 * y + var0) / 4;
         int var1 = 0;
         v = v + (y >> 8);
         if (v >= u) {
            w = -1;
            v = 0;
         }

         int var2 = v / 10;
         int var3 = v % 10;
         if (var2 != w) {
            w = var2;
            x++;
            if (x == 28) {
               x = 0;
            }

            int var4;
            if ((var4 = (x - 1) * 10) < 0) {
               var4 += 280;
            }

            c(0, var4, 352, 10);
            b.setColor(-16777216);
            b.fillRect(0, var4, 352, 10);
            int var5 = var2 * 10;
            boolean var6 = false;

            for (int var7 = 0; var7 < 49; var7++) {
               int var8;
               if ((var8 = h[var7]) >= 0 && var8 + 18 >= var5) {
                  if (var8 > var5 + 10) {
                     break;
                  }

                  String var9 = a(1, 110 + var7);
                  if (var7 == 2) {
                     var9 = var9 + a;
                  }

                  c.c = 0;
                  c.a(b, var9, 176, var4 + var8 - var5, 17);
                  var1++;
               }
            }
         }

         if (var1 == 0) {
            c.c = 0;
            c.a(a, "Prince of Persia", 176, 208, 17);
         }

         int var10 = x * 10;
         int var11;
         int var12;
         if ((var12 = (var11 = 280 - var10) - var3) > 0) {
            if (var12 > 270) {
               var12 = 270;
            }

            b(0, 73, 352, var12);
            a.drawImage(a, 0, 73 - var3 - var10, 20);
         }

         if (var12 < 270) {
            b(0, 73 + var12, 352, 270 - var12);
            a.drawImage(a, 0, 73 + var12, 20);
         }

         b(0, 0, 352, 416);
      }
   }

   private static void M() {
      if (c == 0) {
         B = (z - 1) / 3;
         C = A / 3;
      }

      if (z < 2) {
         a = 12;
         N();
      } else if ((bt & 49184) != 0) {
         a(-2);
         g();
         a = 12;
      } else if ((bt & 65536) != 0) {
         a(-2);
         h();
      } else {
         if ((bt & 1028) != 0) {
            a(-2);
            C--;
            if (C < 0) {
               C = B;
            }
         }

         if ((bt & 2304) != 0) {
            a(-2);
            C++;
            if (C > B) {
               C = 0;
            }
         }

         c++;
         if (c == 1) {
            a(b);
            c.c = 6;
            c.a(b, a(1, 0), 176, 86, 17);
            a(b, 110);

            for (int var0 = 0; var0 < 4; var0++) {
               a(b, 125 + 45 * var0, var0, var0 > B ? 7 : 8);
            }
         }

         a.drawImage(a, 0, 0, 20);
         a(a, 125 + 45 * C, C, 9);
         q++;
         a(a, 32, 31);
      }
   }

   private static void a(Graphics var0, int var1, int var2, int var3) {
      c.c = var3;
      c.a(var0, a(1, 1 + var2), 176, var1, 17);
      c.a(var0, a(1, 5 + var2), 176, var1 + 12, 17);
   }

   private static void N() {
      h = false;
      int var0 = C * 3;
      int var1;
      if ((var1 = (C + 1) * 3 - 1) > z - 1) {
         var1 = z - 1;
      }

      if (c == 0) {
         if (A < var0) {
            A = var0;
         }

         if (A > var1) {
            A = var1;
         }
      }

      if (C == 3 || z < 2) {
         aB = -1;
         a = 15;
         P();
      } else if ((bt & 49184) != 0) {
         a(-2);
         g();
         aB = -1;
         a = 15;
      } else if ((bt & 65536) != 0) {
         a(-2);
         h();
      } else {
         if ((bt & 1028) != 0) {
            a(-2);
            A--;
            if (A < var0) {
               A = var1;
            }
         }

         if ((bt & 2304) != 0) {
            a(-2);
            A++;
            if (A > var1) {
               A = var0;
            }
         }

         c++;
         if (c == 1) {
            a(b);
            a(b, 99, C, 6);
            c.c = 6;
            c.a(b, a(1, 9), 176, 146, 17);
            a(b, 173);

            for (int var2 = 0; var2 < 3; var2++) {
               c.c = var2 + var0 > var1 ? 7 : 8;
               c.a(b, a(1, 10 + var2 + var0), 176, 184 + 22 * var2, 17);
            }
         }

         a.drawImage(a, 0, 0, 20);
         int var3 = A - var0;
         c.c = 9;
         c.a(a, a(1, 10 + A), 176, 184 + 22 * var3, 17);
         q++;
         a(a, 32, 31);
      }
   }

   private static void O() {
      c++;
      if (c == 1) {
         ad();
         System.gc();
      }

      if (c == 1 || f != 0) {
         b(0, 0, 352, 416);
         a.setColor(0);
         a.fillRect(0, 0, 352, 416);
         c.c = 0;
         c.a(a, a(1, 68), 347, 411, 40);
         c.c = 8;
         c.a(a, a(1, 44), 176, 208, 17);
      }

      if (c == 2) {
         a = System.currentTimeMillis();
         m(10);
         a(true);
         f(10);
      }

      if (c > 2) {
         a.setColor(-16777216);
         a.fillRect(0, 386, 352, 30);
         if (c % 8 > 4) {
            c.c = 0;
            c.a(a, a(1, 159), 176, 411, 33);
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
         q = true;
         i = true;
         a = 16;
         K = 0;
         L = 0;
         a(3);
      }
   }

   private static void P() {
      c++;
      if (c == 1) {
         ad();
         System.gc();
      }

      if (c == 1 || f != 0) {
         b(0, 0, 352, 416);
         a.setColor(0);
         a.fillRect(0, 0, 352, 416);
         c.c = 0;
         c.a(a, a(1, 68), 347, 411, 40);
         C = A / 3;
         a(a, 56, C, 8);
         c.c = 8;
         c.a(a, a(1, 10 + A), 176, 220, 17);
      }

      if (c == 2) {
         a = System.currentTimeMillis();
         m(0 + A);
         k(2);
         a(true);
         f(10);
      }

      if (c > 2) {
         a.setColor(-16777216);
         a.fillRect(0, 389, 352, 27);
         if (c % 8 > 4) {
            c.c = 0;
            c.a(a, a(1, 159), 176, 411, 33);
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
         q = true;
         i = true;
         a = 16;
         switch (A) {
            case 0:
            case 1:
               a(5);
               return;
            case 2:
            case 3:
            case 5:
            case 6:
            default:
               a(3);
               break;
            case 4:
            case 7:
               a(4);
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

         b.m = M;
         b.b[5] = N;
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

         c.c = 0;
         c.a(a, a(1, 44), 176, 183, 17);
         c.a(a, a(1, 45) + " " + J + "/" + 15, 176, 198, 17);
         int var2 = Q / 10 / 60;
         int var1 = Q / 10 % 60;
         c.a(a, a(1, 60) + var2 + ":" + var1 / 10 + var1 % 10, 176, 213, 17);
      } else if (L < 30) {
         if ((bt & 16416) != 0) {
            L = 30;
         }

         c.c = 0;
         c.a(a, a(1, 62), 176, 198, 17);
      } else {
         K = 1;
         T = 0;
         U = 0;
         V = 0;
         d = 0;
         L = 0;
      }
   }

   private static void S() {
      if (!o && d == 0 && (bt & 65536) != 0) {
         a(-2);
         g();
         a = 17;
         e(5, 1);
         f = -1;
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
         if (d == 0) {
            if (b.k == 9 && b.a()) {
               d = 1;
               a(6);
            }

            if (Q == 0) {
               d = 2;
               a(6);
            }
         }

         if (d != 0) {
            a.setColor(0);
            a.fillRect(0, 358, 352, 58);
            a.setColor(7829367);
            a.drawLine(0, 357, 352, 357);
            a.setColor(16777215);
            a.drawLine(0, 356, 352, 356);
            c.c = 0;
            c.b(a, a(1, 63 + d - 1), 176, 383, 3);
            a(a, 23, 24);
            if ((bt & 32768) != 0) {
               j(1);
               a(-2);
               i(24);
            } else {
               if ((bt & 65536) != 0) {
                  j(255);
               }
            }
         } else {
            if (L == 0 && (as == 0 && at == 0 || s && (bt & 128) != 0)) {
               L = 10;
            }

            if (L > 0) {
               c.c = 0;
               c.a(a, a(1, 57) + J + a(1, 58), 176, 198, 17);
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

         M = b.m;
         N = b.b[5];
         O = Q;
         P = R;
         c(0, 0, 352, 416);
         b.setColor(0);
         b.fillRect(0, 0, 352, 416);
         a[2].a(b, 0, 176, 0, 0, 0, 0);
         a[2].a(b, 2, 0, 0, 0, 0, 0);
         a[2].a(b, 2, 352, 0, 1, 0, 0);
         a[2].a(b, 1, 176, 416, 0, 0, 0);
         c.c = 12;
         c.a(b, a(1, 57) + J + a(1, 58), 176, 70, 17);
         c.c = 0;
         a(b, 95, a(1, 59), 1000 * J);
         a(b, 110, a(1, 49) + T, 100 * T);
         a(b, 125, a(1, 60) + U + a(1, 51), 100 * U);
         a(b, 140);
         a(b, 145, a(1, 53), V);
         c.a(b, a(1, 61) + 40 + a(1, 51), 176, 170, 17);
         c.a(b, a(1, 56) + ": " + R, 176, 195, 17);
         if (S == R) {
            c.c = 12;
            c.a(b, a(1, 54), 176, 210, 17);
         }

         a(b, 38, 34);
         f = -1;
      }

      if (f != 0) {
         f = 0;
         a.drawImage(a, 0, 0, 20);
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

            while (m != 0) {
               h();
            }

            a(a(1, 69), 5000L, a);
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
         b.setColor(0);
         b.fillRect(0, 0, 352, 416);
         a("/s0", false);
         byte[] var0 = a(3, false);
         u();
         a[3] = new a();
         a[3].a(var0, 0);
         a[3].a(b, 0, 176, 208, 0, 0, 0);
         a[3] = null;
         System.gc();
         a[2].a(b, 0, 176, 0, 0, 0, 0);
         a[2].a(b, 2, 0, 0, 0, 0, 0);
         a[2].a(b, 2, 352, 0, 1, 0, 0);
         a[2].a(b, 1, 176, 416, 0, 0, 0);
         c.c = 0;
         c.b(b, a(1, 72), 176, 392, 33);
         a(b, 38, 34);
         f = -1;
      }

      if (f != 0) {
         f = 0;
         a.drawImage(a, 0, 0, 20);
      }

      if ((bt & 81952) != 0) {
         a(-2);
         c.r |= 256;
         if ((Z & 256) == 0) {
            Z |= 256;
            a(true);
            f(1, 15);
         } else {
            a(true);
            ad();

            while (m != 0) {
               h();
            }

            a(a(1, 75), 0L, a);
         }

         f(10);
         f = -1;
      }
   }

   private static void V() {
      if (s && d == 0 && (bt & 262144) != 0) {
         b.m = 100;
         b.b[5] = 100;
         c.b = true;
      }

      if (h) {
         Q();
      } else if (!o && d == 0 && (bt & 65536) != 0) {
         a(-2);
         g();
         a = 17;
         e(5, 1);
         f = -1;
      } else {
         al();
         if (a == 16) {
            s();
            an();
            if (o) {
               r();
            } else {
               ac();
               if (d == 0) {
                  D++;
               }
            }

            W();
            if (i) {
               i = false;
               a.setColor(0);
               a.fillRect(0, 0, 352, 416);
               Y = -1;
            }

            if (d == 0 && b.k == 9 && b.a()) {
               d = 1;
               a(6);
            }

            if (d == 1) {
               a.setColor(0);
               a.fillRect(0, 358, 352, 58);
               a.setColor(7829367);
               a.drawLine(0, 357, 352, 357);
               a.setColor(16777215);
               a.drawLine(0, 356, 352, 356);
               c.c = 0;
               c.b(a, a(1, 76), 176, 380, 3);
               a(a, 37, 24);
               if ((bt & 65536) != 0) {
                  a(-2);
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
            } else if (s && (bt & 128) != 0) {
               l(0);
            }
         }
      }
   }

   private static void W() {
      if (c.a) {
         b.b();
      } else {
         for (int var0 = 0; var0 < ap; var0++) {
            if (b[var0].a(1)) {
               b[var0].b();
            }
         }

         for (int var1 = 0; var1 < aq; var1++) {
            if ((c[var1].g & 1073741824) != 0 || c[var1].a(1)) {
               c[var1].b();
            }
         }

         for (int var2 = 0; var2 < ar; var2++) {
            if (d[var2].a(1)) {
               d[var2].b();
            }
         }
      }
   }

   private static void X() {
      c++;
      if (c == 1 || f != 0) {
         System.gc();
         if (f != 0) {
            an();
            if (o) {
               r();
            } else {
               ac();
            }

            b(0, 0, 352, 416);
            a.setColor(0);

            for (short var0 = -416; var0 < 352; var0 += 2) {
               a.drawLine(var0, 0, var0 + 416, 416);
            }

            a[2].a(a, 3, 176, 208, 0, 0, 0);
            a(a, g[g.length - 2], g[g.length - 1]);
            f = 0;
         }

         b.setColor(2826511);
         b.fillRect(76, 118, 200, 180);
         b(b, 208);
         b.setColor(4207126);
         b.drawRect(76, 118, 199, 179);
         a[2].a(b, 3, 176, 208, 0, 0, 0);
         q = true;
         Y = -1;
      }

      b(76, 118, 200, 180);
      a.drawImage(a, 0, 0, 20);
      c(a, 208);
      D();
   }

   private static void l(int var0) {
      if (o) {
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

      c.r |= var1;
      a(true);
      a = 18;
      c = -1;
   }

   private static void Y() {
      c++;
      System.gc();
      if (c == 0) {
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
            a = 19;
            c = -1;
            return;
         }

         c(0, 0, 352, 416);
         b.setColor(-16777216);
         b.fillRect(0, 0, 352, 416);
         ad();
         a("/s0", false);
         byte[] var0 = a(3, false);
         u();
         a[3] = new a();
         a[3].a(var0, 0);
         a[3].a(b, l[W], 176, 192, 0, 0, 0);
         a[3] = null;
         System.gc();
         a[2].a(b, 0, 176, 0, 0, 0, 0);
         a[2].a(b, 2, 0, 0, 0, 0, 0);
         a[2].a(b, 2, 352, 0, 1, 0, 0);
         a[2].a(b, 1, 176, 416, 0, 0, 0);
      }

      if (c == 1) {
         a(2);
      }

      if (bt != 0) {
         X++;
         if (X >= k[W]) {
            a = 19;
            c = -1;
            return;
         }

         c = 1;
      }

      if (c == 1 || f != 0) {
         a.drawImage(a, 0, 0, 20);
         c.c = 8;
         c.b(a, a(1, j[W] + X), 176, 382, 33);
         a(a, 38, 34);
      }
   }

   private static void a(Graphics var0, int var1, String var2, int var3) {
      c.a(var0, var2, 10, var1, 20);
      c.a(var0, "" + var3, 342, var1, 24);
   }

   private static void Z() {
      c++;
      if (c == 0) {
         H = 1000 * (1 + A) + 50 * E + 100 * F - D / 10 - 500 * G;
         if (H < 0) {
            H = 0;
         }

         j = false;
         if (H > i[A]) {
            i[A] = H;
            j = true;
            a(true);
         }

         if (z <= A + 1) {
            z = A + 2;
         }

         if (z > 10) {
            z = 10;
         }

         c(0, 0, 352, 416);
         b.setColor(0);
         b.fillRect(0, 0, 352, 416);
         a[2].a(b, 0, 176, 0, 0, 0, 0);
         a[2].a(b, 2, 0, 0, 0, 0, 0);
         a[2].a(b, 2, 352, 0, 1, 0, 0);
         a[2].a(b, 1, 176, 416, 0, 0, 0);
         c.c = 12;
         c.a(b, a(1, 46), 176, 55, 17);
         c.c = 0;
         a(b, 110, a(1, 47), 1000 * (1 + A));
         a(b, 135, a(1, 48) + E, 50 * E);
         a(b, 160, a(1, 49) + F, 100 * F);
         int var0 = D / 10;
         a(b, 185, a(1, 50) + var0 + a(1, 51), -var0);
         a(b, 210, a(1, 52) + G, -500 * G);
         a(b, 245);
         a(b, 260, a(1, 53), H);
         c.c = 12;
         short var1 = 285;
         if (j) {
            c.a(b, a(1, 54), 176, 285, 17);
            var1 = 310;
         }

         byte var2;
         if (H < a[A]) {
            var2 = 107;
         } else if (H < b[A]) {
            var2 = 108;
         } else {
            var2 = 109;
         }

         c.a(b, a(1, var2), 176, var1, 17);
         a(b, 38, 34);
         f = -1;
      }

      if (f != 0) {
         f = 0;
         a.drawImage(a, 0, 0, 20);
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
            while (m != 0) {
               h();
            }

            c = -1;
            a(a(1, 71), -1L, 22);
            return;
         }

         A++;
         a = 15;
         c = 0;
      }
   }

   private static void a(String var0, long var1, int var3) {
      e = var0;
      e = var1;
      f = -1L;
      b = var3;
      if (var1 < 0L) {
         a = 21;
         f = -1;
      } else {
         a = 20;
         f = 1;
      }
   }

   private static void g(int var0, int var1) {
      a.setColor(-61167);
      a.fillRect(0, var0, 352, var1 - var0);
      a.setColor(-16777216);
      a.drawLine(0, var0, 352, var0);
      a.drawLine(0, var1, 352, var1);
   }

   private static void aa() {
      if ((f & 2) != 0) {
         f &= -3;
         a.setColor(0);
         a.fillRect(0, 0, 352, 416);
      }

      if (f < 0L) {
         a.setColor(11154227);

         for (short var0 = -416; var0 < 352; var0 += 2) {
            a.drawLine(var0, 0, var0 + 416, 416);
         }
      }

      if ((f & 1) != 0) {
         f &= -2;
         c.a(e);
         g(208 - a.e / 2 - 20, 208 + a.e / 2 + 20);
         c.c = 0;
         c.b(a, e, 176, 208, 3);
      }

      long var2 = System.currentTimeMillis();
      if (f < 0L) {
         f = var2;
      }

      if (bt != 0 && var2 - f >= 1000L || var2 - f >= e) {
         a = b;
         f = -1;
      }
   }

   private static void ab() {
      if (f != 0) {
         c(0, 0, 352, 416);
         b.setColor(-16777216);
         b.fillRect(0, 0, 352, 416);
         a[2].a(b, 0, 176, 0, 0, 0, 0);
         a[2].a(b, 2, 0, 0, 0, 0, 0);
         a[2].a(b, 2, 352, 0, 1, 0, 0);
         a[2].a(b, 1, 176, 416, 0, 0, 0);
         c.c = 12;
         c.b(b, e, 176, 208, 3);
         a(b, 38, 34);
      }

      if (f != 0) {
         f = 0;
         a.drawImage(a, 0, 0, 20);
      }

      if ((bt & 81952) != 0) {
         a(-2);
         a = b;
         f = -1;
      }
   }

   public static final void b(int var0) {
      if (h) {
         T++;
      } else {
         F++;
      }

      a(13);
      a(var0, 30);
   }

   public static final void a(int var0, int var1) {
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
      if ((var0 = b.m * 212 / 100) < 0) {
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
      if ((var1 = b.b[5] * 212 / 100) < 0) {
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

      if (k != c.b) {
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
            a.setColor(0);
            a.fillRect(0, 29, 352, var2);
            if (an >= 0) {
               var2 = 352 - var3;
            }

            if (var2 > 0) {
               a.fillRect(0, var3, 352, var2);
            }
         }
      } else {
         l = true;
      }

      a var9 = a[1];
      if ((Y & 1) != 0) {
         var9.a(a, 1, 60, 0, 0, 0, 0);
         var9.a(a, 2, 197, 0, 0, 0, 0);
      }

      for (int var10 = 0; var10 < 3; var10++) {
         int var4 = 0;
         if (c.q >= var10) {
            var4 = c.c[var10];
         }

         if ((Y & 1) != 0) {
            m[var10] = -1;
         }

         if (var4 != m[var10]) {
            var9.a(a, 1, 9 + var10 * 32, 0, 0);
            if (var10 == 0) {
               var9.a(a, 0, 0, 0, 0);
            }

            a var5 = c[9];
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
                  if ((var8 = h % 4) > 2) {
                     var8 = 4 - var8;
                  }

                  c[15].a(a, var8, var6, 17, 0, 0, 0);
                  break;
               case 2:
                  var5.a(a, 2, var6, 17, 0, 0, 0);
                  break;
               case 4:
                  var5.a(a, 4, var6, 17, 0, 0, 0);
                  break;
               case 5:
                  var5.a(a, 8, var6, 17, 0, 0, 0);
                  break;
               case 6:
                  var5.a(a, 0, var6, 17, 0, 0, 0);
                  break;
               case 8:
                  var5.a(a, 6, var6, 17, 0, 0, 0);
                  break;
               case 9:
                  var5.a(a, 3, var6, 17, 0, 0, 0);
                  break;
               case 10:
                  var5.a(a, 1, var6, 17, 0, 0, 0);
            }

            m[var10] = var4;
         }
      }

      if ((Y & 2) != 0) {
         if ((Y & 1) == 0) {
            a.setColor(2826511);
            a.fillRect(66, 0, 102, 11);
         }

         if (aa >= 0) {
            c.c = 13;
            c.a(a, a(1, aa), 239, 3, 17);
         }

         ab = aa;
      }

      var9.a(a, 0, 60, 0, 0, 0, 0);
      if (h) {
         a.setFont(Font.getFont(0, 1, 8));
         a.setColor(16777215);
         int var11 = Q / 10 / 60;
         int var12 = Q / 10 % 60;
         a.drawString("" + var11 + ":" + var12 / 10 + var12 % 10, 348, 30, 24);
      }

      if (an >= 0) {
         if ((Y & 65536) != 0) {
            a.setColor(2826511);
            a.fillRect(0, 352, 352, 64);
            a.setColor(6112796);
            a.drawLine(0, 353, 352, 353);
            a.setColor(0);
            a.drawLine(0, 352, 352, 352);
            c.c = 0;
            c.b(a, a(3, an), 176, 384, 3);
         }
      } else {
         if ((Y & 65536) != 0) {
            if (l) {
               a.setColor(0);
               a.fillRect(0, 358, 352, 416);
               l = false;
            }

            var9.a(a, 4, 0, 416, 0, 0, 0);
            var9.a(a, 5, 234, 416, 0, 0, 0);
         }

         if ((Y & 131072) != 0) {
            if (var0 > 0) {
               a.setColor(12255232);
               a.drawLine(78, 397, 78 + var0, 397);
               a.drawLine(78, 402, 78 + var0, 402);
               a.setColor(16056320);
               a.drawLine(78, 398, 78 + var0, 398);
               a.drawLine(78, 399, 78 + var0, 399);
               a.drawLine(78, 400, 78 + var0, 400);
               a.drawLine(78, 401, 78 + var0, 401);
            }

            a.setColor(5177344);
            a.drawLine(78 + var0, 397, 294, 397);
            a.drawLine(78 + var0, 402, 294, 402);
            a.setColor(8781824);
            a.drawLine(78 + var0, 398, 294, 398);
            a.drawLine(78 + var0, 399, 294, 399);
            a.drawLine(78 + var0, 400, 294, 400);
            a.drawLine(78 + var0, 401, 294, 401);
            if (ae % 2 == 1) {
               a.setColor(13421772);
               a.drawLine(78 + af, 397, 78 + ag + 4, 397);
               a.drawLine(78 + af, 402, 78 + ag + 4, 402);
               a.setColor(16777215);
               a.drawLine(78 + af, 398, 78 + ag + 4, 398);
               a.drawLine(78 + af, 399, 78 + ag + 4, 399);
               a.drawLine(78 + af, 400, 78 + ag + 4, 400);
               a.drawLine(78 + af, 401, 78 + ag + 4, 401);
            }

            if (var0 > 0) {
               var9.a(a, 7, 78 + var0, 397, 0, 0, 0);
            }

            ad = var0;
         }

         if ((Y & 262144) != 0) {
            if (var1 > 0) {
               a.setColor(47093);
               a.drawLine(78, 406, 78 + var1, 406);
               a.drawLine(78, 411, 78 + var1, 411);
               a.setColor(36027);
               a.drawLine(78, 407, 78 + var1, 407);
               a.drawLine(78, 408, 78 + var1, 408);
               a.drawLine(78, 409, 78 + var1, 409);
               a.drawLine(78, 410, 78 + var1, 410);
            }

            a.setColor(18822);
            a.drawLine(78 + var1, 406, 294, 406);
            a.drawLine(78 + var1, 411, 294, 411);
            a.setColor(11087);
            a.drawLine(78 + var1, 407, 294, 407);
            a.drawLine(78 + var1, 408, 294, 408);
            a.drawLine(78 + var1, 409, 294, 409);
            a.drawLine(78 + var1, 410, 294, 410);
            if (ai % 2 == 1) {
               a.setColor(13421772);
               a.drawLine(78 + aj, 406, 78 + ak + 4, 406);
               a.drawLine(78 + aj, 411, 78 + ak + 4, 411);
               a.setColor(16777215);
               a.drawLine(78 + aj, 407, 78 + ak + 4, 407);
               a.drawLine(78 + aj, 408, 78 + ak + 4, 408);
               a.drawLine(78 + aj, 409, 78 + ak + 4, 409);
               a.drawLine(78 + aj, 410, 78 + ak + 4, 410);
            }

            if (var1 > 0) {
               var9.a(a, 9, 78 + var1, 406, 0, 0, 0);
            }

            ah = var1;
         }

         if ((Y & 524288) != 0) {
            var9.a(a, c.b ? 10 : 11, 234, 416, 0, 0, 0);
            k = c.b;
         }

         var9.a(a, 3, 0, 416, 0, 0, 0);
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

   private static short a(byte[] var0, int var1) {
      return (short)(var0[var1++] & 0xFF | (var0[var1] & 255) << 8);
   }

   private static int a(byte[] var0, int var1) {
      return var0[var1++] & 0xFF | (var0[var1++] & 0xFF) << 8 | (var0[var1++] & 0xFF) << 16 | (var0[var1] & 0xFF) << 24;
   }

   private static void a(boolean var0) {
      RecordStore var1 = null;

      try {
         RecordEnumeration var2 = (var1 = RecordStore.openRecordStore(d, true)).enumerateRecords(null, null, false);
         if (!var0) {
            if (var2.hasNextElement()) {
               int var9 = var2.nextRecordId();
               byte[] var22 = var1.getRecord(var9);
               int var24 = 0;
               var24++;
               e = var22[0] != 0;
               var24++;
               c = var22[1] != 0;
               var24++;
               f = var22[2] != 0;
               c.r = a(var22, 3);
               var24 += 2;
               Z = a(var22, 5);
               var24 += 2;
               var24++;
               J = var22[7] & 255;
               var24++;
               I = var22[8] & 255;
               var24++;
               M = var22[9] & 255;
               var24++;
               N = var22[10] & 255;
               O = a(var22, 11);
               var24 += 2;
               P = a(var22, 13);
               var24 += 4;
               S = a(var22, 17);
               var24 += 4;
               var24++;
               C = var22[21] & 255;
               var24++;
               z = var22[22] & 255;
               var24++;
               A = var22[23] & 255;

               for (int var6 = 0; var6 < 10; var6++) {
                  i[var6] = a(var22, var24);
                  var24 += 4;
               }
            }
         } else {
            byte[] var3 = new byte[65];
            int var4 = 0;
            var3[0] = (byte)(e ? 1 : 0);
            var3[1] = (byte)(c ? 1 : 0);
            var3[2] = (byte)(f ? 1 : 0);
            var4 = a(var3, 3, (short)c.r);
            var4 = a(var3, var4, (short)Z);
            var3[var4++] = (byte)J;
            var3[var4++] = (byte)I;
            var3[var4++] = (byte)M;
            var3[var4++] = (byte)N;
            var4 = a(var3, var4, (short)O);
            var4 = a(var3, var4, P);
            var4 = a(var3, var4, S);
            var3[var4++] = (byte)C;
            var3[var4++] = (byte)z;
            var3[var4++] = (byte)A;

            for (int var5 = 0; var5 < 10; var5++) {
               var4 = a(var3, var4, i[var5]);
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

      if (z < 1) {
         z = 1;
      }

      if (z > 10) {
         z = 10;
      }

      try {
         if (var1 != null) {
            var1.closeRecordStore();
         }
      } catch (Exception var7) {
      }

      System.gc();
   }

   public static final void a(c var0) {
      if (n) {
         var0.j = aG++;

         for (int var1 = 0; var1 < aI; var1++) {
            if (var0.j == p[var1]) {
               return;
            }
         }
      } else {
         var0.j = -1;
      }

      if (var0.e == -1) {
         if (ao < 48) {
            a[ao] = var0;
            ao++;
            return;
         }
      } else if (var0.e == 0) {
         if (ap < 48) {
            b[ap] = var0;
            ap++;
            return;
         }
      } else if (var0.e == 3) {
         if (ar < 128) {
            d[ar] = var0;
            ar++;
            return;
         }
      } else if (aq < 128) {
         c[aq] = var0;
         aq++;
         if (var0.f == 458754) {
            e[as] = var0;
            as++;
         }

         if (var0.f == 196621) {
            at++;
         }

         if (var0.f == 10) {
            f[au] = var0;
            au++;
         }
      }
   }

   public static final void b(c var0) {
      if (var0 != null) {
         if (var0.j != -1 && aH < o.length) {
            o[aH++] = var0.j;
         }

         if (var0.e == -1) {
            ao = a(var0, a, ao);
         } else if (var0.e == 0) {
            ap = a(var0, b, ap);
         } else if (var0.e == 3) {
            ar = a(var0, d, ar);
         } else {
            if (var0.f == 458754) {
               for (int var1 = 0; var1 < as; var1++) {
                  if (e[var1] == var0) {
                     e[var1] = e[as - 1];
                     e[as - 1] = null;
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
                  if (f[var2] == var0) {
                     f[var2] = f[au - 1];
                     f[au - 1] = null;
                     au--;
                     break;
                  }
               }
            }

            aq = a(var0, c, aq);
         }
      }
   }

   public static final int a(c var0, c[] var1, int var2) {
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
      a.a = 0;
      a.b = 0;
      be = 0;
      bf = 0;
      c = null;
      b = null;
      d = null;
      c = null;
      e = null;
      d = null;
      f = null;
      e = null;
      n = null;
      a = (short[][])null;
      a = null;
      g = null;
      f = null;
      b.a(3);
      az = -1;
      if (h || aB != A) {
         k();
      }

      System.gc();
      ae();
   }

   private static void ae() {
      for (int var0 = 0; var0 < 48; var0++) {
         a[var0] = null;
      }

      ao = 0;

      for (int var1 = 0; var1 < 48; var1++) {
         b[var1] = null;
      }

      ap = 0;

      for (int var2 = 0; var2 < 128; var2++) {
         c[var2] = null;
      }

      aq = 0;

      for (int var3 = 0; var3 < 128; var3++) {
         d[var3] = null;
      }

      ar = 0;

      for (int var4 = 0; var4 < 128; var4++) {
         e[var4] = null;
      }

      as = 0;
      at = 0;

      for (int var5 = 0; var5 < 128; var5++) {
         f[var5] = null;
      }

      au = 0;
      af();
   }

   private static void af() {
      d = 0;
      e = 1;
      c = null;
      al = 0;
      am = 0;
      Y = -1;
      q = true;
      g = false;
      o = false;
      ac = 0;
      aa = -1;
      aX = -1;
      an = -1;
      p = false;
      System.gc();
   }

   private static void m(int var0) {
      az = var0;
      System.gc();
      a("/l0a", true);
      b = a(12 + var0, false);
      c = a(36 + var0, false);
      d = a(60 + var0, false);
      byte[] var1 = a(0 + var0, false);
      byte[] var2 = a(24 + var0, false);
      byte[] var3 = a(48 + var0, false);
      u();
      System.gc();
      av = var2[0] & 255;
      aw = var2[1] & 255;
      ax = av * aw;
      b = a(b, ax);
      c = a(c, ax);
      d = a(d, ax);
      System.gc();
      a("/l0b", true);
      g = a(12 + var0, false);
      f = a(0 + var0, false);
      b.a(3, a(24 + var0, false), a(36 + var0, false));
      u();
      System.gc();

      try {
         av = var2[0] & 255;
         aw = var2[1] & 255;
         ax = av * aw;
         int var4;
         c = new short[var4 = var1[2] & 0xFF];
         int var5 = 0;
         int var6 = 3;

         while (var5 < var4) {
            c[var5] = (short)((var1[var6++] & 255) + ((var1[var6++] & 255) << 8));
            var5++;
         }

         System.gc();
         d = new short[var5 = var2[2] & 0xFF];
         var6 = 0;
         int var7 = 3;

         while (var6 < var5) {
            d[var6] = (short)((var2[var7++] & 255) + ((var2[var7++] & 255) << 8));
            var6++;
         }

         System.gc();
         e = new short[var6 = var3[2] & 0xFF];
         var7 = 0;
         int var8 = 3;

         while (var7 < var6) {
            e[var7] = (short)((var3[var8++] & 255) + ((var3[var8++] & 255) << 8));
            var7++;
         }

         System.gc();
      } catch (Exception var9) {
      }

      a.a = 0;
      a.b = 0;
      j++;
      b = new a[3];
      System.gc();
      ah();
      ai();
      System.gc();
      am();
      ak();
      ag();
      aj();
   }

   private static byte[] a(byte[] var0, int var1) {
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
         b[0] = new a();
         b[0].a(a(0, false), 0);
         u();
      } catch (Exception var1) {
      }
   }

   private static void ah() {
      try {
         a("/s1bk", true);
         b[1] = new a();
         b[1].a(a(0, false), 0);
         u();
      } catch (Exception var1) {
      }
   }

   private static void ai() {
      try {
         a("/s1lm", true);
         b[2] = new a();
         b[2].a(a(0, false), 0);
         u();
      } catch (Exception var1) {
      }
   }

   private static void aj() {
      try {
         a = new Image[c.length];
         if (az == 11) {
            b[0].c = 1;
         } else {
            b[0].c = 0;
         }

         for (int var0 = 0; var0 < c.length; var0++) {
            if (c[var0] >= 0) {
               a[var0] = Image.createImage(20, 20);
               b[0].a(a[var0].getGraphics(), c[var0], 0, 0, 0);
               System.gc();
            }
         }
      } catch (Exception var1) {
      }

      b[0] = null;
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
            short var7 = d[c[var6] & 0xFF];
            short var8 = e[d[var6] & 0xFF];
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
         n = new int[var3];

         for (int var17 = 0; var17 < var3; var17++) {
            n[var17] = var0[var17] | var1[var17] << 16;
         }

         System.gc();

         for (int var18 = 0; var18 < ay; var18++) {
            int var25 = var18;

            for (int var28 = var18; var28 < ay; var28++) {
               if (n[var28] < n[var25]) {
                  var25 = var28;
               }
            }

            if (var25 != var18) {
               int var29 = n[var18];
               n[var18] = n[var25];
               n[var25] = var29;
            }
         }

         a = new short[var3][];
      } catch (Exception var13) {
      }

      try {
         f = new short[ax];
         e = new byte[var3];
         System.gc();

         for (int var19 = 0; var19 < ax; var19++) {
            short var26 = d[c[var19] & 0xFF];
            short var30 = e[d[var19] & 0xFF];
            int var32 = var26 | var30 << 16;
            int var33 = -1;

            for (int var34 = 0; var34 < var3; var34++) {
               if (n[var34] == var32) {
                  var33 = var34;
                  if (var26 >= 0) {
                     e[var34] = a[var26];
                  }
                  break;
               }
            }

            f[var19] = (short)var33;
         }

         c = null;
         d = null;
         d = null;
         e = null;
         System.gc();
      } catch (Exception var12) {
      }

      try {
         for (int var20 = 0; var20 < ay; var20++) {
            short var27 = (short)(n[var20] & 65535);
            short var31 = (short)(n[var20] >> 16);
            if (var27 < 0) {
               a[var20] = null;
            } else {
               if (var31 < 0) {
                  var31 = 0;
               }

               a[var20] = a(var27, var31);
            }

            System.gc();
         }

         n = null;
      } catch (Exception var11) {
      }

      b[1] = null;
      b[2] = null;
      System.gc();
   }

   public static final int a(int var0, int var1) {
      if (var0 >= 0 && var0 < av && var1 >= 0 && var1 < aw) {
         short var2;
         return (var2 = f[var0 + var1 * av]) < 0 ? 0 : e[var2];
      } else {
         return -1;
      }
   }

   public static final void k() {
      aD = -1;
      aE = -1;
      m = false;
      aF = 0;
      b = (int[][])null;
      aH = 0;
      aA = 0;
      aI = 0;
   }

   public static final void l() {
      aB = A;
      aA = 0;
      b = new int[128][];
      System.gc();

      for (int var0 = 0; var0 < aq; var0++) {
         if (c[var0].f != 458754 && c[var0].f != 10 && c[var0].f != 262145 && c[var0].f != 196622) {
            b[aA] = c[var0].b();
            aA++;
         }
      }

      for (int var1 = 0; var1 < aH; var1++) {
         p[var1] = o[var1];
      }

      aI = aH;
      aC = h;
   }

   public static final void m() {
      if (aB == A) {
         for (int var0 = 0; var0 < aI; var0++) {
            o[var0] = p[var0];
         }

         aH = aI;

         for (int var2 = 0; var2 < aq; var2++) {
            for (int var1 = 0; var1 < aA; var1++) {
               if (b[var1][0] == c[var2].j) {
                  c[var2].a(b[var1]);
               }
            }
         }

         h = aC;
      }
   }

   public static final void a(int var0, int var1, boolean var2, int var3) {
      aD = var0 << 8;
      aE = var1 << 8;
      m = var2;
      aF = var3;
      l();
   }

   public static final void n() {
      aG = 0;
      n = true;
      int var5 = 0;
      int[] var6 = new int[17];
      int[] var7 = new int[14];
      byte[] var8 = f;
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
         if (h) {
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
                  m = var7[0] != 0;
               }

               a(b);
               b.a(aD, aE, m);
               s();
               a.a = be;
               a.b = bf;
               q = true;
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
            new c(var10, var11, var1, var2, var7);
         }
      }

      n = false;
      m();
      if (aF != 0) {
         b(aF, 1);
      }

      System.gc();
   }

   public static final void d(int var0) {
      o = true;
      aK = 19;
      aL = 0;
      aM = 1;

      for (aN = (g[aM] & 255) + ((g[aM + 1] & 255) << 8); aL < var0; aN = (g[aM] & 255) + ((g[aM + 1] & 255) << 8)) {
         aL++;
         aM = aM + 2 + aN;
      }

      aM += 2;
      aN = aN + aM;
      aO = aM;
      aP = 0;
      aQ = 0;
      b.g |= 536870912;
      aR = a.a & -256;
      aS = a.b & -256;
      aT = 0;
      aU = 0;
      aV = 0;
      g = new c[16];
      q = new int[32];
      Y = -1;
      if (var0 == 0 && (az == 0 || az == 2 || az == 8)) {
         aK = 9;
         p();
         aK = 8;
         p();
      }
   }

   public static final void o() {
      if (o) {
         o = false;
         aX = -1;
         c.q = -1;
         b.g |= Integer.MIN_VALUE;
         b.g &= -536870913;
         b.g &= -8388609;
         b.g &= -524289;
         b.k = 1;
         if ((b.g & 262144) != 0) {
            b.a(47);
         } else {
            b.a(0);
         }

         for (int var0 = 0; var0 < as; var0++) {
            e[var0].g &= -8388609;
         }

         if (g != null && g[0] != null) {
            if ((g[0].g & 1) != 0) {
               b.g |= 1;
            } else {
               b.g &= -2;
            }

            b.a = g[0].a;
            b.b = g[0].b - 2048;
            int var1 = g[0].n;
            if (g[0].n == 63 || var1 == 107 || var1 == 65) {
               b.g |= 524288;
               b.k = 27;
               b.l = 63;
               b.b[7] = -1;
               b.b[6] = -1;
               b.b[11] = -1;
               b.b[12] = -1;
               b.a(b.l);
            }
         }

         g = null;
         q = null;
      }
   }

   public static final void p() {
      if (aK == 9) {
         b.g &= Integer.MAX_VALUE;
         b.g |= 8388608;

         for (int var0 = 0; var0 < as; var0++) {
            e[var0].g |= 8388608;
         }

         for (int var8 = 0; var8 < aq; var8++) {
            if (c[var8].f == 10) {
               c[var8].b[2] = 0;
               c[var8].b[3] = 0;
            }
         }
      }

      if (aK < 9) {
         if (aK == 0 && aW > 0) {
            aW--;
            if (aW == 0) {
               aX = -1;
               f |= 2;
            }
         }

         if ((aO != aN || aQ != 0) && ((bs & 65568) == 0 || g[0] == null)) {
            if (aV > 0) {
               aR = ((aV - 1) * aR + aT) / aV;
               aS = ((aV - 1) * aS + aU) / aV;
               aV--;
            }

            for (int var9 = 0; var9 < 16; var9++) {
               c var1;
               if ((var1 = g[var9]) != null && (var1.g & 536870912) == 0) {
                  if ((var1.g & 134217728) != 0 && var1.a()) {
                     var1.a();
                     var1.c = 0;
                     var1.d = 0;
                  }

                  var1.b();
               }
            }

            while (aQ <= 0) {
               if (aO >= aN) {
                  return;
               }

               int var10 = aO;
               byte var11 = g[aO++];
               aP++;
               switch (var11) {
                  case 11:
                     int var24 = ((g[aO++] & 255) + ((g[aO++] & 255) << 8) << 2) / 5;
                     int var34 = ((g[aO++] & 255) + ((g[aO++] & 255) << 8) << 2) / 5;
                     int var38 = g[aO++] & 255;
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
                     int var23 = g[aO++] & 255;
                     int var33 = g[aO++] & 255;
                     int var37 = g[aO++] & 255;
                     int var5 = ((g[aO++] & 255) + ((g[aO++] & 255) << 8) << 2) / 5;
                     int var6 = ((g[aO++] & 255) + ((g[aO++] & 255) << 8) << 2) / 5;
                     int var7 = g[aO++] & 255;
                     g[var23] = new c(var33, var37, var5, var6, var7);
                     if (var37 == 0) {
                        g[var23].g |= 67108864;
                     }
                     break;
                  case 22:
                     int var22 = g[aO++] & 255;
                     g[var22] = null;
                     break;
                  case 23:
                     int var21 = g[aO++] & 255;
                     int var32 = (g[aO++] & 255) + ((g[aO++] & 255) << 8) + ((g[aO++] & 255) << 16) + ((g[aO++] & 255) << 24);
                     g[var21].g |= var32;
                     break;
                  case 24:
                     int var20 = g[aO++] & 255;
                     int var31 = (g[aO++] & 255) + ((g[aO++] & 255) << 8) + ((g[aO++] & 255) << 16) + ((g[aO++] & 255) << 24);
                     g[var20].g &= ~var31;
                     break;
                  case 25:
                     int var19 = g[aO++] & 255;
                     int var30;
                     if ((var30 = g[aO++] & 255) == 255) {
                        var30 = -1;
                     }

                     int var36;
                     if ((var36 = g[aO++] & 255) == 255) {
                        var36 = -1;
                     }

                     if (var30 < 0 && var36 < 0) {
                        g[var19].p = 0;
                     } else {
                        g[var19].n = var30;
                        g[var19].o = var36;
                        g[var19].p = -1;
                     }
                     break;
                  case 26:
                     int var18 = g[aO++] & 255;
                     int var29 = g[aO++] & 255;
                     g[var18].a(var29);
                     break;
                  case 27:
                     int var17 = g[aO++] & 255;
                     int var28 = g[aO++] & 255;
                     int var35 = g[aO++] & 255;
                     g[var17].a(var28 + q[var35]);
                     break;
                  case 29:
                     int var16 = g[aO++] & 255;
                     g[var16].a();
                     break;
                  case 30:
                     int var15 = g[aO++] & 255;
                     int var27 = ((g[aO++] & 255) + ((g[aO++] & 255) << 8) << 2) / 5;
                     int var4 = ((g[aO++] & 255) + ((g[aO++] & 255) << 8) << 2) / 5;
                     g[var15].a = var27 << 8;
                     g[var15].b = var4 << 8;
                     break;
                  case 33:
                     int var14 = g[aO++] & 255;
                     int var26 = g[aO++] & 255;
                     g[var14].l = var26;
                     break;
                  case 41:
                     int var13 = g[aO++] & 255;
                     if (!g[var13].a()) {
                        aO = var10;
                        aP--;
                        return;
                     }
                     break;
                  case 42:
                     aQ = g[aO++] & 255;
                     break;
                  case 43:
                     int var12 = g[aO++] & 255;
                     int var25 = g[aO++] & 255;
                     b(var12, var25);
                     break;
                  case 46:
                     int var2 = g[aO++] & 255;
                     int var3 = g[aO++] & 255;
                     q[var2] = var3;
               }

               if (aO == aN) {
                  return;
               }
            }

            aQ--;
         } else {
            o();
            if ((A == 1 && aL == 0 || A == 3 && aL == 0 || A == 4 && aL == 2 || A == 9 && aL == 0) && az != 11) {
               b(255, 0);
            }
         }
      }
   }

   public static final void q() {
      if (aK < 9) {
         int var0 = 0;

         try {
            for (var0 = 15; var0 >= 0; var0--) {
               if (g[var0] != null) {
                  g[var0].a(a);
               }
            }
         } catch (Exception var2) {
            System.out.println("_aSprInstances[i]._type " + g[var0].f);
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

         f |= 1;
         f |= 2;
      }

      if ((f & 1) != 0) {
         f &= -2;
         a.setColor(0);
         a.fillRect(0, 0, 352, 29 + var0);
         a.setColor(-3407872);
         a.drawLine(0, 28 + var0, 352, 28 + var0);
         a.setColor(-8978432);
         a.fillRect(0, 26 + var0, 352, 2);
      }

      if ((f & 2) != 0) {
         f &= -3;
         a.setColor(0);
         a.fillRect(0, 387 - var1, 352, var1 + 29);
         a.setColor(-3407872);
         a.drawLine(0, 387 - var1, 352, 387 - var1);
         a.setColor(-8978432);
         a.fillRect(0, 388 - var1, 352, 2);
         if (aX != -1) {
            c.c = 0;
            c.c = 2;
            c.b(a, a(3, aX), 176, 359, 3);
         }
      }

      if (g != null && g[0] != null) {
         a(a, 38, 35);
      }
   }

   public static final void b(int var0, int var1) {
      if (var0 == 1) {
         f |= 2;
      } else if (var0 == 2) {
         aW = var1;
      } else if (var0 == 3) {
         aX = var1;
         f |= 2;
      } else if (var0 >= 100 && var0 <= 199) {
         for (int var2 = 0; var2 < aq; var2++) {
            if (c[var2].h == var0) {
               c[var2].c(var1);
            }
         }

         for (int var3 = 0; var3 < ar; var3++) {
            if (d[var3].h == var0) {
               d[var3].c(var1);
            }
         }
      } else if (var0 == 241) {
         b.m -= var1;
         if (b.m < 0) {
            b.m = 0;
         }
      } else if (var0 == 242) {
         b.m += var1;
         if (b.m > 100) {
            b.m = 100;
         }
      } else if (var0 == 243) {
         b.b[5] = b.b[5] - var1;
         if (b.b[5] < 0) {
            b.b[5] = 0;
         }
      } else if (var0 == 244) {
         b.b[5] = b.b[5] + var1;
         if (b.b[5] > 100) {
            b.b[5] = 100;
         }
      } else if (var0 == 250) {
         a(var1);
      } else if (var0 == 251) {
         d(var1);
      } else if (var0 == 255) {
         l(var1);
      } else if (var0 == 254) {
         p = var1 == 1;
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
         if (!c.a) {
            h++;
         }

         if (o) {
            p();
         } else {
            b.g &= -1048577;
            b.b[0] = 0;

            for (int var0 = 0; var0 < as; var0++) {
               e[var0].b[0] = 0;
            }

            for (int var2 = 0; var2 < aq; var2++) {
               if ((c[var2].g & 1073741824) != 0 || c[var2].a(1)) {
                  c[var2].d();
               }
            }
         }
      } catch (Exception var1) {
      }
   }

   public static final void s() {
      if (p) {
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
         c var0 = b;
         if (c != null) {
            var0 = c;
         }

         if (c == null && ((var0.g & 524288) == 0 || c.d == null || c.e == null)) {
            be = -var0.a + ((var0.g & 1) == 0 ? 23808 : 47872);
         } else {
            be = -var0.a + 35840;
         }

         bf = -var0.b + 48640;
         if (c == null && (var0.g & 131072) != 0) {
            bf -= 8192;
         }

         if (!p && b.m <= 0) {
            be = -var0.a + 35840;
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
      boolean var2 = q;
      if (!q) {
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

      q = false;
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

               b(b, var0 + var6, var7, var9);
               var6 += av;
               var9 += 20;
            }
         } else if (var3 == 1) {
            int var14 = var7;

            for (int var16 = var0; var16 < var4; var16++) {
               if (var14 >= 380) {
                  var14 -= 380;
               }

               b(b, var16 + var6, var14, var8);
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

                  b(b, var17 + var11, var15, var12);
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
      if (o && aK == 0) {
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
      a.drawImage(a, var4, var5, 0);
   }

   private static int b(int var0, int var1) {
      if (var1 == 255) {
         return 255;
      }

      int var2;
      return (var2 = (var0 << 8) / (255 - var1)) > 255 ? 255 : var2;
   }

   private static void am() {
      if (b == null) {
         short[] var0 = b[1].a[0];
         short[] var1 = b[2].a[0];
         int var2 = var0.length;
         int var3;
         b = new short[var3 = var1.length][];

         for (int var4 = 0; var4 < var3; var4++) {
            b[var4] = new short[var2];
         }

         for (int var11 = 0; var11 < var3; var11++) {
            for (int var5 = 0; var5 < var2; var5++) {
               short var6 = var0[var5];
               short var7 = var1[var11];
               int var8 = b((var6 & 3840) >> 4, (var7 & 3840) >> 4);
               int var9 = b(var6 & 240, var7 & 240);
               int var10 = b((var6 & 15) << 4, (var7 & 15) << 4);
               if ((var8 & 8) == 8) {
                  var8 |= 16;
               }

               if ((var9 & 8) == 8) {
                  var9 |= 16;
               }

               if ((var10 & 8) == 8) {
                  var10 |= 16;
               }

               b[var11][var5] = (short)(var6 & 61440 | (var8 & 240) << 4 | var9 & 240 | (var10 & 240) >> 4);
            }
         }
      }
   }

   private static short[] a(int var0, int var1) {
      short[] var2 = new short[528];
      byte[] var3 = b[1].g;
      int var4 = b[1].a[var0];
      int var5 = 0;

      while (var5 < 400) {
         int var6;
         if ((var6 = var3[var4++] & 255) > 127) {
            byte var7 = var3[var4++];
            var6 -= 128;

            while (var6-- > 0) {
               h[var5++] = var7;
            }
         } else {
            h[var5++] = (byte)var6;
         }
      }

      var3 = b[2].g;
      var4 = b[2].a[var1];

      for (int var12 = 0; var12 < 400; var4++) {
         var2[var12] = b[var3[var4] >> 4 & 15][h[var12] & 0xFF];
         var2[++var12] = b[var3[var4] & 15][h[var12] & 0xFF];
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
         if (b != null && (var4 = a[b[var1] & 0xFF]) != null) {
            var0.drawImage(var4, var2, var3, 0);
         }

         short var6;
         if ((var6 = f[var1]) >= 0 && a[var6] != null) {
            DirectUtils.getDirectGraphics(var0).drawPixels(a[var6], true, 0, 20, var2, var3, 20, 20, 0, 4444);
         }
      }
   }

   public static final void e(int var0) {
      bm = var0;
   }

   private static void an() {
      int var0 = -(av * 20 - 352 << 8) * 4 / 5;
      int var1 = -(aw * 20 - 358 << 8) * 4 / 5;
      if (o) {
         a.a = aR;
         a.b = aS;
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

         a.a = 3 * a.a + be >> 2;
         a.b = 3 * a.b + bf >> 2;
         if (bm > 0) {
            a.b = a.b + (bm % 2 == 0 ? bm << 7 : -(bm << 7));
            bm--;
         }
      }

      a.a = a.a * 5 >> 2;
      a.a &= -256;
      a.a = (a.a << 2) / 5;
      a.b = a.b * 5 >> 2;
      a.b &= -256;
      a.b = (a.b << 2) / 5;
      if (a.a > 0) {
         a.a = 0;
      }

      if (a.a < var0) {
         a.a = var0;
      }

      if (a.b > 0) {
         a.b = 0;
      }

      if (a.b < var1) {
         a.b = var1;
      }

      r = a.a >> 8 != bn || a.b >> 8 != bo;
      if (r) {
         bn = a.a >> 8;
         bo = a.b >> 8;
      }

      try {
         if (r) {
            for (int var2 = 0; var2 < ao; var2++) {
               a[var2].c();
            }
         }

         if (r) {
            for (int var11 = 0; var11 < ap; var11++) {
               b[var11].c();
            }
         }

         for (int var12 = 0; var12 < aq; var12++) {
            c[var12].c();
         }

         if (r) {
            for (int var13 = 0; var13 < ar; var13++) {
               d[var13].c();
            }
         }
      } catch (Exception var10) {
      }

      try {
         c(-(a.a >> 8), -(a.b >> 8));
         t();
      } catch (Exception var8) {
      }

      try {
         boolean var14 = false;
         byte var3 = 29;
         boolean var4 = false;
         int var5 = 358;
         if (o && aK == 0) {
            var3 = 45;
            var5 = 270;
         }

         if (an >= 0 && var3 + var5 > 352) {
            var5 = 352 - var3;
         }

         b(0, var3, 352, var5);

         for (int var6 = 0; var6 < ao; var6++) {
            if (a[var6].a(4)) {
               a[var6].a(a);
            }
         }

         for (int var15 = 0; var15 < ap; var15++) {
            if ((b[var15].g & -2147483648) != 0 || b[var15].a(4)) {
               b[var15].a(a);
            }
         }

         for (int var16 = 1; var16 <= 2; var16++) {
            for (int var7 = 0; var7 < aq; var7++) {
               if (c[var7].e == var16 && ((c[var7].g & -2147483648) != 0 || c[var7].a(4))) {
                  c[var7].a(a);
               }
            }
         }

         if (o) {
            q();
         }

         for (int var17 = 0; var17 < ar; var17++) {
            if ((d[var17].g & -2147483648) != 0 || d[var17].a(4)) {
               d[var17].a(a);
            }
         }

         if (!h && A == 1) {
            ao();
         }

         if (c.a) {
            ap();
         }

         if (!h && (A == 4 || A == 7)) {
            aq();
         }
      } catch (Exception var9) {
      }
   }

   private static void ao() {
      if (bp == 0) {
         bp = 1;

         for (int var0 = 0; var0 < 32; var0++) {
            r[var0] = 0 + Math.abs(a.nextInt()) % 704;
            s[var0] = 29 + Math.abs(a.nextInt()) % 358;
         }
      }

      a.setColor(3355511);

      for (int var1 = 0; var1 < 16; var1++) {
         a.drawLine(r[var1], s[var1], r[var1] - 2, s[var1] + 4);
      }

      a.setColor(5592473);

      for (int var2 = 0; var2 < 16; var2++) {
         a.drawLine(r[var2] - 2, s[var2] + 4, r[var2] - 4, s[var2] + 8);
      }

      a.setColor(2237030);

      for (int var3 = 16; var3 < 32; var3++) {
         a.drawLine(r[var3], s[var3], r[var3] - 6, s[var3] + 12);
      }

      a.setColor(4473992);

      for (int var4 = 16; var4 < 32; var4++) {
         a.drawLine(r[var4] - 6, s[var4] + 12, r[var4] - 8, s[var4] + 16);
      }

      a.setColor(6710954);

      for (int var5 = 16; var5 < 32; var5++) {
         a.drawLine(r[var5] - 8, s[var5] + 16, r[var5] - 10, s[var5] + 20);
      }

      if (!c.a) {
         for (int var6 = 0; var6 < 32; var6++) {
            r[var6] = r[var6] - 10;
            s[var6] = s[var6] + 20;
            if (r[var6] < 0 || s[var6] > 387) {
               r[var6] = 0 + Math.abs(a.nextInt()) % 704;
               s[var6] = 29 + Math.abs(a.nextInt()) % 16 - 16;
            }
         }
      }
   }

   private static void ap() {
      int var0 = 0 + ((a.a + b.a >> 8) * 5 >> 2);
      int var1 = 29 + (((a.b + b.b >> 8) - 8 - 8) * 5 >> 2);
      if (bq == 0) {
         bq = 1;

         for (int var2 = 0; var2 < 40; var2++) {
            int var3 = Math.abs(a.nextInt()) % 360;
            u[var2] = 10 * c.b(var3);
            v[var2] = 10 * c.a(var3);
            t[var2] = Math.abs(a.nextInt()) % 200;
         }
      }

      for (int var9 = 0; var9 < 40; var9++) {
         t[var9]--;
         if (t[var9] <= 0) {
            int var11 = Math.abs(a.nextInt()) % 360;
            u[var9] = 10 * c.b(var11);
            v[var9] = 10 * c.a(var11);
            t[var9] = 200;
         }
      }

      a.setColor(0);

      for (int var10 = 0; var10 < 40; var10++) {
         int var12 = t[var10];
         int var4 = u[var10] + var12 * c.b(var12 * 10) >> 9;
         int var5 = v[var10] + var12 * c.a(var12 * 10) >> 9;
         int var6 = t[var10] + 1;
         int var7 = u[var10] + var6 * c.b(var6 * 10) >> 9;
         int var8 = v[var10] + var6 * c.a(var6 * 10) >> 9;
         a.drawLine(var0 + var4, var1 + var5, var0 + var7, var1 + var8);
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

      var0 = ((var0 + (a.a >> 8)) * 5 >> 2) + 0;
      var1 = ((var1 + (a.b >> 8)) * 5 >> 2) + 29;
      if (var0 >= -352 && var0 <= 704 && var1 >= -329 && var1 <= 745) {
         if (br == 0) {
            br = 1;

            for (int var2 = 0; var2 < 40; var2++) {
               int var3 = Math.abs(a.nextInt()) % 360;
               x[var2] = 2 * c.b(var3);
               y[var2] = 2 * c.a(var3);
               w[var2] = Math.abs(a.nextInt()) % 20;
            }
         }

         if (!c.a) {
            for (int var8 = 0; var8 < 40; var8++) {
               w[var8]--;
               if (w[var8] <= 0) {
                  int var13 = Math.abs(a.nextInt()) % 360;
                  x[var8] = 2 * c.b(var13);
                  y[var8] = 2 * c.a(var13);
                  w[var8] = 20;
               }
            }
         }

         a.setColor(0);

         for (int var9 = 0; var9 < 10; var9++) {
            int var14;
            int var4 = (var14 = w[var9]) * x[var9] >> 8;
            int var5 = var14 * y[var9] >> 8;
            a.drawLine(var0 + var4, var1 + var5, var0 + var4 + (var4 >> 1), var1 + var5 + (var5 >> 1));
         }

         a.setColor(51);

         for (int var10 = 10; var10 < 20; var10++) {
            int var15;
            int var18 = (var15 = w[var10]) * x[var10] >> 8;
            int var21 = var15 * y[var10] >> 8;
            a.drawLine(var0 + var18, var1 + var21, var0 + var18 + (var18 >> 1), var1 + var21 + (var21 >> 1));
         }

         a.setColor(13421823);

         for (int var11 = 20; var11 < 30; var11++) {
            int var16;
            int var19 = (var16 = 20 - w[var11]) * x[var11] >> 8;
            int var22 = var16 * y[var11] >> 8;
            a.drawLine(var0 + var19, var1 + var22, var0 + var19 + (var19 >> 1), var1 + var22 + (var22 >> 1));
         }

         a.setColor(16777215);

         for (int var12 = 30; var12 < 40; var12++) {
            int var17;
            int var20 = (var17 = 20 - w[var12]) * x[var12] >> 8;
            int var23 = var17 * y[var12] >> 8;
            a.drawLine(var0 + var20, var1 + var23, var0 + var20 + (var20 >> 1), var1 + var23 + (var23 >> 1));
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
         bu = a(var1);
         if ((bu & 1028) != 0) {
            long var2 = System.currentTimeMillis();
            if (bx == 1 && var2 - c < 500L) {
               bx = 2;
               c = 0L;
            } else {
               bx = 1;
               c = var2;
            }
         }

         if ((bu & 4112) != 0) {
            long var4 = System.currentTimeMillis();
            if (bx == 3 && var4 - c < 500L) {
               bx = 4;
               c = 0L;
            } else {
               bx = 3;
               c = var4;
            }
         }

         if ((bu & 8256) != 0) {
            long var5 = System.currentTimeMillis();
            if (bx == 5 && var5 - c < 500L) {
               bx = 6;
               c = 0L;
               return;
            }

            bx = 5;
            c = var5;
         }
      }
   }

   public final void keyRepeated(int var1) {
      if (bw <= 0) {
         bu = a(var1);
      }
   }

   public final void keyReleased(int var1) {
      int var2 = a(var1);
      if ((bs & var2) != 0) {
         bu &= ~var2;
      } else {
         bv |= var2;
      }
   }

   private static int a(int var0) {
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

   public static final String a(int var0, int var1) {
      return b.a(var0, var1);
   }

   private static void a(Graphics var0, int var1, int var2, int var3, int var4) {
      var0.setClip(var1, var2, var3, var4);
   }

   private static void b(int var0, int var1, int var2, int var3) {
      a.setClip(var0, var1, var2, var3);
   }

   private static void c(int var0, int var1, int var2, int var3) {
      b.setClip(var0, var1, var2, var3);
   }

   static {
      a = Image.createImage(380, 420);
      b = a.getGraphics();
   }
}
