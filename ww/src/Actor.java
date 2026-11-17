import javax.microedition.lcdui.Graphics;

// $VF: renamed from: c
public final class Actor {
   // $VF: renamed from: a int
   public int a_i;
   // $VF: renamed from: b int
   public int b_i;
   // $VF: renamed from: c int
   public int c_i;
   // $VF: renamed from: d int
   public int d_i;
   // $VF: renamed from: e int
   public int e_i;
   public int f;
   public int g;
   public int h;
   public int i;
   public int j;
   public int k;
   public int l;
   public int m;
   // $VF: renamed from: a a
   public Sprite a_a;
   public int n;
   public int o;
   public int p;
   // $VF: renamed from: a int[]
   public int[] a_Ai;
   // $VF: renamed from: b int[]
   public int[] b_Ai;
   // $VF: renamed from: a c
   public Actor a_c;
   // $VF: renamed from: b c
   public static Actor b_c;
   // $VF: renamed from: c c
   public static Actor c_c;
   // $VF: renamed from: d c
   public static Actor d_c;
   // $VF: renamed from: e c
   public static Actor e_c;
   // $VF: renamed from: a boolean
   public static boolean a_z = false;
   // $VF: renamed from: b boolean
   public static boolean b_z = false;
   // $VF: renamed from: c boolean
   public static boolean c_z = false;
   // $VF: renamed from: c int[]
   public static int[] c_Ai = new int[4];
   public static int q;
   // $VF: renamed from: d boolean
   public static boolean d_z;
   public static int r = 1;
   public static int s;
   public static int t;
   public static int u;
   public static int v;
   public static int w;
   // $VF: renamed from: a short[]
   public static short[] a_As = null;

   public Actor() {
   }

   // $VF: renamed from: a (int) a
   public static final Sprite a_a(int var0) {
      return var0 < 0 ? null : Game.c_Aa[var0];
   }

   public Actor(int var1, int var2, int var3, int var4, int[] var5) {
      this.a_i = var3 << 8;
      this.b_i = var4 << 8;
      this.e_i = Game.aJ == 0 ? 1 : 2;
      this.f = var1;
      this.a_a = a_a(var2);
      this.a_Ai = new int[4];
      switch (this.f) {
         case 5:
            this.h = var5[0];
            this.b_Ai = new int[var5.length - 1];

            for (int var11 = 1; var11 < var5.length; var11++) {
               this.b_Ai[var11 - 1] = var5[var11];
            }

            this.p = -1;
            if (this.b_Ai[4] < 0) {
               this.l = -this.b_Ai[4];
               this.b_Ai[4] = 0;
               this.k = 1;
               this.g |= -1073741824;
            } else {
               this.k = 0;
            }
            break;
         case 6:
         case 131079:
         case 131080:
            this.b(var5);
            break;
         case 9:
            this.b_Ai = new int[4];
            this.b_Ai[0] = var5[0];
            this.b_Ai[1] = var5[1];
            this.b_Ai[2] = var5[2];
            this.k = 0;
            this.l = -1;
            this.n = -1;
            this.o = (this.b_Ai[1] << 1) + this.k;
            this.p = -1;
            this.e_i = 1;
            break;
         case 10:
            this.b_Ai = new int[6];
            this.b_Ai[0] = var5[0];
            this.b_Ai[1] = 7;
            this.b_Ai[2] = 0;
            this.b_Ai[3] = var5[1] << 8;
            if ((var5[2] & 1) != 0) {
               this.g |= 4194304;
            }

            this.k = 0;
            this.l = 1;
            this.p = -1;
            break;
         case 11:
            this.a_a = a_a(var5[0]);
            boolean var10 = false;
            if (var5[1] < 0 && var5[2] < 0) {
               this.a_v(var5[3]);
               this.o = var5[4];
               if ((var5[5] & 1) == 0) {
                  this.g |= 536870912;
                  var10 = true;
               }
            } else {
               this.n = var5[1];
               this.o = var5[2];
               this.p = -1;
               var10 = true;
            }

            if ((var5[5] & 2) != 0) {
               this.g |= 1;
            }

            if ((var5[5] & 4) != 0) {
               this.g |= 2;
            }

            if (var10 && Game.aJ == 0) {
               this.e_i = -1;
            } else if (Game.aJ == 0) {
               this.e_i = 0;
            } else {
               this.e_i = 3;
            }

            this.g |= 32;
            break;
         case 12:
            this.k = 0;
            this.l = 0;
            if (var5 != null) {
               this.a_v(var5[0]);
               this.g = this.g | var5[1];
               this.e_i = var5[2];
            }
            break;
         case 15:
            this.b_Ai = new int[2];
            this.b_Ai[0] = var5[1];
            this.b_Ai[1] = var5[2];
            this.l = var5[0];
            if (this.l < 3) {
               this.k = 0;
               this.a_v(this.l);
            } else {
               this.k = 2;
               this.l -= 3;
               this.a_v(3);
            }

            this.e_i = 1;
            break;
         case 19:
            this.h = var5[0];
            this.p = -1;
            this.n = -1;
            this.o = var5[1];
            if (var5[2] == 0) {
               this.g = 545259520;
            }

            this.e_i = 1;
            break;
         case 196621:
            this.e_i = 1;
            this.m = 2;
            this.g = 1073741824;
            if (var5[0] == 1) {
               this.g |= 1;
            }

            this.b_Ai = new int[5];
            this.b_Ai[3] = this.b_i;
            this.b_Ai[1] = (var5[1] << 10) / 5;
            this.b_Ai[2] = (var5[2] << 10) / 5;
            this.k = 0;
            break;
         case 196622:
            this.e_i = 1;
            if (var5[0] != 0) {
               this.g = 1;
            }

            this.g |= 1073741824;
            break;
         case 262145:
            this.b_Ai = new int[15];
            this.e_i = 2;
            this.g = -1040187392;
            break;
         case 458754:
            this.e_i = 1;
            this.b_Ai = new int[18];
            this.b_Ai[3] = (var5[0] << 10) / 5;
            this.b_Ai[4] = (var5[1] << 10) / 5;
            this.b_Ai[5] = var5[2];
            this.b_Ai[6] = var5[3];
            this.b_Ai[7] = var5[4] >> 1;
            this.b_Ai[8] = 1 + var5[5] % 10;
            this.b_Ai[12] = var5[6];
            this.b_Ai[13] = var5[7];
            this.b_Ai[16] = var5[8] % 100;
            this.b_Ai[17] = var5[8] / 100;
            if (var5[5] > 10) {
               this.b_Ai[15] = 12800;
            } else {
               this.b_Ai[15] = 33280;
            }

            this.m = this.e_i();
            if (this.b_Ai[3] > this.b_Ai[4]) {
               int var6 = this.b_Ai[3];
               this.b_Ai[3] = this.b_Ai[4];
               this.b_Ai[4] = var6;
            }

            this.g = 33554432;
            if ((var5[4] & 1) != 0) {
               this.g |= 1;
            }

            if (this.b_Ai[7] == 0) {
               this.r_v();
               this.a_v(0);
               this.k = 1;
               this.l = 4;
            } else {
               for (int var9 = 0; var9 < Game.au; var9++) {
                  Actor var7;
                  int var8;
                  if ((var7 = Game.f_Ac[var9]).k == 0 && Math.abs(this.a_i - var7.a_i) < 8192 && this.b_i - var7.b_i < 51200 && (var8 = var7.a_i(this)) >= 0) {
                     var7.k = 1;
                     var7.a_c = this;
                     this.a_c = var7;
                     var7.b_Ai[1] = var8;
                     this.k = 11;
                     this.l = 0;
                     this.a_v(56);
                     this.a_c.g_v();
                  }
               }
            }

            this.b_Ai[11] = this.b_i;
            break;
         case 524304:
            this.b_Ai = new int[5];
            this.b_Ai[0] = this.a_i + (var5[0] << 10) / 5;
            this.b_Ai[1] = this.b_i + (var5[1] << 10) / 5;
            this.l = 0;
            this.b_Ai[2] = var5[2];
            this.b_Ai[3] = var5[3];
            this.b_Ai[4] = var5[4];
            if (this.b_Ai[4] == 2) {
               this.b_Ai[4] = 1;
               this.g |= 1048576;
            }
            break;
         case 524305:
            this.b_Ai = new int[6];
            this.b_Ai[0] = this.a_i + (var5[0] << 10) / 5;
            this.b_Ai[1] = this.b_i + (var5[1] << 10) / 5;
            this.l = 0;
            this.b_Ai[2] = (var5[2] << 2) / 5;
            this.b_Ai[3] = (var5[3] << 2) / 5;
            this.b_Ai[5] = var5[4];
            this.b_Ai[4] = var5[5];
            break;
         case 524306:
            this.b_Ai = new int[5];
            this.b_Ai[2] = this.a_i;
            this.b_Ai[3] = this.b_i;
            this.a_i = this.a_i + (var5[0] << 10) / 5;
            this.b_i = this.b_i + (var5[1] << 10) / 5;
            this.b_Ai[0] = this.a_i + (var5[2] << 10) / 5;
            this.b_Ai[1] = this.b_i + (var5[3] << 10) / 5;
            this.l = 0;
            if (var5[4] < 0) {
               this.a_a = null;
            } else {
               this.g |= 32;
               this.a_v(var5[4]);
            }

            this.b_Ai[4] = var5[5];
      }

      Game.a(this);
   }

   private void b(int[] var1) {
      this.b_Ai = new int[9];
      this.h = var1[0];
      this.b_Ai[4] = var1[1];
      this.k = var1[2];
      this.b_Ai[0] = var1[3];
      this.b_Ai[2] = var1[4];
      this.b_Ai[5] = var1[5];
      this.b_Ai[6] = var1[6];
      this.b_Ai[7] = (var1[7] << 10) / 5;
      this.b_Ai[1] = this.a_a.a_i(4 * this.b_Ai[4] + 1);
      this.b_Ai[3] = this.a_a.a_i(4 * this.b_Ai[4] + 3);
      switch (this.k) {
         case 0:
            this.l = this.b_Ai[0];
            break;
         case 1:
            this.l = 0;
            break;
         case 2:
            this.l = this.b_Ai[2];
            break;
         case 3:
            this.l = 0;
      }

      this.g = 32;
      this.a_v(4 * this.b_Ai[4] + this.k);
   }

   public Actor(int var1, int var2, int var3, int var4, int var5) {
      this.a_i = var3 << 8;
      this.b_i = var4 << 8;
      this.e_i = var5;
      this.f = 20;
      this.a_a = a_a(var2);
      this.n = 0;
      this.o = 0;
      this.p = 0;
      this.g = 32;
   }

   // $VF: renamed from: a (int) void
   public final void a_v(int var1) {
      if (var1 >= 0 && this.a_a.e_Ab != null && var1 < this.a_a.e_Ab.length) {
         if (var1 != this.n) {
            this.n = var1;
            this.o = 0;
            this.p = 0;
            this.c_i = 0;
            this.d_i = 0;
         }

         if ((this.g & 33554432) != 0) {
            this.a_v();
         }
      }
   }

   // $VF: renamed from: a () void
   public final void a_v() {
      this.a_i = this.a_i - this.c_i;
      this.b_i = this.b_i - this.d_i;
      int var1 = (this.a_a.c_As[this.n] + this.o) * 5;
      this.c_i = (this.a_a.f_Ab[var1 + 2] << 10) / 5;
      if ((this.g & 1) != 0) {
         this.c_i = -this.c_i;
      }

      this.d_i = (this.a_a.f_Ab[var1 + 3] << 10) / 5;
      if ((this.g & 2) != 0) {
         this.d_i = -this.d_i;
      }

      this.a_i = this.a_i + this.c_i;
      this.b_i = this.b_i + this.d_i;
   }

   // $VF: renamed from: a () boolean
   public final boolean a_z() {
      int var1;
      return this.o != this.a_a.a_i(this.n) - 1 ? false : (var1 = this.a_a.a_i(this.n, this.o)) == 0 || this.p == var1 - 1;
   }

   private void b(Graphics var1) {
      if (this.a_a != null) {
         int var2 = 0 + ((this.a_i >> 8) * 5 >> 2) + ((b_c.a_i >> 8) * 5 >> 2);
         int var3 = 29 + ((this.b_i >> 8) * 5 >> 2) + ((b_c.b_i >> 8) * 5 >> 2);
         if (this.p >= 0) {
            this.a_a.a(var1, this.n, this.o, var2, var3, this.g, 0, 0);
         } else if (this.n >= 0) {
            this.a_a.a(var1, this.n, var2, var3, this.g);
         } else if (this.o >= 0) {
            this.a_a.a(var1, this.o, var2, var3, this.g, 0, 0);
         }

         if (this.f == 458754 && (this.b_Ai[8] >= 4 && this.b_Ai[8] != 6 || Game.h_z) && this.n != 98 && this.n != 97 && this.n != 88 && this.n != 89) {
            int[] var4 = this.a_Ai();
            int var5 = var2 - ((this.a_i >> 8) * 5 >> 2) + ((var4[0] + var4[2] >> 9) * 5 >> 2) - 16;
            int var6 = var3 - ((this.b_i >> 8) * 5 >> 2) + ((var4[1] >> 8) * 5 >> 2) - 16;
            var1.setColor(-16777216);
            var1.drawRect(var5 - 1, var6 - 1, 33, 4);
            if (this.m < this.e_i() / 3) {
               var1.setColor(-65536);
            } else if (this.m > 2 * this.e_i() / 3) {
               var1.setColor(-16711936);
            } else {
               var1.setColor(-256);
            }

            var1.fillRect(var5, var6, this.m * 32 / this.e_i(), 3);
            if (this.n == 92 || this.n == 93 || this.n == 94) {
               var6 = var3 - 90;
               var1.setColor(-16777216);
               var1.drawRect(var2, var6, 4, 12);
               var1.drawRect(var2, var6 + 16, 4, 4);
               var1.setColor(-65536);
               var1.fillRect(var2 + 1, var6 + 1, 3, 11);
               var1.fillRect(var2 + 1, var6 + 17, 3, 3);
            }
         }
      }
   }

   // $VF: renamed from: b () void
   public final void b_v() {
      if (this.a_a != null) {
         if (this.p >= 0) {
            if ((this.g & 536870912) == 0) {
               int var1;
               if ((var1 = this.a_a.a_i(this.n, this.o)) != 0) {
                  this.p++;
                  if (var1 <= this.p) {
                     this.p = 0;
                     this.o++;
                     if (this.o >= this.a_a.a_i(this.n)) {
                        this.o = 0;
                        this.c_i = 0;
                        this.d_i = 0;
                     }

                     if ((this.g & 33554432) != 0) {
                        this.a_v();
                     }
                  }
               }
            }
         }
      }
   }

   // $VF: renamed from: a () int[]
   public final int[] a_Ai() {
      if (this.a_Ai == null) {
         this.a_Ai = new int[4];
      }

      if (this.f == 10) {
         int var1 = this.b_Ai[0] * 2048;
         this.a_Ai[1] = this.b_i;
         this.a_Ai[3] = this.b_i + var1;
         if ((this.g & 4194304) == 0) {
            this.a_Ai[0] = this.a_i - var1 / 2 - 1;
            this.a_Ai[2] = this.a_i + var1 / 2 + 1;
         } else {
            this.a_Ai[0] = this.a_i - 2048;
            this.a_Ai[2] = this.a_i + 2048;
            this.a_Ai[3] = this.a_Ai[3] + 2048;
         }

         return this.a_Ai;
      } else {
         if ((this.f & 524288) != 0) {
            this.a_Ai[0] = this.a_i;
            this.a_Ai[1] = this.b_i;
            this.a_Ai[2] = this.b_Ai[0];
            this.a_Ai[3] = this.b_Ai[1];
         } else if (this.a_a != null) {
            if (this.p >= 0) {
               this.a_a.a(this.a_Ai, this.n, this.o, this.a_i, this.b_i, this.g, 0, 0);
            } else if (this.n >= 0) {
               this.a_a.a(this.a_Ai, this.n, this.a_i, this.b_i, this.g);
            } else if (this.o >= 0) {
               this.a_a.a(this.a_Ai, this.o, this.a_i, this.b_i, this.g, 0, 0);
            }

            if (this.p >= 0) {
               this.a_a.a(this.a_Ai, this.n, this.o, 0, 0, this.g, 0, 0);
            } else if (this.n >= 0) {
               this.a_a.a(this.a_Ai, this.n, 0, 0, this.g);
            } else if (this.o >= 0) {
               this.a_a.a(this.a_Ai, this.o, 0, 0, this.g, 0, 0);
            }

            this.a_Ai[0] = this.a_Ai[0] << 2;
            this.a_Ai[0] = this.a_Ai[0] / 5;
            this.a_Ai[0] = this.a_Ai[0] + this.a_i;
            this.a_Ai[1] = this.a_Ai[1] << 2;
            this.a_Ai[1] = this.a_Ai[1] / 5;
            this.a_Ai[1] = this.a_Ai[1] + this.b_i;
            this.a_Ai[2] = this.a_Ai[2] << 2;
            this.a_Ai[2] = this.a_Ai[2] / 5;
            this.a_Ai[2] = this.a_Ai[2] + this.a_i;
            this.a_Ai[3] = this.a_Ai[3] << 2;
            this.a_Ai[3] = this.a_Ai[3] / 5;
            this.a_Ai[3] = this.a_Ai[3] + this.b_i;
            if (this.f == 262145 || this.f == 458754) {
               this.a_Ai[1] = this.a_Ai[1] + 2048;
               this.a_Ai[3] = this.a_Ai[3] + 2048;
            }
         }

         return this.a_Ai;
      }
   }

   public static final boolean a(int[] var0, int[] var1) {
      if (var0[0] > var1[2]) {
         return false;
      } else if (var0[2] < var1[0]) {
         return false;
      } else {
         return var0[1] > var1[3] ? false : var0[3] >= var1[1];
      }
   }

   public static final boolean a(int var0, int var1, int[] var2) {
      if (var0 < var2[0]) {
         return false;
      } else if (var0 > var2[2]) {
         return false;
      } else {
         return var1 < var2[1] ? false : var1 <= var2[3];
      }
   }

   // $VF: renamed from: c () void
   public final void c_v() {
      int[] var1 = this.a_Ai();
      if (this.f == 131079 || this.f == 6 || this.f == 131080) {
         if (this.b_Ai[7] > 0) {
            var1[2] += (this.b_Ai[6] - 1) * this.b_Ai[7];
         } else {
            var1[0] += (this.b_Ai[6] - 1) * this.b_Ai[7];
         }
      }

      var1[0] += b_c.a_i - 71936;
      var1[1] += b_c.b_i - 73216;
      var1[2] += b_c.a_i;
      var1[3] += b_c.b_i;
      this.i = 0;
      if (var1[0] < 0 && var1[2] >= 0 && var1[1] < 0 && var1[3] >= 0) {
         this.i = 15;
      } else {
         if (Math.abs(c_c.a_i - this.a_i) < 71936 && Math.abs(c_c.b_i - this.b_i) < 36608) {
            this.i |= 1;
         }
      }
   }

   // $VF: renamed from: a (int) boolean
   public final boolean a_z(int var1) {
      return (this.i & var1) != 0;
   }

   public final void a(int var1, int var2, boolean var3) {
      this.m = 100;
      this.b_Ai[5] = 100;
      b_z = false;
      a_z = false;
      this.k = 1;
      this.l = 0;
      this.g = 33554432;
      if (var3) {
         this.g |= 1;
      }

      this.a_v(0);
      this.a_c = null;
      this.a_i = var1;
      this.b_i = var2 - 2048;
      this.b_Ai[0] = 0;
      this.r_v();
      this.b_Ai[1] = this.a_i;
      this.b_Ai[2] = this.b_i;
      this.b_Ai[3] = this.b_i;
   }

