import com.nokia.mid.ui.DirectUtils;
import javax.microedition.lcdui.Graphics;

// $VF: renamed from: a
public final class Sprite {
   // $VF: renamed from: a short[]
   public static short[] a_As = new short[40960];
   // $VF: renamed from: a byte[]
   public byte[] a_Ab;
   // $VF: renamed from: b byte[]
   public byte[] b_Ab;
   // $VF: renamed from: b short[]
   public short[] b_As;
   // $VF: renamed from: c byte[]
   public byte[] c_Ab;
   // $VF: renamed from: d byte[]
   public byte[] d_Ab;
   // $VF: renamed from: e byte[]
   public byte[] e_Ab;
   // $VF: renamed from: c short[]
   public short[] c_As;
   // $VF: renamed from: f byte[]
   public byte[] f_Ab;
   // $VF: renamed from: a int[][]
   public int[][] a_AAi;
   // $VF: renamed from: a int
   public int a_i;
   // $VF: renamed from: a short[][]
   public short[][] a_AAs;
   // $VF: renamed from: b int
   public int b_i;
   // $VF: renamed from: c int
   public int c_i;
   // $VF: renamed from: a boolean
   public boolean a_z;
   // $VF: renamed from: a short
   public short a_s;
   // $VF: renamed from: g byte[]
   public byte[] g_Ab;
   // $VF: renamed from: a int[]
   public int[] a_Ai;
   // $VF: renamed from: a short[][][]
   public short[][][] a_AAAs;
   // $VF: renamed from: d int
   public static int d_i;
   // $VF: renamed from: e int
   public static int e_i;
   // $VF: renamed from: h int
   private int h_i = 0;
   // $VF: renamed from: f int
   public static int f_i = -1;
   // $VF: renamed from: g int
   public static int g_i = -1;
   // $VF: renamed from: h byte[]
   public static byte[] h_Ab;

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
            this.a_Ab = new byte[var5 << 1];
            System.arraycopy(var1, var2, this.a_Ab, 0, this.a_Ab.length);
            var2 += this.a_Ab.length;
         }

         short var6;
         if ((var6 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.d_Ab = new byte[var6 << 2];
            System.arraycopy(var1, var2, this.d_Ab, 0, this.d_Ab.length);
            var2 += this.d_Ab.length;
         }

         short var7;
         if ((var7 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.b_Ab = new byte[var7];
            this.b_As = new short[var7];

            for (int var8 = 0; var8 < var7; var8++) {
               this.b_Ab[var8] = var1[var2++];
               int var101 = ++var2;
               var2++;
               this.b_As[var8] = (short)((var1[var101] & 255) + ((var1[var2++] & 255) << 8));
            }

            int var51 = var7 << 2;
            this.c_Ab = new byte[var51];

            for (int var9 = 0; var9 < var51; var9++) {
               this.c_Ab[var9] = var1[var2++];
            }
         }

         short var52;
         if ((var52 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.f_Ab = new byte[var52 * 5];
            System.arraycopy(var1, var2, this.f_Ab, 0, this.f_Ab.length);
            var2 += this.f_Ab.length;
         }

         short var53;
         if ((var53 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8))) > 0) {
            this.e_Ab = new byte[var53];
            this.c_As = new short[var53];

            for (int var10 = 0; var10 < var53; var10++) {
               this.e_Ab[var10] = var1[var2++];
               int var104 = ++var2;
               var2++;
               this.c_As[var10] = (short)((var1[var104] & 255) + ((var1[var2++] & 255) << 8));
            }
         }

         if (var5 <= 0) {
            System.gc();
         } else {
            short var54 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8));
            this.b_i = var1[var2++] & 255;
            int var11 = var1[var2++] & 255;
            this.a_AAs = new short[16][];

            for (int var12 = 0; var12 < this.b_i; var12++) {
               this.a_AAs[var12] = new short[var11];
               switch (var54) {
                  case -30584:
                     for (int var56 = 0; var56 < var11; var56++) {
                        int var60;
                        if (((var60 = ((var1[var2++] & 240) >> 4) + (var1[var2++] & 240) + ((var1[var2++] & 240) << 4) + ((var1[var2++] & 240) << 8)) & 61440)
                           != 61440) {
                           this.a_z = true;
                        }

                        this.a_AAs[var12][var56] = (short)(var60 & 65535);
                     }
                     break;
                  case 17476:
                     for (int var13 = 0; var13 < var11; var13++) {
                        int var14;
                        if (((var14 = (var1[var2++] & 255) + ((var1[var2++] & 255) << 8)) & 61440) != 61440) {
                           this.a_z = true;
                        }

                        this.a_AAs[var12][var13] = (short)(var14 & 65535);
                     }
               }
            }

            this.a_s = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8));
            if (var5 > 0) {
               this.a_Ai = new int[var5];
               int var55 = 0;
               int var57 = var2;

               for (int var61 = 0; var61 < var5; var61++) {
                  short var15 = (short)((var1[var57++] & 255) + ((var1[var57++] & 255) << 8));
                  this.a_Ai[var61] = var55;
                  var57 += var15;
                  var55 += var15;
               }

               this.g_Ab = new byte[var55];

               for (int var62 = 0; var62 < var5; var62++) {
                  short var63 = (short)((var1[var2++] & 255) + ((var1[var2++] & 255) << 8));
                  System.arraycopy(var1, var2, this.g_Ab, this.a_Ai[var62], var63);
                  var2 += var63;
               }
            }

            this.a_AAi = new int[16][];
            this.a_i = -1;
            System.gc();
         }
      } catch (Exception var16) {
      }
   }

   public final void a(int var1, int var2, int var3, int var4) {
      if (this.a_Ab != null) {
         if (var3 == -1) {
            var3 = (this.a_Ab.length >> 1) - 1;
         }

         if (this.a_AAAs == null) {
            this.a_AAAs = new short[this.b_i][][];
         }

         if (this.a_AAAs[var1] == null) {
            this.a_AAAs[var1] = new short[this.a_Ab.length >> 1][];
         }

         if (var4 >= 0) {
            for (int var5 = var2; var5 <= var3; var5++) {
               this.a_AAAs[var1][var5] = this.a_AAAs[var4][var5];
            }
         } else {
            int var10 = this.c_i;
            this.c_i = var1;

            for (int var6 = var2; var6 <= var3; var6++) {
               int var7 = var6 << 1;
               int var8 = this.a_Ab[var7] & 255;
               int var9 = this.a_Ab[var7 + 1] & 255;
               if (var8 > 0 && var9 > 0) {
                  this.a_AAAs[var1][var6] = this.a_As(var6, 1);
               }
            }

            this.c_i = var10;
         }

         System.gc();
      }
   }

   public final void a(int var1, byte[] var2) {
      if (this.a_AAi[var1] == null) {
         int var3 = this.a_Ab.length >> 1;
         this.a_AAi[var1] = new int[var3];
         int var4 = 0;

         while (var4 < var3) {
            this.a_AAi[var1][var4] = var4++;
         }
      }

      if (var2 != null) {
         int var6 = 0;

         while (var6 < var2.length) {
            int var10 = (var2[var6++] & 255) + ((var2[var6++] & 255) << 8);
            int var5 = (var2[var6++] & 255) + ((var2[var6++] & 255) << 8);
            this.a_AAi[var1][var10] = var5;
         }
      }
   }

   // $VF: renamed from: a (int, int) int
   public final int a_i(int var1, int var2) {
      return this.f_Ab[(this.c_As[var1] + var2) * 5 + 1] & 0xFF;
   }

   // $VF: renamed from: a (int) int
   public final int a_i(int var1) {
      return this.e_Ab[var1] & 0xFF;
   }

   public final int b(int var1) {
      return this.b_Ab[var1] & 0xFF;
   }

   public final void a(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = (this.c_As[var2] + var3) * 5;
      int var10 = this.f_Ab[var9] & 255 | (this.f_Ab[var9 + 4] & 192) << 2;
      if ((var6 & 32) != 0) {
         if ((var6 & 1) != 0) {
            var7 += this.f_Ab[var9 + 2];
         } else {
            var7 -= this.f_Ab[var9 + 2];
         }

         if ((var6 & 2) != 0) {
            var8 += this.f_Ab[var9 + 3];
         } else {
            var8 -= this.f_Ab[var9 + 3];
         }
      }

      this.a(var1, var10, var4, var5, var6 ^ this.f_Ab[var9 + 4] & 15, var7, var8);
   }

   public final void a(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var2 << 2;
      byte var9 = this.c_Ab[var8++];
      byte var10 = this.c_Ab[var8++];
      int var11 = this.c_Ab[var8++] & 255;
      int var12 = this.c_Ab[var8] & 255;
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
      var1[2] = var3 + ((this.a_Ab[var6] & 255) << 8);
      var1[3] = var4 + ((this.a_Ab[var6 + 1] & 255) << 8);
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = (this.c_As[var2] + var3) * 5;
      int var10 = this.f_Ab[var9] & 255 | (this.f_Ab[var9 + 4] & 192) << 2;
      if ((var6 & 32) != 0) {
         if ((var6 & 1) != 0) {
            var7 += this.f_Ab[var9 + 2];
         } else {
            var7 -= this.f_Ab[var9 + 2];
         }

         if ((var6 & 2) != 0) {
            var8 += this.f_Ab[var9 + 3];
         } else {
            var8 -= this.f_Ab[var9 + 3];
         }
      }

      this.a(var1, var10, var4 - var7, var5 - var8, var6 ^ this.f_Ab[var9 + 4] & 15, var7, var8);
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = this.b_Ab[var2] & 255;

      for (int var9 = 0; var9 < var8; var9++) {
         this.b(var1, var2, var9, var3, var4, var5, var6, var7);
      }
   }

   public final void b(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = this.b_As[var2] + var3 << 2;
      int var10 = this.d_Ab[var9 + 3] & 255;
      int var11 = this.d_Ab[var9] & 255 | (var10 & 192) << 2;
      if ((var6 & 1) != 0) {
         var4 -= this.d_Ab[var9 + 1];
      } else {
         var4 += this.d_Ab[var9 + 1];
      }

      if ((var6 & 2) != 0) {
         var5 -= this.d_Ab[var9 + 2];
      } else {
         var5 += this.d_Ab[var9 + 2];
      }

      if ((var10 & 16) != 0) {
         this.a(var1, var11, var4, var5, var6 ^ var10 & 15, var7, var8);
      } else {
         if ((var6 & 1) != 0) {
            var4 -= this.a_Ab[var11 << 1] & 255;
         }

         if ((var6 & 2) != 0) {
            var5 -= this.a_Ab[(var11 << 1) + 1] & 255;
         }

         this.a(var1, var11, var4, var5, var6 ^ var10 & 15);
      }
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5) {
      if (this.a_i >= 0) {
         var2 = this.a_AAi[this.a_i][var2];
      }

      int var6 = var2 << 1;
      int var7 = this.a_Ab[var6] & 255;
      int var8 = this.a_Ab[var6 + 1] & 255;
      if (var7 > 0 && var8 > 0) {
         int var9 = var1.getClipX();
         int var10 = var1.getClipY();
         int var11 = var1.getClipWidth();
         int var12 = var1.getClipHeight();
         if (var3 + var7 >= var9 && var4 + var8 >= var10 && var3 < var9 + var11 && var4 < var10 + var12) {
            short[] var13 = null;
            if (this.a_AAAs != null && this.a_AAAs[this.c_i] != null) {
               var13 = this.a_AAAs[this.c_i][var2];
            }

            if (var13 != null || (var13 = this.a_As(var2, 0)) != null) {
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
                  DirectUtils.getDirectGraphics(var1).drawPixels(var13, this.a_z, 0, var7, var3, var4, var7, var8, var20, 4444);
               } catch (Exception var19) {
               }
            }
         }
      }
   }

   // $VF: renamed from: a (int, int) short[]
   private short[] a_As(int var1, int var2) {
      if (this.g_Ab != null && this.a_Ai != null) {
         int var3 = var1 << 1;
         int var4 = this.a_Ab[var3] & 255;
         int var5 = this.a_Ab[var3 + 1] & 255;
         short[] var6 = a_As;
         if (var2 == 1) {
            var6 = new short[var4 * var5 + 7];
         }

         short[] var7;
         if ((var7 = this.a_AAs[this.c_i]) == null) {
            return null;
         }

         if (this.a_s == 512) {
            byte[] var8 = this.g_Ab;
            int var9 = this.a_Ai[var1];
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
         } else if (this.a_s == 1024) {
            byte[] var15 = this.g_Ab;
            int var19 = this.a_Ai[var1];
            int var30 = 0;

            for (int var38 = var4 * var5; var30 < var38; var19++) {
               var6[var30++] = var7[var15[var19] >> 6 & 3];
               var6[var30++] = var7[var15[var19] >> 4 & 3];
               var6[var30++] = var7[var15[var19] >> 2 & 3];
               var6[var30++] = var7[var15[var19] & 3];
            }
         } else if (this.a_s == 5632) {
            byte[] var16 = this.g_Ab;
            int var20 = this.a_Ai[var1];
            int var34 = 0;

            for (int var39 = var4 * var5; var34 < var39; var20++) {
               var6[var34++] = var7[var16[var20] >> 4 & 15];
               var6[var34++] = var7[var16[var20] & 15];
            }
         } else if (this.a_s == 22018) {
            byte[] var17 = this.g_Ab;
            int var21 = this.a_Ai[var1];
            int var36 = 0;
            int var40 = var4 * var5;

            while (var36 < var40) {
               var6[var36++] = var7[var17[var21++] & 0xFF];
            }
         } else if (this.a_s == 10225) {
            byte[] var18 = this.g_Ab;
            int var22 = this.a_Ai[var1];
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

   // $VF: renamed from: a (int) void
   public final void a_v(int var1) {
      this.h_i = var1;
      System.out.println("SPACING: " + this.h_i);
   }

   // $VF: renamed from: a () void
   public final void a_v() {
      this.h_i = (this.a_Ab[1] & 255) >> 1;
      System.out.println("SPACING: " + this.h_i);
   }

   public final void a(String var1) {
      d_i = 0;
      e_i = this.a_Ab[1] & 255;
      int var2 = 0;
      int var3 = f_i >= 0 ? f_i : 0;
      int var4 = g_i >= 0 ? g_i : var1.length();

      for (int var5 = var3; var5 < var4; var5++) {
         int var6;
         if ((var6 = var1.charAt(var5)) == 32) {
            var2 += (this.a_Ab[0] & 255) + this.d_Ab[1];
         } else if (var6 == 10) {
            if (var2 > d_i) {
               d_i = var2;
            }

            var2 = 0;
            e_i = e_i + this.h_i + (this.a_Ab[1] & 255);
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
            if ((var7 = (this.d_Ab[var6 << 2] & 255) << 1) >= this.a_Ab.length) {
               var7 = 0;
               var6 = 0;
            }

            var2 += (this.a_Ab[var7] & 255) - this.d_Ab[(var6 << 2) + 1] + this.d_Ab[1];
         }
      }

      if (var2 > d_i) {
         d_i = var2;
      }

      if (d_i > 0) {
         d_i = d_i - this.d_Ab[1];
      }
   }

   public final void a(Graphics var1, String var2, int var3, int var4, int var5) {
      var4 -= this.d_Ab[2];
      if ((var5 & 43) != 0) {
         this.a(var2);
         if ((var5 & 8) != 0) {
            var3 -= d_i;
         } else if ((var5 & 1) != 0) {
            var3 -= d_i >> 1;
         }

         if ((var5 & 32) != 0) {
            var4 -= e_i;
         } else if ((var5 & 2) != 0) {
            var4 -= e_i >> 1;
         }
      }

      int var6 = var3;
      int var7 = var4;
      int var8 = this.c_i;
      int var9 = f_i >= 0 ? f_i : 0;
      int var10 = g_i >= 0 ? g_i : var2.length();

      for (int var11 = var9; var11 < var10; var11++) {
         int var12;
         if ((var12 = var2.charAt(var11)) == 32) {
            var6 += (this.a_Ab[0] & 255) + this.d_Ab[1];
         } else if (var12 == 10) {
            var6 = var3;
            var7 += this.h_i + (this.a_Ab[1] & 255);
         } else {
            if (var12 < 32) {
               if (var12 == 1) {
                  this.c_i = var2.charAt(++var11);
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
            if ((var13 = (this.d_Ab[var12 << 2] & 255) << 1) >= this.a_Ab.length) {
               var13 = 0;
               var12 = 0;
            }

            this.b(var1, 0, var12, var6, var7, 0, 0, 0);
            var6 += (this.a_Ab[var13] & 255) - this.d_Ab[(var12 << 2) + 1] + this.d_Ab[1];
         }
      }

      this.c_i = var8;
   }

   private static int c(int var0) {
      return h_Ab[var0] & 0xFF;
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
      int var12 = this.h_i + (this.a_Ab[1] & 255);
      if ((var5 & 32) != 0) {
         var4 -= var12 * (var6 - 1);
      } else if ((var5 & 2) != 0) {
         var4 -= var12 * (var6 - 1) >> 1;
      }

      for (int var10 = 0; var10 < var6; var10++) {
         f_i = var10 > 0 ? var8[var10 - 1] + 1 : 0;
         g_i = var8[var10];
         this.a(var1, var2, var3, var4 + var10 * var12, var5);
      }

      f_i = -1;
      g_i = -1;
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
