import com.nokia.mid.ui.DirectUtils;
import javax.microedition.lcdui.Graphics;

public final class a {
   public static short[] a = new short[40960];
   public byte[] a;
   public byte[] b;
   public short[] b;
   public byte[] c;
   public byte[] d;
   public byte[] e;
   public short[] c;
   public byte[] f;
   public int[][] a;
   public int a;
   public short[][] a;
   public int b;
   public int c;
   public boolean a;
   public short a;
   public byte[] g;
   public int[] a;
   public short[][][] a;
   public static int d;
   public static int e;
   private int h = 0;
   public static int f = -1;
   public static int g = -1;
   public static byte[] h;

   public final void a(byte[] var1, int var2) {
      try {
         System.gc();
         var2++;
         var2++;
         boolean var3 = false;
         var2++;
         var2++;
         var2++;
         var2++;
         boolean var4 = false;
         short var5;
         if ((var5 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.a = new byte[var5 << 1];
            System.arraycopy(var1, var2, this.a, 0, this.a.length);
            var2 += this.a.length;
         }

         short var6;
         if ((var6 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.d = new byte[var6 << 2];
            System.arraycopy(var1, var2, this.d, 0, this.d.length);
            var2 += this.d.length;
         }

         short var7;
         if ((var7 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.b = new byte[var7];
            this.b = new short[var7];

            for (int var8 = 0; var8 < var7; var8++) {
               this.b[var8] = var1[var2++];
               int var101 = ++var2;
               var2++;
               this.b[var8] = (short)((var1[var101] & 255) + ((var1[var2++] & 255) << 8));
            }

            int var51 = var7 << 2;
            this.c = new byte[var51];

            for (int var9 = 0; var9 < var51; var9++) {
               this.c[var9] = var1[var2++];
            }
         }

         short var52;
         if ((var52 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.f = new byte[var52 * 5];
            System.arraycopy(var1, var2, this.f, 0, this.f.length);
            var2 += this.f.length;
         }

         short var53;
         if ((var53 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.e = new byte[var53];
            this.c = new short[var53];

            for (int var10 = 0; var10 < var53; var10++) {
               this.e[var10] = var1[var2++];
               int var104 = ++var2;
               var2++;
               this.c[var10] = (short)((var1[var104] & 255) + ((var1[var2++] & 255) << 8));
            }
         }

         if (var5 <= 0) {
            System.gc();
         } else {
            short var54 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8));
            this.b = var1[var2++] & 255;
            int var11 = var1[var2++] & 255;
            this.a = new short[16][];

            for (int var12 = 0; var12 < this.b; var12++) {
               this.a[var12] = new short[var11];
               switch (var54) {
                  case -30584:
                     for (int var56 = 0; var56 < var11; var56++) {
                        int var60;
                        if (((var60 = ((var1[var2++] & 240) >> 4) + (var1[var2++] & 240) + ((var1[var2++] & 240) << 4) + ((var1[var2++] & 240) << 8)) & 61440)
                           != 61440) {
                           this.a = true;
                        }

                        this.a[var12][var56] = (short)(var60 & 65535);
                     }
                     break;
                  case 17476:
                     for (int var13 = 0; var13 < var11; var13++) {
                        int var14;
                        if (((var14 = (var1[var2++] & 255) + ((var1[var2++] & 255) << 8)) & 61440) != 61440) {
                           this.a = true;
                        }

                        this.a[var12][var13] = (short)(var14 & 65535);
                     }
               }
            }

            this.a = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8));
            if (var5 > 0) {
               this.a = new int[var5];
               short var55 = 0;
               int var57 = var2;

               for (int var61 = 0; var61 < var5; var61++) {
                  short var15 = (short)((var1[var57++] & 255) + ((var1[var57++] & 255) << 8));
                  this.a[var61] = var55;
                  var57 += var15;
                  var55 += var15;
               }

               this.g = new byte[var55];

               for (int var62 = 0; var62 < var5; var62++) {
                  short var63 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8));
                  System.arraycopy(var1, var2, this.g, this.a[var62], var63);
                  var2 += var63;
               }
            }

            this.a = new int[16][];
            this.a = -1;
            System.gc();
         }
      } catch (Exception var16) {
      }
   }

   public final void a(int var1, int var2, int var3, int var4) {
      if (this.a != null) {
         if (var3 == -1) {
            var3 = (this.a.length >> 1) - 1;
         }

         if (this.a == null) {
            this.a = new short[this.b][][];
         }

         if (this.a[var1] == null) {
            this.a[var1] = new short[this.a.length >> 1][];
         }

         if (var4 >= 0) {
            for (int var5 = var2; var5 <= var3; var5++) {
               this.a[var1][var5] = this.a[var4][var5];
            }
         } else {
            int var10 = this.c;
            this.c = var1;

            for (int var6 = var2; var6 <= var3; var6++) {
               int var7 = var6 << 1;
               int var8 = this.a[var7] & 255;
               int var9 = this.a[var7 + 1] & 255;
               if (var8 > 0 && var9 > 0) {
                  this.a[var1][var6] = this.a(var6, 1);
               }
            }

            this.c = var10;
         }

         System.gc();
      }
   }

   public final void a(int var1, byte[] var2) {
      if (this.a[var1] == null) {
         int var3 = this.a.length >> 1;
         this.a[var1] = new int[var3];
         int var4 = 0;

         while (var4 < var3) {
            this.a[var1][var4] = var4++;
         }
      }

      if (var2 != null) {
         int var6 = 0;

         while (var6 < var2.length) {
            int var10 = (var2[var6++] & 255) + ((var2[var6++] & 255) << 8);
            int var5 = (var2[var6++] & 255) + ((var2[var6++] & 255) << 8);
            this.a[var1][var10] = var5;
         }
      }
   }

   public final int a(int var1, int var2) {
      return this.f[(this.c[var1] + var2) * 5 + 1] & 0xFF;
   }

   public final int a(int var1) {
      return this.e[var1] & 0xFF;
   }

   public final int b(int var1) {
      return this.b[var1] & 0xFF;
   }

   public final void a(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = (this.c[var2] + var3) * 5;
      int var10 = this.f[var9] & 255 | (this.f[var9 + 4] & 192) << 2;
      if ((var6 & 32) != 0) {
         if ((var6 & 1) != 0) {
            var7 += this.f[var9 + 2];
         } else {
            var7 -= this.f[var9 + 2];
         }

         if ((var6 & 2) != 0) {
            var8 += this.f[var9 + 3];
         } else {
            var8 -= this.f[var9 + 3];
         }
      }

      this.a(var1, var10, var4, var5, var6 ^ this.f[var9 + 4] & 15, var7, var8);
   }

   public final void a(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var2 << 2;
      byte var9 = this.c[var8++];
      byte var10 = this.c[var8++];
      int var11 = this.c[var8++] & 255;
      int var12 = this.c[var8] & 255;
      if ((var5 & 1) != 0) {
         var6 += var9 + var11;
      } else {
         var6 -= var9;
      }

      if ((var5 & 2) != 0) {
         var7 += var10 + var12;
      } else {
         var7 -= var10;
      }

      var1[0] = var3 - (var6 << 8);
      var1[1] = var4 - (var7 << 8);
      var1[2] = var1[0] + (var11 << 8);
      var1[3] = var1[1] + (var12 << 8);
   }

   public final void a(int[] var1, int var2, int var3, int var4, int var5) {
      int var6 = var2 << 1;
      var1[0] = var3;
      var1[1] = var4;
      var1[2] = var3 + ((this.a[var6] & 255) << 8);
      var1[3] = var4 + ((this.a[var6 + 1] & 255) << 8);
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = (this.c[var2] + var3) * 5;
      int var10 = this.f[var9] & 255 | (this.f[var9 + 4] & 192) << 2;
      if ((var6 & 32) != 0) {
         if ((var6 & 1) != 0) {
            var7 += this.f[var9 + 2];
         } else {
            var7 -= this.f[var9 + 2];
         }

         if ((var6 & 2) != 0) {
            var8 += this.f[var9 + 3];
         } else {
            var8 -= this.f[var9 + 3];
         }
      }

      this.a(var1, var10, var4 - var7, var5 - var8, var6 ^ this.f[var9 + 4] & 15, var7, var8);
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = this.b[var2] & 255;

      for (int var9 = 0; var9 < var8; var9++) {
         this.b(var1, var2, var9, var3, var4, var5, var6, var7);
      }
   }

   public final void b(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = this.b[var2] + var3 << 2;
      int var10 = this.d[var9 + 3] & 255;
      int var11 = this.d[var9] & 255 | (var10 & 192) << 2;
      if ((var6 & 1) != 0) {
         var4 -= this.d[var9 + 1];
      } else {
         var4 += this.d[var9 + 1];
      }

      if ((var6 & 2) != 0) {
         var5 -= this.d[var9 + 2];
      } else {
         var5 += this.d[var9 + 2];
      }

      if ((var10 & 16) != 0) {
         this.a(var1, var11, var4, var5, var6 ^ var10 & 15, var7, var8);
      } else {
         if ((var6 & 1) != 0) {
            var4 -= this.a[var11 << 1] & 255;
         }

         if ((var6 & 2) != 0) {
            var5 -= this.a[(var11 << 1) + 1] & 255;
         }

         this.a(var1, var11, var4, var5, var6 ^ var10 & 15);
      }
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5) {
      if (this.a >= 0) {
         var2 = this.a[this.a][var2];
      }

      int var6 = var2 << 1;
      int var7 = this.a[var6] & 255;
      int var8 = this.a[var6 + 1] & 255;
      if (var7 > 0 && var8 > 0) {
         int var9 = var1.getClipX();
         int var10 = var1.getClipY();
         int var11 = var1.getClipWidth();
         int var12 = var1.getClipHeight();
         if (var3 + var7 >= var9 && var4 + var8 >= var10 && var3 < var9 + var11 && var4 < var10 + var12) {
            short[] var13 = null;
            if (this.a != null && this.a[this.c] != null) {
               var13 = this.a[this.c][var2];
            }

            if (var13 != null || (var13 = this.a(var2, 0)) != null) {
               if ((var5 & 3) == 3) {
                  var5 &= -3;
                  short[] var14 = new short[var7 * var8];

                  for (int var15 = 0; var15 < var8; var15++) {
                     int var16 = (var8 - var15 - 1) * var7;
                     int var17 = var15 * var7;

                     for (int var18 = 0; var18 < var7; var18++) {
                        var14[var18 + var17] = var13[var18 + var16];
                     }
                  }

                  var13 = var14;
               }

               int var20 = ((var5 & 1) != 0 ? 8192 : 0) + ((var5 & 2) != 0 ? 16384 : 0);

               try {
                  DirectUtils.getDirectGraphics(var1).drawPixels(var13, this.a, 0, var7, var3, var4, var7, var8, var20, 4444);
               } catch (Exception var19) {
               }
            }
         }
      }
   }

   private short[] a(int var1, int var2) {
      if (this.g != null && this.a != null) {
         int var3 = var1 << 1;
         int var4 = this.a[var3] & 255;
         int var5 = this.a[var3 + 1] & 255;
         short[] var6 = a;
         if (var2 == 1) {
            var6 = new short[var4 * var5 + 7];
         }

         short[] var7;
         if ((var7 = this.a[this.c]) == null) {
            return null;
         }

         if (this.a == 512) {
            byte[] var8 = this.g;
            int var9 = this.a[var1];
            int var10 = 0;

            for (int var11 = var4 * var5; var10 < var11; var9++) {
               var6[var10++] = var7[var8[var9] >> 7 & 1];
               var6[var10++] = var7[var8[var9] >> 6 & 1];
               var6[var10++] = var7[var8[var9] >> 5 & 1];
               var6[var10++] = var7[var8[var9] >> 4 & 1];
               var6[var10++] = var7[var8[var9] >> 3 & 1];
               var6[var10++] = var7[var8[var9] >> 2 & 1];
               var6[var10++] = var7[var8[var9] >> 1 & 1];
               var6[var10++] = var7[var8[var9] & 1];
            }
         } else if (this.a == 1024) {
            byte[] var15 = this.g;
            int var19 = this.a[var1];
            int var30 = 0;

            for (int var38 = var4 * var5; var30 < var38; var19++) {
               var6[var30++] = var7[var15[var19] >> 6 & 3];
               var6[var30++] = var7[var15[var19] >> 4 & 3];
               var6[var30++] = var7[var15[var19] >> 2 & 3];
               var6[var30++] = var7[var15[var19] & 3];
            }
         } else if (this.a == 5632) {
            byte[] var16 = this.g;
            int var20 = this.a[var1];
            int var34 = 0;

            for (int var39 = var4 * var5; var34 < var39; var20++) {
               var6[var34++] = var7[var16[var20] >> 4 & 15];
               var6[var34++] = var7[var16[var20] & 15];
            }
         } else if (this.a == 22018) {
            byte[] var17 = this.g;
            int var21 = this.a[var1];
            int var36 = 0;
            int var40 = var4 * var5;

            while (var36 < var40) {
               var6[var36++] = var7[var17[var21++] & 0xFF];
            }
         } else if (this.a == 10225) {
            byte[] var18 = this.g;
            int var22 = this.a[var1];
            int var37 = 0;
            int var41 = var4 * var5;

            while (var37 < var41) {
               int var12;
               if ((var12 = var18[var22++] & 255) > 127) {
                  int var13 = var18[var22++] & 255;
                  short var14 = var7[var13];
                  var12 -= 128;

                  while (var12-- > 0) {
                     var6[var37++] = var14;
                  }
               } else {
                  var6[var37++] = var7[var12];
               }
            }
         }

         return var6;
      } else {
         return null;
      }
   }

   public final void a(int var1) {
      this.h = var1;
      System.out.println("SPACING: " + this.h);
   }

   public final void a() {
      this.h = (this.a[1] & 255) >> 1;
      System.out.println("SPACING: " + this.h);
   }

   public final void a(String var1) {
      d = 0;
      e = this.a[1] & 255;
      int var2 = 0;
      int var3 = f >= 0 ? f : 0;
      int var4 = g >= 0 ? g : var1.length();

      for (int var5 = var3; var5 < var4; var5++) {
         char var6;
         if ((var6 = var1.charAt(var5)) == 32) {
            var2 += (this.a[0] & 255) + this.d[1];
         } else if (var6 == 10) {
            if (var2 > d) {
               d = var2;
            }

            var2 = 0;
            e = e + this.h + (this.a[1] & 255);
         } else {
            if (var6 < 32) {
               if (var6 == 1) {
                  var5++;
                  continue;
               }

               if (var6 != 2) {
                  continue;
               }

               var6 = var1.charAt(++var5);
            } else {
               var6 = c(var6);
            }

            if (var6 >= this.b(0)) {
               var6 = 0;
            }

            int var7;
            if ((var7 = (this.d[var6 << 2] & 255) << 1) >= this.a.length) {
               var7 = 0;
               var6 = 0;
            }

            var2 += (this.a[var7] & 255) - this.d[(var6 << 2) + 1] + this.d[1];
         }
      }

      if (var2 > d) {
         d = var2;
      }

      if (d > 0) {
         d = d - this.d[1];
      }
   }

   public final void a(Graphics var1, String var2, int var3, int var4, int var5) {
      var4 -= this.d[2];
      if ((var5 & 43) != 0) {
         this.a(var2);
         if ((var5 & 8) != 0) {
            var3 -= d;
         } else if ((var5 & 1) != 0) {
            var3 -= d >> 1;
         }

         if ((var5 & 32) != 0) {
            var4 -= e;
         } else if ((var5 & 2) != 0) {
            var4 -= e >> 1;
         }
      }

      int var6 = var3;
      int var7 = var4;
      int var8 = this.c;
      int var9 = f >= 0 ? f : 0;
      int var10 = g >= 0 ? g : var2.length();

      for (int var11 = var9; var11 < var10; var11++) {
         char var12;
         if ((var12 = var2.charAt(var11)) == 32) {
            var6 += (this.a[0] & 255) + this.d[1];
         } else if (var12 == 10) {
            var6 = var3;
            var7 += this.h + (this.a[1] & 255);
         } else {
            if (var12 < 32) {
               if (var12 == 1) {
                  this.c = var2.charAt(++var11);
                  continue;
               }

               if (var12 != 2) {
                  continue;
               }

               var12 = var2.charAt(++var11);
            } else {
               var12 = c(var12);
            }

            if (var12 >= this.b(0)) {
               var12 = 0;
            }

            int var13;
            if ((var13 = (this.d[var12 << 2] & 255) << 1) >= this.a.length) {
               var13 = 0;
               var12 = 0;
            }

            this.b(var1, 0, var12, var6, var7, 0, 0, 0);
            var6 += (this.a[var13] & 255) - this.d[(var12 << 2) + 1] + this.d[1];
         }
      }

      this.c = var8;
   }

   private static int c(int var0) {
      return h[var0] & 0xFF;
   }

   public final void b(Graphics var1, String var2, int var3, int var4, int var5) {
      int var6 = 0;
      int var7 = var2.length();
      int[] var8 = new int[100];

      for (int var9 = 0; var9 < var7; var9++) {
         if (var2.charAt(var9) == '\n') {
            var8[var6++] = var9;
         }
      }

      var8[var6++] = var7;
      int var12 = this.h + (this.a[1] & 255);
      if ((var5 & 32) != 0) {
         var4 -= var12 * (var6 - 1);
      } else if ((var5 & 2) != 0) {
         var4 -= var12 * (var6 - 1) >> 1;
      }

      for (int var10 = 0; var10 < var6; var10++) {
         f = var10 > 0 ? var8[var10 - 1] + 1 : 0;
         g = var8[var10];
         this.a(var1, var2, var3, var4 + var10 * var12, var5);
      }

      f = -1;
      g = -1;
   }

   public static final short[] a(int var0, short[] var1) {
      if (var0 < 0) {
         return var1;
      }

      if (var0 == 0) {
         return null;
      }

      short[] var2 = new short[var1.length];
      switch (var0) {
         case 4:
            for (int var9 = 0; var9 < var1.length; var9++) {
               int var4 = var1[var9] & '\uf000';
               int var5 = (var1[var9] & 3840) >> 8;
               int var6 = (var1[var9] & 240) >> 4;
               int var7 = var1[var9] & 15;
               int var8 = (var5 + var7 + var6) / 3 & 15;
               var2[var9] = (short)(var8 << 8 | var8 << 4 | var8 | var4);
            }
            break;
         case 5:
            for (int var3 = 0; var3 < var1.length; var3++) {
               var2[var3] = (short)(var1[var3] & 32767);
            }
      }

      return var2;
   }
}