   // $VF: renamed from: b (int) boolean
   public final boolean b_z(int var1) {
      switch (this.f) {
         case 262145:
            this.d_z(var1);
            break;
         case 458754:
            this.a_v(var1, false);
      }

      return true;
   }

   // $VF: renamed from: d (int) boolean
   private boolean d_z(int var1) {
      if (this.k == 9) {
         return true;
      }

      if (this.n != 79 && this.n != 76 && this.n != 81) {
         this.m -= var1;
         Game.a_v(-2);
         if (this.m <= 0) {
            this.k = 9;
         } else if ((this.g & 262144) == 0) {
            if ((this.g & 524288) == 0) {
               this.a_v(62);
            } else {
               this.a_v(88);
            }
         } else if ((this.g & 524288) == 0) {
            this.a_v(60);
         } else {
            this.a_v(61);
         }

         return true;
      } else {
         return true;
      }
   }

   // $VF: renamed from: a (c) void
   public final void a_v(Actor var1) {
      if (var1.k != 4 && var1.n != 68 && var1.n != 90 && var1.n != 97) {
         this.l = 87;
         this.k = this.b_Ai[8];
         this.a_v(this.l);
         this.b_Ai[6] = -1;
         var1.a_v(86);
         Game.a_v(-1);
         Game.a_v(-2);
      }
   }

   // $VF: renamed from: a (int, boolean) void
   public final void a_v(int var1, boolean var2) {
      if (this.m > 0) {
         Game.a_v(-2);
         if (this.b_Ai[8] == 8) {
            if (var1 == 900) {
               this.m = 0;
               this.k = 5;
            } else {
               if (var1 == 1000) {
                  if (this.k != 14 && this.k != 4 && this.k != 12) {
                     int var3 = this.a_i;
                     this.a_i = 2 * c_c.a_i - this.a_i;
                     if (this.b(true)) {
                        this.g ^= 1;
                        Game.a_v(-2);
                        int[] var4 = new int[]{3, 1073741824, 1};
                        new Actor(12, 14, var3 >> 8, (this.b_i >> 8) + 8, var4);
                        var4[0] = 2;
                        new Actor(12, 14, this.a_i >> 8, (this.b_i >> 8) + 8, var4);
                        return;
                     }

                     this.a_i = c_c.a_i;
                     return;
                  }

                  this.k = 5;
               }
            }
         } else {
            this.m -= var1;
            if (a_z) {
               this.a_v(88);
               this.k = 6;
               this.m = 0;
            } else {
               if (this.k != 6) {
                  if (this.m <= 0) {
                     if (this.a_c != null && this.a_c.f == 10) {
                        this.a_c.a_c = null;
                        this.a_c.k = 0;
                        this.a_c = null;
                        this.k = 7;
                        this.b_Ai[0] = this.b_i;
                        this.g |= -1073741824;
                        return;
                     }

                     this.k = 5;
                     this.g |= -1073741824;
                     return;
                  }

                  if (this.k == 11) {
                     this.a_v(61);
                     return;
                  }

                  if (c_c.n == 81) {
                     this.a_v(82);
                  } else {
                     if (!this.a_z(3, false)) {
                        var2 = false;
                     }

                     this.a_v(var2 ? 89 : 88);
                  }

                  this.o = 0;
                  this.p = 0;
               }
            }
         }
      }
   }

   // $VF: renamed from: m () void
   private void m_v() {
      if (this.k != 0) {
         if (this.k != 7) {
            if ((this.g & 262144) == 0) {
               int var1 = this.a_i + 2048 >> 12;
               int var2 = this.b_i >> 12;
               if (h_z(a_i(var1, var2)) || h_z(a_i(var1 - 1, var2))) {
                  this.a_i = this.b_Ai[1];
                  this.b_i = this.b_Ai[2];
               }
            }
         }
      }
   }

   // $VF: renamed from: d () void
   public final void d_v() {
      switch (this.f) {
         case 5:
            this.R();
            return;
         case 6:
         case 131079:
         case 131080:
            this.S();
            return;
         case 9:
            this.ae();
            return;
         case 10:
            this.W();
            return;
         case 12:
            this.n_v();
            return;
         case 15:
            this.af();
         default:
            return;
         case 196621:
            this.k_v();
            return;
         case 196622:
            this.l_v();
            return;
         case 262145:
            this.m_v();
            this.p_v();
            this.m_v();
            this.b_Ai[1] = this.a_i;
            this.b_Ai[2] = this.b_i;
            return;
         case 458754:
            this.ai();
            this.ah();
            this.b_Ai[1] = this.a_i;
            this.b_Ai[2] = this.b_i;
            return;
         case 524304:
            this.ab();
            return;
         case 524305:
            this.ac();
            return;
         case 524306:
            this.ad();
      }
   }

   // $VF: renamed from: n () void
   private void n_v() {
      switch (this.k) {
         case 0:
            if (this.a_z()) {
               this.k = 1;
               return;
            }
            break;
         case 1:
            Game.b(this);
            return;
         case 2:
            this.k = 0;
      }
   }

   // $VF: renamed from: o () void
   private void o_v() {
      if (a_z || this.b_Ai[5] >= 0 && b_z) {
         if (!a_z) {
            Game.a_v(8);
            this.b_Ai[5] = this.b_Ai[5] - 0;
            b_z = false;
         }

         a_z = !a_z;
      }
   }

   // $VF: renamed from: p () void
   private void p_v() {
      if (Game.p_z) {
         if (this.a_i < 8192 - Game.be) {
            this.a_i = 8192 - Game.be;
         }

         if (this.a_i > 63744 - Game.be) {
            this.a_i = 63744 - Game.be;
         }

         if (this.b_i < 8192 - Game.bf) {
            this.b_i = 8192 - Game.bf;
         }

         if (this.b_i > 65024 - Game.bf) {
            this.b_i = 65024 - Game.bf;
         }
      }

      if (v > 0) {
         v--;
      }

      i_v();
      Game.g_z = true;
      this.g |= -1073741824;
      if (a_z) {
         if (this.b_Ai[5] >= 2) {
            this.b_Ai[5] = this.b_Ai[5] - 2;
         } else {
            this.b_Ai[5] = 0;
         }

         if (this.b_Ai[5] <= 0) {
            this.o_v();
         }
      } else if (Game.h_i % 2 == 0) {
         this.b_Ai[5]++;
         if (this.b_Ai[5] > 100) {
            this.b_Ai[5] = 100;
         }
      }

      if (this.n == 80) {
         if (!this.a_z()) {
            this.s_v();
            if (this.n != 80) {
               this.r_v();
            }

            return;
         }

         c_c.g ^= 1;
         if (this.m <= 0) {
            this.k = 9;
            this.a_v(36);
            this.o = 5;
         }
      }

      if (this.n != 62 && this.n != 88 && this.n != 60 && this.n != 61 || this.a_z()) {
         if (this.k != 9 && this.k != 7) {
            if (this.m <= 0 || (this.b_i >> 12) - 3 >= Game.aw) {
               this.m = 0;
               this.a_v(36);
               this.k = 9;
            } else if (this.n != 79 && this.n != 76 && this.n != 81 && (Game.bt & 524288) != 0 && (r & 32) != 0) {
               this.o_v();
            }
         }

         if (this.k != 9 && (this.g & 524288) != 0) {
            boolean var1 = true;
            if (this.k == 40 || (this.g & 131072) != 0) {
               var1 = false;
            }

            if (!this.b(var1)) {
               this.a_i = this.b_Ai[1];
               this.b_i = this.b_Ai[2];
            }

            this.D();
            if (this.n == 107) {
               this.a_i = this.a_i + 2048 >> 12 << 12;
            }
         } else {
            switch (this.k) {
               case 0:
                  if (this.a_z()) {
                     this.k = this.l;
                     return;
                  }
                  break;
               case 1:
                  this.E();
                  return;
               case 2:
                  this.F();
                  return;
               case 3:
                  this.G();
                  return;
               case 4:
                  this.H();
                  return;
               case 5:
                  this.I();
                  return;
               case 6:
                  this.J();
                  return;
               case 7:
                  this.L();
                  return;
               case 8:
                  this.N();
                  return;
               case 9:
                  this.O();
                  return;
               case 10:
                  this.Q();
                  return;
               case 11:
                  this.f_v();
            }
         }
      }
   }

   // $VF: renamed from: a (int, int) void
   private void a_v(int var1, int var2) {
      this.a_v(var1);
      this.k = 0;
      this.l = var2;
   }

   // $VF: renamed from: q () void
   private void q_v() {
      if ((this.g & 262144) == 0) {
         if ((this.g & 1048576) == 0) {
            int var1 = this.a_i + 2048 >> 12;
            int var2 = this.b_i >> 12;
            if (!g_z(a_i(var1, var2 + 1)) || !g_z(a_i(var1 - 1, var2 + 1))) {
               this.a_i = this.b_Ai[1];
               this.b_i = this.b_Ai[2];
            }
         }
      }
   }

   // $VF: renamed from: r () void
   private void r_v() {
      if (458754 != this.f || this.n != 96 || this.o >= 18) {
         if (this.b_Ai[0] == 0) {
            int var1 = this.a_i + 2048 >> 12;
            int var2 = this.b_i >> 12;

            int var3;
            int var4;
            do {
               var3 = a_i(var1 - 1, var2);
               var4 = a_i(var1, var2);
            } while (!g_z(var3) && !g_z(var4) && ++var2 < Game.aw - 1);

            do {
               var3 = a_i(var1 - 1, var2);
               var4 = a_i(var1, var2);
            } while ((g_z(var3) || g_z(var4)) && --var2 > 0);

            this.b_i = (var2 << 12) + 3840;
         }
      }
   }

   // $VF: renamed from: s () void
   private void s_v() {
      if (!this.b(this.k != 40)) {
         this.a_i = this.b_Ai[1];
         this.b_i = this.b_Ai[2];
         if (this.k == 40) {
            this.l = 18;
            this.a_v(this.l);
         } else if ((this.g & 262144) == 0) {
            this.l = 107;
         } else {
            this.l = 56;
         }

         this.a_v(this.l);
         this.k = 27;
         this.b_Ai[6] = -1;
         this.b_Ai[7] = -1;
      }
   }

   // $VF: renamed from: d () boolean
   private boolean d_z() {
      if ((this.g & 262144) == 0 && this.k != 45 && this.n != 103 && this.n != 79 && this.n != 77) {
         byte var1 = -1;
         if (this.e_z()) {
            if (d_c == null || d_c.k == 4 || d_c.k == 5 || this.b_Ai[13] != 1) {
               if (this.n == 8) {
                  var1 = 10;
               } else if (this.b_Ai[14] == 1 && this.a_z(5, false)) {
                  var1 = 68;
               } else if (this.b_Ai[0] == this.b_i || this.a_z(3, false)) {
                  var1 = 67;
               }
            }
         } else if (this.f_z()) {
            if (e_c == null || e_c.k == 4 || e_c.k == 5 || this.b_Ai[14] != 1) {
               if (this.n != 66 && this.n != 8) {
                  var1 = 66;
               } else {
                  var1 = 8;
               }
            }
         } else if (this.n == 8) {
            var1 = 10;
            this.a_v(107);
         }

         if (this.n == 8 && this.b_Ai[0] != this.b_i) {
            int var2;
            int var3 = (var2 = this.a_i + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
            int var4 = this.b_i >> 12;
            if (!g_z(a_i(var3, var4 + 1))) {
               var1 = 10;
               this.a_v(107);
               this.a_i = var2 << 12;
            }
         }

         if (var1 != -1) {
            this.s_v();
            if (this.n == 107 || this.a_z()) {
               if (var1 == 67) {
                  for (int var5 = 0; var5 < Game.aq; var5++) {
                     Actor var6;
                     if ((var6 = Game.c_Ac[var5]).f == 196621
                        && var6.a_z(4)
                        && !this.a_z(var6)
                        && Math.abs(this.a_i - var6.a_i) < 16384
                        && Math.abs(this.b_i - var6.b_i) < 12288) {
                        this.a_v(27, 74, 0, 4);
                        return true;
                     }
                  }
               }

               if (var1 == 67 && (this.n == var1 || this.k == 27)) {
                  var1 = 66;
                  this.g ^= 1;
               }

               if (this.b_Ai[0] != this.b_i) {
                  this.r_v();
               }

               this.l = var1;
               this.a_v(this.l);
            }

            q = -1;
            d_z = false;
            this.b_Ai[6] = -1;
            this.b_Ai[7] = -1;
            return true;
         } else {
            if (this.a_z() && (this.n == 66 || this.n == 67 || this.n == 68 || this.n == 8)) {
               this.r_v();
               this.l = 107;
               this.a_v(this.l);
            }

            return false;
         }
      } else {
         return false;
      }
   }

   // $VF: renamed from: d (int) void
   private void d_v(int var1) {
      this.b_Ai[9] = 0;
      this.b_Ai[10] = 0;
      switch (var1) {
         case 69:
            this.b_Ai[10] = 10;
            break;
         case 70:
            this.b_Ai[10] = 14;
            break;
         case 71:
            this.b_Ai[10] = 14;
            break;
         case 72:
            this.b_Ai[10] = 28;
            break;
         case 73:
            this.b_Ai[9] = 10;
            break;
         case 74:
            this.b_Ai[9] = -4;
            break;
         case 75:
            this.b_Ai[10] = -6;
            break;
         case 76:
            this.b_Ai[10] = 1000;
         case 77:
         case 79:
         case 80:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 103:
         default:
            break;
         case 78:
            this.b_Ai[9] = -10;
            this.b_Ai[10] = -10;
            break;
         case 81:
            this.b_Ai[10] = 1;
            break;
         case 102:
            this.b_Ai[10] = 1;
            break;
         case 104:
            this.b_Ai[10] = -14;
      }

      if (this.b_Ai[13] != 1) {
         this.b_Ai[9] = 0;
      }

      if (this.b_Ai[14] != 1) {
         this.b_Ai[10] = 0;
      }
   }

   // $VF: renamed from: e (int) boolean
   private boolean e_z(int var1) {
      return q >= 1 ? false : var1 != 77 && var1 != 73 && var1 != 78 && var1 != 79 && var1 != 102 && var1 != 75 && var1 != 81 && var1 != 104;
   }

   // $VF: renamed from: a (c) boolean
   public final boolean a_z(Actor var1) {
      if ((this.g & 1) != 0) {
         if (var1.a_i < this.a_i) {
            return true;
         }
      } else if (var1.a_i > this.a_i) {
         return true;
      }

      return false;
   }

   // $VF: renamed from: b (c) void
   public final void b_v(Actor var1) {
      if (!this.a_z(var1)) {
         this.g ^= 1;
      }
   }

   private void c(Actor var1) {
      if (var1.n != 92 && var1.n != 93 && var1.n != 94) {
         boolean var2 = false;
         if (this.e_z(this.n) && c_z(var1.b_Ai[12])) {
            var2 = true;
         }

         if ((s >= 5 || t >= 5) && Game.A != 0) {
            var2 = true;
         }

         if (var2 && var1.a_z(this)) {
            this.a_v(var1);
         }
      }
   }

   private void t() {
      if (!a_z) {
         this.d_v(this.n);
         if (this.b_Ai[9] != 0) {
            this.c(d_c);
         }

         if (this.b_Ai[10] != 0) {
            this.c(e_c);
         }
      }
   }

   private void a(Actor var1, int var2, int var3, boolean var4) {
      if (var3 != 0) {
         if (var1 != null) {
            if (var1.k != 5 && var1.k != 10 && var1.k != 6) {
               if (var1.k != 14 || this.n != 70) {
                  if (var2 == 1) {
                     if (var1 != e_c || this.n != 81 && this.n != 102) {
                        boolean var5 = false;
                        if (var1.k == 11 && var3 < 0) {
                           var3 = -var3;
                           var4 = false;
                        }

                        if (var3 == 1000) {
                           this.b_Ai[5] = this.b_Ai[5] + (var1.m >> 1);
                           if (this.b_Ai[5] > 100) {
                              this.b_Ai[5] = 100;
                           }

                           var1.a_v(var3, var4);
                        } else if (var1.k != 4 && var1.n != 68 && var1.n != 90 && var1.n != 97) {
                           if (var3 < 0) {
                              var3 = -var3;
                              var1.k = 6;
                              this.g |= -1073741824;
                              if (this.n != 74 && this.n != 75 && (this.g & 262144) == 0) {
                                 var1.b_v(70);
                              } else {
                                 var1.b_v(21);
                              }

                              if (this.n == 59) {
                                 var1.b_v(35);
                              }

                              if (this.n == 75 || this.n == 74) {
                                 var1.b_v(this);
                              }
                           }

                           if (var3 > var1.m) {
                              var3 = var1.m;
                           }

                           this.b_Ai[5] = this.b_Ai[5] + (var3 >> 1);
                           if (this.b_Ai[5] > 100) {
                              this.b_Ai[5] = 100;
                           }

                           if (var1.b_Ai[8] == 5 && var1.k != 14 && this.n != 79) {
                              var3 = 0;
                           }

                           var1.a_v(var3, var4);
                        }

                        if (this.n == 72) {
                           var1.b_v(21);
                        }
                     } else {
                        var1.k = 14;
                        if (var1.m <= 0) {
                           var1.m = 1;
                        }

                        var1.b_Ai[10] = 70;
                     }
                  }
               }
            }
         }
      }
   }

   private void u() {
      this.b_Ai[9] = 0;
      this.b_Ai[10] = 0;
      boolean var1 = false;
      this.d_v(this.n);
      if (this.n == 71 || this.n == 104) {
         var1 = true;
      }

      this.a(d_c, this.b_Ai[13], this.b_Ai[9], var1);
      this.a(e_c, this.b_Ai[14], this.b_Ai[10], var1);
      if (this.b_Ai[13] == 1 && this.b_Ai[9] != 0 || this.b_Ai[14] == 1 && this.b_Ai[10] != 0) {
         switch (this.n) {
            case 78:
               Game.b(88);
               return;
            case 81:
               Game.b(87);
               break;
            case 102:
               Game.b(90);
               return;
            case 104:
               Game.b(94);
               return;
         }
      }
   }

   // $VF: renamed from: a (int, int, int, int) void
   private void a_v(int var1, int var2, int var3, int var4) {
      if (!a_z || var2 == 69 || var2 == 72 || var2 == 74 || var2 == 75 || var2 == 66 || var2 == 67 || var2 == 68 || var2 == 14 || var2 == 71) {
         this.b_Ai[6] = var1;
         this.b_Ai[7] = var2;
         u = 0;
         if (var3 == -1) {
            q = -1;
            d_z = false;
         } else {
            q = var3 + 1;
            c_Ai[var3] = var4;
            c_Ai[q] = 0;
            d_z = var1 != this.b_Ai[8];
         }

         if (var4 == 5) {
            s++;
         } else {
            s = 0;
         }

         if (var4 == 6) {
            t++;
         } else {
            t = 0;
         }
      }
   }

   // $VF: renamed from: e () boolean
   private boolean e_z() {
      return (this.g & 1) == 0 ? (Game.bs & 4112) != 0 : (Game.bs & 8256) != 0;
   }

   // $VF: renamed from: f () boolean
   private boolean f_z() {
      return (this.g & 1) != 0 ? (Game.bs & 4112) != 0 : (Game.bs & 8256) != 0;
   }

   // $VF: renamed from: g () boolean
   private boolean g_z() {
      return (this.g & 1) == 0 ? (Game.bt & 4112) != 0 : (Game.bt & 8256) != 0;
   }

   // $VF: renamed from: h () boolean
   private boolean h_z() {
      return (this.g & 1) != 0 ? (Game.bt & 4112) != 0 : (Game.bt & 8256) != 0;
   }

   // $VF: renamed from: i () boolean
   private boolean i_z() {
      return (Game.bt & 16416) != 0;
   }

   // $VF: renamed from: j () boolean
   private boolean j_z() {
      return (this.g & 1) != 0 ? (Game.bt & 2) != 0 : (Game.bt & 8) != 0;
   }

   // $VF: renamed from: k () boolean
   private boolean k_z() {
      return (this.g & 1) != 0 ? (Game.bt & 8) != 0 : (Game.bt & 2) != 0;
   }

   // $VF: renamed from: l () boolean
   private boolean l_z() {
      if (this.n == 77) {
         return false;
      } else if (this.n == 104) {
         return Game.h_i - w < 10;
      } else if (this.b_Ai[6] == 66) {
         return true;
      } else if (this.b_Ai[6] != -1) {
         return false;
      } else {
         return this.n != 107 && this.n != 65 ? this.o + 5 >= this.a_a.a_i(this.n) : true;
      }
   }

   private void v() {
      switch (this.k) {
         case 27:
            if (this.i_z()) {
               this.a_v(28, 69, 0, 5);
            }
            break;
         case 28:
            if (this.i_z()) {
               this.a_v(29, 71, 1, 5);
            }
      }

      if (this.j_z() && this.b_Ai[14] == 3) {
         this.e_v();
         this.d_i();
      } else {
         if (this.k_z() && this.b_Ai[13] == 3) {
            this.g ^= 1;
            this.e_v();
            this.d_i();
         }
      }
   }

   // $VF: renamed from: m () boolean
   private boolean m_z() {
      this.y();
      if (e_c != null && e_c.b_Ai[8] != 8 && e_c.k == 4 && e_c.n != 90 && this.b_Ai[14] != 3 && this.i_z()) {
         this.l = 76;
         this.k = 45;
         e_c.b_Ai[10] = 30;
         this.b_Ai[6] = -1;
         this.b_Ai[7] = -1;
         return true;
      } else if (d_c != null && d_c.b_Ai[8] != 8 && this.b_Ai[14] != 1 && d_c.k == 4 && d_c.n != 90 && this.b_Ai[13] != 3 && this.i_z()) {
         this.b_Ai[13] = this.b_Ai[14];
         this.b_Ai[14] = 1;
         Actor var1 = d_c;
         d_c = e_c;
         e_c = var1;
         e_c.b_Ai[10] = 30;
         this.g ^= 1;
         this.l = 76;
         this.k = 45;
         return true;
      } else {
         return false;
      }
   }

   // $VF: renamed from: a (int, int, int) int
   private int a_i(int var1, int var2, int var3) {
      return (r & var3) == 0 ? var2 : var1;
   }

   private void w() {
      if (e_c != null && this.b_Ai[14] == 1 && e_c.k == 14) {
         if ((r & 16) != 0 && this.i_z()) {
            this.a_v(31, 103, 0, 5);
            Game.b(91);
            return;
         }

         if (this.f_z()) {
            this.a_v(31, 75, 0, 6);
            return;
         }
      }

      if (e_c == null || e_c.n != 74) {
         if (u > 0 && (c_Ai[0] == 10 || c_Ai[0] == 9)) {
            if ((r & 256) != 0 && this.i_z()) {
               this.a_v(31, 103, 1, 5);
               Game.b(95);
               return;
            }

            if (this.f_z()) {
               this.a_v(31, 75, 1, 6);
               return;
            }
         }

         if ((this.i_z() || this.f_z()) && !e_c.a_z(this)) {
            this.a_v(31, 75, 0, 5);
         } else {
            if (d_c != null && this.b_Ai[13] == 1) {
               if (this.g_z()) {
                  this.a_v(31, 74, 0, 4);
                  return;
               }

               if (this.k_z()) {
                  this.a_v(32, 277, 0, 9);
               }
            }

            if (e_c.n != 92 && e_c.n != 93 && e_c.n != 94 && this.k != 38 && this.k != 39) {
               switch (this.k) {
                  case 32:
                     if (this.i_z()) {
                        this.a_v(this.a_i(33, 31, 4), 72, 1, 5);
                        return;
                     }

                     if (this.h_z()) {
                        this.a_v(31, 71, 1, 6);
                        return;
                     }
                     break;
                  case 33:
                     if (this.i_z()) {
                        this.a_v(31, 79, 2, 5);
                        return;
                     }
                     break;
                  case 34:
                     if (this.i_z()) {
                        this.a_v(this.a_i(37, 31, 8), 72, 1, 5);
                        return;
                     }

                     if (this.h_z()) {
                        this.a_v(31, 70, 1, 6);
                        return;
                     }
                  case 35:
                  case 36:
                  default:
                     break;
                  case 37:
                     if (this.h_z()) {
                        this.a_v(31, 102, 2, 6);
                        return;
                     }
               }

               if (this.i_z()) {
                  this.a_v(32, 69, 0, 5);
               } else if (this.f_z()) {
                  this.a_v(34, 71, 0, 6);
               } else {
                  if (this.j_z()) {
                     this.a_v(32, 77, 0, 10);
                  }
               }
            } else {
               switch (this.k) {
                  case 31:
                     if (this.i_z()) {
                        this.a_v(38, 70, 0, 5);
                        return;
                     }

                     if (this.h_z()) {
                        this.a_v(39, 71, 0, 6);
                     }

                     return;
                  case 38:
                     if (this.h_z()) {
                        this.a_v(31, 75, 1, 6);
                     }

                     return;
                  case 39:
                     if (this.i_z()) {
                        this.a_v(31, 81, 1, 5);
                     }

                     return;
               }
            }
         }
      }
   }

   private void x() {
      if (this.i_z()) {
         if (this.b_Ai[14] == 3) {
            this.a_v(31, 73, 0, 5);
         } else {
            this.a_v(41, 69, 0, 5);
         }
      } else if (this.g_z()) {
         this.a_v(41, 74, 0, 4);
      } else if (this.f_z()) {
         this.a_v(41, 66, 0, 6);
      } else {
         if (this.k_z()) {
            this.a_v(31, 277, 0, 9);
         }
      }
   }

   private void y() {
      this.b_Ai[13] = 3;
      this.b_Ai[14] = 3;
      if (d_c != null) {
         int var1 = d_c.a_i >> 12;
         int var2 = this.a_i >> 12;
         int var3 = this.b_i >> 12;
         if (var1 > var2) {
            int var4 = var1;
            var1 = var2;
            var2 = var4;
         }

         for (int var10 = var1; var10 < var2; var10++) {
            if (a_i(var10, var3 + 1) != 8) {
               d_c = null;
            }
         }
      }

      if (d_c != null) {
         int var5;
         if ((var5 = Math.abs(d_c.a_i - c_c.a_i) >> 8) < 50) {
            this.b_Ai[13] = 1;
         } else if (var5 < 90) {
            this.b_Ai[13] = 2;
         }
      }

      if (e_c != null) {
         int var6 = e_c.a_i >> 12;
         int var8 = this.a_i >> 12;
         int var9 = this.b_i >> 12;
         if (var6 > var8) {
            int var11 = var6;
            var6 = var8;
            var8 = var11;
         }

         for (int var12 = var6; var12 < var8; var12++) {
            if (a_i(var12, var9 + 1) != 8) {
               e_c = null;
            }
         }
      }

      if (e_c != null) {
         int var7;
         if ((var7 = Math.abs(e_c.a_i - c_c.a_i) >> 8) < 50) {
            this.b_Ai[14] = 1;
            return;
         }

         if (var7 < 90) {
            this.b_Ai[14] = 2;
         }
      }
   }

   private void z() {
      if (d_c != null && d_c.k == 4) {
         this.b_Ai[13] = 3;
      }

      if (e_c != null && e_c.k == 4) {
         this.b_Ai[14] = 3;
      }

      if (this.b_Ai[11] != this.b_Ai[13] || this.b_Ai[12] != this.b_Ai[14]) {
         this.b_Ai[6] = -1;
         this.b_Ai[7] = -1;
      }

      this.b_Ai[11] = this.b_Ai[13];
      this.b_Ai[12] = this.b_Ai[14];
      switch (this.b_Ai[13]) {
         case 1:
            switch (this.b_Ai[14]) {
               case 1:
                  this.b_Ai[8] = 31;
                  break;
               case 2:
               case 3:
                  this.b_Ai[8] = 41;
            }

            return;
         case 2:
            switch (this.b_Ai[14]) {
               case 1:
                  this.b_Ai[8] = 31;
                  break;
               case 2:
               case 3:
                  this.b_Ai[8] = 27;
            }

            return;
         case 3:
            switch (this.b_Ai[14]) {
               case 1:
                  this.b_Ai[8] = 31;
                  return;
               case 2:
               case 3:
                  this.b_Ai[8] = 27;
            }
      }
   }

   // $VF: renamed from: n () boolean
   private boolean n_z() {
      if (this.n == 107) {
         return true;
      }

      if (this.a_z()) {
         this.r_v();
         if (this.n == 65 || this.n == 67 || this.n == 66 || this.n == 77) {
            return true;
         }

         this.a_v(65);
      }

      return false;
   }

   private void A() {
      if (this.k == 46) {
         this.l = 86;
         this.a_v(this.l);
         this.b_Ai[6] = -1;
         this.b_Ai[7] = -1;
         if (this.a_z()) {
            this.k = 27;
            this.a_v(85);
            w = Game.h_i;
         }
      } else {
         if (this.k != 45 && this.n != 103 && this.n != 79 && this.n != 77) {
            this.m_z();
         }

         int var1 = this.n;
         if (this.n == 77
            || var1 == 70
            || var1 == 71
            || var1 == 69
            || var1 == 87
            || var1 == 86
            || var1 == 74
            || var1 == 79
            || var1 == 67
            || var1 == 66
            || var1 == 104) {
            this.s_v();
         }

         if (this.k == 45 && e_c != null && e_c.k == 4) {
            if (Math.abs(this.a_i - e_c.a_i) > 12800) {
               this.a_v(66);
            } else if (Math.abs(this.a_i - e_c.a_i) < 4096) {
               this.a_v(67);
            } else {
               this.a_v(76);
               if (this.a_z()) {
                  this.l = 107;
                  this.k = 31;
                  this.b_Ai[6] = -1;
                  this.a_v(this.l);
                  this.b_Ai[5] = this.b_Ai[5] + 10;
                  if (this.b_Ai[5] > 100) {
                     this.b_Ai[5] = 100;
                  }

                  e_c.k = 10;
               }
            }
         } else if (this.n == 85 && (Game.bs & 1028) != 0) {
            this.b_Ai[6] = -1;
            this.l = 85;
            this.a_v(this.l);
            s = 0;
            t = 0;
         } else if (this.n_z() && (Game.bt & 1028) != 0) {
            this.b_Ai[6] = -1;
            this.l = 85;
            this.a_v(this.l);
            s = 0;
            t = 0;
         } else if (this.l == 67 && this.b_Ai[13] != 3 && this.b_Ai[14] != 1) {
            this.g ^= 1;
            this.b_Ai[6] = -1;
            this.l = 107;
            this.a_v(this.l);
         } else {
            this.z();
            if (this.p == 0) {
               if (this.n == 76) {
                  if (this.o == 0) {
                     this.u();
                  }
               } else if (this.n == 78) {
                  if (this.o == 4) {
                     if (d_c != null) {
                        d_c.b_v(this);
                     }

                     if (e_c != null) {
                        e_c.b_v(this);
                     }

                     this.t();
                     this.u();
                  }
               } else if (this.n == 81) {
                  if (this.o == 5) {
                     this.t();
                     this.u();
                  }
               } else if (this.n == 104) {
                  if (this.o == 4) {
                     this.t();
                     this.u();
                  }
               } else if (this.n == 102) {
                  if (this.o == 6) {
                     this.t();
                     this.u();
                  }
               } else if (this.o == 2) {
                  this.t();
                  this.u();
               }
            }

            if (this.n_z()) {
               if (this.b_Ai[6] == -1) {
                  this.l = 107;
                  if (u > 0) {
                     u--;
                  } else {
                     this.k = this.b_Ai[8];
                     if (this.b_Ai[13] != 1 && this.b_Ai[14] != 1) {
                        q = -1;
                        d_z = false;
                     } else {
                        q = 0;
                        d_z = true;
                     }

                     u = 5;
                  }
               } else {
                  this.k = this.b_Ai[6];
                  this.l = this.b_Ai[7];
                  u = 5;
                  if (this.l == 103) {
                     if (e_c.b_Ai[8] == 8) {
                        e_c.k = 2;
                        e_c.l = 0;
                        e_c.b_Ai[10] = 1;
                        e_c.g &= 1073741823;
                        this.a_v(e_c);
                     } else {
                        Game.e_i = 2;
                        Game.c_c = e_c;
                        if (Game.am != 2) {
                           Game.am = 1;
                        }

                        e_c.k = 16;
                        e_c.b_Ai[10] = 3;
                        int var2 = e_c.a_i;
                        if ((this.g & 1) != 0) {
                           this.a_i = e_c.a_i + 8192;
                           e_c.g &= -2;
                        } else {
                           this.a_i = e_c.a_i - 8192;
                           e_c.g |= 1;
                        }

                        if (!e_c.b(true)) {
                           if (this.a_i < e_c.a_i) {
                              this.a_i = var2 + 8192;
                           } else {
                              this.a_i = var2 - 8192;
                           }

                           e_c.a_i = var2;
                        }
                     }
                  }

                  if (this.l == 79) {
                     Game.e_i = 2;
                     Game.c_c = e_c;
                     if (Game.am != 2) {
                        Game.am = 1;
                     }

                     e_c.k = 12;
                     if (e_c.b_Ai[8] != 8) {
                        e_c.m = 0;
                     }

                     int var3 = e_c.a_i;
                     if ((this.g & 1) != 0) {
                        e_c.a_i = this.a_i - 14336;
                        e_c.g |= 1;
                     } else {
                        e_c.a_i = this.a_i + 14336;
                        e_c.g &= -2;
                     }

                     if (!e_c.b(true)) {
                        if (this.a_i < e_c.a_i) {
                           this.a_i = var3 - 14336;
                        } else {
                           this.a_i = var3 + 14336;
                        }

                        e_c.a_i = var3;
                     }
                  }

                  this.b_Ai[6] = -1;
                  this.b_Ai[7] = -1;
               }

               if (this.n == 77) {
                  this.g ^= 1;
                  this.l = 107;
                  this.y();
                  this.z();
                  u = 5;
                  if (d_c != null && !d_c.a_z(this) && d_c.k != 14 && d_c.b_Ai[8] != 1 && d_c.b_Ai[8] != 2 && d_c.b_Ai[8] != 6) {
                     u = 0;
                     q = -1;
                     d_z = false;
                     d_c.k = 3;
                     d_c.l = 12;
                  }
               }

               if (this.l == 73) {
                  this.g ^= 1;
                  this.l = 69;
               }

               if (this.l == 277) {
                  this.g ^= 1;
                  this.l = 77;
               }

               this.a_v(this.l);
               if (this.l == 79) {
                  Game.b(89);
               }
            }

            if (this.l_z()) {
               if (d_z && q >= 0) {
                  c_Ai[q] = 1;
               }

               if (Game.h_i - w < 10 && this.i_z() && (r & 128) != 0) {
                  this.a_v(this.k, 104, 0, 5);
                  w = 0;
               } else {
                  switch (this.b_Ai[8]) {
                     case 27:
                        this.v();
                        return;
                     case 31:
                        this.w();
                        return;
                     case 41:
                        this.x();
                  }
               }
            }
         }
      }
   }

   private void B() {
      if (this.a_z()) {
         int var1 = this.n;
         if (this.n == 59 || var1 == 55 || var1 == 61) {
            this.a_v(56);
         }
      }

      if (this.i_z()) {
         this.a_v(59);
      }
   }

   private void C() {
      if (this.b(true)) {
         this.y();
         this.g &= -131073;
         this.g |= 524288;
         q = -1;
         this.k = 27;
         if (this.b_Ai[14] == 1 && !e_c.a_z(this)) {
            this.l = 63;
         } else {
            this.l = 69;
         }

         this.b_Ai[7] = this.l;
         this.b_Ai[6] = -1;
         this.b_Ai[11] = -1;
         this.b_Ai[12] = -1;
         this.a_v(this.l);
      }
   }

   // $VF: renamed from: e () void
   public final void e_v() {
      this.g &= -524289;
      q = -1;
      d_z = false;
      c_Ai[0] = 0;
      c_Ai[1] = 0;
      c_Ai[2] = 0;
   }

   private void D() {
      if (c_z && this.a_z()) {
         c_z = false;
         j_v();
         if ((this.g & 524288) == 0) {
            return;
         }
      }

      if ((this.g & 262144) != 0 && (Game.bt & 1) != 0) {
         this.e_v();
         this.a_v(47, 1);
      } else {
         if (this.n == 18) {
            if ((Game.bt & 2304) != 0 && this.o_z()) {
               this.e_v();
               return;
            }

            if ((Game.bt & 1) != 0) {
               this.e_v();
               this.g |= 131072;
               this.k = 1;
               this.a_v(17);
               return;
            }
         }

         if (this.n == 107 && (Game.bt & 1) != 0) {
            this.e_v();
            this.a_v(63, 1);
         } else {
            int var1 = this.a_i + 2048 >> 12;
            int var2 = this.b_i >> 12;
            if (this.k == 47) {
               this.a_v(66);
               if (!this.a_z()) {
                  return;
               }

               this.k = 27;
               this.l = 107;
            }

            boolean var3 = false;
            if (this.n == 71 || this.n == 102 || this.n == 77) {
               var3 = true;
            }

            if (!var3
               && (this.n != 77 || this.a_z())
               && (!g_z(a_i(var1, var2 + 1)) || !g_z(a_i(var1 - 1, var2 + 1)))
               && (this.g & 262144) == 0
               && this.b_Ai[0] != this.b_i) {
               if (this.a(true) && this.k == 2) {
                  this.k = 47;
                  q = -1;
               } else {
                  this.k = 1;
                  this.e_v();
               }
            } else {
               if (this.n == 73 && this.a_z()) {
                  this.g ^= 1;
               }

               this.y();
               if (this.n == 107 && (Game.bt & 2304) != 0 && this.k != 40 && (this.g & 262144) == 0) {
                  this.a_v(107);
                  this.a_v(40, 14, 0, 8);
               }

               if (this.k == 40) {
                  if (u <= 0) {
                     q = -1;
                     d_z = false;
                  } else {
                     u--;
                  }

                  if (this.a_z()) {
                     switch (this.l) {
                        case 14:
                           this.l = 18;
                           break;
                        case 16:
                           this.k = this.b_Ai[8];
                           this.l = 16;
                           this.b_Ai[6] = -1;
                           this.b_Ai[7] = -1;
                           break;
                        default:
                           this.l = 18;
                     }

                     if (this.e_z()) {
                        this.l = 20;
                        this.g ^= 1;
                     } else if (this.f_z()) {
                        this.l = 22;
                     } else if ((Game.bt & 1028) != 0) {
                        if (this.b(true)) {
                           this.l = 16;
                        }
                     } else if (this.i_z() && this.b(true)) {
                        this.k = this.b_Ai[8];
                        if (u > 0 && c_Ai[0] == 8 && (r & 2) != 0) {
                           this.a_v(-1, -1, 1, 5);
                           this.l = 78;
                        } else {
                           this.l = 16;
                        }

                        this.b_Ai[6] = -1;
                        this.b_Ai[7] = -1;
                     }
                  }

                  if (this.f_z() && this.n == 22 && this.o >= 1) {
                     this.l = 23;
                  }

                  this.a_v(this.l);
               }

               if (this.k != 40 && !this.d_z()) {
                  if ((this.g & 262144) != 0) {
                     this.B();
                  } else {
                     this.A();
                  }
               }

               this.s_v();
               if (var3) {
                  this.q_v();
               }
            }
         }
      }
   }

   private void E() {
      if ((this.g & 262144) == 0) {
         this.a_i = this.a_i + 2048 & -4096;
         if (!this.a(true)) {
            boolean var1 = (Game.bt & 16417) != 0;
            boolean var2 = (Game.bt & 1028) != 0;
            boolean var3 = (Game.bt & 2304) != 0;
            boolean var4 = (Game.bs & 4112) != 0;
            boolean var5 = (Game.bs & 8256) != 0;
            boolean var6 = a_z(Game.bt, this.g);
            boolean var7 = a_z(Game.bt, this.g ^ 1);
            this.a_c = null;
            if ((this.g & 131072) == 0 && !this.b(true)) {
               this.g |= 131072;
            }

            if ((this.g & 131072) == 0) {
               if ((d_c == null || !d_c.a_z(4)) && (e_c == null || !e_c.a_z(4))) {
                  this.a_v(0);
               } else {
                  this.a_v(2);
               }

               if (var1) {
                  this.C();
                  return;
               }

               if (var6) {
                  this.d_i();
                  return;
               }

               if (var7) {
                  this.g ^= 1;
                  this.d_i();
                  return;
               }

               if (var3) {
                  this.g |= 131072;
                  this.a_v(13, 1);
                  return;
               }

               if (var5) {
                  if ((this.g & 1) != 0) {
                     this.g &= -2;
                     this.a_v(3, 1);
                     return;
                  }

                  this.k = 2;
                  this.l = 0;
                  return;
               }

               if (var4) {
                  if ((this.g & 1) == 0) {
                     this.g |= 1;
                     this.a_v(3, 1);
                     return;
                  }

                  this.k = 2;
                  this.l = 0;
                  return;
               }
            } else {
               this.a_v(17);
               if (var1) {
                  this.C();
                  return;
               }

               if (var2) {
                  if (this.b(true)) {
                     this.g &= -131073;
                     this.a_v(15, 1);
                     return;
                  }
               } else if (var6) {
                  if (this.b(true)) {
                     this.g &= -131073;
                     this.d_i();
                     return;
                  }
               } else if (var7) {
                  if (this.b(true)) {
                     this.g ^= 1;
                     this.g &= -131073;
                     this.d_i();
                     return;
                  }
               } else {
                  if (var3) {
                     this.o_z();
                     return;
                  }

                  if (var5) {
                     if ((this.g & 1) != 0) {
                        this.g &= -2;
                        this.a_v(19, 1);
                        return;
                     }

                     this.k = 4;
                     return;
                  }

                  if (var4) {
                     if ((this.g & 1) == 0) {
                        this.g |= 1;
                        this.a_v(19, 1);
                        return;
                     }

                     this.k = 4;
                  }
               }
            }
         }
      }
   }

   // $VF: renamed from: o () boolean
   private boolean o_z() {
      if (this.b_Ai[0] != 0) {
         return false;
      } else {
         int var1 = this.a_i + 2048 >> 12;
         int var4 = this.b_i >> 12;
         int var2 = var1 + ((this.g & 1) != 0 ? 0 : -1);
         int var3 = var1 + ((this.g & 1) != 0 ? 1 : -2);
         if (this.c(var1, var2, var3, var4)) {
            return true;
         } else {
            var2 = var1 + ((this.g & 1) != 0 ? -1 : 0);
            var3 = var1 + ((this.g & 1) != 0 ? -2 : 1);
            if (this.c(var1, var2, var3, var4)) {
               this.g ^= 1;
               return true;
            } else {
               return false;
            }
         }
      }
   }

   private boolean c(int var1, int var2, int var3, int var4) {
      if (!h_z(a_i(var2, var4 + 1))) {
         return false;
      }

      for (int var5 = -1; var5 <= 4; var5++) {
         if (h_z(a_i(var3, var4 + var5))) {
            return false;
         }
      }

      this.a_i = var1 << 12;
      this.a_v(45, 10);
      this.g &= -131073;
      return true;
   }

   // $VF: renamed from: c (int) int
   private int c_i(int var1) {
      this.a_v(37 + var1 - 1, 1);
      return var1;
   }

   // $VF: renamed from: d (int) int
   private int d_i(int var1) {
      this.a_v(40 + var1 - 4, 10);
      this.g &= -131073;
      return var1;
   }

   // $VF: renamed from: c () int
   private int c_i() {
      int var1;
      int var2 = (var1 = this.a_i + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var3 = this.b_i >> 12;
      int var4 = 0;

      for (int var5 = 0; var5 < 3; var5++) {
         if (h_z(a_i(var2, var3 - var5))) {
            var4 |= 1 << var5;
         }
      }

      if (var4 == 0) {
         return 0;
      }

      this.a_i = var1 << 12;
      if (this.b_i != this.b_Ai[3]) {
         this.k = 1;
      } else {
         this.a_v(11, 1);
      }

      return 6;
   }

   private void F() {
      if ((Game.bt & 16417) != 0) {
         this.C();
      } else {
         this.a_v(5);
         if (this.c_i() == 0) {
            if (!this.a(this.a_z())) {
               if (this.f_z()) {
                  if (this.o >= 2) {
                     this.k = 3;
                     this.l = 0;
                     this.G();
                     return;
                  }
               } else if (this.a_z()) {
                  this.k = 1;
               }
            }
         }
      }
   }

   private void G() {
      if ((Game.bt & 16417) != 0) {
         this.C();
      } else {
         this.a_v(7);
         if (this.c_i() == 0) {
            if (!this.a(this.a_z())) {
               if (a_z(Game.bt, this.g) && (this.g & 1048576) == 0) {
                  this.k = 8;
                  this.l = 0;
               } else {
                  int var2 = this.a_i + 2048 >> 12;
                  if (this.b_Ai[0] == 0) {
                     int var3 = var2 + ((this.g & 1) == 0 ? 1 : -2);
                     int var4 = this.b_i >> 12;
                     if (!g_z(a_i(var3, var4 + 1))) {
                        this.a_i = var2 << 12;
                        this.a_v(9, 1);
                        return;
                     }
                  }

                  if (!this.f_z()) {
                     this.a_i = var2 << 12;
                     this.a_v(9, 1);
                  }
               }
            }
         }
      }
   }

   // $VF: renamed from: p () boolean
   private boolean p_z() {
      int var1;
      int var2 = (var1 = this.a_i + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var3 = this.b_i >> 12;
      if (!h_z(a_i(var2, var3)) && !h_z(a_i(var2, var3 - 1))) {
         return false;
      }

      this.a_i = var1 << 12;
      this.a_v(24, 1);
      return true;
   }

   private void H() {
      this.a_v(21);
      if (!this.p_z()) {
         if (!this.a(this.a_z())) {
            if (this.f_z()) {
               if (this.o >= 1) {
                  this.k = 5;
                  return;
               }
            } else if (this.a_z()) {
               this.k = 1;
            }
         }
      }
   }

   private void I() {
      this.a_v(23);
      if (!this.p_z()) {
         if (!this.a(this.a_z())) {
            if (this.a_z()) {
               this.k = 1;
            }
         }
      }
   }

   private boolean a(boolean var1) {
      this.b_Ai[3] = this.b_i;
      if (this.b_Ai[0] != 0) {
         return false;
      }

      int var2 = this.a_i + 2048 >> 12;
      int var3;
      if ((var3 = this.b_i >> 12) - 3 >= Game.aw) {
         return false;
      }

      boolean var4 = g_z(a_i(var2, var3 + 1));
      boolean var5 = g_z(a_i(var2 - 1, var3 + 1));
      if (var4 && var5) {
         this.b_i = (var3 << 12) + 3840;
         return false;
      }

      if (!var4 && !var5) {
         this.b_Ai[4] = 0;
         this.k = 7;
         this.g &= -131073;
         this.L();
         return true;
      }

      if (!var1) {
         return false;
      }

      if (var5 == ((this.g & 1) != 0)) {
         this.a_i = var2 << 12;
         this.b_i = (var3 << 12) + 3840;
         this.k = 2;
         this.l = 0;
      } else {
         this.a_i = var2 << 12;
         this.b_i = (var3 << 12) + 3840;
         this.k = 6;
         this.l = 0;
         this.J();
      }

      return true;
   }

   private void J() {
      this.a_v(30);
      if (this.a_z()) {
         this.b_Ai[3] = this.b_i;
         this.b_Ai[4] = 0;
         this.k = 7;
         this.g &= -131073;
      }
   }

   private void K() {
      int var1;
      if ((var1 = this.b_i - this.b_Ai[3] >> 12) > 5) {
         Game.a_v(-1);
      }

      if (var1 <= 10 && this.m != 0) {
         if (var1 > 5) {
            if (this.b_z((var1 - 5) * 16)) {
               b_v(0, (this.a_i >> 8) - 8, (this.a_i >> 8) + 8, (this.b_i >> 8) + 8 + 2);
               this.a_v(35, 1);
               return;
            }
         } else {
            if (var1 > 1) {
               b_v(1, (this.a_i >> 8) - 8, (this.a_i >> 8) + 8, (this.b_i >> 8) + 8 + 2);
               this.a_v(35, 1);
               Game.a_v(-2);
               return;
            }

            if (!this.b(true)) {
               this.g |= 131072;
               this.k = 1;
               return;
            }

            this.a_v(34, 1);
         }
      } else {
         b_v(0, (this.a_i >> 8) - 12, (this.a_i >> 8) + 12, (this.b_i >> 8) + 8 + 2);
         this.m = 0;
         this.a_v(36);
         this.k = 9;
      }
   }

   // $VF: renamed from: b (int, int, int, int) void
   private static void b_v(int var0, int var1, int var2, int var3) {
      int[] var4 = new int[]{var0, 1073741824, 2};
      new Actor(12, 14, var1, var3, var4);
      var4[1] |= 1;
      new Actor(12, 14, var2, var3, var4);
   }

   private void L() {
      if (this.b_Ai[0] != 0) {
         this.K();
      } else {
         if (this.n != 36) {
            this.a_v(32);
         }

         int var1 = this.b_Ai[4];
         this.b_i += var1 + 256;
         if ((var1 = var1 + 512) > 3072) {
            var1 = 3072;
         }

         this.b_Ai[4] = var1;
         int var2 = this.a_i + 2048 >> 12;
         int var3;
         if ((var3 = this.b_i >> 12) - 3 >= Game.aw) {
            this.m = 0;
            this.a_v(36);
            this.k = 9;
         } else {
            boolean var4 = g_z(a_i(var2 - 1, var3));
            boolean var5 = g_z(a_i(var2, var3));
            if (var4 && var5) {
               this.r_v();
               this.K();
            } else if (this.m > 0 || !var4 && !var5) {
               if (var4) {
                  this.a_i = ++var2 << 12;
               }

               if (var5) {
                  this.a_i = --var2 << 12;
               }

               if (this.b_i - this.b_Ai[3] <= 36864) {
                  short var6 = 999;
                  if ((this.g & 1) != 0) {
                     if (b_z(var2 - 1, var2 - 0, var3 - 2, var3 - 3)) {
                        var6 = 1;
                     } else if (b_z(var2 - 2, var2 - 1, var3 - 2, var3 - 3)) {
                        var6 = 0;
                     } else if (b_z(var2 - 3, var2 - 2, var3 - 2, var3 - 3)) {
                        var6 = -1;
                     }
                  } else if (b_z(var2 + 0, var2 - 1, var3 - 2, var3 - 3)) {
                     var6 = -1;
                  } else if (b_z(var2 + 1, var2 + 0, var3 - 2, var3 - 3)) {
                     var6 = 0;
                  } else if (b_z(var2 + 2, var2 + 1, var3 - 2, var3 - 3)) {
                     var6 = 1;
                  }

                  if (var6 != 999) {
                     this.a_i = var2 + var6 << 12;
                     this.b_i = (var3 + 1 << 12) + 3840;
                     this.g &= -131073;
                     this.k = 10;
                     this.a_v(42);
                  }
               }
            } else {
               this.k = 9;
               this.r_v();
            }
         }
      }
   }

   // $VF: renamed from: d () int
   private int d_i() {
      int var1;
      int var2 = (var1 = this.a_i + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var3 = var1 + ((this.g & 1) == 0 ? 0 : -1);
      int var4 = var1 + ((this.g & 1) == 0 ? -1 : 0);
      int var5 = this.b_i >> 12;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;

      for (int var9 = 0; var9 < 6; var9++) {
         if (h_z(a_i(var2, var5 - var9))) {
            var6 |= 1 << var9;
         }

         if (h_z(a_i(var3, var5 - var9))) {
            var7 |= 1 << var9;
         }

         if (h_z(a_i(var4, var5 - var9))) {
            var8 |= 1 << var9;
         }
      }

      int var10;
      if ((var6 & 112) == 16 && (var7 & 112) == 0) {
         var10 = 5;
      } else if ((var7 & 112) == 16 && (var8 & 112) == 0) {
         var10 = -5;
      } else if ((var6 & 56) == 8 && (var7 & 56) == 0) {
         var10 = 4;
      } else if ((var7 & 56) == 8 && (var8 & 56) == 0) {
         var10 = -4;
      } else if ((var6 & 28) == 4 && (var7 & 28) == 0) {
         var10 = 3;
      } else if ((var6 & 14) == 2 && (var7 & 14) == 0) {
         var10 = 2;
      } else {
         if ((var6 & 7) != 1 || (var7 & 7) != 0) {
            if ((var6 & 7) == 0 && (var7 & 7) == 0) {
               this.k = 8;
               this.l = 1;
               return 0;
            }

            this.a_v(11, 1);
            return 6;
         }

         var10 = 1;
      }

      if (var10 < 0) {
         if ((this.g & 1) == 0) {
            var1--;
         } else {
            var1++;
         }

         var10 = -var10;
      }

      this.a_i = var1 << 12;
      this.b_i = (var5 << 12) + 3840;
      return var10 < 4 ? this.c_i(var10) : this.d_i(var10);
   }

   // $VF: renamed from: e (int) void
   private void e_v(int var1) {
      this.a_v(var1);
      this.m_v();
      int var2;
      int var3 = (var2 = this.a_i + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var4 = this.b_i >> 12;
      short var5 = 999;
      byte var6 = 2;
      if ((this.g & 1) != 0) {
         if (b_z(var2, var2 + 1, var4 - 2, var4 - 3)) {
            var5 = 2;
         } else if (b_z(var2 - 1, var2, var4 - 2, var4 - 3)) {
            var5 = 1;
         } else if (b_z(var2 - 2, var2 - 1, var4 - 2, var4 - 3)) {
            var5 = 0;
         } else if (var1 == 27 || var1 == 26) {
            if (b_z(var2, var2 + 1, var4 - 3, var4 - 4)) {
               var5 = 2;
               var6 = 1;
            } else if (b_z(var2 - 1, var2, var4 - 3, var4 - 4)) {
               var5 = 1;
               var6 = 1;
            } else if (b_z(var2 - 2, var2 - 1, var4 - 3, var4 - 4)) {
               var5 = 0;
               var6 = 1;
            } else if (a_z(var2, var2 + 1, var4 - 1, var4 - 2)) {
               var5 = 2;
               var6 = 0;
            } else if (a_z(var2 - 1, var2, var4 - 1, var4 - 2)) {
               var5 = 1;
               var6 = 0;
            } else if (a_z(var2 - 2, var2 - 1, var4 - 1, var4 - 2)) {
               var5 = 0;
               var6 = 0;
            }
         }
      } else if (b_z(var2 - 1, var2 - 2, var4 - 2, var4 - 3)) {
         var5 = -2;
      } else if (b_z(var2, var2 - 1, var4 - 2, var4 - 3)) {
         var5 = -1;
      } else if (b_z(var2 + 1, var2, var4 - 2, var4 - 3)) {
         var5 = 0;
      } else if (var1 == 27 || var1 == 26) {
         if (b_z(var2 - 1, var2 - 2, var4 - 3, var4 - 4)) {
            var5 = -2;
            var6 = 1;
         } else if (b_z(var2, var2 - 1, var4 - 3, var4 - 4)) {
            var5 = -1;
            var6 = 1;
         } else if (b_z(var2 + 1, var2, var4 - 3, var4 - 4)) {
            var5 = 0;
            var6 = 1;
         } else if (a_z(var2 - 1, var2 - 2, var4 - 1, var4 - 2)) {
            var5 = -2;
            var6 = 0;
         } else if (a_z(var2, var2 - 1, var4 - 1, var4 - 2)) {
            var5 = -1;
            var6 = 0;
         } else if (a_z(var2 + 1, var2, var4 - 1, var4 - 2)) {
            var5 = 0;
            var6 = 0;
         }
      }

      if (var5 != 999) {
         this.a_i = var2 + var5 << 12;
         this.b_i = (var4 + var6 << 12) - 256;
         this.g &= -131073;
         if (var6 == 0) {
            this.c_i(1);
         } else {
            this.k = 10;
            this.a_v(42);
         }
      } else {
         boolean var7 = h_z(a_i(var3, var4));
         boolean var8 = h_z(a_i(var3, var4 - 1));
         if (!var7 && !var8) {
            var7 = g_z(a_i(var2, var4));
            var8 = g_z(a_i(var2 - 1, var4));
            if (!var7 && !var8) {
               if (var1 != 28 && var1 != 109) {
                  if (this.a_z()) {
                     if (this.q_z()) {
                        this.l = 5;
                        return;
                     }

                     this.l = 2;
                  }
               } else {
                  if (this.a_z()) {
                     this.k = 1;
                     return;
                  }

                  if (this.q_z()) {
                     this.l = 5;
                     this.N();
                     return;
                  }
               }
            } else {
               this.a_i = var2 << 12;
               this.b_i = (var4 << 12) - 256;
               this.a_v(34, 1);
            }
         } else {
            this.a_i = var2 << 12;
            this.k = 1;
         }
      }
   }

   // $VF: renamed from: a (int, int) boolean
   private static boolean a_z(int var0, int var1) {
      return (var0 & 1028) != 0 || (var0 & 8) != 0 && (var1 & 1) == 0 || (var0 & 2) != 0 && (var1 & 1) != 0;
   }

   // $VF: renamed from: q () boolean
   private boolean q_z() {
      return a_z(Game.bs, this.g) && this.b_Ai[5] >= 10 && 6 == a_i(this.a_i >> 12, this.b_i >> 12);
   }

   private void M() {
      int var1 = this.a_i + 2048 >> 12;
      int var2 = this.b_i >> 12;
      if (h_z(a_i(var1, var2 - 2)) && !h_z(a_i(var1, var2 - 1)) || h_z(a_i(var1 - 1, var2 - 2)) && !h_z(a_i(var1 - 1, var2 - 1))) {
         this.b_i = (var2 + 1 << 12) - 256;
      }
   }

   private void N() {
      switch (this.l) {
         case 0:
            this.M();
            this.e_v(27);
            return;
         case 1:
            this.M();
            this.e_v(26);
            return;
         case 2:
            this.e_v(28);
            return;
         case 3:
         case 4:
         default:
            break;
         case 5:
            if (this.q_z()) {
               this.b_Ai[5] = this.b_Ai[5] - 10;
               this.e_v(46);
               return;
            }

            this.l = 7;
            this.N();
            return;
         case 6:
            this.a_v(83);
            if (this.a_z()) {
               this.a_v(84);
               this.l = 2;
               return;
            }
            break;
         case 7:
            this.e_v(109);
      }
   }

   private void O() {
      if ((this.g & 262144) != 0) {
         this.a_c.k = 0;
         this.k = 1;
         this.b_Ai[0] = 0;
         this.g &= -262145;
      }

      if (!this.a(false)) {
         this.a_v(36);
      }
   }

   private void P() {
      this.a_i += 8192;
      this.b_i -= 16384;
      if (!this.b(true)) {
         this.g |= 131072;
      }

      this.a_i -= 8192;
      this.b_i += 16384;
      this.a_v(44, 1);
   }

   private void Q() {
      this.a_v(42);
      this.a_i = this.a_i + 2048 & -4096;
      if ((Game.bt & 1028) == 0 && !this.j_z() && !this.h_z()) {
         if ((Game.bt & 2304) != 0) {
            for (int var1 = 0; var1 < Game.au; var1++) {
               Actor var2;
               if ((var2 = Game.f_Ac[var1]).k == 0
                  && this.a_z(var2)
                  && Math.abs(this.a_i - var2.a_i) < 8192
                  && this.b_i - var2.b_i > 4096
                  && this.b_i - var2.b_i < 12288) {
                  this.k = 11;
                  return;
               }
            }

            this.k = 1;
         }
      } else {
         this.P();
      }
   }

   // $VF: renamed from: f () void
   public final void f_v() {
      this.a_v(54);
      if (this.a_z()) {
         this.k = 1;

         for (int var1 = 0; var1 < Game.au; var1++) {
            Actor var2;
            if ((var2 = Game.f_Ac[var1]).k == 0 && Math.abs(this.a_i - var2.a_i) < 8192 && Math.abs(this.b_i - var2.b_i) < 16384) {
               if (this.b_i - var2.b_i <= 12288) {
                  var2.b_Ai[1] = 0;
               } else {
                  var2.b_Ai[1] = 2;
               }

               var2.k = 1;
               var2.a_c = this;
               this.a_c = var2;
               this.k = 1;
               this.a_v(47);
               this.a_c.g_v();
               this.g |= 262144;
            }
         }
      }
   }

   private void R() {
      if (this.k == 2 && this.a_c == null) {
         this.m--;
         if (this.m < 0) {
            Game.b_v(this.l, 0);
            this.k = 1;
            return;
         }

         if (c_z(50)) {
            this.b_Ai[4] = 0;
         } else {
            this.b_Ai[4] = 1;
         }

         this.a_c = new Actor(458754, 0, this.a_i >> 8, (this.b_i >> 8) - 8, this.b_Ai);
         this.a_c.g |= -1073741824;
         this.a_c.h = -2;
         this.a_c.k = 1;
         this.a_c.l = 5;
         this.a_c.b_Ai[10] = 10;
         int[] var1 = new int[]{2, 1073741824, 1};
         new Actor(12, 14, this.a_i >> 8, this.b_i >> 8, var1);
      }
   }

   private void S() {
      int var1 = this.k;
      if (this.b_Ai[0] >= 0 && this.b_Ai[2] >= 0) {
         this.U();
      } else {
         this.T();
      }

      if (this.f == 131079 && this.k == 1 && this.o == 0) {
         Game.a_v(9);
      }

      if (this.f == 6 && this.k == 3 && this.o == 0) {
         Game.a_v(-2);
      }

      this.V();
      if (this.f == 131080 && this.k == 0 && var1 != 0) {
         Game.a_v(-1);
         Game.a_v(-2);
         Game.e(8);
      }
   }

   private void T() {
      if (!a_z) {
         switch (this.k) {
            case 0:
               if (this.l > 0) {
                  this.l--;
                  if (this.l == 0) {
                     this.k = 1;
                  }
               }
               break;
            case 1:
               if (this.a_z()) {
                  this.k = 2;
                  this.l = this.b_Ai[2];
               }
               break;
            case 2:
               if (this.l > 0) {
                  this.l--;
                  if (this.l == 0) {
                     this.k = 3;
                  }
               }
               break;
            case 3:
               if (this.a_z()) {
                  this.k = 0;
                  this.l = this.b_Ai[0];
               }
         }

         this.a_v((this.b_Ai[4] << 2) + this.k);
      }
   }

   private void U() {
      int var1;
      int var2;
      int var3;
      int var4 = (var3 = (var2 = (var1 = this.b_Ai[0]) + this.b_Ai[1]) + this.b_Ai[2]) + this.b_Ai[3];
      int var5 = (Game.h_i + this.b_Ai[5]) % var4;
      int var6 = 0;
      if (var5 < var1) {
         this.k = 0;
      } else if (var5 < var2) {
         this.k = 1;
         var6 = var5 - var1;
      } else if (var5 < var3) {
         this.k = 2;
      } else {
         this.k = 3;
         var6 = var5 - var3;
      }

      this.a_v((this.b_Ai[4] << 2) + this.k);
      this.o = var6;
   }

   private void V() {
      switch (this.f) {
         case 6:
            if (this.k == 0) {
               int[] var5 = this.a_Ai();
               if (this.b_Ai[7] > 0) {
                  var5[2] += (this.b_Ai[6] - 1) * this.b_Ai[7];
               } else {
                  var5[0] += (this.b_Ai[6] - 1) * this.b_Ai[7];
               }

               this.b(var5, c_c);

               for (int var7 = 0; var7 < Game.as; var7++) {
                  this.b(var5, Game.e_Ac[var7]);
               }
            }
            break;
         case 131079:
            if (this.k == 0 || this.k == 1 && this.o <= this.b_Ai[1] >> 1 || this.k == 3 && this.o >= this.b_Ai[3] >> 1) {
               int[] var4 = this.a_Ai();
               if (this.b_Ai[7] > 0) {
                  var4[2] += (this.b_Ai[6] - 1) * this.b_Ai[7];
               } else {
                  var4[0] += (this.b_Ai[6] - 1) * this.b_Ai[7];
               }

               var4[0] -= 2048;
               var4[2] += 2048;
               int var6 = var4[1] + 2048 >> 12;
               if (g_z(a_i(var4[0] >> 12, var6))) {
                  var4[0] -= 6144;
               }

               if (g_z(a_i(var4[2] >> 12, var6))) {
                  var4[2] += 6144;
               }

               var4[1] = (var4[1] + 2048 & -2048) - 256;
               this.a(var4, c_c);

               for (int var3 = 0; var3 < Game.as; var3++) {
                  this.a(var4, Game.e_Ac[var3]);
               }
            }
            break;
         case 131080:
            int[] var1 = this.a_Ai();
            if (this.b_Ai[7] > 0) {
               var1[2] += (this.b_Ai[6] - 1) * this.b_Ai[7];
            } else {
               var1[0] += (this.b_Ai[6] - 1) * this.b_Ai[7];
            }

            var1[0] += 1024;
            var1[2] -= 1024;
            if (this.k == 0) {
               if (this.a_c == null) {
                  b_v(0, (this.a_i >> 8) - 8, (this.a_i >> 8) + 40, var1[3] >> 8);
                  this.a_c = c_c;
               }
            } else {
               this.a_c = null;
            }

            this.c(var1, c_c);

            for (int var2 = 0; var2 < Game.as; var2++) {
               this.c(var1, Game.e_Ac[var2]);
            }
      }
   }

   private void a(int[] var1, Actor var2) {
      if (var2 == c_c && var2.k == 10) {
         int[] var3 = var2.a_Ai();
         if (a(var1, var3)) {
            var2.P();
            return;
         }
      }

      if (var2.a_i >= var1[0] && var2.a_i <= var1[2] && var2.b_i >= var1[1] && var2.b_i <= var1[3]) {
         if (var2.b_Ai[2] > var1[1] + 3072) {
            return;
         }

         if (var2 == c_c && var2.k == 0) {
            return;
         }

         var2.b_i = var1[1];
         var2.b_Ai[0] = var2.b_i;
      }
   }

   private void b(int[] var1, Actor var2) {
      if (var2.m > 0) {
         int[] var3;
         (var3 = var2.a_Ai())[0] = var2.a_i - 3072;
         var3[2] = var2.a_i + 3072;
         var3[1] += 1024;
         if (var2.b_i + 2048 < var3[3]) {
            var3[3] = var2.b_i + 2048;
         }

         var3[3] -= 512;
         if ((var2.g & 262144) != 0) {
            if ((var2.g & 1) != 0) {
               var3[0] += 2048;
               var3[2] += 2048;
            } else {
               var3[0] -= 2048;
               var3[2] -= 2048;
            }
         }

         if (a(var1, var3)) {
            if (var2 == c_c) {
               var2.b_z(Game.h_z ? 900 : 40);
               return;
            }

            var2.b_z(900);
         }
      }
   }

   private void c(int[] var1, Actor var2) {
      if (var2.m > 0) {
         int[] var3;
         (var3 = var2.a_Ai())[0] = var2.a_i - 2048;
         var3[2] = var2.a_i + 2048;
         if (a(var1, var3)) {
            if (this.k == 3 && !a_z) {
               var2.b_z(1000);
               return;
            }

            int var4 = var1[0] + var1[2] >> 1;
            if (var2.b_Ai[1] > var2.a_i) {
               var4 = var1[0];
            }

            if (var2.b_Ai[1] < var2.a_i) {
               var4 = var1[2];
            }

            if (var2.a_i > var4) {
               if (var2.a_i < var1[2] + 4096) {
                  var2.a_i = var1[2] + 4096;
                  return;
               }
            } else if (var2.a_i > var1[0] - 4096) {
               var2.a_i = var1[0] - 4096;
            }
         }
      }
   }

   // $VF: renamed from: f (int) void
   private void f_v(int var1) {
      byte var2 = 0;
      switch (var1) {
         case 0:
            if (this.b_Ai[0] == -2) {
               var2 = 2;
            } else if (this.b_Ai[2] == -2) {
               var2 = 1;
            } else if (this.k == 0 && this.b_Ai[0] == -1) {
               var2 = 2;
            } else if (this.k == 2 && this.b_Ai[2] == -1) {
               var2 = 1;
            }
            break;
         case 1:
            if (this.b_Ai[0] == -2) {
               var2 = 1;
            } else if (this.b_Ai[2] == -2) {
               var2 = 2;
            }
            break;
         case 2:
            this.b_Ai[8]++;
            if (this.b_Ai[8] == this.b_Ai[5]) {
               this.f_v(0);
            }
            break;
         case 3:
            this.b_Ai[8]--;
            if (this.b_Ai[8] == 0) {
               this.f_v(1);
            }
      }

      switch (var2) {
         case 1:
            switch (this.k) {
               case 1:
                  this.l = 0;
                  this.k = 3;
                  int var6 = this.o;
                  int var7 = this.a_a.a_i(this.n) - 1;
                  this.a_v(this.b_Ai[4] * 4 + this.k);
                  int var8 = this.a_a.a_i(this.n) - 1;
                  if (var7 == 0) {
                     this.o = var8;
                  } else {
                     this.o = var8 * (var7 - var6) / var7;
                  }
                  break;
               case 2:
                  this.l = 0;
                  this.k = 3;
                  this.a_v(this.b_Ai[4] * 4 + this.k);
            }

            return;
         case 2:
            switch (this.k) {
               case 0:
                  this.l = 0;
                  this.k = 1;
                  this.a_v(this.b_Ai[4] * 4 + this.k);
                  return;
               case 3:
                  this.l = 0;
                  this.k = 1;
                  int var3 = this.o;
                  int var4 = this.a_a.a_i(this.n) - 1;
                  this.a_v(this.b_Ai[4] * 4 + this.k);
                  int var5 = this.a_a.a_i(this.n) - 1;
                  if (var4 == 0) {
                     this.o = var5;
                     return;
                  } else {
                     this.o = var5 * (var4 - var3) / var4;
                  }
            }
      }
   }

   private void W() {
      int var1 = this.b_Ai[2];
      int var2 = this.b_Ai[3];
      if ((!a_z || this.k == 1 && this.a_c == c_c) && (var1 != 0 || var2 != 0)) {
         var2 += var1 << 1;
         var1 -= b_i(var2 >> 8) << 1;
         int var3 = this.l;
         this.l = var2 > 0 ? 1 : -1;
         if (var3 != this.l) {
            var1 -= var1 >> 3;
         }
      }

      if (this.k == 1) {
         if (this.a_c == c_c) {
            this.b_Ai[2] = var1;
            this.b_Ai[3] = var2;
            c_c.Y();
            var1 = this.b_Ai[2];
            var2 = this.b_Ai[3];
         } else if (!a_z) {
            this.b_Ai[2] = var1;
            this.b_Ai[3] = var2;
            this.Z();
            var1 = this.b_Ai[2];
            var2 = this.b_Ai[3];
         }

         if (this.k == 1) {
            this.d(this.a_c);
         }
      }

      int var4;
      if ((c_c.k == 8 || c_c.k == 7) && c_c.a_c != this && (c_c.g & 262144) == 0 && this.k == 0 && (var4 = this.a_i(c_c)) >= 0) {
         Game.f(4);
         this.b_Ai[1] = var4;
         this.k = 1;
         this.a_c = c_c;
         c_c.a_c = this;
         if ((this.g & 4194304) == 0) {
            if ((c_c.g & 1) != 0) {
               var2 -= 512;
               var1 -= 1280;
            } else {
               var2 += 512;
               var1 += 1280;
            }

            this.b_Ai[2] = var1;
            this.b_Ai[3] = var2;
         }

         this.d(c_c);
         c_c.g |= 262144;
         c_c.e_v();
         c_c.k = 1;
         c_c.a_v(47);
      }

      if (var2 < -20480) {
         var2 = -20480;
         var1 = 0;
      }

      if (var2 > 20480) {
         var2 = 20480;
         var1 = 0;
      }

      if ((var2 & -128) == 0 && (var1 & -128) == 0) {
         var1 = 0;
         var2 = 0;
      }

      this.b_Ai[2] = var1;
      this.b_Ai[3] = var2;
   }

   private void d(Actor var1) {
      int var2 = this.b_Ai[1] * 2048;
      int var3 = this.b_Ai[3] >> 8;
      int var4 = var2 * b_i(var3) >> 8;
      int var5 = var2 * a_i(var3) >> 8;
      var1.a_i = this.a_i + var4;
      var1.b_i = this.b_i + var5 + 10240;
      if (var1 == c_c) {
         var1.b_Ai[0] = var1.b_i;
      }
   }

   private void X() {
      this.a_c.k = 0;
      this.a_c.a_c = null;
      this.b_Ai[0] = 0;
      this.k = 8;
      this.l = 0;
      this.g &= -262145;
      this.e_v();
      this.N();
   }

   private void Y() {
      Actor var1 = this.a_c;
      if (Game.bx == 4 || Game.bx == 6) {
         this.g ^= 1;
      } else if ((Game.bt & 2) != 0) {
         this.g |= 1;
         this.X();
      } else if ((Game.bt & 8) != 0) {
         this.g &= -2;
         this.X();
      } else if ((Game.bs & 8256) != 0) {
         if ((var1.g & 4194304) != 0) {
            if ((Game.bt & 8256) != 0) {
               this.g ^= 1;
            }
         } else {
            int var2 = var1.b_Ai[2];
            int var3;
            if ((var3 = var1.b_Ai[3]) <= 0) {
               if (var2 >= 0) {
                  if (var3 > -1280) {
                     var3 = -1280;
                  } else {
                     var3 += 256;
                  }

                  var2 += (20480 + var3) / 80;
               } else if (var3 < -1280) {
                  var3 -= var3 >> 3;
               }

               var1.b_Ai[2] = var2;
               var1.b_Ai[3] = var3;
            }

            if ((this.g & 524288) != 0) {
               this.a_v((this.g & 1) == 0 ? 57 : 58);
            } else {
               this.a_v((this.g & 1) == 0 ? 50 : 51);
            }

            this.o = 0;
            this.p = 0;
         }
      } else if ((Game.bs & 4112) != 0) {
         if ((var1.g & 4194304) != 0) {
            if ((Game.bt & 4112) != 0) {
               this.g ^= 1;
            }
         } else {
            int var7 = var1.b_Ai[2];
            int var10;
            if ((var10 = var1.b_Ai[3]) >= 0) {
               if (var7 <= 0) {
                  if (var10 < 1280) {
                     var10 = 1280;
                  } else {
                     var10 -= 256;
                  }

                  var7 -= (20480 - var10) / 80;
               } else if (var10 > 1280) {
                  var10 -= var10 >> 3;
               }

               var1.b_Ai[2] = var7;
               var1.b_Ai[3] = var10;
            }

            if ((this.g & 524288) != 0) {
               this.a_v((this.g & 1) != 0 ? 57 : 58);
            } else {
               this.a_v((this.g & 1) != 0 ? 50 : 51);
            }

            this.o = 0;
            this.p = 0;
         }
      } else if ((Game.bs & 1028) != 0) {
         int var8 = var1.b_Ai[2];
         int var11 = var1.b_Ai[3];
         if (var8 == 0 && var11 == 0) {
            if (this.n == 47 || this.n == 56 || this.n == 48 && this.o == 0) {
               this.e_v();
               if (var1.b_Ai[1] - 2 >= 0) {
                  var1.b_Ai[1] = var1.b_Ai[1] - 2;
                  this.a_v(48);
               } else {
                  int var13 = var1.a_i >> 12;
                  int var5 = var1.b_i >> 12;
                  int var6 = 0;
                  if ((this.g & 1) != 0) {
                     if (a_z(var13, var13 + 1, var5 - 2, var5 - 3)) {
                        var6 = -2;
                     } else if (a_z(var13, var13 + 1, var5 - 1, var5 - 2)) {
                        var6 = -1;
                     } else if (a_z(var13, var13 - 1, var5 - 2, var5 - 3)) {
                        var6 = 2;
                     } else if (a_z(var13, var13 - 1, var5 - 1, var5 - 2)) {
                        var6 = 1;
                     }
                  } else if (a_z(var13, var13 - 1, var5 - 2, var5 - 3)) {
                     var6 = 2;
                  } else if (a_z(var13, var13 - 1, var5 - 1, var5 - 2)) {
                     var6 = 1;
                  } else if (a_z(var13, var13 + 1, var5 - 2, var5 - 3)) {
                     var6 = -2;
                  } else if (a_z(var13, var13 + 1, var5 - 1, var5 - 2)) {
                     var6 = -1;
                  }

                  if (var6 != 0) {
                     var1.k = 0;
                     var1.a_c = null;
                     this.b_Ai[0] = 0;
                     this.g &= -262145;
                     if (var6 > 0) {
                        this.g &= -2;
                     } else {
                        this.g |= 1;
                        var6 = -var6;
                     }

                     this.a_v(var6 == 2 ? 52 : 53, 1);
                  } else {
                     this.a_v(47);
                  }
               }
            } else if (this.n != 48 && this.a_z()) {
               if ((this.g & 524288) != 0) {
                  this.a_v(56);
               } else {
                  this.a_v(47);
               }
            }
         } else {
            int var4 = var1.b_Ai[1];
            var1.b_Ai[3] = var4 * var11 / (var4 + 2);
            var1.b_Ai[2] = var4 * var8 / (var4 + 2);
         }
      } else if ((Game.bs & 2304) != 0) {
         int var9 = var1.b_Ai[2];
         int var12 = var1.b_Ai[3];
         if (var9 == 0 && var12 == 0) {
            int var15 = (var1.g & 4194304) != 0 ? 6 : 4;
            if (var1.b_Ai[1] + 2 <= var1.b_Ai[0] - var15) {
               var1.b_Ai[1] = var1.b_Ai[1] + 2;
               this.a_v(49);
               this.e_v();
            } else if ((Game.bt & 2304) == 0 && (var1.g & 4194304) == 0) {
               this.a_v(47);
            } else {
               var1.k = 0;
               this.k = 1;
               this.b_Ai[0] = 0;
               this.g &= -262145;
               this.e_v();
               Game.bt = 0;
            }
         } else {
            int var14 = var1.b_Ai[1];
            var1.b_Ai[3] = var14 * var12 / (var14 + 2);
            var1.b_Ai[2] = var14 * var9 / (var14 + 2);
         }
      } else if ((Game.bt & 16417) != 0) {
         if (this.n == 47) {
            this.g |= 524288;
            q = -1;
            this.l = 55;
            this.b_Ai[7] = 56;
            this.b_Ai[6] = -1;
            this.b_Ai[11] = -1;
            this.b_Ai[12] = -1;
            this.a_v(this.l);
         }
      } else if (this.n != 47 && this.n != 56 && (this.a_z() || this.o == 0)) {
         if ((this.g & 524288) != 0) {
            this.a_v(56);
         } else {
            this.a_v(47);
         }
      }

      if ((Game.bx & 1) == 0) {
         Game.bx = 0;
      }
   }

   // $VF: renamed from: a (int, int, int, int) boolean
   public static final boolean a_z(int var0, int var1, int var2, int var3) {
      return g_z(a_i(var0, var2)) && !g_z(a_i(var0, var3)) && !g_z(a_i(var1, var2)) && !g_z(a_i(var1, var3));
   }

   // $VF: renamed from: b (int, int, int, int) boolean
   public static final boolean b_z(int var0, int var1, int var2, int var3) {
      return a_z(var0, var1, var2, var3) && !g_z(a_i(var1, var2 + 1)) && !g_z(a_i(var1, var2 + 2)) && !g_z(a_i(var1, var2 + 3));
   }

   // $VF: renamed from: g () void
   public final void g_v() {
      this.b_Ai[4] = 0;
      this.b_Ai[5] = 0;
   }

   private void Z() {
      if (this.a_c.l == 2 || this.a_c.l == 4) {
         int var1 = this.b_Ai[2];
         int var2 = this.b_Ai[3];
         if (var1 == 0 && var2 == 0) {
            this.b_Ai[5] = 1;
         }

         if (this.b_Ai[4] < 0 && var1 > 0) {
            this.b_Ai[5] = -1;
         }

         if (this.b_Ai[4] > 0 && var1 < 0) {
            this.b_Ai[5] = 1;
         }

         this.b_Ai[4] = var1;
         if (c_c.a_i < this.a_c.a_i) {
            this.a_c.g |= 1;
         } else {
            this.a_c.g &= -2;
         }

         if (this.b_Ai[5] == -1) {
            if (var2 <= 0) {
               if (var1 >= 0) {
                  if (var2 > -1280) {
                     var2 = -1280;
                  } else {
                     var2 += 256;
                  }

                  var1 += (20480 + var2) / 80;
               } else if (var2 < -1280) {
                  var2 -= var2 >> 3;
               }
            }

            this.a_c.a_v((this.a_c.g & 1) == 0 ? 57 : 58);
            this.a_c.o = 0;
            this.a_c.p = 0;
            this.b_Ai[2] = var1;
            this.b_Ai[3] = var2;
         }

         if (this.b_Ai[5] == 1) {
            if (var2 >= 0) {
               if (var1 <= 0) {
                  if (var2 < 1280) {
                     var2 = 1280;
                  } else {
                     var2 -= 256;
                  }

                  var1 -= (20480 - var2) / 80;
               } else if (var2 > 1280) {
                  var2 -= var2 >> 3;
               }
            }

            this.a_c.a_v((this.a_c.g & 1) != 0 ? 57 : 58);
            this.a_c.o = 0;
            this.a_c.p = 0;
            this.b_Ai[2] = var1;
            this.b_Ai[3] = var2;
         }
      }
   }

   // $VF: renamed from: a (c) int
   private int a_i(Actor var1) {
      if (var1.b_i < this.b_i) {
         return -1;
      }

      int var2 = 2048 * this.b_Ai[0];
      if (var1.a_i > this.a_i + var2) {
         return -1;
      }

      if (var1.a_i < this.a_i - var2) {
         return -1;
      }

      if (var1.b_i > this.b_i + var2 + 16384) {
         return -1;
      }

      int[] var3 = var1.a_Ai();
      if ((var1.g & 1) != 0) {
         var3[0] = var1.a_i - 6144;
         var3[2] = var1.a_i;
      } else {
         var3[0] = var1.a_i;
         var3[2] = var1.a_i + 6144;
      }

      int var4 = 2048 * this.b_Ai[1];
      int var5 = this.b_Ai[3] >> 8;
      int var6 = var4 * b_i(var5) >> 8;
      int var7 = var4 * a_i(var5) >> 8;
      if (var6 > 0) {
         this.a_Ai[0] = this.a_i - 1024;
         this.a_Ai[2] = this.a_i + var6 + 1024;
      } else {
         this.a_Ai[0] = this.a_i + var6 - 1024;
         this.a_Ai[2] = this.a_i + 1024;
      }

      this.a_Ai[1] = this.b_i;
      this.a_Ai[3] = this.b_i + var7 + var2 - var4;
      if (!a(var3, this.a_Ai)) {
         return -1;
      }

      int var8;
      if ((var8 = (var1.b_i - this.b_i - 6144) / 2048) < 0) {
         var8 = 0;
      }

      int var9 = (this.g & 4194304) != 0 ? 6 : 4;
      if (var8 > this.b_Ai[0] - var9) {
         var8 = this.b_Ai[0] - var9;
      }

      return var8 < 0 ? -1 : var8 & 65534;
   }

   private void c(Graphics var1) {
      int var2 = 0 + ((this.a_i >> 8) * 5 >> 2) + ((b_c.a_i >> 8) * 5 >> 2);
      int var3 = 29 + ((this.b_i >> 8) * 5 >> 2) + ((b_c.b_i >> 8) * 5 >> 2);
      if ((this.g & 4194304) != 0) {
         int var15 = this.b_Ai[0];

         for (int var16 = 1; var16 <= var15; var16++) {
            if (var3 > 387) {
               return;
            }

            if (var3 > -5091) {
               this.a_a.a(var1, var16 % 5 == 0 ? 9 : 4, var2, var3, 0, 0, 0);
            }

            var3 += 10;
         }

         this.a_a.a(var1, 10, var2, var3, 0, 0, 0);
      } else {
         int var4 = this.b_Ai[3];
         int var5 = 2560 * b_i(var4 >> 8) >> 8;
         int var6 = 2560 * a_i(var4 >> 8) >> 8;
         int var7 = (var4 + 23040 + 2880) / 5760;
         int var8 = this.b_Ai[1];
         int var9 = this.b_Ai[0];
         int var10 = var2 << 8;
         int var11 = var3 << 8;
         if (var5 == 0) {
            var8 = 1;
         }

         for (int var12 = 1; var12 <= var8; var12++) {
            this.a_a.a(var1, var7, var10 >> 8, var11 >> 8, 0, 0, 0);
            var10 += var5;
            var11 += var6;
         }

         var2 = var10 >> 8;
         var3 = var11 >> 8;

         for (int var17 = var8 + 1; var17 <= var9; var17++) {
            this.a_a.a(var1, 4, var2, var3, 0, 0, 0);
            var3 += 10;
         }
      }
   }

   private void aa() {
      if (c_c.m <= 0) {
         this.l = 0;
      } else {
         int[] var1 = c_c.a_Ai();
         if (this.f == 524304 && this.b_Ai[2] == 600) {
            var1[0] = c_c.a_i - 2048;
            var1[2] = c_c.a_i + 2048;
            var1[1] += 1024;
            var1[3] -= 1024;
         }

         int var2 = this.b_Ai[0];
         int var3 = this.b_Ai[1];
         if (this.l != 0) {
            if (var1[0] > var2 + 4096 || var1[2] < this.a_i - 4096 || var1[1] > var3 + 4096 || var1[3] < this.b_i - 4096) {
               this.l = 0;
               return;
            }
         } else if (var1[0] <= var2 && var1[2] >= this.a_i && var1[1] <= var3) {
            if (var1[3] < this.b_i) {
               return;
            }

            this.l = 1;
         }
      }
   }

   private void ab() {
      if (Game.c_z || (this.g & 1048576) == 0) {
         int var1 = this.l;
         this.aa();
         if (this.b_Ai[2] == 600) {
            if (this.l == 1) {
               c_c.b_z(1);
               if ((c_c.g & 262144) == 0) {
                  int var2 = (this.b_Ai[0] + this.a_i) / 2;
                  if (c_c.a_i < var2) {
                     c_c.a_i -= 1024;
                  } else {
                     c_c.a_i += 1024;
                  }

                  c_c.b_Ai[1] = this.a_i;
                  c_c.b_Ai[2] = this.b_i;
                  if (c_c.k != 7) {
                     c_c.b_Ai[4] = 0;
                     c_c.k = 7;
                  }
               }

               if (!Game.a_z()) {
                  Game.a_v(-2);
                  return;
               }
            }
         } else {
            if (a_z) {
               this.l = 0;
               return;
            }

            if (var1 == 0 && this.l == 1) {
               if (this.b_Ai[2] == 255 && (d_c != null && Math.abs(d_c.a_i - c_c.a_i) < 24576 || e_c != null && Math.abs(e_c.a_i - c_c.a_i) < 24576)) {
                  this.m = 30;
               }

               if (this.m > 0) {
                  this.m--;
                  this.l = 0;
                  return;
               }

               if (this.b_Ai[2] != 0) {
                  if (this.b_Ai[2] == 254) {
                     Game.aY = this.a_i;
                     Game.aZ = this.b_i;
                  }

                  Game.b_v(this.b_Ai[2], this.b_Ai[3]);
               }

               if (this.b_Ai[4] != 0) {
                  Game.b(this);
               }
            }
         }
      }
   }

   private void ac() {
      if (c_c.k != 7) {
         int var1 = this.l;
         this.aa();
         if (var1 == 0 && this.l == 1) {
            boolean var2 = false;
            switch (this.b_Ai[5]) {
               case 0:
               case 1:
                  var2 = (c_c.g & 1) != 0;
                  break;
               case 2:
               case 3:
                  var2 = true;
                  break;
               case 4:
               case 5:
                  var2 = false;
            }

            if (this.b_Ai[5] != 0) {
               Game.b(this);
            }

            Game.a(this.b_Ai[2], this.b_Ai[3], var2, this.b_Ai[4]);
         }
      }
   }

   private void ad() {
      if (Game.c_z) {
         int var1 = this.l;
         this.aa();
         if (var1 == 0 && this.l == 1) {
            this.o = 0;
            this.p = 0;
            if (this.b_Ai[4] >= 0) {
               Game.c(this.b_Ai[4]);
               return;
            }
         } else if (var1 == 1 && this.l == 0 && this.b_Ai[4] >= 0) {
            Game.j();
         }
      }
   }

   private void ae() {
      if (!a_z) {
         int[] var1;
         (var1 = this.a_Ai())[0] -= 2048;
         boolean var2 = false;
         if (a(c_c.a_i, c_c.b_i, var1)) {
            var2 = true;
         }

         for (int var3 = 0; var3 < Game.as && !var2; var3++) {
            Actor var4;
            if (a((var4 = Game.e_Ac[var3]).a_i, var4.b_i, var1)) {
               var2 = true;
            }
         }

         if (var2) {
            if (this.k == 0) {
               this.k = 1;
               this.l = -1;
               Game.b_v(this.b_Ai[0], this.b_Ai[1] == 2 ? 2 : 0);
               Game.a_v(-2);
            } else {
               this.l = -1;
            }
         } else if (this.k == 1 && this.l < 0) {
            this.l = this.b_Ai[2];
         }

         if (this.k == 1 && this.l >= 0) {
            if (this.l == 0) {
               this.k = 0;
               Game.b_v(this.b_Ai[0], this.b_Ai[1] == 2 ? 3 : 1);
            }

            this.l--;
         }

         this.o = (this.b_Ai[1] << 1) + this.k;
      }
   }

   private void af() {
      switch (this.k) {
         case 0:
            int[] var5 = c_c.a_Ai();
            int[] var6 = this.a_Ai();
            if (a(var5, var6)) {
               Game.a_v(11);
               if (this.l == 0) {
                  c_c.m = 100;
                  c_c.b_Ai[5] = 100;
                  Game.ad = 0;
                  Game.ah = 0;
               } else if (this.l == 2) {
                  c_c.b_Ai[5] = 100;
                  b_z = true;
                  Game.ah = 0;
               }

               int[] var7 = new int[]{3, 1073741824, 2};
               new Actor(12, 15, c_c.a_i >> 8, c_c.b_i >> 8, var7);
               if (this.m == 0 && this.l == 2) {
                  this.m = 100;
                  this.g |= 1082130432;
                  this.k = 1;
                  return;
               }

               Game.b(this);
               return;
            }
            break;
         case 1:
            this.m--;
            if (this.m <= 0) {
               this.m = 0;
               this.g &= -1082130433;
               this.k = 0;
               return;
            }
            break;
         case 2:
            if ((c_c.n == 69 || c_c.n == 59) && c_c.a_z(this)) {
               int[] var1 = c_c.a_Ai();
               int[] var2 = this.a_Ai();
               if (a(var1, var2)) {
                  if (this.l == 1) {
                     Game.b_v(this.b_Ai[0], this.b_Ai[1]);
                  } else {
                     int[] var3 = new int[]{this.l, this.b_Ai[0], this.b_Ai[1]};
                     Actor var4;
                     (var4 = new Actor(15, 16, this.a_i >> 8, this.b_i >> 8, var3)).m = 10;
                     var4.k = 1;
                  }

                  c_z = true;
                  this.a_v(4);
                  this.m = 10;
                  this.g |= 1073741824;
                  this.k = 3;
                  return;
               }
            }
            break;
         case 3:
            this.m--;
            if (this.m <= 0) {
               Game.b(this);
            }
      }
   }

   private boolean b(boolean var1) {
      int var2 = this.a_i + 2048 >> 12;
      int var3 = this.b_i >> 12;
      return !h_z(a_i(var2, var3)) && !h_z(a_i(var2, var3 - 1)) && !h_z(a_i(var2 - 1, var3)) && !h_z(a_i(var2 - 1, var3 - 1))
         ? !var1 || !h_z(a_i(var2, var3 - 2)) && !h_z(a_i(var2 - 1, var3 - 2))
         : false;
   }

   private void ag() {
      if (this.k != 11) {
         this.r_z();
      }
   }

   private void ah() {
      if (this.n != 96 || this.o >= 18) {
         if (Game.p_z && this.a_z(4)) {
            if (this.a_i < 4096 - Game.be) {
               this.a_i = 4096 - Game.be;
            }

            if (this.a_i > 67840 - Game.be) {
               this.a_i = 67840 - Game.be;
            }

            if (this.b_i < 8192 - Game.bf) {
               this.b_i = 8192 - Game.bf;
            }

            if (this.b_i > 65024 - Game.bf) {
               this.b_i = 65024 - Game.bf;
            }
         }

         if (this.k != 11) {
            if (!this.b(true)) {
               this.a_i = this.b_Ai[1];
               this.b_i = this.b_Ai[2];
               if (this.k == 7) {
                  this.k = 3;
                  this.l = 0;
                  return;
               }

               int var1 = this.a_i + 2048 >> 12;
               int var2 = this.b_i >> 12;
               if (this.k != 6 && this.k != 16 && this.k != 4 && this.k != 5 && this.k != 12) {
                  this.k = 3;
                  this.l = 0;
                  this.b_Ai[10] = 1;
                  this.g &= -8388609;
               } else {
                  if (this.m > 0) {
                     this.k = 4;
                     this.a_v(96);
                  } else {
                     this.k = 5;
                     this.a_v(97);
                  }

                  this.g |= -1073741824;
                  if (h_z(a_i(var1, var2)) || h_z(a_i(var1 + 1, var2)) || h_z(a_i(var1 - 1, var2)) || h_z(a_i(var1 + 1, var2))) {
                     if (this.b_Ai[8] != 8) {
                        this.k = 10;
                        this.a_v(98);
                     }

                     return;
                  }

                  this.r_v();
                  this.b_v(14);
               }

               if (this.m <= 0) {
                  this.k = 10;
                  this.r_v();
               }
            }
         }
      }
   }

   // $VF: renamed from: r () boolean
   private boolean r_z() {
      if (a_z) {
         return false;
      }

      if (this.k != 11) {
         int var1 = this.a_i + 2048 >> 12;
         int var2 = this.b_i >> 12;
         boolean var3 = h_z(a_i(var1, var2 + 1));
         boolean var4 = h_z(a_i(var1 - 1, var2 + 1));
         this.b_Ai[0] = this.b_i;
         if (var3 & !var4) {
            this.a_i -= 4096;
            this.k = 7;
            this.g |= -1073741824;
            return true;
         }

         if (!var3 & var4) {
            this.a_i += 4096;
            this.k = 7;
            this.g |= -1073741824;
            return true;
         }

         if (!var3 & !var4) {
            this.k = 7;
            this.g |= -1073741824;
            return true;
         }
      }

      return false;
   }

   // $VF: renamed from: g (int) void
   private void g_v(int var1) {
      if (Game.c_c == this) {
         Game.e_i = 1;
         Game.c_c = null;
         if (Game.am != 0) {
            Game.am = 3;
         }
      }

      Game.b(this);
      Game.E++;
      Game.a_v(-2);
      if (var1 >= 0) {
         int[] var2 = new int[]{var1, 1073741824, 1};
         new Actor(12, 14, this.a_i >> 8, (this.b_i >> 8) + 8, var2);
      }

      if (this.b_Ai[8] == 8 && !Game.h_z) {
         Game.d(0);
      }

      j_v();
      if (this.a_c != null && this.a_c.f == 10) {
         this.a_c.k = 0;
         this.a_c.a_c = null;
         this.a_c = null;
      }

      for (int var3 = 0; var3 < Game.aq; var3++) {
         if (Game.c_Ac[var3].f == 5 && Game.c_Ac[var3].a_c == this) {
            Game.c_Ac[var3].a_c = null;
         }
      }

      if (this.b_Ai[8] == 7 || this.b_Ai[8] == 4 || this.b_Ai[8] == 5) {
         for (int var4 = 0; var4 < Game.as; var4++) {
            if ((Game.e_Ac[var4].b_Ai[8] == 7 || Game.e_Ac[var4].b_Ai[8] == 4 || Game.e_Ac[var4].b_Ai[8] == 5) && Game.e_Ac[var4].a_z(4)) {
               return;
            }
         }

         Game.p_z = false;
      }
   }

   private void ai() {
      if (this.k != 12 || this.k != 0) {
         if (this.k == 17) {
            this.b_Ai[10]--;
            if (this.b_Ai[10] <= 0) {
               this.g &= -8388609;
               this.g ^= 1;
               int[] var11 = new int[]{2, 1073741824, 1};
               new Actor(12, 14, this.a_i >> 8, (this.b_i >> 8) + 8, var11);
               this.k = 3;
               this.l = 0;
            }
         } else {
            if (this.n == 0 || this.n == 107) {
               this.r_v();
            }

            if ((this.b_i >> 12) - 3 >= Game.aw) {
               this.g_v(-1);
            } else {
               if ((this.b_Ai[8] == 4 || this.b_Ai[8] == 8 || this.b_Ai[8] == 7) && this.m > 0) {
                  this.m += 2;
                  if (this.m > this.e_i()) {
                     this.m = this.e_i();
                  }
               }

               if ((this.k == 1 || this.k == 2 || this.k == 3 || this.k == 11) && this.m <= 0) {
                  this.k = 4;
                  this.a_v(96);
                  this.g |= -1073741824;
                  this.b_v(7);
               }

               switch (this.k) {
                  case 4:
                     this.g |= -1073741824;
                     if (a_z) {
                        this.a_v(96);
                        return;
                     }

                     if (this.r_z()) {
                        this.b_i += 2048;
                     } else {
                        this.r_v();
                     }

                     if (this.m <= 0) {
                        this.b_Ai[10] = 0;
                     }

                     this.b_Ai[10]--;
                     this.a_v(96);
                     if (this.b_Ai[10] <= 0) {
                        if (this.m <= 0) {
                           this.k = 10;
                        } else {
                           this.k = 2;
                           this.l = 0;
                           this.b_Ai[10] = 1;
                           this.g &= 1073741823;
                        }
                     }

                     this.ag();
                     this.ah();
                     return;
                  case 5:
                     this.a_v(97);
                     if (this.a_z()) {
                        this.g_v(4);
                        return;
                     }

                     this.ah();
                     return;
                  case 6:
                     this.a_v(90);
                     this.g |= -1073741824;
                     if (this.o > 2) {
                        int[] var15 = this.a_Ai();

                        for (int var20 = 0; var20 < Game.as; var20++) {
                           Actor var22;
                           if ((var22 = Game.e_Ac[var20]).k != 6 && var22.k != 12 && var22.k != 4) {
                              int[] var17 = var22.a_Ai();
                              if (a(var15, var17)) {
                                 var22.a_v(var22.b_Ai[8] == 5 ? 0 : 30, false);
                                 var22.k = 6;
                                 if (((this.g ^ var22.g) & 1) != 0) {
                                    var22.g ^= 1;
                                 }

                                 var22.b_v(7);
                              }
                           }
                        }
                     }

                     if (this.a_z()) {
                        if (this.m <= 0) {
                           this.k = 10;
                           this.a_v(98);
                        } else {
                           this.k = 4;
                           this.a_v(96);
                        }
                     }

                     this.ag();
                     this.ah();
                     return;
                  case 7:
                     if (this.n != 90 && this.n != 96 && this.n != 80) {
                        this.a_v(32);
                     }

                     this.g |= -1073741824;
                     if (a_z) {
                        return;
                     } else {
                        this.b_i += 2048;
                        if (this.b_i >> 12 >= Game.aw) {
                           this.g_v(-1);
                           return;
                        } else {
                           int var10 = this.a_i >> 12;
                           int var13 = (this.b_i >> 12) + 1;
                           if (g_z(a_i(var10, var13))) {
                              this.r_v();
                              if (this.a_i - this.b_Ai[0] > 20480) {
                                 this.k = 4;
                                 this.a_v(96);
                                 this.g |= -1073741824;
                                 this.m = 0;
                              } else {
                                 this.k = 2;
                                 this.l = 0;
                              }

                              this.b_Ai[10] = 7;
                              return;
                           }

                           this.ah();
                           return;
                        }
                     }
                  case 8:
                     if (c_c.n == 83) {
                        if (c_c.o >= 2) {
                           this.g &= -2;
                           this.g = this.g | ~c_c.g & 1;
                           this.k = 16;
                           this.b_Ai[10] = 0;
                           return;
                        }
                     } else {
                        this.k = 2;
                        this.l = 0;
                     }

                     return;
                  case 10:
                     if (this.r_z()) {
                        this.b_i += 2048;
                        this.a_v(98);
                        return;
                     }

                     this.r_v();
                     if (this.a_z()) {
                        this.g_v(4);
                     }

                     return;
                  case 12:
                     this.a_v(80);
                     this.g |= -1073741824;
                     if (this.o > 21) {
                        int[] var9 = this.a_Ai();

                        for (int var14 = 0; var14 < Game.as; var14++) {
                           Actor var16;
                           if ((var16 = Game.e_Ac[var14]).k != 6 && var16.k != 12 && var16.k != 4) {
                              int[] var12 = var16.a_Ai();
                              if (a(var9, var12)) {
                                 var16.a_v(var16.b_Ai[8] == 5 ? 0 : 30, false);
                                 var16.k = 6;
                                 if (((this.g ^ var16.g) & 1) == 0) {
                                    var16.g ^= 1;
                                 }

                                 var16.b_v(7);
                              }
                           }
                        }
                     }

                     if (this.a_z()) {
                        this.k = 4;
                        this.a_v(96);
                        this.g |= -1073741824;
                        this.g ^= 1;
                        this.b_v(35);
                        Game.e_i = 1;
                        Game.c_c = null;
                        if (Game.am != 0) {
                           Game.am = 3;
                        }
                     }

                     this.ah();
                     if (this.k != 12) {
                        Game.e_i = 1;
                        Game.c_c = null;
                        if (Game.am != 0) {
                           Game.am = 3;
                        }

                        if ((c_c.g & 524288) != 0) {
                           c_c.k = 27;
                           c_c.l = 107;
                           c_c.a_v(107);
                        }
                     }

                     return;
                  case 14:
                     this.a_v(95);
                     this.b_Ai[10]--;
                     this.g |= -1073741824;
                     if (this.b_Ai[10] < 0) {
                        if (this.m <= 0) {
                           this.k = 10;
                        } else {
                           this.k = 2;
                           this.l = 0;
                           this.b_Ai[10] = 1;
                           this.g &= 1073741823;
                        }
                     }

                     this.ag();
                     this.ah();
                  case 9:
                  case 11:
                  case 13:
                  case 15:
                  default:
                     if (this.r_z()) {
                        return;
                     } else {
                        if (this.n == 88 || this.n == 89 || this.n == 61 || this.n == 86 || this.n == 82) {
                           if (!this.a_z()) {
                              this.ag();
                              this.ah();
                              return;
                           }

                           if (this.k != 11) {
                              this.k = 3;
                              if (this.b_Ai[8] == 6) {
                                 this.l = 8;
                              } else {
                                 this.l = 0;
                              }

                              this.a_v(107);
                              if (this.b_Ai[10] < 0) {
                                 this.b_Ai[10] = 1;
                              }
                           } else {
                              this.a_v(56);
                           }

                           this.ag();
                           this.ah();
                        }

                        if (a_z) {
                           return;
                        } else {
                           int var1 = c_c.n;
                           int var2;
                           if ((var2 = this.a_i()) != 0 || (c_c.g & 262144) != 0) {
                              int[] var3 = c_c.a_Ai();
                              this.a_Ai();
                              boolean var4;
                              if ((c_c.g & 262144) != 0) {
                                 var4 = a(this.a_Ai, var3);
                              } else {
                                 var4 = Math.abs(c_c.b_i - this.b_i) < 10240 && Math.abs(this.a_i - c_c.a_i) < 8192;
                              }

                              if (var4) {
                                 if (var1 == 46 && (r & 64) != 0 && this.b_Ai[8] != 8) {
                                    this.k = 8;
                                    c_c.k = 8;
                                    c_c.l = 6;
                                    c_c.N();
                                    Game.b(93);
                                    this.ah();
                                    return;
                                 }

                                 if ((
                                       var1 == 28 && c_c.b_i - c_c.b_Ai[0] > 6144 && !this.a_z(c_c)
                                          || var1 == 32
                                          || var1 == 30
                                          || (var1 == 5 || var1 == 7) && this.b_i - c_c.b_i > 6144
                                    )
                                    && this.n != 32
                                    && this.k != 11) {
                                    this.k = 6;
                                    this.b_v(7);
                                    this.b_v(c_c);
                                    this.ah();
                                    return;
                                 }

                                 if ((c_c.g & 262144) != 0) {
                                    int var19 = 0;
                                    if (c_c.n == 59 && c_c.a_z(this)) {
                                       if (c_c.o == 1 && c_c.p == 0) {
                                          var19 = -30;
                                       }

                                       if (this.k != 11 && Math.abs(c_c.a_c.b_Ai[2]) > 1000) {
                                          var19 = 2 * var19;
                                       }
                                    } else if (Math.abs(c_c.a_c.b_Ai[2]) > 1000 && this.k != 11) {
                                       var19 = -5;
                                    }

                                    if (var19 != 0) {
                                       c_c.a(this, 1, var19, false);
                                       if (this.k != 11) {
                                          this.b_v(c_c);
                                       }
                                    }

                                    if (this.n == 59 && this.o == 1 && this.p == 0) {
                                       c_c.b_z(30);
                                    }
                                 } else if (var2 == 1) {
                                    int var18 = c_c.a_i;
                                    short var21 = 8192;
                                    if (c_c.a_i < this.a_i) {
                                       var21 = -8192;
                                    }

                                    c_c.a_i = this.a_i + var21;
                                    int var7 = c_c.a_i + 2048 >> 12;
                                    int var8 = c_c.b_i >> 12;
                                    if (!g_z(a_i(var7 - 1, var8 + 1)) || !g_z(a_i(var7, var8 + 1))) {
                                       c_c.a_i += var21 >> 1;
                                       c_c.e_v();
                                       c_c.a_v(32, 1);
                                    }

                                    if (!c_c.b(true)) {
                                       c_c.a_i = var18;
                                    }
                                 } else if (var2 == 2) {
                                    int var5 = this.a_i;
                                    short var6 = 8192;
                                    if (c_c.a_i > this.a_i) {
                                       var6 = -8192;
                                    }

                                    this.a_i = c_c.a_i + var6;
                                    if (!this.b(true)) {
                                       this.a_i = var5;
                                    }
                                 }

                                 c_c.g |= 1048576;
                              }
                           }

                           switch (this.k) {
                              case 1:
                                 this.ak();
                                 break;
                              case 2:
                                 this.al();
                                 break;
                              case 3:
                                 this.am();
                                 break;
                              case 11:
                                 this.aj();
                           }

                           if (this.n == 107) {
                              this.ag();
                           }

                           this.ah();
                           return;
                        }
                     }
                  case 16:
                     this.g |= -1073741824;
                     this.b_Ai[10]--;
                     if (this.b_Ai[10] >= 0) {
                        this.a_v(95);
                     } else {
                        this.a_v(90);
                        this.m = 0;
                        if (this.a_z()) {
                           Game.e_i = 1;
                           Game.c_c = null;
                           if (Game.am != 0) {
                              Game.am = 3;
                           }

                           this.g_v(4);
                        }
                     }
               }
            }
         }
      }
   }

   private boolean a(Actor var1, int var2) {
      if (Math.abs(this.a_i - var1.a_i) > var2) {
         return false;
      }

      if (Math.abs(this.b_i - var1.b_i) > 10240) {
         return false;
      }

      if ((this.g & 1) == 0) {
         if (var1.a_i < this.a_i) {
            return false;
         }
      } else if (var1.a_i > this.a_i) {
         return false;
      }

      return true;
   }

   // $VF: renamed from: f (int) boolean
   private boolean f_z(int var1) {
      return this.a(Game.b_c, var1);
   }

   private void aj() {
      switch (this.l) {
         case 0:
            this.a_v(55);
            if (this.a_z()) {
               this.l = 2;
               this.a_v(57);
               return;
            }
         case 1:
         default:
            break;
         case 2:
            if (this.f_z(12800) && c_z(75)) {
               this.l = 3;
               return;
            }

            this.l = 4;
            this.b_Ai[10] = 14;
            return;
         case 3:
            if (this.n == 61 && !this.a_z()) {
               return;
            }

            this.a_v(59);
            if (this.a_z()) {
               this.a_v(57);
               this.l = 2;
            }
            break;
         case 4:
            this.b_Ai[10]--;
            if (this.b_Ai[10] < 0) {
               this.l = 3;
               return;
            }
      }
   }

   // $VF: renamed from: s () boolean
   private boolean s_z() {
      if (this.f_z(this.b_Ai[9])) {
         if (this.b_Ai[8] == 6) {
            this.k = 3;
            this.l = 8;
            this.b_v(7);
            this.b_Ai[14] = 3;
         } else {
            this.k = 3;
            this.l = 0;
            this.b_Ai[10] = 1;
         }

         return true;
      } else {
         return false;
      }
   }

   private void ak() {
      if (this.h != -2) {
         this.g &= 1073741823;
      }

      this.b_Ai[9] = this.b_Ai[15];
      if (!this.s_z()) {
         switch (this.l) {
            case 0:
               this.a_v(0);
               this.g &= -2;
               if (this.b_Ai[10] < 0) {
                  return;
               }

               this.b_Ai[10]--;
               if (this.b_Ai[10] > 0) {
                  return;
               }

               this.g |= 1;
               this.l = 3;
               this.a_v(3);
               return;
            case 1:
               this.a_v(0);
               this.g |= 1;
               if (this.b_Ai[10] < 0) {
                  return;
               }

               this.b_Ai[10]--;
               if (this.b_Ai[10] > 0) {
                  return;
               }

               this.g &= -2;
               this.l = 2;
               this.a_v(3);
               return;
            case 2:
               if (this.n == 3 && !this.a_z()) {
                  return;
               }

               if (this.a_i >= this.b_Ai[4]) {
                  this.l = 0;
                  this.b_Ai[10] = this.b_Ai[6];
                  return;
               }

               this.g &= -2;
               this.a_v(5);
               return;
            case 3:
               if (this.n == 3 && !this.a_z()) {
                  return;
               }

               if (this.a_i <= this.b_Ai[3]) {
                  this.l = 1;
                  this.b_Ai[10] = this.b_Ai[5];
                  return;
               }

               this.g |= 1;
               this.a_v(5);
               return;
            case 4:
               if (this.b_Ai[11] != this.b_i) {
                  this.b_Ai[3] = this.a_i;
                  this.b_Ai[4] = this.a_i;
                  this.b_Ai[5] = -1;
                  this.b_Ai[6] = -1;
               }

               if ((this.g & 1) == 0) {
                  if (this.a_i < this.b_Ai[4]) {
                     this.l = 2;
                     return;
                  }

                  this.l = 0;
                  this.b_Ai[10] = this.b_Ai[6];
                  return;
               }

               if (this.a_i > this.b_Ai[3]) {
                  this.l = 3;
                  return;
               }

               this.l = 1;
               this.b_Ai[10] = this.b_Ai[5];
               break;
            case 5:
               this.b_Ai[10]--;
               if (this.b_Ai[10] <= 0) {
                  this.l = 4;
                  this.b_Ai[10] = 0;
                  return;
               }
         }
      }
   }

   private void al() {
      this.b_Ai[9] = this.b_Ai[15] << 1;
      switch (this.l) {
         case 0:
            this.a_v(107);
            this.b_v(c_c);
            this.b_Ai[10]--;
            if (this.b_Ai[10] <= 0) {
               if (!this.f_z(this.b_Ai[9])) {
                  this.k = 1;
                  this.l = 4;
                  return;
               }

               this.l = 2;
               return;
            }
         case 1:
         default:
            break;
         case 2:
            if (this.f_z(12800)) {
               this.k = 3;
               this.l = 0;
               this.b_Ai[10] = 1;
               return;
            }

            if (!this.f_z(this.b_Ai[9])) {
               this.l = 3;
               this.b_v(14);
               return;
            }

            if (this.a_z(3, true)) {
               this.a_v(66);
               return;
            }

            if (!this.s_z()) {
               this.l = 0;
               this.b_v(7);
               return;
            }
            break;
         case 3:
            this.b_Ai[10]--;
            if (this.b_Ai[10] > 0) {
               this.a_v(107);
            }

            if (this.b_Ai[10] <= 0 && !this.f_z(this.b_Ai[9])) {
               this.k = 1;
               this.l = 4;
            }
      }
   }

   // $VF: renamed from: h (int) void
   private void h_v(int var1) {
      if (q < 1) {
         if ((c_c.n != 85 || !c_c.a_z(this)) && Math.abs(c_c.a_i - this.a_i) <= 12800) {
            c_c.b_z(var1);
         }
      }
   }

   // $VF: renamed from: a (int, int, int) void
   private void a_v(int var1, int var2, int var3) {
      if (this != d_c && this != e_c) {
         this.l = 4;
      } else if (c_c.m > 0) {
         if (v <= 0) {
            if (this.b_Ai[8] == 6) {
               this.l = 8;
               this.b_v(7);
            } else {
               if (this.n != var1 && var1 == 91) {
                  if (!this.f_z(12800)) {
                     this.l = 4;
                     return;
                  }

                  if (this.b_Ai[8] == 1) {
                     this.a_v(92);
                  } else if (this.b_Ai[8] == 2) {
                     this.a_v(93);
                  } else {
                     this.a_v(94);
                  }

                  if (!this.a_z()) {
                     return;
                  }
               }

               this.a_v(var1);
               if (this.o == var2 && this.p == 0 && Math.abs(c_c.a_i - this.a_i) <= 12800) {
                  if (c_c.a_z(this) && c_c.c_z()) {
                     c_c.k = 46;
                     c_c.b_Ai[6] = -1;
                     this.l = 7;
                     w = Game.h_i;
                     Game.a_v(-1);
                     Game.a_v(-2);
                  } else if (var1 == 79) {
                     c_c.b_z(20);
                     int var4 = c_c.a_i;
                     if ((this.g & 1) != 0) {
                        c_c.a_i = this.a_i - 14336;
                        c_c.g |= 1;
                     } else {
                        c_c.a_i = this.a_i + 14336;
                        c_c.g &= -2;
                     }

                     if (!c_c.b(true)) {
                        if (this.a_i < c_c.a_i) {
                           this.a_i = var4 - 14336;
                        } else {
                           this.a_i = var4 + 14336;
                        }

                        c_c.a_i = var4;
                     }

                     c_c.a_v(80);
                  } else {
                     this.h_v(var3);
                  }
               }

               if (this.a_z()) {
                  if (this.l == 14) {
                     this.l = 15;
                  } else if (this.l == 15 && Math.abs(this.a_i - c_c.a_i) < 16384) {
                     this.l = 16;
                  } else {
                     this.l = 4;
                  }

                  v = 6;
               }
            }
         }
      }
   }

   // $VF: renamed from: b (int) void
   public final void b_v(int var1) {
      this.b_Ai[10] = var1;
   }

   // $VF: renamed from: h () void
   public final void h_v() {
      if (q < 1) {
         if (this.l != 2 && this.l != 13 && this.l != 14) {
            this.k = 3;
            if (this.b_Ai[8] == 8) {
               int var1;
               if ((var1 = b_i()) < 20 && this.a_z(7, true)) {
                  this.l = 13;
               } else if (var1 < 40) {
                  this.l = 16;
               } else if (var1 < 60) {
                  this.l = 17;
               } else if (var1 < 80) {
                  this.l = 14;
               } else {
                  this.l = 2;
               }
            } else {
               this.l = 2;
            }

            this.b_v(7);
         }
      }
   }

   // $VF: renamed from: b (c) boolean
   private boolean b_z(Actor var1) {
      return var1 == null ? false : var1.k == 3 && var1.l == 2;
   }

   private void am() {
      this.b_Ai[9] = this.b_Ai[15] << 1;
      if (this.l == 0) {
         Actor var1 = null;
         if (d_c == null && e_c != null && e_c != this && c_c.b_Ai[14] == 1) {
            var1 = e_c;
         }

         if (e_c == null && d_c != null && d_c != this && c_c.b_Ai[13] == 1) {
            var1 = d_c;
         }

         if (var1 != null && Math.abs(this.b_i - var1.b_i) < 512 && Math.abs(this.a_i - var1.a_i) < 8192) {
            int var2 = this.a_i;
            this.a_i = 2 * c_c.a_i - this.a_i;
            if (this.b(true)) {
               Game.a_v(-2);
               int[] var3 = new int[]{3, 1073741824, 1};
               new Actor(12, 14, var2 >> 8, (this.b_i >> 8) + 8, var3);
               this.g |= 8388608;
               this.k = 17;
               this.b_v(7);
               this.a_v(107);
               return;
            }

            this.a_i = var2;
         }
      }

      switch (this.l) {
         case 0:
            this.b_Ai[10]--;
            if (this.b_Ai[10] > 0) {
               this.a_v(107);
            }

            if (c_c.n != 77) {
               this.b_v(c_c);
               if (!this.f_z(25600)) {
                  this.k = 2;
                  this.l = 0;
                  this.b_v(14);
               }
            }

            if (this.b_Ai[10] <= 0) {
               int var6 = b_i();
               int var9 = Math.abs(c_c.a_i - this.a_i);
               if (var6 < this.b_Ai[13]) {
                  if (v <= 0 && !this.b_z(d_c) && !this.b_z(e_c)) {
                     this.h_v();
                     return;
                  }
               } else if (var6 < this.b_Ai[13] + this.b_Ai[17]) {
                  if (var9 < 24576 && this.a_z(4, false) && (this.a_z() || this.n == 107)) {
                     this.a_v(67);
                     return;
                  }
               } else {
                  if (var6 >= this.b_Ai[13] + this.b_Ai[17] + this.b_Ai[16]) {
                     this.b_v(7);
                     return;
                  }

                  if (var9 > 12288 && this.a_z(4, true) && (this.a_z() || this.n == 107)) {
                     this.a_v(66);
                     return;
                  }
               }
            }
         case 1:
         case 3:
         case 5:
         case 10:
         default:
            break;
         case 2:
            this.a_v(91, 0, 30);
            return;
         case 4:
            if (this.f_z(12800)) {
               this.a_v(107);
               this.l = 0;
               this.b_v(7);
               return;
            }

            this.k = 2;
            this.l = 2;
            return;
         case 6:
            this.a_v(68);
            if (this.a_z()) {
               this.l = 0;
               this.b_v(7);
               return;
            }
            break;
         case 7:
            this.a_v(87);
            if (this.a_z()) {
               this.l = 0;
               this.b_v(7);
            }
            break;
         case 8:
            this.a_v(107);
            if (this.b_Ai[10] > 0) {
               this.b_Ai[10]--;
               this.a_v(107);
               return;
            }

            int var5 = Math.abs(c_c.a_i - this.a_i);
            if (this.b_Ai[14] > 0 && var5 >= 8192 && this.a_z(4)) {
               this.l = 9;
               return;
            }

            if (var5 < 8192) {
               this.l = 0;
               this.b_Ai[10] = 1;
               return;
            }

            this.b_Ai[10] = 20;
            this.b_Ai[14] = 3;
            return;
         case 9:
            this.a_v(99);
            if (this.o == 6) {
               int[] var4 = new int[]{this.g & 1};
               int var7 = this.a_i >> 8;
               if ((this.g & 1) == 0) {
                  var7 += 16;
               } else {
                  var7 -= 16;
               }

               (new Actor(196622, 0, var7, this.b_i >> 8, var4)).a_c = this;
            }

            if (this.a_z()) {
               this.l = 11;
               this.b_v(21);
               this.b_Ai[14]--;
               return;
            }
            break;
         case 11:
            this.a_v(100);
            this.b_Ai[10]--;
            if (this.b_Ai[10] <= 0) {
               this.l = 8;
               return;
            }
            break;
         case 12:
            this.a_v(74);
            if (this.o == 2 && this.p == 0) {
               this.h_v(40);
            }

            if (this.a_z()) {
               this.l = 4;
               v = 6;
               return;
            }
            break;
         case 13:
            this.a_v(77);
            if (this.a_z()) {
               this.a_v(107);
               this.b_v(c_c);
               this.l = 4;
               v = 6;
               return;
            }
            break;
         case 14:
            this.a_v(69, 0, 30);
            return;
         case 15:
            this.a_v(70, 2, 30);
            return;
         case 16:
            this.a_v(79, 0, 20);
            return;
         case 17:
            this.a_v(78, 2, 30);
            return;
      }
   }

   // $VF: renamed from: c (int) void
   public final void c_v(int var1) {
      switch (this.f) {
         case 5:
            if (this.a_c == null) {
               Game.a_v(-2);
               if (this.k == 0) {
                  if (this.b_Ai[4] >= 4) {
                     int[] var2 = new int[]{this.b_Ai[4] - 4, this.a_i >> 8, this.a_i >> 8};
                     this.a_c = new Actor(196621, 17, this.a_i >> 8, this.b_i >> 8, var2);
                     int[] var3 = new int[]{5, 1073741824, 1};
                     new Actor(12, 14, this.a_i >> 8, this.b_i >> 8, var3);
                  } else {
                     this.a_c = new Actor(458754, 0, this.a_i >> 8, (this.b_i >> 8) - 8, this.b_Ai);
                     int[] var4 = new int[]{2, 1073741824, 1};
                     new Actor(12, 14, this.a_i >> 8, this.b_i >> 8, var4);
                  }
               }

               if (this.k == 1) {
                  this.k = 2;
                  this.m = var1;
                  return;
               }
            }
            break;
         case 6:
         case 131079:
         case 131080:
            this.f_v(var1);
            return;
         case 19:
            if (var1 == 0) {
               this.g |= 8388608;
               return;
            }

            this.g &= -8388609;
      }
   }

   private void d(Graphics var1) {
      if ((this.g & 8388608) == 0) {
         int var2 = this.a_i;
         int var3;
         if (this.f != 20 && this.b_Ai[0] != 0 && (this.g & 262144) == 0) {
            var3 = (this.b_i & -4096) + 4096 + 2048;
         } else {
            int var4 = this.a_i + 2048 >> 12;
            int var5 = (this.b_i >> 12) - 1;

            while (true) {
               int var6;
               if ((var6 = a_i(var4, var5)) == -1) {
                  return;
               }

               if (g_z(var6)) {
                  break;
               }

               if ((var6 = a_i(var4 - 1, var5)) == -1) {
                  return;
               }

               if (g_z(var6)) {
                  break;
               }

               var5++;
            }

            var3 = (var5 << 12) + 2048;
         }

         int var9 = var3 - this.b_i >= 3584 ? 1 : 0;
         var2 = 0 + ((var2 >> 8) * 5 >> 2) + ((b_c.a_i >> 8) * 5 >> 2);
         var3 = 29 + ((var3 >> 8) * 5 >> 2) + ((b_c.b_i >> 8) * 5 >> 2);
         Game.c_Aa[12].a(var1, var9, var2, var3 - 2, 0, 0, 0);
      }
   }

   public final void a(Graphics var1) {
      if ((this.g & 8388608) == 0) {
         switch (this.f) {
            case 6:
            case 131079:
            case 131080:
               int var8 = this.a_i;

               for (int var10 = 0; var10 < this.b_Ai[6]; var10++) {
                  this.b(var1);
                  this.a_i = this.a_i + this.b_Ai[7];
               }

               this.a_i = var8;
               return;
            case 10:
               this.c(var1);
               return;
            case 11:
               if (this.a_a == Game.c_Aa[15]
                  && this.n == 2
                  && (d_c != null && Math.abs(d_c.a_i - c_c.a_i) < 24576 || e_c != null && Math.abs(e_c.a_i - c_c.a_i) < 24576)) {
                  return;
               }
            default:
               this.b(var1);
               return;
            case 19:
               if (!Game.c_z) {
                  return;
               }
            case 20:
               if ((this.g & 67108864) != 0 && Game.az >= 0) {
                  int var7 = this.a_i;
                  int var9 = this.b_i;
                  int var4 = this.c_i;
                  int var5 = this.d_i;
                  this.a_v();
                  this.d(var1);
                  this.a_i = var7;
                  this.b_i = var9;
                  this.c_i = var4;
                  this.d_i = var5;
               }

               this.a_a.a_i = this.l - 1;
               this.b(var1);
               this.a_a.a_i = -1;
               return;
            case 196622:
               this.a_a.a_i = 5;
               this.b(var1);
               this.a_a.a_i = -1;
               return;
            case 262145:
               this.d(var1);
               this.b_i += 2048;
               this.a_a.a_i = -1;
               this.b(var1);
               this.b_i -= 2048;
               return;
            case 458754:
               try {
                  this.d(var1);
                  this.a_a.a_i = this.b_Ai[8] - 1;
                  this.b_i += 2048;
                  this.b(var1);
                  this.b_i -= 2048;
                  this.a_a.a_i = -1;
                  return;
               } catch (Exception var6) {
                  System.out.println("Paint Enemy");
                  var6.printStackTrace();
                  return;
               }
            case 524304:
            case 524305:
               break;
            case 524306:
               if (!Game.c_z) {
                  return;
               }

               if (this.l == 1 && this.a_a != null) {
                  int var2 = this.a_i;
                  this.a_i = this.b_Ai[2];
                  int var3 = this.b_i;
                  this.b_i = this.b_Ai[3];
                  this.b(var1);
                  this.a_i = var2;
                  this.b_i = var3;
               }
         }
      }
   }

   // $VF: renamed from: a (int, int) int
   private static int a_i(int var0, int var1) {
      return Game.a_i(var0, var1);
   }

   // $VF: renamed from: g (int) boolean
   private static final boolean g_z(int var0) {
      return var0 == 8;
   }

   // $VF: renamed from: h (int) boolean
   private static final boolean h_z(int var0) {
      return var0 == 8 ? true : var0 == -1;
   }

   // $VF: renamed from: a (int) int
   public static final int a_i(int var0) {
      if ((var0 = var0 % 360) < 0) {
         var0 += 360;
      }

      return var0 <= 180 ? a_As[var0] : a_As[360 - var0];
   }

   // $VF: renamed from: b (int) int
   public static final int b_i(int var0) {
      return a_i(90 - var0);
   }

   // $VF: renamed from: b () int[]
   public final int[] b_Ai() {
      int var1 = 0;
      if (this.b_Ai != null) {
         var1 = this.b_Ai.length;
      }

      int[] var2;
      (var2 = new int[12 + var1])[0] = this.j;
      var2[1] = this.a_i;
      var2[2] = this.b_i;
      var2[3] = this.c_i;
      var2[4] = this.d_i;
      var2[5] = this.g;
      var2[6] = this.k;
      var2[7] = this.l;
      var2[8] = this.m;
      var2[9] = this.n;
      var2[10] = this.o;
      var2[11] = this.p;

      for (int var3 = 0; var3 < var1; var3++) {
         var2[12 + var3] = this.b_Ai[var3];
      }

      return var2;
   }

   public final void a(int[] var1) {
      this.a_i = var1[1];
      this.b_i = var1[2];
      this.c_i = var1[3];
      this.d_i = var1[4];
      this.g = var1[5];
      this.k = var1[6];
      this.l = var1[7];
      this.m = var1[8];
      this.n = var1[9];
      this.o = var1[10];
      this.p = var1[11];
      int var2 = var1.length - 12;

      for (int var3 = 0; var3 < var2; var3++) {
         this.b_Ai[var3] = var1[12 + var3];
      }
   }

   // $VF: renamed from: i () void
   public static final void i_v() {
      d_c = null;
      e_c = null;

      for (int var0 = 0; var0 < Game.as; var0++) {
         Actor var1;
         if (((var1 = Game.e_Ac[var0]).g & 8388608) == 0
            && ((var1.g & 1073741824) != 0 || var1.a_z(1))
            && var1.m > 0
            && Math.abs(c_c.b_i - var1.b_i) <= 4096
            && var1.k != 11) {
            if (c_c.a_i > var1.a_i) {
               if (d_c == null || d_c.a_i < var1.a_i && d_c.n != 92 && d_c.n != 93 && d_c.n != 94) {
                  d_c = var1;
               }
            } else if (e_c == null || e_c.a_i > var1.a_i && e_c.n != 92 && e_c.n != 93 && e_c.n != 94) {
               e_c = var1;
            }
         }
      }

      if ((c_c.g & 1) != 0) {
         Actor var2 = d_c;
         d_c = e_c;
         e_c = var2;
      }
   }

   // $VF: renamed from: j () void
   public static final void j_v() {
      if (!Game.h_z) {
         for (int var0 = 0; var0 < Game.as; var0++) {
            Actor var1 = Game.e_Ac[var0];
            if (Math.abs(c_c.b_i - var1.b_i) <= 6144 && Math.abs(c_c.a_i - var1.a_i) <= 46080) {
               return;
            }
         }

         for (int var2 = 0; var2 < Game.aq; var2++) {
            Actor var4;
            if ((var4 = Game.c_Ac[var2]).f == 15 && var4.k != 3 && var4.a_z(4)) {
               return;
            }
         }

         for (int var3 = 0; var3 < Game.aq; var3++) {
            Actor var5;
            if ((var5 = Game.c_Ac[var3]).f == 196621 && (var5.k == 2 || var5.k == 6)) {
               return;
            }
         }

         if ((c_c.g & 524288) != 0) {
            c_c.e_v();
            if ((c_c.g & 262144) == 0) {
               if (c_c.k == 40) {
                  c_c.g |= 131072;
                  c_c.a_v(17);
                  c_c.k = 1;
                  return;
               }

               c_c.a_v(63, 1);
               return;
            }

            c_c.a_v(47);
            c_c.k = 1;
         }
      }
   }

   // $VF: renamed from: k () void
   public final void k_v() {
      if (!a_z) {
         int[] var1 = c_c.a_Ai();
         this.a_Ai();
         if (this.l > 0) {
            this.l--;
         }

         if (this.l <= 0 && a(this.a_Ai, var1) && c_c.b_z() && c_c.a_z(this) ^ c_c.n == 74) {
            int[] var2 = new int[]{0, 1073741824, 1};
            new Actor(12, 17, this.a_i >> 8, this.b_i >> 8, var2);
            if (this.m > 0) {
               Game.a_v(-2);
            }

            this.m--;
            if (this.m > 0) {
               this.k = 6;
               this.l = 7;
            } else {
               this.k = 4;
            }
         }

         var1[0] += 2048;
         var1[2] -= 2048;
         var1[1] += 2048;
         var1[3] -= 2048;
         switch (this.k) {
            case 0:
               this.a_v(1);
               if (this.a_z(4)) {
                  this.b_Ai[4] = this.a_i;
                  this.k = 2;
                  return;
               }
               break;
            case 1:
               short var8 = 768;
               short var11 = 768;
               if (Math.abs(this.b_Ai[4] - this.a_i) < 1024 && Math.abs(this.b_Ai[3] - this.b_i) < 1024) {
                  this.a_i = this.b_Ai[4];
                  this.b_i = this.b_Ai[3];
                  this.k = 0;
               }

               if (this.b_Ai[4] < this.a_i) {
                  var8 = -768;
               }

               if (this.b_Ai[3] < this.b_i) {
                  var11 = -768;
               }

               if (var8 < 0) {
                  this.g |= 1;
               } else {
                  this.g &= -2;
               }

               this.a_i += var8;
               this.b_i += var11;
               return;
            case 2:
               if (a(this.a_Ai, var1)) {
                  c_c.b_z(20);
                  this.k = 1;
                  return;
               }

               this.a_v(1);
               short var7 = 1024;
               short var10 = 1024;
               int var4 = c_c.b_i - 4096;
               if (c_c.a_i < this.a_i) {
                  var7 = -1024;
               }

               if (var4 < this.b_i) {
                  var10 = -1024;
               }

               if (var7 < 0) {
                  this.g |= 1;
               } else {
                  this.g &= -2;
               }

               this.a_i += var7;
               this.b_i += var10;
               if (Math.abs(this.a_i - c_c.a_i) > 90112 || Math.abs(this.b_i - var4) > 106496) {
                  this.k = 1;
                  return;
               }
            case 3:
            default:
               break;
            case 4:
               this.a_v(2);
               int var6 = this.a_i >> 12;
               int var9 = this.b_i >> 12;
               if (h_z(a_i(var6, var9))) {
                  this.k = 5;
               } else {
                  if ((this.g & 1) == 0) {
                     this.a_i -= 256;
                  } else {
                     this.a_i += 256;
                  }

                  this.b_i += 2048;
               }

               c_z = true;
               return;
            case 5:
               this.a_v(2);
               if (this.a_z()) {
                  Game.b(this);
               }
               break;
            case 6:
               short var5 = 1792;
               boolean var3 = false;
               this.a_v(1);
               if (this.l <= 0) {
                  this.k = 0;
               }

               if (c_c.a_i > this.a_i) {
                  var5 = -1792;
               }

               this.a_i += var5;
               this.b_i += -768;
               return;
         }
      }
   }

   // $VF: renamed from: l () void
   public final void l_v() {
      if (!a_z) {
         int[] var1 = c_c.a_Ai();
         this.a_Ai();
         var1[0] += 2048;
         var1[2] -= 2048;
         var1[1] += 2048;
         var1[3] -= 2048;
         if (a(this.a_Ai, var1) && c_c.a_z(this)) {
            if (c_c.b_z() && this.k == 0) {
               this.g ^= 1;
               this.k = 2;
            } else if (c_c.c_z()) {
               this.k = 1;
            }
         }

         switch (this.k) {
            case 0:
               boolean var2 = false;
               if (a(this.a_Ai, var1)) {
                  c_c.b_z(50);
                  this.k = 1;
                  return;
               }
            case 2:
               for (int var5 = 0; var5 < Game.as; var5++) {
                  if (Game.e_Ac[var5].a_z(1) && (Game.e_Ac[var5] != this.a_c || this.k != 0)) {
                     int[] var4;
                     (var4 = Game.e_Ac[var5].a_Ai())[0] += 2048;
                     var4[2] -= 2048;
                     var4[1] += 2048;
                     var4[3] -= 2048;
                     if (a(this.a_Ai, var4)) {
                        Game.e_Ac[var5].b_z(1000);
                        this.k = 1;
                        break;
                     }
                  }
               }

               if (this.a_z(4) && !Game.a_z()) {
                  Game.a_v(-2);
               }

               this.a_v(101);
               if ((this.g & 1) == 0) {
                  this.a_i += 2304;
               } else {
                  this.a_i -= 2304;
               }

               if (Math.abs(this.a_i - c_c.a_i) > 51200) {
                  this.k = 1;
                  return;
               }
               break;
            case 1:
               this.a_v(101);
               if (this.a_z()) {
                  int[] var3 = new int[]{1, this.g & 1 | 1073741824, 1};
                  new Actor(12, 14, this.a_i >> 8, (this.b_i >> 8) - 8 - 24, var3);
                  Game.b(this);
               }
         }
      }
   }

   // $VF: renamed from: b () boolean
   public final boolean b_z() {
      int var1 = this.n;
      return this.n == 69 || var1 == 74 || var1 == 70 || var1 == 71 || var1 == 73 || var1 == 78 || var1 == 72 || var1 == 59;
   }

   // $VF: renamed from: c () boolean
   public final boolean c_z() {
      return this.n == 85 || this.n == 86;
   }

   // $VF: renamed from: a () int
   public final int a_i() {
      if ((c_c.g & 262144) != 0) {
         if (Math.abs(this.a_i - c_c.a_i) > 8192) {
            return 0;
         }

         if (Math.abs(this.b_i - c_c.b_i) > 8192) {
            return 0;
         }
      }

      if (this.n != 74 && this.n != 95 && this.n != 77) {
         int var1 = c_c.n;
         if (c_c.n == 44 || var1 == 85 || var1 == 86) {
            return 2;
         } else if (c_c.k == 45
            || var1 == 77
            || var1 == 83
            || var1 == 84
            || var1 == 52
            || var1 == 53
            || var1 == 54
            || var1 == 48
            || var1 == 49
            || var1 == 42
            || var1 == 44
            || var1 == 78
            || var1 == 36
            || var1 == 102
            || var1 == 45) {
            return 0;
         } else if (var1 == 70 || var1 == 69 || var1 == 75 || var1 == 79 || var1 == 103) {
            return 0;
         } else if (var1 != 74) {
            return 1;
         } else {
            return this == d_c ? 0 : 2;
         }
      } else {
         return 0;
      }
   }

   // $VF: renamed from: a (int, boolean) boolean
   public final boolean a_z(int var1, boolean var2) {
      int var3 = this.a_i >> 12;
      int var4 = 1;
      boolean var5 = false;
      if ((this.g & 1) == 0) {
         var4 = -1;
      }

      int var6 = (this.b_i >> 12) + 1;
      if (var2) {
         var4 = -var4;
      }

      for (int var7 = 0; var7 < var1; var7++) {
         if (!g_z(a_i(var3, var6))) {
            return false;
         }

         if (h_z(a_i(var3, var6 - 1))) {
            return false;
         }

         if (h_z(a_i(var3, var6 - 2))) {
            return false;
         }

         if (h_z(a_i(var3, var6 - 3))) {
            return false;
         }

         var3 += var4;
      }

      return true;
   }

   // $VF: renamed from: e () int
   private int e_i() {
      switch (this.b_Ai[8]) {
         case 1:
            return 40;
         case 2:
            return 70;
         case 8:
            return 200;
         default:
            return 100;
      }
   }

   // $VF: renamed from: b () int
   public static final int b_i() {
      return Math.abs(Game.a_Random.nextInt()) % 100;
   }

   // $VF: renamed from: c (int) boolean
   public static final boolean c_z(int var0) {
      return b_i() < var0;
   }
}
