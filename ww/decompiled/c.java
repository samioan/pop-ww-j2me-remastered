import javax.microedition.lcdui.Graphics;

public final class c {
   public int a;
   public int b;
   public int c;
   public int d;
   public int e;
   public int f;
   public int g;
   public int h;
   public int i;
   public int j;
   public int k;
   public int l;
   public int m;
   public a a;
   public int n;
   public int o;
   public int p;
   public int[] a;
   public int[] b;
   public c a;
   public static c b;
   public static c c;
   public static c d;
   public static c e;
   public static boolean a = false;
   public static boolean b = false;
   public static boolean c = false;
   public static int[] c = new int[4];
   public static int q;
   public static boolean d;
   public static int r = 1;
   public static int s;
   public static int t;
   public static int u;
   public static int v;
   public static int w;
   public static short[] a = null;

   public c() {
   }

   public static final a a(int var0) {
      return var0 < 0 ? null : d.c[var0];
   }

   public c(int var1, int var2, int var3, int var4, int[] var5) {
      this.a = var3 << 8;
      this.b = var4 << 8;
      this.e = d.aJ == 0 ? 1 : 2;
      this.f = var1;
      this.a = a(var2);
      this.a = new int[4];
      switch (this.f) {
         case 5:
            this.h = var5[0];
            this.b = new int[var5.length - 1];

            for (int var11 = 1; var11 < var5.length; var11++) {
               this.b[var11 - 1] = var5[var11];
            }

            this.p = -1;
            if (this.b[4] < 0) {
               this.l = -this.b[4];
               this.b[4] = 0;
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
            this.b = new int[4];
            this.b[0] = var5[0];
            this.b[1] = var5[1];
            this.b[2] = var5[2];
            this.k = 0;
            this.l = -1;
            this.n = -1;
            this.o = (this.b[1] << 1) + this.k;
            this.p = -1;
            this.e = 1;
            break;
         case 10:
            this.b = new int[6];
            this.b[0] = var5[0];
            this.b[1] = 7;
            this.b[2] = 0;
            this.b[3] = var5[1] << 8;
            if ((var5[2] & 1) != 0) {
               this.g |= 4194304;
            }

            this.k = 0;
            this.l = 1;
            this.p = -1;
            break;
         case 11:
            this.a = a(var5[0]);
            boolean var10 = false;
            if (var5[1] < 0 && var5[2] < 0) {
               this.a(var5[3]);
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

            if (var10 && d.aJ == 0) {
               this.e = -1;
            } else if (d.aJ == 0) {
               this.e = 0;
            } else {
               this.e = 3;
            }

            this.g |= 32;
            break;
         case 12:
            this.k = 0;
            this.l = 0;
            if (var5 != null) {
               this.a(var5[0]);
               this.g = this.g | var5[1];
               this.e = var5[2];
            }
            break;
         case 15:
            this.b = new int[2];
            this.b[0] = var5[1];
            this.b[1] = var5[2];
            this.l = var5[0];
            if (this.l < 3) {
               this.k = 0;
               this.a(this.l);
            } else {
               this.k = 2;
               this.l -= 3;
               this.a(3);
            }

            this.e = 1;
            break;
         case 19:
            this.h = var5[0];
            this.p = -1;
            this.n = -1;
            this.o = var5[1];
            if (var5[2] == 0) {
               this.g = 545259520;
            }

            this.e = 1;
            break;
         case 196621:
            this.e = 1;
            this.m = 2;
            this.g = 1073741824;
            if (var5[0] == 1) {
               this.g |= 1;
            }

            this.b = new int[5];
            this.b[3] = this.b;
            this.b[1] = (var5[1] << 10) / 5;
            this.b[2] = (var5[2] << 10) / 5;
            this.k = 0;
            break;
         case 196622:
            this.e = 1;
            if (var5[0] != 0) {
               this.g = 1;
            }

            this.g |= 1073741824;
            break;
         case 262145:
            this.b = new int[15];
            this.e = 2;
            this.g = -1040187392;
            break;
         case 458754:
            this.e = 1;
            this.b = new int[18];
            this.b[3] = (var5[0] << 10) / 5;
            this.b[4] = (var5[1] << 10) / 5;
            this.b[5] = var5[2];
            this.b[6] = var5[3];
            this.b[7] = var5[4] >> 1;
            this.b[8] = 1 + var5[5] % 10;
            this.b[12] = var5[6];
            this.b[13] = var5[7];
            this.b[16] = var5[8] % 100;
            this.b[17] = var5[8] / 100;
            if (var5[5] > 10) {
               this.b[15] = 12800;
            } else {
               this.b[15] = 33280;
            }

            this.m = this.e();
            if (this.b[3] > this.b[4]) {
               int var6 = this.b[3];
               this.b[3] = this.b[4];
               this.b[4] = var6;
            }

            this.g = 33554432;
            if ((var5[4] & 1) != 0) {
               this.g |= 1;
            }

            if (this.b[7] == 0) {
               this.r();
               this.a(0);
               this.k = 1;
               this.l = 4;
            } else {
               for (int var9 = 0; var9 < d.au; var9++) {
                  c var7;
                  int var8;
                  if ((var7 = d.f[var9]).k == 0 && Math.abs(this.a - var7.a) < 8192 && this.b - var7.b < 51200 && (var8 = var7.a(this)) >= 0) {
                     var7.k = 1;
                     var7.a = this;
                     this.a = var7;
                     var7.b[1] = var8;
                     this.k = 11;
                     this.l = 0;
                     this.a(56);
                     this.a.g();
                  }
               }
            }

            this.b[11] = this.b;
            break;
         case 524304:
            this.b = new int[5];
            this.b[0] = this.a + (var5[0] << 10) / 5;
            this.b[1] = this.b + (var5[1] << 10) / 5;
            this.l = 0;
            this.b[2] = var5[2];
            this.b[3] = var5[3];
            this.b[4] = var5[4];
            if (this.b[4] == 2) {
               this.b[4] = 1;
               this.g |= 1048576;
            }
            break;
         case 524305:
            this.b = new int[6];
            this.b[0] = this.a + (var5[0] << 10) / 5;
            this.b[1] = this.b + (var5[1] << 10) / 5;
            this.l = 0;
            this.b[2] = (var5[2] << 2) / 5;
            this.b[3] = (var5[3] << 2) / 5;
            this.b[5] = var5[4];
            this.b[4] = var5[5];
            break;
         case 524306:
            this.b = new int[5];
            this.b[2] = this.a;
            this.b[3] = this.b;
            this.a = this.a + (var5[0] << 10) / 5;
            this.b = this.b + (var5[1] << 10) / 5;
            this.b[0] = this.a + (var5[2] << 10) / 5;
            this.b[1] = this.b + (var5[3] << 10) / 5;
            this.l = 0;
            if (var5[4] < 0) {
               this.a = null;
            } else {
               this.g |= 32;
               this.a(var5[4]);
            }

            this.b[4] = var5[5];
      }

      d.a(this);
   }

   private void b(int[] var1) {
      this.b = new int[9];
      this.h = var1[0];
      this.b[4] = var1[1];
      this.k = var1[2];
      this.b[0] = var1[3];
      this.b[2] = var1[4];
      this.b[5] = var1[5];
      this.b[6] = var1[6];
      this.b[7] = (var1[7] << 10) / 5;
      this.b[1] = this.a.a(4 * this.b[4] + 1);
      this.b[3] = this.a.a(4 * this.b[4] + 3);
      switch (this.k) {
         case 0:
            this.l = this.b[0];
            break;
         case 1:
            this.l = 0;
            break;
         case 2:
            this.l = this.b[2];
            break;
         case 3:
            this.l = 0;
      }

      this.g = 32;
      this.a(4 * this.b[4] + this.k);
   }

   public c(int var1, int var2, int var3, int var4, int var5) {
      this.a = var3 << 8;
      this.b = var4 << 8;
      this.e = var5;
      this.f = 20;
      this.a = a(var2);
      this.n = 0;
      this.o = 0;
      this.p = 0;
      this.g = 32;
   }

   public final void a(int var1) {
      if (var1 >= 0 && this.a.e != null && var1 < this.a.e.length) {
         if (var1 != this.n) {
            this.n = var1;
            this.o = 0;
            this.p = 0;
            this.c = 0;
            this.d = 0;
         }

         if ((this.g & 33554432) != 0) {
            this.a();
         }
      }
   }

   public final void a() {
      this.a = this.a - this.c;
      this.b = this.b - this.d;
      int var1 = (this.a.c[this.n] + this.o) * 5;
      this.c = (this.a.f[var1 + 2] << 10) / 5;
      if ((this.g & 1) != 0) {
         this.c = -this.c;
      }

      this.d = (this.a.f[var1 + 3] << 10) / 5;
      if ((this.g & 2) != 0) {
         this.d = -this.d;
      }

      this.a = this.a + this.c;
      this.b = this.b + this.d;
   }

   public final boolean a() {
      int var1;
      return this.o != this.a.a(this.n) - 1 ? false : (var1 = this.a.a(this.n, this.o)) == 0 || this.p == var1 - 1;
   }

   private void b(Graphics var1) {
      if (this.a != null) {
         int var2 = 0 + ((this.a >> 8) * 5 >> 2) + ((b.a >> 8) * 5 >> 2);
         int var3 = 29 + ((this.b >> 8) * 5 >> 2) + ((b.b >> 8) * 5 >> 2);
         if (this.p >= 0) {
            this.a.a(var1, this.n, this.o, var2, var3, this.g, 0, 0);
         } else if (this.n >= 0) {
            this.a.a(var1, this.n, var2, var3, this.g);
         } else if (this.o >= 0) {
            this.a.a(var1, this.o, var2, var3, this.g, 0, 0);
         }

         if (this.f == 458754 && (this.b[8] >= 4 && this.b[8] != 6 || d.h) && this.n != 98 && this.n != 97 && this.n != 88 && this.n != 89) {
            int[] var4 = this.a();
            int var5 = var2 - ((this.a >> 8) * 5 >> 2) + ((var4[0] + var4[2] >> 9) * 5 >> 2) - 16;
            int var6 = var3 - ((this.b >> 8) * 5 >> 2) + ((var4[1] >> 8) * 5 >> 2) - 16;
            var1.setColor(-16777216);
            var1.drawRect(var5 - 1, var6 - 1, 33, 4);
            if (this.m < this.e() / 3) {
               var1.setColor(-65536);
            } else if (this.m > 2 * this.e() / 3) {
               var1.setColor(-16711936);
            } else {
               var1.setColor(-256);
            }

            var1.fillRect(var5, var6, this.m * 32 / this.e(), 3);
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

   public final void b() {
      if (this.a != null) {
         if (this.p >= 0) {
            if ((this.g & 536870912) == 0) {
               int var1;
               if ((var1 = this.a.a(this.n, this.o)) != 0) {
                  this.p++;
                  if (var1 <= this.p) {
                     this.p = 0;
                     this.o++;
                     if (this.o >= this.a.a(this.n)) {
                        this.o = 0;
                        this.c = 0;
                        this.d = 0;
                     }

                     if ((this.g & 33554432) != 0) {
                        this.a();
                     }
                  }
               }
            }
         }
      }
   }

   public final int[] a() {
      if (this.a == null) {
         this.a = new int[4];
      }

      if (this.f == 10) {
         int var1 = this.b[0] * 2048;
         this.a[1] = this.b;
         this.a[3] = this.b + var1;
         if ((this.g & 4194304) == 0) {
            this.a[0] = this.a - var1 / 2 - 1;
            this.a[2] = this.a + var1 / 2 + 1;
         } else {
            this.a[0] = this.a - 2048;
            this.a[2] = this.a + 2048;
            this.a[3] = this.a[3] + 2048;
         }

         return this.a;
      } else {
         if ((this.f & 524288) != 0) {
            this.a[0] = this.a;
            this.a[1] = this.b;
            this.a[2] = this.b[0];
            this.a[3] = this.b[1];
         } else if (this.a != null) {
            if (this.p >= 0) {
               this.a.a(this.a, this.n, this.o, this.a, this.b, this.g, 0, 0);
            } else if (this.n >= 0) {
               this.a.a(this.a, this.n, this.a, this.b, this.g);
            } else if (this.o >= 0) {
               this.a.a(this.a, this.o, this.a, this.b, this.g, 0, 0);
            }

            if (this.p >= 0) {
               this.a.a(this.a, this.n, this.o, 0, 0, this.g, 0, 0);
            } else if (this.n >= 0) {
               this.a.a(this.a, this.n, 0, 0, this.g);
            } else if (this.o >= 0) {
               this.a.a(this.a, this.o, 0, 0, this.g, 0, 0);
            }

            this.a[0] = this.a[0] << 2;
            this.a[0] = this.a[0] / 5;
            this.a[0] = this.a[0] + this.a;
            this.a[1] = this.a[1] << 2;
            this.a[1] = this.a[1] / 5;
            this.a[1] = this.a[1] + this.b;
            this.a[2] = this.a[2] << 2;
            this.a[2] = this.a[2] / 5;
            this.a[2] = this.a[2] + this.a;
            this.a[3] = this.a[3] << 2;
            this.a[3] = this.a[3] / 5;
            this.a[3] = this.a[3] + this.b;
            if (this.f == 262145 || this.f == 458754) {
               this.a[1] = this.a[1] + 2048;
               this.a[3] = this.a[3] + 2048;
            }
         }

         return this.a;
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

   public final void c() {
      int[] var1 = this.a();
      if (this.f == 131079 || this.f == 6 || this.f == 131080) {
         if (this.b[7] > 0) {
            var1[2] += (this.b[6] - 1) * this.b[7];
         } else {
            var1[0] += (this.b[6] - 1) * this.b[7];
         }
      }

      var1[0] += b.a - 71936;
      var1[1] += b.b - 73216;
      var1[2] += b.a;
      var1[3] += b.b;
      this.i = 0;
      if (var1[0] < 0 && var1[2] >= 0 && var1[1] < 0 && var1[3] >= 0) {
         this.i = 15;
      } else {
         if (Math.abs(c.a - this.a) < 71936 && Math.abs(c.b - this.b) < 36608) {
            this.i |= 1;
         }
      }
   }

   public final boolean a(int var1) {
      return (this.i & var1) != 0;
   }

   public final void a(int var1, int var2, boolean var3) {
      this.m = 100;
      this.b[5] = 100;
      b = false;
      a = false;
      this.k = 1;
      this.l = 0;
      this.g = 33554432;
      if (var3) {
         this.g |= 1;
      }

      this.a(0);
      this.a = null;
      this.a = var1;
      this.b = var2 - 2048;
      this.b[0] = 0;
      this.r();
      this.b[1] = this.a;
      this.b[2] = this.b;
      this.b[3] = this.b;
   }

   public final boolean b(int var1) {
      switch (this.f) {
         case 262145:
            this.d(var1);
            break;
         case 458754:
            this.a(var1, false);
      }

      return true;
   }

   private boolean d(int var1) {
      if (this.k == 9) {
         return true;
      }

      if (this.n != 79 && this.n != 76 && this.n != 81) {
         this.m -= var1;
         d.a(-2);
         if (this.m <= 0) {
            this.k = 9;
         } else if ((this.g & 262144) == 0) {
            if ((this.g & 524288) == 0) {
               this.a(62);
            } else {
               this.a(88);
            }
         } else if ((this.g & 524288) == 0) {
            this.a(60);
         } else {
            this.a(61);
         }

         return true;
      } else {
         return true;
      }
   }

   public final void a(c var1) {
      if (var1.k != 4 && var1.n != 68 && var1.n != 90 && var1.n != 97) {
         this.l = 87;
         this.k = this.b[8];
         this.a(this.l);
         this.b[6] = -1;
         var1.a(86);
         d.a(-1);
         d.a(-2);
      }
   }

   public final void a(int var1, boolean var2) {
      if (this.m > 0) {
         d.a(-2);
         if (this.b[8] == 8) {
            if (var1 == 900) {
               this.m = 0;
               this.k = 5;
            } else {
               if (var1 == 1000) {
                  if (this.k != 14 && this.k != 4 && this.k != 12) {
                     int var3 = this.a;
                     this.a = 2 * c.a - this.a;
                     if (this.b(true)) {
                        this.g ^= 1;
                        d.a(-2);
                        int[] var4 = new int[]{3, 1073741824, 1};
                        new c(12, 14, var3 >> 8, (this.b >> 8) + 8, var4);
                        var4[0] = 2;
                        new c(12, 14, this.a >> 8, (this.b >> 8) + 8, var4);
                        return;
                     }

                     this.a = c.a;
                     return;
                  }

                  this.k = 5;
               }
            }
         } else {
            this.m -= var1;
            if (a) {
               this.a(88);
               this.k = 6;
               this.m = 0;
            } else {
               if (this.k != 6) {
                  if (this.m <= 0) {
                     if (this.a != null && this.a.f == 10) {
                        this.a.a = null;
                        this.a.k = 0;
                        this.a = null;
                        this.k = 7;
                        this.b[0] = this.b;
                        this.g |= -1073741824;
                        return;
                     }

                     this.k = 5;
                     this.g |= -1073741824;
                     return;
                  }

                  if (this.k == 11) {
                     this.a(61);
                     return;
                  }

                  if (c.n == 81) {
                     this.a(82);
                  } else {
                     if (!this.a(3, false)) {
                        var2 = false;
                     }

                     this.a(var2 ? 89 : 88);
                  }

                  this.o = 0;
                  this.p = 0;
               }
            }
         }
      }
   }

   private void m() {
      if (this.k != 0) {
         if (this.k != 7) {
            if ((this.g & 262144) == 0) {
               int var1 = this.a + 2048 >> 12;
               int var2 = this.b >> 12;
               if (h(a(var1, var2)) || h(a(var1 - 1, var2))) {
                  this.a = this.b[1];
                  this.b = this.b[2];
               }
            }
         }
      }
   }

   public final void d() {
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
            this.n();
            return;
         case 15:
            this.af();
         default:
            return;
         case 196621:
            this.k();
            return;
         case 196622:
            this.l();
            return;
         case 262145:
            this.m();
            this.p();
            this.m();
            this.b[1] = this.a;
            this.b[2] = this.b;
            return;
         case 458754:
            this.ai();
            this.ah();
            this.b[1] = this.a;
            this.b[2] = this.b;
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

   private void n() {
      switch (this.k) {
         case 0:
            if (this.a()) {
               this.k = 1;
               return;
            }
            break;
         case 1:
            d.b(this);
            return;
         case 2:
            this.k = 0;
      }
   }

   private void o() {
      if (a || this.b[5] >= 0 && b) {
         if (!a) {
            d.a(8);
            this.b[5] = this.b[5] - 0;
            b = false;
         }

         a = !a;
      }
   }

   private void p() {
      if (d.p) {
         if (this.a < 8192 - d.be) {
            this.a = 8192 - d.be;
         }

         if (this.a > 63744 - d.be) {
            this.a = 63744 - d.be;
         }

         if (this.b < 8192 - d.bf) {
            this.b = 8192 - d.bf;
         }

         if (this.b > 65024 - d.bf) {
            this.b = 65024 - d.bf;
         }
      }

      if (v > 0) {
         v--;
      }

      i();
      d.g = true;
      this.g |= -1073741824;
      if (a) {
         if (this.b[5] >= 2) {
            this.b[5] = this.b[5] - 2;
         } else {
            this.b[5] = 0;
         }

         if (this.b[5] <= 0) {
            this.o();
         }
      } else if (d.h % 2 == 0) {
         this.b[5]++;
         if (this.b[5] > 100) {
            this.b[5] = 100;
         }
      }

      if (this.n == 80) {
         if (!this.a()) {
            this.s();
            if (this.n != 80) {
               this.r();
            }

            return;
         }

         c.g ^= 1;
         if (this.m <= 0) {
            this.k = 9;
            this.a(36);
            this.o = 5;
         }
      }

      if (this.n != 62 && this.n != 88 && this.n != 60 && this.n != 61 || this.a()) {
         if (this.k != 9 && this.k != 7) {
            if (this.m <= 0 || (this.b >> 12) - 3 >= d.aw) {
               this.m = 0;
               this.a(36);
               this.k = 9;
            } else if (this.n != 79 && this.n != 76 && this.n != 81 && (d.bt & 524288) != 0 && (r & 32) != 0) {
               this.o();
            }
         }

         if (this.k != 9 && (this.g & 524288) != 0) {
            boolean var1 = true;
            if (this.k == 40 || (this.g & 131072) != 0) {
               var1 = false;
            }

            if (!this.b(var1)) {
               this.a = this.b[1];
               this.b = this.b[2];
            }

            this.D();
            if (this.n == 107) {
               this.a = this.a + 2048 >> 12 << 12;
            }
         } else {
            switch (this.k) {
               case 0:
                  if (this.a()) {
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
                  this.f();
            }
         }
      }
   }

   private void a(int var1, int var2) {
      this.a(var1);
      this.k = 0;
      this.l = var2;
   }

   private void q() {
      if ((this.g & 262144) == 0) {
         if ((this.g & 1048576) == 0) {
            int var1 = this.a + 2048 >> 12;
            int var2 = this.b >> 12;
            if (!g(a(var1, var2 + 1)) || !g(a(var1 - 1, var2 + 1))) {
               this.a = this.b[1];
               this.b = this.b[2];
            }
         }
      }
   }

   private void r() {
      if (458754 != this.f || this.n != 96 || this.o >= 18) {
         if (this.b[0] == 0) {
            int var1 = this.a + 2048 >> 12;
            int var2 = this.b >> 12;

            int var3;
            int var4;
            do {
               var3 = a(var1 - 1, var2);
               var4 = a(var1, var2);
            } while (!g(var3) && !g(var4) && ++var2 < d.aw - 1);

            do {
               var3 = a(var1 - 1, var2);
               var4 = a(var1, var2);
            } while ((g(var3) || g(var4)) && --var2 > 0);

            this.b = (var2 << 12) + 3840;
         }
      }
   }

   private void s() {
      if (!this.b(this.k != 40)) {
         this.a = this.b[1];
         this.b = this.b[2];
         if (this.k == 40) {
            this.l = 18;
            this.a(this.l);
         } else if ((this.g & 262144) == 0) {
            this.l = 107;
         } else {
            this.l = 56;
         }

         this.a(this.l);
         this.k = 27;
         this.b[6] = -1;
         this.b[7] = -1;
      }
   }

   private boolean d() {
      if ((this.g & 262144) == 0 && this.k != 45 && this.n != 103 && this.n != 79 && this.n != 77) {
         byte var1 = -1;
         if (this.e()) {
            if (d == null || d.k == 4 || d.k == 5 || this.b[13] != 1) {
               if (this.n == 8) {
                  var1 = 10;
               } else if (this.b[14] == 1 && this.a(5, false)) {
                  var1 = 68;
               } else if (this.b[0] == this.b || this.a(3, false)) {
                  var1 = 67;
               }
            }
         } else if (this.f()) {
            if (e == null || e.k == 4 || e.k == 5 || this.b[14] != 1) {
               if (this.n != 66 && this.n != 8) {
                  var1 = 66;
               } else {
                  var1 = 8;
               }
            }
         } else if (this.n == 8) {
            var1 = 10;
            this.a(107);
         }

         if (this.n == 8 && this.b[0] != this.b) {
            int var2;
            int var3 = (var2 = this.a + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
            int var4 = this.b >> 12;
            if (!g(a(var3, var4 + 1))) {
               var1 = 10;
               this.a(107);
               this.a = var2 << 12;
            }
         }

         if (var1 != -1) {
            this.s();
            if (this.n == 107 || this.a()) {
               if (var1 == 67) {
                  for (int var5 = 0; var5 < d.aq; var5++) {
                     c var6;
                     if ((var6 = d.c[var5]).f == 196621 && var6.a(4) && !this.a(var6) && Math.abs(this.a - var6.a) < 16384 && Math.abs(this.b - var6.b) < 12288
                        )
                      {
                        this.a(27, 74, 0, 4);
                        return true;
                     }
                  }
               }

               if (var1 == 67 && (this.n == var1 || this.k == 27)) {
                  var1 = 66;
                  this.g ^= 1;
               }

               if (this.b[0] != this.b) {
                  this.r();
               }

               this.l = var1;
               this.a(this.l);
            }

            q = -1;
            d = false;
            this.b[6] = -1;
            this.b[7] = -1;
            return true;
         } else {
            if (this.a() && (this.n == 66 || this.n == 67 || this.n == 68 || this.n == 8)) {
               this.r();
               this.l = 107;
               this.a(this.l);
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void d(int var1) {
      this.b[9] = 0;
      this.b[10] = 0;
      switch (var1) {
         case 69:
            this.b[10] = 10;
            break;
         case 70:
            this.b[10] = 14;
            break;
         case 71:
            this.b[10] = 14;
            break;
         case 72:
            this.b[10] = 28;
            break;
         case 73:
            this.b[9] = 10;
            break;
         case 74:
            this.b[9] = -4;
            break;
         case 75:
            this.b[10] = -6;
            break;
         case 76:
            this.b[10] = 1000;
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
            this.b[9] = -10;
            this.b[10] = -10;
            break;
         case 81:
            this.b[10] = 1;
            break;
         case 102:
            this.b[10] = 1;
            break;
         case 104:
            this.b[10] = -14;
      }

      if (this.b[13] != 1) {
         this.b[9] = 0;
      }

      if (this.b[14] != 1) {
         this.b[10] = 0;
      }
   }

   private boolean e(int var1) {
      return q >= 1 ? false : var1 != 77 && var1 != 73 && var1 != 78 && var1 != 79 && var1 != 102 && var1 != 75 && var1 != 81 && var1 != 104;
   }

   public final boolean a(c var1) {
      if ((this.g & 1) != 0) {
         if (var1.a < this.a) {
            return true;
         }
      } else if (var1.a > this.a) {
         return true;
      }

      return false;
   }

   public final void b(c var1) {
      if (!this.a(var1)) {
         this.g ^= 1;
      }
   }

   private void c(c var1) {
      if (var1.n != 92 && var1.n != 93 && var1.n != 94) {
         boolean var2 = false;
         if (this.e(this.n) && c(var1.b[12])) {
            var2 = true;
         }

         if ((s >= 5 || t >= 5) && d.A != 0) {
            var2 = true;
         }

         if (var2 && var1.a(this)) {
            this.a(var1);
         }
      }
   }

   private void t() {
      if (!a) {
         this.d(this.n);
         if (this.b[9] != 0) {
            this.c(d);
         }

         if (this.b[10] != 0) {
            this.c(e);
         }
      }
   }

   private void a(c var1, int var2, int var3, boolean var4) {
      if (var3 != 0) {
         if (var1 != null) {
            if (var1.k != 5 && var1.k != 10 && var1.k != 6) {
               if (var1.k != 14 || this.n != 70) {
                  if (var2 == 1) {
                     if (var1 != e || this.n != 81 && this.n != 102) {
                        boolean var5 = false;
                        if (var1.k == 11 && var3 < 0) {
                           var3 = -var3;
                           var4 = false;
                        }

                        if (var3 == 1000) {
                           this.b[5] = this.b[5] + (var1.m >> 1);
                           if (this.b[5] > 100) {
                              this.b[5] = 100;
                           }

                           var1.a(var3, var4);
                        } else if (var1.k != 4 && var1.n != 68 && var1.n != 90 && var1.n != 97) {
                           if (var3 < 0) {
                              var3 = -var3;
                              var1.k = 6;
                              this.g |= -1073741824;
                              if (this.n != 74 && this.n != 75 && (this.g & 262144) == 0) {
                                 var1.b(70);
                              } else {
                                 var1.b(21);
                              }

                              if (this.n == 59) {
                                 var1.b(35);
                              }

                              if (this.n == 75 || this.n == 74) {
                                 var1.b(this);
                              }
                           }

                           if (var3 > var1.m) {
                              var3 = var1.m;
                           }

                           this.b[5] = this.b[5] + (var3 >> 1);
                           if (this.b[5] > 100) {
                              this.b[5] = 100;
                           }

                           if (var1.b[8] == 5 && var1.k != 14 && this.n != 79) {
                              var3 = 0;
                           }

                           var1.a(var3, var4);
                        }

                        if (this.n == 72) {
                           var1.b(21);
                        }
                     } else {
                        var1.k = 14;
                        if (var1.m <= 0) {
                           var1.m = 1;
                        }

                        var1.b[10] = 70;
                     }
                  }
               }
            }
         }
      }
   }

   private void u() {
      this.b[9] = 0;
      this.b[10] = 0;
      boolean var1 = false;
      this.d(this.n);
      if (this.n == 71 || this.n == 104) {
         var1 = true;
      }

      this.a(d, this.b[13], this.b[9], var1);
      this.a(e, this.b[14], this.b[10], var1);
      if (this.b[13] == 1 && this.b[9] != 0 || this.b[14] == 1 && this.b[10] != 0) {
         switch (this.n) {
            case 78:
               d.b(88);
               return;
            case 81:
               d.b(87);
               break;
            case 102:
               d.b(90);
               return;
            case 104:
               d.b(94);
               return;
         }
      }
   }

   private void a(int var1, int var2, int var3, int var4) {
      if (!a || var2 == 69 || var2 == 72 || var2 == 74 || var2 == 75 || var2 == 66 || var2 == 67 || var2 == 68 || var2 == 14 || var2 == 71) {
         this.b[6] = var1;
         this.b[7] = var2;
         u = 0;
         if (var3 == -1) {
            q = -1;
            d = false;
         } else {
            q = var3 + 1;
            c[var3] = var4;
            c[q] = 0;
            d = var1 != this.b[8];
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

   private boolean e() {
      return (this.g & 1) == 0 ? (d.bs & 4112) != 0 : (d.bs & 8256) != 0;
   }

   private boolean f() {
      return (this.g & 1) != 0 ? (d.bs & 4112) != 0 : (d.bs & 8256) != 0;
   }

   private boolean g() {
      return (this.g & 1) == 0 ? (d.bt & 4112) != 0 : (d.bt & 8256) != 0;
   }

   private boolean h() {
      return (this.g & 1) != 0 ? (d.bt & 4112) != 0 : (d.bt & 8256) != 0;
   }

   private boolean i() {
      return (d.bt & 16416) != 0;
   }

   private boolean j() {
      return (this.g & 1) != 0 ? (d.bt & 2) != 0 : (d.bt & 8) != 0;
   }

   private boolean k() {
      return (this.g & 1) != 0 ? (d.bt & 8) != 0 : (d.bt & 2) != 0;
   }

   private boolean l() {
      if (this.n == 77) {
         return false;
      } else if (this.n == 104) {
         return d.h - w < 10;
      } else if (this.b[6] == 66) {
         return true;
      } else if (this.b[6] != -1) {
         return false;
      } else {
         return this.n != 107 && this.n != 65 ? this.o + 5 >= this.a.a(this.n) : true;
      }
   }

   private void v() {
      switch (this.k) {
         case 27:
            if (this.i()) {
               this.a(28, 69, 0, 5);
            }
            break;
         case 28:
            if (this.i()) {
               this.a(29, 71, 1, 5);
            }
      }

      if (this.j() && this.b[14] == 3) {
         this.e();
         this.d();
      } else {
         if (this.k() && this.b[13] == 3) {
            this.g ^= 1;
            this.e();
            this.d();
         }
      }
   }

   private boolean m() {
      this.y();
      if (e != null && e.b[8] != 8 && e.k == 4 && e.n != 90 && this.b[14] != 3 && this.i()) {
         this.l = 76;
         this.k = 45;
         e.b[10] = 30;
         this.b[6] = -1;
         this.b[7] = -1;
         return true;
      } else if (d != null && d.b[8] != 8 && this.b[14] != 1 && d.k == 4 && d.n != 90 && this.b[13] != 3 && this.i()) {
         this.b[13] = this.b[14];
         this.b[14] = 1;
         c var1 = d;
         d = e;
         e = var1;
         e.b[10] = 30;
         this.g ^= 1;
         this.l = 76;
         this.k = 45;
         return true;
      } else {
         return false;
      }
   }

   private int a(int var1, int var2, int var3) {
      return (r & var3) == 0 ? var2 : var1;
   }

   private void w() {
      if (e != null && this.b[14] == 1 && e.k == 14) {
         if ((r & 16) != 0 && this.i()) {
            this.a(31, 103, 0, 5);
            d.b(91);
            return;
         }

         if (this.f()) {
            this.a(31, 75, 0, 6);
            return;
         }
      }

      if (e == null || e.n != 74) {
         if (u > 0 && (c[0] == 10 || c[0] == 9)) {
            if ((r & 256) != 0 && this.i()) {
               this.a(31, 103, 1, 5);
               d.b(95);
               return;
            }

            if (this.f()) {
               this.a(31, 75, 1, 6);
               return;
            }
         }

         if ((this.i() || this.f()) && !e.a(this)) {
            this.a(31, 75, 0, 5);
         } else {
            if (d != null && this.b[13] == 1) {
               if (this.g()) {
                  this.a(31, 74, 0, 4);
                  return;
               }

               if (this.k()) {
                  this.a(32, 277, 0, 9);
               }
            }

            if (e.n != 92 && e.n != 93 && e.n != 94 && this.k != 38 && this.k != 39) {
               switch (this.k) {
                  case 32:
                     if (this.i()) {
                        this.a(this.a(33, 31, 4), 72, 1, 5);
                        return;
                     }

                     if (this.h()) {
                        this.a(31, 71, 1, 6);
                        return;
                     }
                     break;
                  case 33:
                     if (this.i()) {
                        this.a(31, 79, 2, 5);
                        return;
                     }
                     break;
                  case 34:
                     if (this.i()) {
                        this.a(this.a(37, 31, 8), 72, 1, 5);
                        return;
                     }

                     if (this.h()) {
                        this.a(31, 70, 1, 6);
                        return;
                     }
                  case 35:
                  case 36:
                  default:
                     break;
                  case 37:
                     if (this.h()) {
                        this.a(31, 102, 2, 6);
                        return;
                     }
               }

               if (this.i()) {
                  this.a(32, 69, 0, 5);
               } else if (this.f()) {
                  this.a(34, 71, 0, 6);
               } else {
                  if (this.j()) {
                     this.a(32, 77, 0, 10);
                  }
               }
            } else {
               switch (this.k) {
                  case 31:
                     if (this.i()) {
                        this.a(38, 70, 0, 5);
                        return;
                     }

                     if (this.h()) {
                        this.a(39, 71, 0, 6);
                     }

                     return;
                  case 38:
                     if (this.h()) {
                        this.a(31, 75, 1, 6);
                     }

                     return;
                  case 39:
                     if (this.i()) {
                        this.a(31, 81, 1, 5);
                     }

                     return;
               }
            }
         }
      }
   }

   private void x() {
      if (this.i()) {
         if (this.b[14] == 3) {
            this.a(31, 73, 0, 5);
         } else {
            this.a(41, 69, 0, 5);
         }
      } else if (this.g()) {
         this.a(41, 74, 0, 4);
      } else if (this.f()) {
         this.a(41, 66, 0, 6);
      } else {
         if (this.k()) {
            this.a(31, 277, 0, 9);
         }
      }
   }

   private void y() {
      this.b[13] = 3;
      this.b[14] = 3;
      if (d != null) {
         int var1 = d.a >> 12;
         int var2 = this.a >> 12;
         int var3 = this.b >> 12;
         if (var1 > var2) {
            int var4 = var1;
            var1 = var2;
            var2 = var4;
         }

         for (int var10 = var1; var10 < var2; var10++) {
            if (a(var10, var3 + 1) != 8) {
               d = null;
            }
         }
      }

      if (d != null) {
         int var5;
         if ((var5 = Math.abs(d.a - c.a) >> 8) < 50) {
            this.b[13] = 1;
         } else if (var5 < 90) {
            this.b[13] = 2;
         }
      }

      if (e != null) {
         int var6 = e.a >> 12;
         int var8 = this.a >> 12;
         int var9 = this.b >> 12;
         if (var6 > var8) {
            int var11 = var6;
            var6 = var8;
            var8 = var11;
         }

         for (int var12 = var6; var12 < var8; var12++) {
            if (a(var12, var9 + 1) != 8) {
               e = null;
            }
         }
      }

      if (e != null) {
         int var7;
         if ((var7 = Math.abs(e.a - c.a) >> 8) < 50) {
            this.b[14] = 1;
            return;
         }

         if (var7 < 90) {
            this.b[14] = 2;
         }
      }
   }

   private void z() {
      if (d != null && d.k == 4) {
         this.b[13] = 3;
      }

      if (e != null && e.k == 4) {
         this.b[14] = 3;
      }

      if (this.b[11] != this.b[13] || this.b[12] != this.b[14]) {
         this.b[6] = -1;
         this.b[7] = -1;
      }

      this.b[11] = this.b[13];
      this.b[12] = this.b[14];
      switch (this.b[13]) {
         case 1:
            switch (this.b[14]) {
               case 1:
                  this.b[8] = 31;
                  break;
               case 2:
               case 3:
                  this.b[8] = 41;
            }

            return;
         case 2:
            switch (this.b[14]) {
               case 1:
                  this.b[8] = 31;
                  break;
               case 2:
               case 3:
                  this.b[8] = 27;
            }

            return;
         case 3:
            switch (this.b[14]) {
               case 1:
                  this.b[8] = 31;
                  return;
               case 2:
               case 3:
                  this.b[8] = 27;
            }
      }
   }

   private boolean n() {
      if (this.n == 107) {
         return true;
      }

      if (this.a()) {
         this.r();
         if (this.n == 65 || this.n == 67 || this.n == 66 || this.n == 77) {
            return true;
         }

         this.a(65);
      }

      return false;
   }

   private void A() {
      if (this.k == 46) {
         this.l = 86;
         this.a(this.l);
         this.b[6] = -1;
         this.b[7] = -1;
         if (this.a()) {
            this.k = 27;
            this.a(85);
            w = d.h;
         }
      } else {
         if (this.k != 45 && this.n != 103 && this.n != 79 && this.n != 77) {
            this.m();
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
            this.s();
         }

         if (this.k == 45 && e != null && e.k == 4) {
            if (Math.abs(this.a - e.a) > 12800) {
               this.a(66);
            } else if (Math.abs(this.a - e.a) < 4096) {
               this.a(67);
            } else {
               this.a(76);
               if (this.a()) {
                  this.l = 107;
                  this.k = 31;
                  this.b[6] = -1;
                  this.a(this.l);
                  this.b[5] = this.b[5] + 10;
                  if (this.b[5] > 100) {
                     this.b[5] = 100;
                  }

                  e.k = 10;
               }
            }
         } else if (this.n == 85 && (d.bs & 1028) != 0) {
            this.b[6] = -1;
            this.l = 85;
            this.a(this.l);
            s = 0;
            t = 0;
         } else if (this.n() && (d.bt & 1028) != 0) {
            this.b[6] = -1;
            this.l = 85;
            this.a(this.l);
            s = 0;
            t = 0;
         } else if (this.l == 67 && this.b[13] != 3 && this.b[14] != 1) {
            this.g ^= 1;
            this.b[6] = -1;
            this.l = 107;
            this.a(this.l);
         } else {
            this.z();
            if (this.p == 0) {
               if (this.n == 76) {
                  if (this.o == 0) {
                     this.u();
                  }
               } else if (this.n == 78) {
                  if (this.o == 4) {
                     if (d != null) {
                        d.b(this);
                     }

                     if (e != null) {
                        e.b(this);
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

            if (this.n()) {
               if (this.b[6] == -1) {
                  this.l = 107;
                  if (u > 0) {
                     u--;
                  } else {
                     this.k = this.b[8];
                     if (this.b[13] != 1 && this.b[14] != 1) {
                        q = -1;
                        d = false;
                     } else {
                        q = 0;
                        d = true;
                     }

                     u = 5;
                  }
               } else {
                  this.k = this.b[6];
                  this.l = this.b[7];
                  u = 5;
                  if (this.l == 103) {
                     if (e.b[8] == 8) {
                        e.k = 2;
                        e.l = 0;
                        e.b[10] = 1;
                        e.g &= 1073741823;
                        this.a(e);
                     } else {
                        d.e = 2;
                        d.c = e;
                        if (d.am != 2) {
                           d.am = 1;
                        }

                        e.k = 16;
                        e.b[10] = 3;
                        int var2 = e.a;
                        if ((this.g & 1) != 0) {
                           this.a = e.a + 8192;
                           e.g &= -2;
                        } else {
                           this.a = e.a - 8192;
                           e.g |= 1;
                        }

                        if (!e.b(true)) {
                           if (this.a < e.a) {
                              this.a = var2 + 8192;
                           } else {
                              this.a = var2 - 8192;
                           }

                           e.a = var2;
                        }
                     }
                  }

                  if (this.l == 79) {
                     d.e = 2;
                     d.c = e;
                     if (d.am != 2) {
                        d.am = 1;
                     }

                     e.k = 12;
                     if (e.b[8] != 8) {
                        e.m = 0;
                     }

                     int var3 = e.a;
                     if ((this.g & 1) != 0) {
                        e.a = this.a - 14336;
                        e.g |= 1;
                     } else {
                        e.a = this.a + 14336;
                        e.g &= -2;
                     }

                     if (!e.b(true)) {
                        if (this.a < e.a) {
                           this.a = var3 - 14336;
                        } else {
                           this.a = var3 + 14336;
                        }

                        e.a = var3;
                     }
                  }

                  this.b[6] = -1;
                  this.b[7] = -1;
               }

               if (this.n == 77) {
                  this.g ^= 1;
                  this.l = 107;
                  this.y();
                  this.z();
                  u = 5;
                  if (d != null && !d.a(this) && d.k != 14 && d.b[8] != 1 && d.b[8] != 2 && d.b[8] != 6) {
                     u = 0;
                     q = -1;
                     d = false;
                     d.k = 3;
                     d.l = 12;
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

               this.a(this.l);
               if (this.l == 79) {
                  d.b(89);
               }
            }

            if (this.l()) {
               if (d && q >= 0) {
                  c[q] = 1;
               }

               if (d.h - w < 10 && this.i() && (r & 128) != 0) {
                  this.a(this.k, 104, 0, 5);
                  w = 0;
               } else {
                  switch (this.b[8]) {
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
      if (this.a()) {
         int var1 = this.n;
         if (this.n == 59 || var1 == 55 || var1 == 61) {
            this.a(56);
         }
      }

      if (this.i()) {
         this.a(59);
      }
   }

   private void C() {
      if (this.b(true)) {
         this.y();
         this.g &= -131073;
         this.g |= 524288;
         q = -1;
         this.k = 27;
         if (this.b[14] == 1 && !e.a(this)) {
            this.l = 63;
         } else {
            this.l = 69;
         }

         this.b[7] = this.l;
         this.b[6] = -1;
         this.b[11] = -1;
         this.b[12] = -1;
         this.a(this.l);
      }
   }

   public final void e() {
      this.g &= -524289;
      q = -1;
      d = false;
      c[0] = 0;
      c[1] = 0;
      c[2] = 0;
   }

   private void D() {
      if (c && this.a()) {
         c = false;
         j();
         if ((this.g & 524288) == 0) {
            return;
         }
      }

      if ((this.g & 262144) != 0 && (d.bt & 1) != 0) {
         this.e();
         this.a(47, 1);
      } else {
         if (this.n == 18) {
            if ((d.bt & 2304) != 0 && this.o()) {
               this.e();
               return;
            }

            if ((d.bt & 1) != 0) {
               this.e();
               this.g |= 131072;
               this.k = 1;
               this.a(17);
               return;
            }
         }

         if (this.n == 107 && (d.bt & 1) != 0) {
            this.e();
            this.a(63, 1);
         } else {
            int var1 = this.a + 2048 >> 12;
            int var2 = this.b >> 12;
            if (this.k == 47) {
               this.a(66);
               if (!this.a()) {
                  return;
               }

               this.k = 27;
               this.l = 107;
            }

            boolean var3 = false;
            if (this.n == 71 || this.n == 102 || this.n == 77) {
               var3 = true;
            }

            if (!var3 && (this.n != 77 || this.a()) && (!g(a(var1, var2 + 1)) || !g(a(var1 - 1, var2 + 1))) && (this.g & 262144) == 0 && this.b[0] != this.b) {
               if (this.a(true) && this.k == 2) {
                  this.k = 47;
                  q = -1;
               } else {
                  this.k = 1;
                  this.e();
               }
            } else {
               if (this.n == 73 && this.a()) {
                  this.g ^= 1;
               }

               this.y();
               if (this.n == 107 && (d.bt & 2304) != 0 && this.k != 40 && (this.g & 262144) == 0) {
                  this.a(107);
                  this.a(40, 14, 0, 8);
               }

               if (this.k == 40) {
                  if (u <= 0) {
                     q = -1;
                     d = false;
                  } else {
                     u--;
                  }

                  if (this.a()) {
                     switch (this.l) {
                        case 14:
                           this.l = 18;
                           break;
                        case 16:
                           this.k = this.b[8];
                           this.l = 16;
                           this.b[6] = -1;
                           this.b[7] = -1;
                           break;
                        default:
                           this.l = 18;
                     }

                     if (this.e()) {
                        this.l = 20;
                        this.g ^= 1;
                     } else if (this.f()) {
                        this.l = 22;
                     } else if ((d.bt & 1028) != 0) {
                        if (this.b(true)) {
                           this.l = 16;
                        }
                     } else if (this.i() && this.b(true)) {
                        this.k = this.b[8];
                        if (u > 0 && c[0] == 8 && (r & 2) != 0) {
                           this.a(-1, -1, 1, 5);
                           this.l = 78;
                        } else {
                           this.l = 16;
                        }

                        this.b[6] = -1;
                        this.b[7] = -1;
                     }
                  }

                  if (this.f() && this.n == 22 && this.o >= 1) {
                     this.l = 23;
                  }

                  this.a(this.l);
               }

               if (this.k != 40 && !this.d()) {
                  if ((this.g & 262144) != 0) {
                     this.B();
                  } else {
                     this.A();
                  }
               }

               this.s();
               if (var3) {
                  this.q();
               }
            }
         }
      }
   }

   private void E() {
      if ((this.g & 262144) == 0) {
         this.a = this.a + 2048 & -4096;
         if (!this.a(true)) {
            boolean var1 = (d.bt & 16417) != 0;
            boolean var2 = (d.bt & 1028) != 0;
            boolean var3 = (d.bt & 2304) != 0;
            boolean var4 = (d.bs & 4112) != 0;
            boolean var5 = (d.bs & 8256) != 0;
            boolean var6 = a(d.bt, this.g);
            boolean var7 = a(d.bt, this.g ^ 1);
            this.a = null;
            if ((this.g & 131072) == 0 && !this.b(true)) {
               this.g |= 131072;
            }

            if ((this.g & 131072) == 0) {
               if ((d == null || !d.a(4)) && (e == null || !e.a(4))) {
                  this.a(0);
               } else {
                  this.a(2);
               }

               if (var1) {
                  this.C();
                  return;
               }

               if (var6) {
                  this.d();
                  return;
               }

               if (var7) {
                  this.g ^= 1;
                  this.d();
                  return;
               }

               if (var3) {
                  this.g |= 131072;
                  this.a(13, 1);
                  return;
               }

               if (var5) {
                  if ((this.g & 1) != 0) {
                     this.g &= -2;
                     this.a(3, 1);
                     return;
                  }

                  this.k = 2;
                  this.l = 0;
                  return;
               }

               if (var4) {
                  if ((this.g & 1) == 0) {
                     this.g |= 1;
                     this.a(3, 1);
                     return;
                  }

                  this.k = 2;
                  this.l = 0;
                  return;
               }
            } else {
               this.a(17);
               if (var1) {
                  this.C();
                  return;
               }

               if (var2) {
                  if (this.b(true)) {
                     this.g &= -131073;
                     this.a(15, 1);
                     return;
                  }
               } else if (var6) {
                  if (this.b(true)) {
                     this.g &= -131073;
                     this.d();
                     return;
                  }
               } else if (var7) {
                  if (this.b(true)) {
                     this.g ^= 1;
                     this.g &= -131073;
                     this.d();
                     return;
                  }
               } else {
                  if (var3) {
                     this.o();
                     return;
                  }

                  if (var5) {
                     if ((this.g & 1) != 0) {
                        this.g &= -2;
                        this.a(19, 1);
                        return;
                     }

                     this.k = 4;
                     return;
                  }

                  if (var4) {
                     if ((this.g & 1) == 0) {
                        this.g |= 1;
                        this.a(19, 1);
                        return;
                     }

                     this.k = 4;
                  }
               }
            }
         }
      }
   }

   private boolean o() {
      if (this.b[0] != 0) {
         return false;
      } else {
         int var1 = this.a + 2048 >> 12;
         int var4 = this.b >> 12;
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
      if (!h(a(var2, var4 + 1))) {
         return false;
      }

      for (int var5 = -1; var5 <= 4; var5++) {
         if (h(a(var3, var4 + var5))) {
            return false;
         }
      }

      this.a = var1 << 12;
      this.a(45, 10);
      this.g &= -131073;
      return true;
   }

   private int c(int var1) {
      this.a(37 + var1 - 1, 1);
      return var1;
   }

   private int d(int var1) {
      this.a(40 + var1 - 4, 10);
      this.g &= -131073;
      return var1;
   }

   private int c() {
      int var1;
      int var2 = (var1 = this.a + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var3 = this.b >> 12;
      int var4 = 0;

      for (int var5 = 0; var5 < 3; var5++) {
         if (h(a(var2, var3 - var5))) {
            var4 |= 1 << var5;
         }
      }

      if (var4 == 0) {
         return 0;
      }

      this.a = var1 << 12;
      if (this.b != this.b[3]) {
         this.k = 1;
      } else {
         this.a(11, 1);
      }

      return 6;
   }

   private void F() {
      if ((d.bt & 16417) != 0) {
         this.C();
      } else {
         this.a(5);
         if (this.c() == 0) {
            if (!this.a(this.a())) {
               if (this.f()) {
                  if (this.o >= 2) {
                     this.k = 3;
                     this.l = 0;
                     this.G();
                     return;
                  }
               } else if (this.a()) {
                  this.k = 1;
               }
            }
         }
      }
   }

   private void G() {
      if ((d.bt & 16417) != 0) {
         this.C();
      } else {
         this.a(7);
         if (this.c() == 0) {
            if (!this.a(this.a())) {
               if (a(d.bt, this.g) && (this.g & 1048576) == 0) {
                  this.k = 8;
                  this.l = 0;
               } else {
                  int var2 = this.a + 2048 >> 12;
                  if (this.b[0] == 0) {
                     int var3 = var2 + ((this.g & 1) == 0 ? 1 : -2);
                     int var4 = this.b >> 12;
                     if (!g(a(var3, var4 + 1))) {
                        this.a = var2 << 12;
                        this.a(9, 1);
                        return;
                     }
                  }

                  if (!this.f()) {
                     this.a = var2 << 12;
                     this.a(9, 1);
                  }
               }
            }
         }
      }
   }

   private boolean p() {
      int var1;
      int var2 = (var1 = this.a + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var3 = this.b >> 12;
      if (!h(a(var2, var3)) && !h(a(var2, var3 - 1))) {
         return false;
      }

      this.a = var1 << 12;
      this.a(24, 1);
      return true;
   }

   private void H() {
      this.a(21);
      if (!this.p()) {
         if (!this.a(this.a())) {
            if (this.f()) {
               if (this.o >= 1) {
                  this.k = 5;
                  return;
               }
            } else if (this.a()) {
               this.k = 1;
            }
         }
      }
   }

   private void I() {
      this.a(23);
      if (!this.p()) {
         if (!this.a(this.a())) {
            if (this.a()) {
               this.k = 1;
            }
         }
      }
   }

   private boolean a(boolean var1) {
      this.b[3] = this.b;
      if (this.b[0] != 0) {
         return false;
      }

      int var2 = this.a + 2048 >> 12;
      int var3;
      if ((var3 = this.b >> 12) - 3 >= d.aw) {
         return false;
      }

      boolean var4 = g(a(var2, var3 + 1));
      boolean var5 = g(a(var2 - 1, var3 + 1));
      if (var4 && var5) {
         this.b = (var3 << 12) + 3840;
         return false;
      }

      if (!var4 && !var5) {
         this.b[4] = 0;
         this.k = 7;
         this.g &= -131073;
         this.L();
         return true;
      }

      if (!var1) {
         return false;
      }

      if (var5 == ((this.g & 1) != 0)) {
         this.a = var2 << 12;
         this.b = (var3 << 12) + 3840;
         this.k = 2;
         this.l = 0;
      } else {
         this.a = var2 << 12;
         this.b = (var3 << 12) + 3840;
         this.k = 6;
         this.l = 0;
         this.J();
      }

      return true;
   }

   private void J() {
      this.a(30);
      if (this.a()) {
         this.b[3] = this.b;
         this.b[4] = 0;
         this.k = 7;
         this.g &= -131073;
      }
   }

   private void K() {
      int var1;
      if ((var1 = this.b - this.b[3] >> 12) > 5) {
         d.a(-1);
      }

      if (var1 <= 10 && this.m != 0) {
         if (var1 > 5) {
            if (this.b((var1 - 5) * 16)) {
               b(0, (this.a >> 8) - 8, (this.a >> 8) + 8, (this.b >> 8) + 8 + 2);
               this.a(35, 1);
               return;
            }
         } else {
            if (var1 > 1) {
               b(1, (this.a >> 8) - 8, (this.a >> 8) + 8, (this.b >> 8) + 8 + 2);
               this.a(35, 1);
               d.a(-2);
               return;
            }

            if (!this.b(true)) {
               this.g |= 131072;
               this.k = 1;
               return;
            }

            this.a(34, 1);
         }
      } else {
         b(0, (this.a >> 8) - 12, (this.a >> 8) + 12, (this.b >> 8) + 8 + 2);
         this.m = 0;
         this.a(36);
         this.k = 9;
      }
   }

   private static void b(int var0, int var1, int var2, int var3) {
      int[] var4 = new int[]{var0, 1073741824, 2};
      new c(12, 14, var1, var3, var4);
      var4[1] |= 1;
      new c(12, 14, var2, var3, var4);
   }

   private void L() {
      if (this.b[0] != 0) {
         this.K();
      } else {
         if (this.n != 36) {
            this.a(32);
         }

         int var1 = this.b[4];
         this.b += var1 + 256;
         if ((var1 = var1 + 512) > 3072) {
            var1 = 3072;
         }

         this.b[4] = var1;
         int var2 = this.a + 2048 >> 12;
         int var3;
         if ((var3 = this.b >> 12) - 3 >= d.aw) {
            this.m = 0;
            this.a(36);
            this.k = 9;
         } else {
            boolean var4 = g(a(var2 - 1, var3));
            boolean var5 = g(a(var2, var3));
            if (var4 && var5) {
               this.r();
               this.K();
            } else if (this.m > 0 || !var4 && !var5) {
               if (var4) {
                  this.a = ++var2 << 12;
               }

               if (var5) {
                  this.a = --var2 << 12;
               }

               if (this.b - this.b[3] <= 36864) {
                  short var6 = 999;
                  if ((this.g & 1) != 0) {
                     if (b(var2 - 1, var2 - 0, var3 - 2, var3 - 3)) {
                        var6 = 1;
                     } else if (b(var2 - 2, var2 - 1, var3 - 2, var3 - 3)) {
                        var6 = 0;
                     } else if (b(var2 - 3, var2 - 2, var3 - 2, var3 - 3)) {
                        var6 = -1;
                     }
                  } else if (b(var2 + 0, var2 - 1, var3 - 2, var3 - 3)) {
                     var6 = -1;
                  } else if (b(var2 + 1, var2 + 0, var3 - 2, var3 - 3)) {
                     var6 = 0;
                  } else if (b(var2 + 2, var2 + 1, var3 - 2, var3 - 3)) {
                     var6 = 1;
                  }

                  if (var6 != 999) {
                     this.a = var2 + var6 << 12;
                     this.b = (var3 + 1 << 12) + 3840;
                     this.g &= -131073;
                     this.k = 10;
                     this.a(42);
                  }
               }
            } else {
               this.k = 9;
               this.r();
            }
         }
      }
   }

   private int d() {
      int var1;
      int var2 = (var1 = this.a + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var3 = var1 + ((this.g & 1) == 0 ? 0 : -1);
      int var4 = var1 + ((this.g & 1) == 0 ? -1 : 0);
      int var5 = this.b >> 12;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;

      for (int var9 = 0; var9 < 6; var9++) {
         if (h(a(var2, var5 - var9))) {
            var6 |= 1 << var9;
         }

         if (h(a(var3, var5 - var9))) {
            var7 |= 1 << var9;
         }

         if (h(a(var4, var5 - var9))) {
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

            this.a(11, 1);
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

      this.a = var1 << 12;
      this.b = (var5 << 12) + 3840;
      return var10 < 4 ? this.c(var10) : this.d(var10);
   }

   private void e(int var1) {
      this.a(var1);
      this.m();
      int var2;
      int var3 = (var2 = this.a + 2048 >> 12) + ((this.g & 1) == 0 ? 1 : -2);
      int var4 = this.b >> 12;
      short var5 = 999;
      byte var6 = 2;
      if ((this.g & 1) != 0) {
         if (b(var2, var2 + 1, var4 - 2, var4 - 3)) {
            var5 = 2;
         } else if (b(var2 - 1, var2, var4 - 2, var4 - 3)) {
            var5 = 1;
         } else if (b(var2 - 2, var2 - 1, var4 - 2, var4 - 3)) {
            var5 = 0;
         } else if (var1 == 27 || var1 == 26) {
            if (b(var2, var2 + 1, var4 - 3, var4 - 4)) {
               var5 = 2;
               var6 = 1;
            } else if (b(var2 - 1, var2, var4 - 3, var4 - 4)) {
               var5 = 1;
               var6 = 1;
            } else if (b(var2 - 2, var2 - 1, var4 - 3, var4 - 4)) {
               var5 = 0;
               var6 = 1;
            } else if (a(var2, var2 + 1, var4 - 1, var4 - 2)) {
               var5 = 2;
               var6 = 0;
            } else if (a(var2 - 1, var2, var4 - 1, var4 - 2)) {
               var5 = 1;
               var6 = 0;
            } else if (a(var2 - 2, var2 - 1, var4 - 1, var4 - 2)) {
               var5 = 0;
               var6 = 0;
            }
         }
      } else if (b(var2 - 1, var2 - 2, var4 - 2, var4 - 3)) {
         var5 = -2;
      } else if (b(var2, var2 - 1, var4 - 2, var4 - 3)) {
         var5 = -1;
      } else if (b(var2 + 1, var2, var4 - 2, var4 - 3)) {
         var5 = 0;
      } else if (var1 == 27 || var1 == 26) {
         if (b(var2 - 1, var2 - 2, var4 - 3, var4 - 4)) {
            var5 = -2;
            var6 = 1;
         } else if (b(var2, var2 - 1, var4 - 3, var4 - 4)) {
            var5 = -1;
            var6 = 1;
         } else if (b(var2 + 1, var2, var4 - 3, var4 - 4)) {
            var5 = 0;
            var6 = 1;
         } else if (a(var2 - 1, var2 - 2, var4 - 1, var4 - 2)) {
            var5 = -2;
            var6 = 0;
         } else if (a(var2, var2 - 1, var4 - 1, var4 - 2)) {
            var5 = -1;
            var6 = 0;
         } else if (a(var2 + 1, var2, var4 - 1, var4 - 2)) {
            var5 = 0;
            var6 = 0;
         }
      }

      if (var5 != 999) {
         this.a = var2 + var5 << 12;
         this.b = (var4 + var6 << 12) - 256;
         this.g &= -131073;
         if (var6 == 0) {
            this.c(1);
         } else {
            this.k = 10;
            this.a(42);
         }
      } else {
         boolean var7 = h(a(var3, var4));
         boolean var8 = h(a(var3, var4 - 1));
         if (!var7 && !var8) {
            var7 = g(a(var2, var4));
            var8 = g(a(var2 - 1, var4));
            if (!var7 && !var8) {
               if (var1 != 28 && var1 != 109) {
                  if (this.a()) {
                     if (this.q()) {
                        this.l = 5;
                        return;
                     }

                     this.l = 2;
                  }
               } else {
                  if (this.a()) {
                     this.k = 1;
                     return;
                  }

                  if (this.q()) {
                     this.l = 5;
                     this.N();
                     return;
                  }
               }
            } else {
               this.a = var2 << 12;
               this.b = (var4 << 12) - 256;
               this.a(34, 1);
            }
         } else {
            this.a = var2 << 12;
            this.k = 1;
         }
      }
   }

   private static boolean a(int var0, int var1) {
      return (var0 & 1028) != 0 || (var0 & 8) != 0 && (var1 & 1) == 0 || (var0 & 2) != 0 && (var1 & 1) != 0;
   }

   private boolean q() {
      return a(d.bs, this.g) && this.b[5] >= 10 && 6 == a(this.a >> 12, this.b >> 12);
   }

   private void M() {
      int var1 = this.a + 2048 >> 12;
      int var2 = this.b >> 12;
      if (h(a(var1, var2 - 2)) && !h(a(var1, var2 - 1)) || h(a(var1 - 1, var2 - 2)) && !h(a(var1 - 1, var2 - 1))) {
         this.b = (var2 + 1 << 12) - 256;
      }
   }

   private void N() {
      switch (this.l) {
         case 0:
            this.M();
            this.e(27);
            return;
         case 1:
            this.M();
            this.e(26);
            return;
         case 2:
            this.e(28);
            return;
         case 3:
         case 4:
         default:
            break;
         case 5:
            if (this.q()) {
               this.b[5] = this.b[5] - 10;
               this.e(46);
               return;
            }

            this.l = 7;
            this.N();
            return;
         case 6:
            this.a(83);
            if (this.a()) {
               this.a(84);
               this.l = 2;
               return;
            }
            break;
         case 7:
            this.e(109);
      }
   }

   private void O() {
      if ((this.g & 262144) != 0) {
         this.a.k = 0;
         this.k = 1;
         this.b[0] = 0;
         this.g &= -262145;
      }

      if (!this.a(false)) {
         this.a(36);
      }
   }

   private void P() {
      this.a += 8192;
      this.b -= 16384;
      if (!this.b(true)) {
         this.g |= 131072;
      }

      this.a -= 8192;
      this.b += 16384;
      this.a(44, 1);
   }

   private void Q() {
      this.a(42);
      this.a = this.a + 2048 & -4096;
      if ((d.bt & 1028) == 0 && !this.j() && !this.h()) {
         if ((d.bt & 2304) != 0) {
            for (int var1 = 0; var1 < d.au; var1++) {
               c var2;
               if ((var2 = d.f[var1]).k == 0 && this.a(var2) && Math.abs(this.a - var2.a) < 8192 && this.b - var2.b > 4096 && this.b - var2.b < 12288) {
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

   public final void f() {
      this.a(54);
      if (this.a()) {
         this.k = 1;

         for (int var1 = 0; var1 < d.au; var1++) {
            c var2;
            if ((var2 = d.f[var1]).k == 0 && Math.abs(this.a - var2.a) < 8192 && Math.abs(this.b - var2.b) < 16384) {
               if (this.b - var2.b <= 12288) {
                  var2.b[1] = 0;
               } else {
                  var2.b[1] = 2;
               }

               var2.k = 1;
               var2.a = this;
               this.a = var2;
               this.k = 1;
               this.a(47);
               this.a.g();
               this.g |= 262144;
            }
         }
      }
   }

   private void R() {
      if (this.k == 2 && this.a == null) {
         this.m--;
         if (this.m < 0) {
            d.b(this.l, 0);
            this.k = 1;
            return;
         }

         if (c(50)) {
            this.b[4] = 0;
         } else {
            this.b[4] = 1;
         }

         this.a = new c(458754, 0, this.a >> 8, (this.b >> 8) - 8, this.b);
         this.a.g |= -1073741824;
         this.a.h = -2;
         this.a.k = 1;
         this.a.l = 5;
         this.a.b[10] = 10;
         int[] var1 = new int[]{2, 1073741824, 1};
         new c(12, 14, this.a >> 8, this.b >> 8, var1);
      }
   }

   private void S() {
      int var1 = this.k;
      if (this.b[0] >= 0 && this.b[2] >= 0) {
         this.U();
      } else {
         this.T();
      }

      if (this.f == 131079 && this.k == 1 && this.o == 0) {
         d.a(9);
      }

      if (this.f == 6 && this.k == 3 && this.o == 0) {
         d.a(-2);
      }

      this.V();
      if (this.f == 131080 && this.k == 0 && var1 != 0) {
         d.a(-1);
         d.a(-2);
         d.e(8);
      }
   }

   private void T() {
      if (!a) {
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
               if (this.a()) {
                  this.k = 2;
                  this.l = this.b[2];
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
               if (this.a()) {
                  this.k = 0;
                  this.l = this.b[0];
               }
         }

         this.a((this.b[4] << 2) + this.k);
      }
   }

   private void U() {
      int var1;
      int var2;
      int var3;
      int var4 = (var3 = (var2 = (var1 = this.b[0]) + this.b[1]) + this.b[2]) + this.b[3];
      int var5 = (d.h + this.b[5]) % var4;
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

      this.a((this.b[4] << 2) + this.k);
      this.o = var6;
   }

   private void V() {
      switch (this.f) {
         case 6:
            if (this.k == 0) {
               int[] var5 = this.a();
               if (this.b[7] > 0) {
                  var5[2] += (this.b[6] - 1) * this.b[7];
               } else {
                  var5[0] += (this.b[6] - 1) * this.b[7];
               }

               this.b(var5, c);

               for (int var7 = 0; var7 < d.as; var7++) {
                  this.b(var5, d.e[var7]);
               }
            }
            break;
         case 131079:
            if (this.k == 0 || this.k == 1 && this.o <= this.b[1] >> 1 || this.k == 3 && this.o >= this.b[3] >> 1) {
               int[] var4 = this.a();
               if (this.b[7] > 0) {
                  var4[2] += (this.b[6] - 1) * this.b[7];
               } else {
                  var4[0] += (this.b[6] - 1) * this.b[7];
               }

               var4[0] -= 2048;
               var4[2] += 2048;
               int var6 = var4[1] + 2048 >> 12;
               if (g(a(var4[0] >> 12, var6))) {
                  var4[0] -= 6144;
               }

               if (g(a(var4[2] >> 12, var6))) {
                  var4[2] += 6144;
               }

               var4[1] = (var4[1] + 2048 & -2048) - 256;
               this.a(var4, c);

               for (int var3 = 0; var3 < d.as; var3++) {
                  this.a(var4, d.e[var3]);
               }
            }
            break;
         case 131080:
            int[] var1 = this.a();
            if (this.b[7] > 0) {
               var1[2] += (this.b[6] - 1) * this.b[7];
            } else {
               var1[0] += (this.b[6] - 1) * this.b[7];
            }

            var1[0] += 1024;
            var1[2] -= 1024;
            if (this.k == 0) {
               if (this.a == null) {
                  b(0, (this.a >> 8) - 8, (this.a >> 8) + 40, var1[3] >> 8);
                  this.a = c;
               }
            } else {
               this.a = null;
            }

            this.c(var1, c);

            for (int var2 = 0; var2 < d.as; var2++) {
               this.c(var1, d.e[var2]);
            }
      }
   }

   private void a(int[] var1, c var2) {
      if (var2 == c && var2.k == 10) {
         int[] var3 = var2.a();
         if (a(var1, var3)) {
            var2.P();
            return;
         }
      }

      if (var2.a >= var1[0] && var2.a <= var1[2] && var2.b >= var1[1] && var2.b <= var1[3]) {
         if (var2.b[2] > var1[1] + 3072) {
            return;
         }

         if (var2 == c && var2.k == 0) {
            return;
         }

         var2.b = var1[1];
         var2.b[0] = var2.b;
      }
   }

   private void b(int[] var1, c var2) {
      if (var2.m > 0) {
         int[] var3;
         (var3 = var2.a())[0] = var2.a - 3072;
         var3[2] = var2.a + 3072;
         var3[1] += 1024;
         if (var2.b + 2048 < var3[3]) {
            var3[3] = var2.b + 2048;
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
            if (var2 == c) {
               var2.b(d.h ? 900 : 40);
               return;
            }

            var2.b(900);
         }
      }
   }

   private void c(int[] var1, c var2) {
      if (var2.m > 0) {
         int[] var3;
         (var3 = var2.a())[0] = var2.a - 2048;
         var3[2] = var2.a + 2048;
         if (a(var1, var3)) {
            if (this.k == 3 && !a) {
               var2.b(1000);
               return;
            }

            int var4 = var1[0] + var1[2] >> 1;
            if (var2.b[1] > var2.a) {
               var4 = var1[0];
            }

            if (var2.b[1] < var2.a) {
               var4 = var1[2];
            }

            if (var2.a > var4) {
               if (var2.a < var1[2] + 4096) {
                  var2.a = var1[2] + 4096;
                  return;
               }
            } else if (var2.a > var1[0] - 4096) {
               var2.a = var1[0] - 4096;
            }
         }
      }
   }

   private void f(int var1) {
      byte var2 = 0;
      switch (var1) {
         case 0:
            if (this.b[0] == -2) {
               var2 = 2;
            } else if (this.b[2] == -2) {
               var2 = 1;
            } else if (this.k == 0 && this.b[0] == -1) {
               var2 = 2;
            } else if (this.k == 2 && this.b[2] == -1) {
               var2 = 1;
            }
            break;
         case 1:
            if (this.b[0] == -2) {
               var2 = 1;
            } else if (this.b[2] == -2) {
               var2 = 2;
            }
            break;
         case 2:
            this.b[8]++;
            if (this.b[8] == this.b[5]) {
               this.f(0);
            }
            break;
         case 3:
            this.b[8]--;
            if (this.b[8] == 0) {
               this.f(1);
            }
      }

      switch (var2) {
         case 1:
            switch (this.k) {
               case 1:
                  this.l = 0;
                  this.k = 3;
                  int var6 = this.o;
                  int var7 = this.a.a(this.n) - 1;
                  this.a(this.b[4] * 4 + this.k);
                  int var8 = this.a.a(this.n) - 1;
                  if (var7 == 0) {
                     this.o = var8;
                  } else {
                     this.o = var8 * (var7 - var6) / var7;
                  }
                  break;
               case 2:
                  this.l = 0;
                  this.k = 3;
                  this.a(this.b[4] * 4 + this.k);
            }

            return;
         case 2:
            switch (this.k) {
               case 0:
                  this.l = 0;
                  this.k = 1;
                  this.a(this.b[4] * 4 + this.k);
                  return;
               case 3:
                  this.l = 0;
                  this.k = 1;
                  int var3 = this.o;
                  int var4 = this.a.a(this.n) - 1;
                  this.a(this.b[4] * 4 + this.k);
                  int var5 = this.a.a(this.n) - 1;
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
      int var1 = this.b[2];
      int var2 = this.b[3];
      if ((!a || this.k == 1 && this.a == c) && (var1 != 0 || var2 != 0)) {
         var2 += var1 << 1;
         var1 -= b(var2 >> 8) << 1;
         int var3 = this.l;
         this.l = var2 > 0 ? 1 : -1;
         if (var3 != this.l) {
            var1 -= var1 >> 3;
         }
      }

      if (this.k == 1) {
         if (this.a == c) {
            this.b[2] = var1;
            this.b[3] = var2;
            c.Y();
            var1 = this.b[2];
            var2 = this.b[3];
         } else if (!a) {
            this.b[2] = var1;
            this.b[3] = var2;
            this.Z();
            var1 = this.b[2];
            var2 = this.b[3];
         }

         if (this.k == 1) {
            this.d(this.a);
         }
      }

      int var4;
      if ((c.k == 8 || c.k == 7) && c.a != this && (c.g & 262144) == 0 && this.k == 0 && (var4 = this.a(c)) >= 0) {
         d.f(4);
         this.b[1] = var4;
         this.k = 1;
         this.a = c;
         c.a = this;
         if ((this.g & 4194304) == 0) {
            if ((c.g & 1) != 0) {
               var2 -= 512;
               var1 -= 1280;
            } else {
               var2 += 512;
               var1 += 1280;
            }

            this.b[2] = var1;
            this.b[3] = var2;
         }

         this.d(c);
         c.g |= 262144;
         c.e();
         c.k = 1;
         c.a(47);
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

      this.b[2] = var1;
      this.b[3] = var2;
   }

   private void d(c var1) {
      int var2 = this.b[1] * 2048;
      int var3 = this.b[3] >> 8;
      int var4 = var2 * b(var3) >> 8;
      int var5 = var2 * a(var3) >> 8;
      var1.a = this.a + var4;
      var1.b = this.b + var5 + 10240;
      if (var1 == c) {
         var1.b[0] = var1.b;
      }
   }

   private void X() {
      this.a.k = 0;
      this.a.a = null;
      this.b[0] = 0;
      this.k = 8;
      this.l = 0;
      this.g &= -262145;
      this.e();
      this.N();
   }

   private void Y() {
      c var1 = this.a;
      if (d.bx == 4 || d.bx == 6) {
         this.g ^= 1;
      } else if ((d.bt & 2) != 0) {
         this.g |= 1;
         this.X();
      } else if ((d.bt & 8) != 0) {
         this.g &= -2;
         this.X();
      } else if ((d.bs & 8256) != 0) {
         if ((var1.g & 4194304) != 0) {
            if ((d.bt & 8256) != 0) {
               this.g ^= 1;
            }
         } else {
            int var2 = var1.b[2];
            int var3;
            if ((var3 = var1.b[3]) <= 0) {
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

               var1.b[2] = var2;
               var1.b[3] = var3;
            }

            if ((this.g & 524288) != 0) {
               this.a((this.g & 1) == 0 ? 57 : 58);
            } else {
               this.a((this.g & 1) == 0 ? 50 : 51);
            }

            this.o = 0;
            this.p = 0;
         }
      } else if ((d.bs & 4112) != 0) {
         if ((var1.g & 4194304) != 0) {
            if ((d.bt & 4112) != 0) {
               this.g ^= 1;
            }
         } else {
            int var7 = var1.b[2];
            int var10;
            if ((var10 = var1.b[3]) >= 0) {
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

               var1.b[2] = var7;
               var1.b[3] = var10;
            }

            if ((this.g & 524288) != 0) {
               this.a((this.g & 1) != 0 ? 57 : 58);
            } else {
               this.a((this.g & 1) != 0 ? 50 : 51);
            }

            this.o = 0;
            this.p = 0;
         }
      } else if ((d.bs & 1028) != 0) {
         int var8 = var1.b[2];
         int var11 = var1.b[3];
         if (var8 == 0 && var11 == 0) {
            if (this.n == 47 || this.n == 56 || this.n == 48 && this.o == 0) {
               this.e();
               if (var1.b[1] - 2 >= 0) {
                  var1.b[1] = var1.b[1] - 2;
                  this.a(48);
               } else {
                  int var13 = var1.a >> 12;
                  int var5 = var1.b >> 12;
                  int var6 = 0;
                  if ((this.g & 1) != 0) {
                     if (a(var13, var13 + 1, var5 - 2, var5 - 3)) {
                        var6 = -2;
                     } else if (a(var13, var13 + 1, var5 - 1, var5 - 2)) {
                        var6 = -1;
                     } else if (a(var13, var13 - 1, var5 - 2, var5 - 3)) {
                        var6 = 2;
                     } else if (a(var13, var13 - 1, var5 - 1, var5 - 2)) {
                        var6 = 1;
                     }
                  } else if (a(var13, var13 - 1, var5 - 2, var5 - 3)) {
                     var6 = 2;
                  } else if (a(var13, var13 - 1, var5 - 1, var5 - 2)) {
                     var6 = 1;
                  } else if (a(var13, var13 + 1, var5 - 2, var5 - 3)) {
                     var6 = -2;
                  } else if (a(var13, var13 + 1, var5 - 1, var5 - 2)) {
                     var6 = -1;
                  }

                  if (var6 != 0) {
                     var1.k = 0;
                     var1.a = null;
                     this.b[0] = 0;
                     this.g &= -262145;
                     if (var6 > 0) {
                        this.g &= -2;
                     } else {
                        this.g |= 1;
                        var6 = -var6;
                     }

                     this.a(var6 == 2 ? 52 : 53, 1);
                  } else {
                     this.a(47);
                  }
               }
            } else if (this.n != 48 && this.a()) {
               if ((this.g & 524288) != 0) {
                  this.a(56);
               } else {
                  this.a(47);
               }
            }
         } else {
            int var4 = var1.b[1];
            var1.b[3] = var4 * var11 / (var4 + 2);
            var1.b[2] = var4 * var8 / (var4 + 2);
         }
      } else if ((d.bs & 2304) != 0) {
         int var9 = var1.b[2];
         int var12 = var1.b[3];
         if (var9 == 0 && var12 == 0) {
            int var15 = (var1.g & 4194304) != 0 ? 6 : 4;
            if (var1.b[1] + 2 <= var1.b[0] - var15) {
               var1.b[1] = var1.b[1] + 2;
               this.a(49);
               this.e();
            } else if ((d.bt & 2304) == 0 && (var1.g & 4194304) == 0) {
               this.a(47);
            } else {
               var1.k = 0;
               this.k = 1;
               this.b[0] = 0;
               this.g &= -262145;
               this.e();
               d.bt = 0;
            }
         } else {
            int var14 = var1.b[1];
            var1.b[3] = var14 * var12 / (var14 + 2);
            var1.b[2] = var14 * var9 / (var14 + 2);
         }
      } else if ((d.bt & 16417) != 0) {
         if (this.n == 47) {
            this.g |= 524288;
            q = -1;
            this.l = 55;
            this.b[7] = 56;
            this.b[6] = -1;
            this.b[11] = -1;
            this.b[12] = -1;
            this.a(this.l);
         }
      } else if (this.n != 47 && this.n != 56 && (this.a() || this.o == 0)) {
         if ((this.g & 524288) != 0) {
            this.a(56);
         } else {
            this.a(47);
         }
      }

      if ((d.bx & 1) == 0) {
         d.bx = 0;
      }
   }

   public static final boolean a(int var0, int var1, int var2, int var3) {
      return g(a(var0, var2)) && !g(a(var0, var3)) && !g(a(var1, var2)) && !g(a(var1, var3));
   }

   public static final boolean b(int var0, int var1, int var2, int var3) {
      return a(var0, var1, var2, var3) && !g(a(var1, var2 + 1)) && !g(a(var1, var2 + 2)) && !g(a(var1, var2 + 3));
   }

   public final void g() {
      this.b[4] = 0;
      this.b[5] = 0;
   }

   private void Z() {
      if (this.a.l == 2 || this.a.l == 4) {
         int var1 = this.b[2];
         int var2 = this.b[3];
         if (var1 == 0 && var2 == 0) {
            this.b[5] = 1;
         }

         if (this.b[4] < 0 && var1 > 0) {
            this.b[5] = -1;
         }

         if (this.b[4] > 0 && var1 < 0) {
            this.b[5] = 1;
         }

         this.b[4] = var1;
         if (c.a < this.a.a) {
            this.a.g |= 1;
         } else {
            this.a.g &= -2;
         }

         if (this.b[5] == -1) {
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

            this.a.a((this.a.g & 1) == 0 ? 57 : 58);
            this.a.o = 0;
            this.a.p = 0;
            this.b[2] = var1;
            this.b[3] = var2;
         }

         if (this.b[5] == 1) {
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

            this.a.a((this.a.g & 1) != 0 ? 57 : 58);
            this.a.o = 0;
            this.a.p = 0;
            this.b[2] = var1;
            this.b[3] = var2;
         }
      }
   }

   private int a(c var1) {
      if (var1.b < this.b) {
         return -1;
      }

      int var2 = 2048 * this.b[0];
      if (var1.a > this.a + var2) {
         return -1;
      }

      if (var1.a < this.a - var2) {
         return -1;
      }

      if (var1.b > this.b + var2 + 16384) {
         return -1;
      }

      int[] var3 = var1.a();
      if ((var1.g & 1) != 0) {
         var3[0] = var1.a - 6144;
         var3[2] = var1.a;
      } else {
         var3[0] = var1.a;
         var3[2] = var1.a + 6144;
      }

      int var4 = 2048 * this.b[1];
      int var5 = this.b[3] >> 8;
      int var6 = var4 * b(var5) >> 8;
      int var7 = var4 * a(var5) >> 8;
      if (var6 > 0) {
         this.a[0] = this.a - 1024;
         this.a[2] = this.a + var6 + 1024;
      } else {
         this.a[0] = this.a + var6 - 1024;
         this.a[2] = this.a + 1024;
      }

      this.a[1] = this.b;
      this.a[3] = this.b + var7 + var2 - var4;
      if (!a(var3, this.a)) {
         return -1;
      }

      int var8;
      if ((var8 = (var1.b - this.b - 6144) / 2048) < 0) {
         var8 = 0;
      }

      int var9 = (this.g & 4194304) != 0 ? 6 : 4;
      if (var8 > this.b[0] - var9) {
         var8 = this.b[0] - var9;
      }

      return var8 < 0 ? -1 : var8 & 65534;
   }

   private void c(Graphics var1) {
      int var2 = 0 + ((this.a >> 8) * 5 >> 2) + ((b.a >> 8) * 5 >> 2);
      int var3 = 29 + ((this.b >> 8) * 5 >> 2) + ((b.b >> 8) * 5 >> 2);
      if ((this.g & 4194304) != 0) {
         int var15 = this.b[0];

         for (int var16 = 1; var16 <= var15; var16++) {
            if (var3 > 387) {
               return;
            }

            if (var3 > -5091) {
               this.a.a(var1, var16 % 5 == 0 ? 9 : 4, var2, var3, 0, 0, 0);
            }

            var3 += 10;
         }

         this.a.a(var1, 10, var2, var3, 0, 0, 0);
      } else {
         int var4 = this.b[3];
         int var5 = 2560 * b(var4 >> 8) >> 8;
         int var6 = 2560 * a(var4 >> 8) >> 8;
         int var7 = (var4 + 23040 + 2880) / 5760;
         int var8 = this.b[1];
         int var9 = this.b[0];
         int var10 = var2 << 8;
         int var11 = var3 << 8;
         if (var5 == 0) {
            var8 = 1;
         }

         for (int var12 = 1; var12 <= var8; var12++) {
            this.a.a(var1, var7, var10 >> 8, var11 >> 8, 0, 0, 0);
            var10 += var5;
            var11 += var6;
         }

         var2 = var10 >> 8;
         var3 = var11 >> 8;

         for (int var17 = var8 + 1; var17 <= var9; var17++) {
            this.a.a(var1, 4, var2, var3, 0, 0, 0);
            var3 += 10;
         }
      }
   }

   private void aa() {
      if (c.m <= 0) {
         this.l = 0;
      } else {
         int[] var1 = c.a();
         if (this.f == 524304 && this.b[2] == 600) {
            var1[0] = c.a - 2048;
            var1[2] = c.a + 2048;
            var1[1] += 1024;
            var1[3] -= 1024;
         }

         int var2 = this.b[0];
         int var3 = this.b[1];
         if (this.l != 0) {
            if (var1[0] > var2 + 4096 || var1[2] < this.a - 4096 || var1[1] > var3 + 4096 || var1[3] < this.b - 4096) {
               this.l = 0;
               return;
            }
         } else if (var1[0] <= var2 && var1[2] >= this.a && var1[1] <= var3) {
            if (var1[3] < this.b) {
               return;
            }

            this.l = 1;
         }
      }
   }

   private void ab() {
      if (d.c || (this.g & 1048576) == 0) {
         int var1 = this.l;
         this.aa();
         if (this.b[2] == 600) {
            if (this.l == 1) {
               c.b(1);
               if ((c.g & 262144) == 0) {
                  int var2 = (this.b[0] + this.a) / 2;
                  if (c.a < var2) {
                     c.a -= 1024;
                  } else {
                     c.a += 1024;
                  }

                  c.b[1] = this.a;
                  c.b[2] = this.b;
                  if (c.k != 7) {
                     c.b[4] = 0;
                     c.k = 7;
                  }
               }

               if (!d.a()) {
                  d.a(-2);
                  return;
               }
            }
         } else {
            if (a) {
               this.l = 0;
               return;
            }

            if (var1 == 0 && this.l == 1) {
               if (this.b[2] == 255 && (d != null && Math.abs(d.a - c.a) < 24576 || e != null && Math.abs(e.a - c.a) < 24576)) {
                  this.m = 30;
               }

               if (this.m > 0) {
                  this.m--;
                  this.l = 0;
                  return;
               }

               if (this.b[2] != 0) {
                  if (this.b[2] == 254) {
                     d.aY = this.a;
                     d.aZ = this.b;
                  }

                  d.b(this.b[2], this.b[3]);
               }

               if (this.b[4] != 0) {
                  d.b(this);
               }
            }
         }
      }
   }

   private void ac() {
      if (c.k != 7) {
         int var1 = this.l;
         this.aa();
         if (var1 == 0 && this.l == 1) {
            boolean var2 = false;
            switch (this.b[5]) {
               case 0:
               case 1:
                  var2 = (c.g & 1) != 0;
                  break;
               case 2:
               case 3:
                  var2 = true;
                  break;
               case 4:
               case 5:
                  var2 = false;
            }

            if (this.b[5] != 0) {
               d.b(this);
            }

            d.a(this.b[2], this.b[3], var2, this.b[4]);
         }
      }
   }

   private void ad() {
      if (d.c) {
         int var1 = this.l;
         this.aa();
         if (var1 == 0 && this.l == 1) {
            this.o = 0;
            this.p = 0;
            if (this.b[4] >= 0) {
               d.c(this.b[4]);
               return;
            }
         } else if (var1 == 1 && this.l == 0 && this.b[4] >= 0) {
            d.j();
         }
      }
   }

   private void ae() {
      if (!a) {
         int[] var1;
         (var1 = this.a())[0] -= 2048;
         boolean var2 = false;
         if (a(c.a, c.b, var1)) {
            var2 = true;
         }

         for (int var3 = 0; var3 < d.as && !var2; var3++) {
            c var4;
            if (a((var4 = d.e[var3]).a, var4.b, var1)) {
               var2 = true;
            }
         }

         if (var2) {
            if (this.k == 0) {
               this.k = 1;
               this.l = -1;
               d.b(this.b[0], this.b[1] == 2 ? 2 : 0);
               d.a(-2);
            } else {
               this.l = -1;
            }
         } else if (this.k == 1 && this.l < 0) {
            this.l = this.b[2];
         }

         if (this.k == 1 && this.l >= 0) {
            if (this.l == 0) {
               this.k = 0;
               d.b(this.b[0], this.b[1] == 2 ? 3 : 1);
            }

            this.l--;
         }

         this.o = (this.b[1] << 1) + this.k;
      }
   }

   private void af() {
      switch (this.k) {
         case 0:
            int[] var5 = c.a();
            int[] var6 = this.a();
            if (a(var5, var6)) {
               d.a(11);
               if (this.l == 0) {
                  c.m = 100;
                  c.b[5] = 100;
                  d.ad = 0;
                  d.ah = 0;
               } else if (this.l == 2) {
                  c.b[5] = 100;
                  b = true;
                  d.ah = 0;
               }

               int[] var7 = new int[]{3, 1073741824, 2};
               new c(12, 15, c.a >> 8, c.b >> 8, var7);
               if (this.m == 0 && this.l == 2) {
                  this.m = 100;
                  this.g |= 1082130432;
                  this.k = 1;
                  return;
               }

               d.b(this);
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
            if ((c.n == 69 || c.n == 59) && c.a(this)) {
               int[] var1 = c.a();
               int[] var2 = this.a();
               if (a(var1, var2)) {
                  if (this.l == 1) {
                     d.b(this.b[0], this.b[1]);
                  } else {
                     int[] var3 = new int[]{this.l, this.b[0], this.b[1]};
                     c var4;
                     (var4 = new c(15, 16, this.a >> 8, this.b >> 8, var3)).m = 10;
                     var4.k = 1;
                  }

                  c = true;
                  this.a(4);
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
               d.b(this);
            }
      }
   }

   private boolean b(boolean var1) {
      int var2 = this.a + 2048 >> 12;
      int var3 = this.b >> 12;
      return !h(a(var2, var3)) && !h(a(var2, var3 - 1)) && !h(a(var2 - 1, var3)) && !h(a(var2 - 1, var3 - 1))
         ? !var1 || !h(a(var2, var3 - 2)) && !h(a(var2 - 1, var3 - 2))
         : false;
   }

   private void ag() {
      if (this.k != 11) {
         this.r();
      }
   }

   private void ah() {
      if (this.n != 96 || this.o >= 18) {
         if (d.p && this.a(4)) {
            if (this.a < 4096 - d.be) {
               this.a = 4096 - d.be;
            }

            if (this.a > 67840 - d.be) {
               this.a = 67840 - d.be;
            }

            if (this.b < 8192 - d.bf) {
               this.b = 8192 - d.bf;
            }

            if (this.b > 65024 - d.bf) {
               this.b = 65024 - d.bf;
            }
         }

         if (this.k != 11) {
            if (!this.b(true)) {
               this.a = this.b[1];
               this.b = this.b[2];
               if (this.k == 7) {
                  this.k = 3;
                  this.l = 0;
                  return;
               }

               int var1 = this.a + 2048 >> 12;
               int var2 = this.b >> 12;
               if (this.k != 6 && this.k != 16 && this.k != 4 && this.k != 5 && this.k != 12) {
                  this.k = 3;
                  this.l = 0;
                  this.b[10] = 1;
                  this.g &= -8388609;
               } else {
                  if (this.m > 0) {
                     this.k = 4;
                     this.a(96);
                  } else {
                     this.k = 5;
                     this.a(97);
                  }

                  this.g |= -1073741824;
                  if (h(a(var1, var2)) || h(a(var1 + 1, var2)) || h(a(var1 - 1, var2)) || h(a(var1 + 1, var2))) {
                     if (this.b[8] != 8) {
                        this.k = 10;
                        this.a(98);
                     }

                     return;
                  }

                  this.r();
                  this.b(14);
               }

               if (this.m <= 0) {
                  this.k = 10;
                  this.r();
               }
            }
         }
      }
   }

   private boolean r() {
      if (a) {
         return false;
      }

      if (this.k != 11) {
         int var1 = this.a + 2048 >> 12;
         int var2 = this.b >> 12;
         boolean var3 = h(a(var1, var2 + 1));
         boolean var4 = h(a(var1 - 1, var2 + 1));
         this.b[0] = this.b;
         if (var3 & !var4) {
            this.a -= 4096;
            this.k = 7;
            this.g |= -1073741824;
            return true;
         }

         if (!var3 & var4) {
            this.a += 4096;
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

   private void g(int var1) {
      if (d.c == this) {
         d.e = 1;
         d.c = null;
         if (d.am != 0) {
            d.am = 3;
         }
      }

      d.b(this);
      d.E++;
      d.a(-2);
      if (var1 >= 0) {
         int[] var2 = new int[]{var1, 1073741824, 1};
         new c(12, 14, this.a >> 8, (this.b >> 8) + 8, var2);
      }

      if (this.b[8] == 8 && !d.h) {
         d.d(0);
      }

      j();
      if (this.a != null && this.a.f == 10) {
         this.a.k = 0;
         this.a.a = null;
         this.a = null;
      }

      for (int var3 = 0; var3 < d.aq; var3++) {
         if (d.c[var3].f == 5 && d.c[var3].a == this) {
            d.c[var3].a = null;
         }
      }

      if (this.b[8] == 7 || this.b[8] == 4 || this.b[8] == 5) {
         for (int var4 = 0; var4 < d.as; var4++) {
            if ((d.e[var4].b[8] == 7 || d.e[var4].b[8] == 4 || d.e[var4].b[8] == 5) && d.e[var4].a(4)) {
               return;
            }
         }

         d.p = false;
      }
   }

   private void ai() {
      if (this.k != 12 || this.k != 0) {
         if (this.k == 17) {
            this.b[10]--;
            if (this.b[10] <= 0) {
               this.g &= -8388609;
               this.g ^= 1;
               int[] var11 = new int[]{2, 1073741824, 1};
               new c(12, 14, this.a >> 8, (this.b >> 8) + 8, var11);
               this.k = 3;
               this.l = 0;
            }
         } else {
            if (this.n == 0 || this.n == 107) {
               this.r();
            }

            if ((this.b >> 12) - 3 >= d.aw) {
               this.g(-1);
            } else {
               if ((this.b[8] == 4 || this.b[8] == 8 || this.b[8] == 7) && this.m > 0) {
                  this.m += 2;
                  if (this.m > this.e()) {
                     this.m = this.e();
                  }
               }

               if ((this.k == 1 || this.k == 2 || this.k == 3 || this.k == 11) && this.m <= 0) {
                  this.k = 4;
                  this.a(96);
                  this.g |= -1073741824;
                  this.b(7);
               }

               switch (this.k) {
                  case 4:
                     this.g |= -1073741824;
                     if (a) {
                        this.a(96);
                        return;
                     }

                     if (this.r()) {
                        this.b += 2048;
                     } else {
                        this.r();
                     }

                     if (this.m <= 0) {
                        this.b[10] = 0;
                     }

                     this.b[10]--;
                     this.a(96);
                     if (this.b[10] <= 0) {
                        if (this.m <= 0) {
                           this.k = 10;
                        } else {
                           this.k = 2;
                           this.l = 0;
                           this.b[10] = 1;
                           this.g &= 1073741823;
                        }
                     }

                     this.ag();
                     this.ah();
                     return;
                  case 5:
                     this.a(97);
                     if (this.a()) {
                        this.g(4);
                        return;
                     }

                     this.ah();
                     return;
                  case 6:
                     this.a(90);
                     this.g |= -1073741824;
                     if (this.o > 2) {
                        int[] var15 = this.a();

                        for (int var20 = 0; var20 < d.as; var20++) {
                           c var22;
                           if ((var22 = d.e[var20]).k != 6 && var22.k != 12 && var22.k != 4) {
                              int[] var17 = var22.a();
                              if (a(var15, var17)) {
                                 var22.a(var22.b[8] == 5 ? 0 : 30, false);
                                 var22.k = 6;
                                 if (((this.g ^ var22.g) & 1) != 0) {
                                    var22.g ^= 1;
                                 }

                                 var22.b(7);
                              }
                           }
                        }
                     }

                     if (this.a()) {
                        if (this.m <= 0) {
                           this.k = 10;
                           this.a(98);
                        } else {
                           this.k = 4;
                           this.a(96);
                        }
                     }

                     this.ag();
                     this.ah();
                     return;
                  case 7:
                     if (this.n != 90 && this.n != 96 && this.n != 80) {
                        this.a(32);
                     }

                     this.g |= -1073741824;
                     if (a) {
                        return;
                     } else {
                        this.b += 2048;
                        if (this.b >> 12 >= d.aw) {
                           this.g(-1);
                           return;
                        } else {
                           int var10 = this.a >> 12;
                           int var13 = (this.b >> 12) + 1;
                           if (g(a(var10, var13))) {
                              this.r();
                              if (this.a - this.b[0] > 20480) {
                                 this.k = 4;
                                 this.a(96);
                                 this.g |= -1073741824;
                                 this.m = 0;
                              } else {
                                 this.k = 2;
                                 this.l = 0;
                              }

                              this.b[10] = 7;
                              return;
                           }

                           this.ah();
                           return;
                        }
                     }
                  case 8:
                     if (c.n == 83) {
                        if (c.o >= 2) {
                           this.g &= -2;
                           this.g = this.g | ~c.g & 1;
                           this.k = 16;
                           this.b[10] = 0;
                           return;
                        }
                     } else {
                        this.k = 2;
                        this.l = 0;
                     }

                     return;
                  case 10:
                     if (this.r()) {
                        this.b += 2048;
                        this.a(98);
                        return;
                     }

                     this.r();
                     if (this.a()) {
                        this.g(4);
                     }

                     return;
                  case 12:
                     this.a(80);
                     this.g |= -1073741824;
                     if (this.o > 21) {
                        int[] var9 = this.a();

                        for (int var14 = 0; var14 < d.as; var14++) {
                           c var16;
                           if ((var16 = d.e[var14]).k != 6 && var16.k != 12 && var16.k != 4) {
                              int[] var12 = var16.a();
                              if (a(var9, var12)) {
                                 var16.a(var16.b[8] == 5 ? 0 : 30, false);
                                 var16.k = 6;
                                 if (((this.g ^ var16.g) & 1) == 0) {
                                    var16.g ^= 1;
                                 }

                                 var16.b(7);
                              }
                           }
                        }
                     }

                     if (this.a()) {
                        this.k = 4;
                        this.a(96);
                        this.g |= -1073741824;
                        this.g ^= 1;
                        this.b(35);
                        d.e = 1;
                        d.c = null;
                        if (d.am != 0) {
                           d.am = 3;
                        }
                     }

                     this.ah();
                     if (this.k != 12) {
                        d.e = 1;
                        d.c = null;
                        if (d.am != 0) {
                           d.am = 3;
                        }

                        if ((c.g & 524288) != 0) {
                           c.k = 27;
                           c.l = 107;
                           c.a(107);
                        }
                     }

                     return;
                  case 14:
                     this.a(95);
                     this.b[10]--;
                     this.g |= -1073741824;
                     if (this.b[10] < 0) {
                        if (this.m <= 0) {
                           this.k = 10;
                        } else {
                           this.k = 2;
                           this.l = 0;
                           this.b[10] = 1;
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
                     if (this.r()) {
                        return;
                     } else {
                        if (this.n == 88 || this.n == 89 || this.n == 61 || this.n == 86 || this.n == 82) {
                           if (!this.a()) {
                              this.ag();
                              this.ah();
                              return;
                           }

                           if (this.k != 11) {
                              this.k = 3;
                              if (this.b[8] == 6) {
                                 this.l = 8;
                              } else {
                                 this.l = 0;
                              }

                              this.a(107);
                              if (this.b[10] < 0) {
                                 this.b[10] = 1;
                              }
                           } else {
                              this.a(56);
                           }

                           this.ag();
                           this.ah();
                        }

                        if (a) {
                           return;
                        } else {
                           int var1 = c.n;
                           int var2;
                           if ((var2 = this.a()) != 0 || (c.g & 262144) != 0) {
                              int[] var3 = c.a();
                              this.a();
                              boolean var4;
                              if ((c.g & 262144) != 0) {
                                 var4 = a(this.a, var3);
                              } else {
                                 var4 = Math.abs(c.b - this.b) < 10240 && Math.abs(this.a - c.a) < 8192;
                              }

                              if (var4) {
                                 if (var1 == 46 && (r & 64) != 0 && this.b[8] != 8) {
                                    this.k = 8;
                                    c.k = 8;
                                    c.l = 6;
                                    c.N();
                                    d.b(93);
                                    this.ah();
                                    return;
                                 }

                                 if ((
                                       var1 == 28 && c.b - c.b[0] > 6144 && !this.a(c)
                                          || var1 == 32
                                          || var1 == 30
                                          || (var1 == 5 || var1 == 7) && this.b - c.b > 6144
                                    )
                                    && this.n != 32
                                    && this.k != 11) {
                                    this.k = 6;
                                    this.b(7);
                                    this.b(c);
                                    this.ah();
                                    return;
                                 }

                                 if ((c.g & 262144) != 0) {
                                    int var19 = 0;
                                    if (c.n == 59 && c.a(this)) {
                                       if (c.o == 1 && c.p == 0) {
                                          var19 = -30;
                                       }

                                       if (this.k != 11 && Math.abs(c.a.b[2]) > 1000) {
                                          var19 = 2 * var19;
                                       }
                                    } else if (Math.abs(c.a.b[2]) > 1000 && this.k != 11) {
                                       var19 = -5;
                                    }

                                    if (var19 != 0) {
                                       c.a(this, 1, var19, false);
                                       if (this.k != 11) {
                                          this.b(c);
                                       }
                                    }

                                    if (this.n == 59 && this.o == 1 && this.p == 0) {
                                       c.b(30);
                                    }
                                 } else if (var2 == 1) {
                                    int var18 = c.a;
                                    short var21 = 8192;
                                    if (c.a < this.a) {
                                       var21 = -8192;
                                    }

                                    c.a = this.a + var21;
                                    int var7 = c.a + 2048 >> 12;
                                    int var8 = c.b >> 12;
                                    if (!g(a(var7 - 1, var8 + 1)) || !g(a(var7, var8 + 1))) {
                                       c.a += var21 >> 1;
                                       c.e();
                                       c.a(32, 1);
                                    }

                                    if (!c.b(true)) {
                                       c.a = var18;
                                    }
                                 } else if (var2 == 2) {
                                    int var5 = this.a;
                                    short var6 = 8192;
                                    if (c.a > this.a) {
                                       var6 = -8192;
                                    }

                                    this.a = c.a + var6;
                                    if (!this.b(true)) {
                                       this.a = var5;
                                    }
                                 }

                                 c.g |= 1048576;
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
                     this.b[10]--;
                     if (this.b[10] >= 0) {
                        this.a(95);
                     } else {
                        this.a(90);
                        this.m = 0;
                        if (this.a()) {
                           d.e = 1;
                           d.c = null;
                           if (d.am != 0) {
                              d.am = 3;
                           }

                           this.g(4);
                        }
                     }
               }
            }
         }
      }
   }

   private boolean a(c var1, int var2) {
      if (Math.abs(this.a - var1.a) > var2) {
         return false;
      }

      if (Math.abs(this.b - var1.b) > 10240) {
         return false;
      }

      if ((this.g & 1) == 0) {
         if (var1.a < this.a) {
            return false;
         }
      } else if (var1.a > this.a) {
         return false;
      }

      return true;
   }

   private boolean f(int var1) {
      return this.a(d.b, var1);
   }

   private void aj() {
      switch (this.l) {
         case 0:
            this.a(55);
            if (this.a()) {
               this.l = 2;
               this.a(57);
               return;
            }
         case 1:
         default:
            break;
         case 2:
            if (this.f(12800) && c(75)) {
               this.l = 3;
               return;
            }

            this.l = 4;
            this.b[10] = 14;
            return;
         case 3:
            if (this.n == 61 && !this.a()) {
               return;
            }

            this.a(59);
            if (this.a()) {
               this.a(57);
               this.l = 2;
            }
            break;
         case 4:
            this.b[10]--;
            if (this.b[10] < 0) {
               this.l = 3;
               return;
            }
      }
   }

   private boolean s() {
      if (this.f(this.b[9])) {
         if (this.b[8] == 6) {
            this.k = 3;
            this.l = 8;
            this.b(7);
            this.b[14] = 3;
         } else {
            this.k = 3;
            this.l = 0;
            this.b[10] = 1;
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

      this.b[9] = this.b[15];
      if (!this.s()) {
         switch (this.l) {
            case 0:
               this.a(0);
               this.g &= -2;
               if (this.b[10] < 0) {
                  return;
               }

               this.b[10]--;
               if (this.b[10] > 0) {
                  return;
               }

               this.g |= 1;
               this.l = 3;
               this.a(3);
               return;
            case 1:
               this.a(0);
               this.g |= 1;
               if (this.b[10] < 0) {
                  return;
               }

               this.b[10]--;
               if (this.b[10] > 0) {
                  return;
               }

               this.g &= -2;
               this.l = 2;
               this.a(3);
               return;
            case 2:
               if (this.n == 3 && !this.a()) {
                  return;
               }

               if (this.a >= this.b[4]) {
                  this.l = 0;
                  this.b[10] = this.b[6];
                  return;
               }

               this.g &= -2;
               this.a(5);
               return;
            case 3:
               if (this.n == 3 && !this.a()) {
                  return;
               }

               if (this.a <= this.b[3]) {
                  this.l = 1;
                  this.b[10] = this.b[5];
                  return;
               }

               this.g |= 1;
               this.a(5);
               return;
            case 4:
               if (this.b[11] != this.b) {
                  this.b[3] = this.a;
                  this.b[4] = this.a;
                  this.b[5] = -1;
                  this.b[6] = -1;
               }

               if ((this.g & 1) == 0) {
                  if (this.a < this.b[4]) {
                     this.l = 2;
                     return;
                  }

                  this.l = 0;
                  this.b[10] = this.b[6];
                  return;
               }

               if (this.a > this.b[3]) {
                  this.l = 3;
                  return;
               }

               this.l = 1;
               this.b[10] = this.b[5];
               break;
            case 5:
               this.b[10]--;
               if (this.b[10] <= 0) {
                  this.l = 4;
                  this.b[10] = 0;
                  return;
               }
         }
      }
   }

   private void al() {
      this.b[9] = this.b[15] << 1;
      switch (this.l) {
         case 0:
            this.a(107);
            this.b(c);
            this.b[10]--;
            if (this.b[10] <= 0) {
               if (!this.f(this.b[9])) {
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
            if (this.f(12800)) {
               this.k = 3;
               this.l = 0;
               this.b[10] = 1;
               return;
            }

            if (!this.f(this.b[9])) {
               this.l = 3;
               this.b(14);
               return;
            }

            if (this.a(3, true)) {
               this.a(66);
               return;
            }

            if (!this.s()) {
               this.l = 0;
               this.b(7);
               return;
            }
            break;
         case 3:
            this.b[10]--;
            if (this.b[10] > 0) {
               this.a(107);
            }

            if (this.b[10] <= 0 && !this.f(this.b[9])) {
               this.k = 1;
               this.l = 4;
            }
      }
   }

   private void h(int var1) {
      if (q < 1) {
         if ((c.n != 85 || !c.a(this)) && Math.abs(c.a - this.a) <= 12800) {
            c.b(var1);
         }
      }
   }

   private void a(int var1, int var2, int var3) {
      if (this != d && this != e) {
         this.l = 4;
      } else if (c.m > 0) {
         if (v <= 0) {
            if (this.b[8] == 6) {
               this.l = 8;
               this.b(7);
            } else {
               if (this.n != var1 && var1 == 91) {
                  if (!this.f(12800)) {
                     this.l = 4;
                     return;
                  }

                  if (this.b[8] == 1) {
                     this.a(92);
                  } else if (this.b[8] == 2) {
                     this.a(93);
                  } else {
                     this.a(94);
                  }

                  if (!this.a()) {
                     return;
                  }
               }

               this.a(var1);
               if (this.o == var2 && this.p == 0 && Math.abs(c.a - this.a) <= 12800) {
                  if (c.a(this) && c.c()) {
                     c.k = 46;
                     c.b[6] = -1;
                     this.l = 7;
                     w = d.h;
                     d.a(-1);
                     d.a(-2);
                  } else if (var1 == 79) {
                     c.b(20);
                     int var4 = c.a;
                     if ((this.g & 1) != 0) {
                        c.a = this.a - 14336;
                        c.g |= 1;
                     } else {
                        c.a = this.a + 14336;
                        c.g &= -2;
                     }

                     if (!c.b(true)) {
                        if (this.a < c.a) {
                           this.a = var4 - 14336;
                        } else {
                           this.a = var4 + 14336;
                        }

                        c.a = var4;
                     }

                     c.a(80);
                  } else {
                     this.h(var3);
                  }
               }

               if (this.a()) {
                  if (this.l == 14) {
                     this.l = 15;
                  } else if (this.l == 15 && Math.abs(this.a - c.a) < 16384) {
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

   public final void b(int var1) {
      this.b[10] = var1;
   }

   public final void h() {
      if (q < 1) {
         if (this.l != 2 && this.l != 13 && this.l != 14) {
            this.k = 3;
            if (this.b[8] == 8) {
               int var1;
               if ((var1 = b()) < 20 && this.a(7, true)) {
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

            this.b(7);
         }
      }
   }

   private boolean b(c var1) {
      return var1 == null ? false : var1.k == 3 && var1.l == 2;
   }

   private void am() {
      this.b[9] = this.b[15] << 1;
      if (this.l == 0) {
         c var1 = null;
         if (d == null && e != null && e != this && c.b[14] == 1) {
            var1 = e;
         }

         if (e == null && d != null && d != this && c.b[13] == 1) {
            var1 = d;
         }

         if (var1 != null && Math.abs(this.b - var1.b) < 512 && Math.abs(this.a - var1.a) < 8192) {
            int var2 = this.a;
            this.a = 2 * c.a - this.a;
            if (this.b(true)) {
               d.a(-2);
               int[] var3 = new int[]{3, 1073741824, 1};
               new c(12, 14, var2 >> 8, (this.b >> 8) + 8, var3);
               this.g |= 8388608;
               this.k = 17;
               this.b(7);
               this.a(107);
               return;
            }

            this.a = var2;
         }
      }

      switch (this.l) {
         case 0:
            this.b[10]--;
            if (this.b[10] > 0) {
               this.a(107);
            }

            if (c.n != 77) {
               this.b(c);
               if (!this.f(25600)) {
                  this.k = 2;
                  this.l = 0;
                  this.b(14);
               }
            }

            if (this.b[10] <= 0) {
               int var6 = b();
               int var9 = Math.abs(c.a - this.a);
               if (var6 < this.b[13]) {
                  if (v <= 0 && !this.b(d) && !this.b(e)) {
                     this.h();
                     return;
                  }
               } else if (var6 < this.b[13] + this.b[17]) {
                  if (var9 < 24576 && this.a(4, false) && (this.a() || this.n == 107)) {
                     this.a(67);
                     return;
                  }
               } else {
                  if (var6 >= this.b[13] + this.b[17] + this.b[16]) {
                     this.b(7);
                     return;
                  }

                  if (var9 > 12288 && this.a(4, true) && (this.a() || this.n == 107)) {
                     this.a(66);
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
            this.a(91, 0, 30);
            return;
         case 4:
            if (this.f(12800)) {
               this.a(107);
               this.l = 0;
               this.b(7);
               return;
            }

            this.k = 2;
            this.l = 2;
            return;
         case 6:
            this.a(68);
            if (this.a()) {
               this.l = 0;
               this.b(7);
               return;
            }
            break;
         case 7:
            this.a(87);
            if (this.a()) {
               this.l = 0;
               this.b(7);
            }
            break;
         case 8:
            this.a(107);
            if (this.b[10] > 0) {
               this.b[10]--;
               this.a(107);
               return;
            }

            int var5 = Math.abs(c.a - this.a);
            if (this.b[14] > 0 && var5 >= 8192 && this.a(4)) {
               this.l = 9;
               return;
            }

            if (var5 < 8192) {
               this.l = 0;
               this.b[10] = 1;
               return;
            }

            this.b[10] = 20;
            this.b[14] = 3;
            return;
         case 9:
            this.a(99);
            if (this.o == 6) {
               int[] var4 = new int[]{this.g & 1};
               int var7 = this.a >> 8;
               if ((this.g & 1) == 0) {
                  var7 += 16;
               } else {
                  var7 -= 16;
               }

               (new c(196622, 0, var7, this.b >> 8, var4)).a = this;
            }

            if (this.a()) {
               this.l = 11;
               this.b(21);
               this.b[14]--;
               return;
            }
            break;
         case 11:
            this.a(100);
            this.b[10]--;
            if (this.b[10] <= 0) {
               this.l = 8;
               return;
            }
            break;
         case 12:
            this.a(74);
            if (this.o == 2 && this.p == 0) {
               this.h(40);
            }

            if (this.a()) {
               this.l = 4;
               v = 6;
               return;
            }
            break;
         case 13:
            this.a(77);
            if (this.a()) {
               this.a(107);
               this.b(c);
               this.l = 4;
               v = 6;
               return;
            }
            break;
         case 14:
            this.a(69, 0, 30);
            return;
         case 15:
            this.a(70, 2, 30);
            return;
         case 16:
            this.a(79, 0, 20);
            return;
         case 17:
            this.a(78, 2, 30);
            return;
      }
   }

   public final void c(int var1) {
      switch (this.f) {
         case 5:
            if (this.a == null) {
               d.a(-2);
               if (this.k == 0) {
                  if (this.b[4] >= 4) {
                     int[] var2 = new int[]{this.b[4] - 4, this.a >> 8, this.a >> 8};
                     this.a = new c(196621, 17, this.a >> 8, this.b >> 8, var2);
                     int[] var3 = new int[]{5, 1073741824, 1};
                     new c(12, 14, this.a >> 8, this.b >> 8, var3);
                  } else {
                     this.a = new c(458754, 0, this.a >> 8, (this.b >> 8) - 8, this.b);
                     int[] var4 = new int[]{2, 1073741824, 1};
                     new c(12, 14, this.a >> 8, this.b >> 8, var4);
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
            this.f(var1);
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
         int var2 = this.a;
         int var3;
         if (this.f != 20 && this.b[0] != 0 && (this.g & 262144) == 0) {
            var3 = (this.b & -4096) + 4096 + 2048;
         } else {
            int var4 = this.a + 2048 >> 12;
            int var5 = (this.b >> 12) - 1;

            while (true) {
               int var6;
               if ((var6 = a(var4, var5)) == -1) {
                  return;
               }

               if (g(var6)) {
                  break;
               }

               if ((var6 = a(var4 - 1, var5)) == -1) {
                  return;
               }

               if (g(var6)) {
                  break;
               }

               var5++;
            }

            var3 = (var5 << 12) + 2048;
         }

         int var9 = var3 - this.b >= 3584 ? 1 : 0;
         var2 = 0 + ((var2 >> 8) * 5 >> 2) + ((b.a >> 8) * 5 >> 2);
         var3 = 29 + ((var3 >> 8) * 5 >> 2) + ((b.b >> 8) * 5 >> 2);
         d.c[12].a(var1, var9, var2, var3 - 2, 0, 0, 0);
      }
   }

   public final void a(Graphics var1) {
      if ((this.g & 8388608) == 0) {
         switch (this.f) {
            case 6:
            case 131079:
            case 131080:
               int var8 = this.a;

               for (int var10 = 0; var10 < this.b[6]; var10++) {
                  this.b(var1);
                  this.a = this.a + this.b[7];
               }

               this.a = var8;
               return;
            case 10:
               this.c(var1);
               return;
            case 11:
               if (this.a == d.c[15] && this.n == 2 && (d != null && Math.abs(d.a - c.a) < 24576 || e != null && Math.abs(e.a - c.a) < 24576)) {
                  return;
               }
            default:
               this.b(var1);
               return;
            case 19:
               if (!d.c) {
                  return;
               }
            case 20:
               if ((this.g & 67108864) != 0 && d.az >= 0) {
                  int var7 = this.a;
                  int var9 = this.b;
                  int var4 = this.c;
                  int var5 = this.d;
                  this.a();
                  this.d(var1);
                  this.a = var7;
                  this.b = var9;
                  this.c = var4;
                  this.d = var5;
               }

               this.a.a = this.l - 1;
               this.b(var1);
               this.a.a = -1;
               return;
            case 196622:
               this.a.a = 5;
               this.b(var1);
               this.a.a = -1;
               return;
            case 262145:
               this.d(var1);
               this.b += 2048;
               this.a.a = -1;
               this.b(var1);
               this.b -= 2048;
               return;
            case 458754:
               try {
                  this.d(var1);
                  this.a.a = this.b[8] - 1;
                  this.b += 2048;
                  this.b(var1);
                  this.b -= 2048;
                  this.a.a = -1;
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
               if (!d.c) {
                  return;
               }

               if (this.l == 1 && this.a != null) {
                  int var2 = this.a;
                  this.a = this.b[2];
                  int var3 = this.b;
                  this.b = this.b[3];
                  this.b(var1);
                  this.a = var2;
                  this.b = var3;
               }
         }
      }
   }

   private static int a(int var0, int var1) {
      return d.a(var0, var1);
   }

   private static final boolean g(int var0) {
      return var0 == 8;
   }

   private static final boolean h(int var0) {
      return var0 == 8 ? true : var0 == -1;
   }

   public static final int a(int var0) {
      if ((var0 = var0 % 360) < 0) {
         var0 += 360;
      }

      return var0 <= 180 ? a[var0] : a[360 - var0];
   }

   public static final int b(int var0) {
      return a(90 - var0);
   }

   public final int[] b() {
      int var1 = 0;
      if (this.b != null) {
         var1 = this.b.length;
      }

      int[] var2;
      (var2 = new int[12 + var1])[0] = this.j;
      var2[1] = this.a;
      var2[2] = this.b;
      var2[3] = this.c;
      var2[4] = this.d;
      var2[5] = this.g;
      var2[6] = this.k;
      var2[7] = this.l;
      var2[8] = this.m;
      var2[9] = this.n;
      var2[10] = this.o;
      var2[11] = this.p;

      for (int var3 = 0; var3 < var1; var3++) {
         var2[12 + var3] = this.b[var3];
      }

      return var2;
   }

   public final void a(int[] var1) {
      this.a = var1[1];
      this.b = var1[2];
      this.c = var1[3];
      this.d = var1[4];
      this.g = var1[5];
      this.k = var1[6];
      this.l = var1[7];
      this.m = var1[8];
      this.n = var1[9];
      this.o = var1[10];
      this.p = var1[11];
      int var2 = var1.length - 12;

      for (int var3 = 0; var3 < var2; var3++) {
         this.b[var3] = var1[12 + var3];
      }
   }

   public static final void i() {
      d = null;
      e = null;

      for (int var0 = 0; var0 < d.as; var0++) {
         c var1;
         if (((var1 = d.e[var0]).g & 8388608) == 0 && ((var1.g & 1073741824) != 0 || var1.a(1)) && var1.m > 0 && Math.abs(c.b - var1.b) <= 4096 && var1.k != 11
            )
          {
            if (c.a > var1.a) {
               if (d == null || d.a < var1.a && d.n != 92 && d.n != 93 && d.n != 94) {
                  d = var1;
               }
            } else if (e == null || e.a > var1.a && e.n != 92 && e.n != 93 && e.n != 94) {
               e = var1;
            }
         }
      }

      if ((c.g & 1) != 0) {
         c var2 = d;
         d = e;
         e = var2;
      }
   }

   public static final void j() {
      if (!d.h) {
         for (int var0 = 0; var0 < d.as; var0++) {
            c var1 = d.e[var0];
            if (Math.abs(c.b - var1.b) <= 6144 && Math.abs(c.a - var1.a) <= 46080) {
               return;
            }
         }

         for (int var2 = 0; var2 < d.aq; var2++) {
            c var4;
            if ((var4 = d.c[var2]).f == 15 && var4.k != 3 && var4.a(4)) {
               return;
            }
         }

         for (int var3 = 0; var3 < d.aq; var3++) {
            c var5;
            if ((var5 = d.c[var3]).f == 196621 && (var5.k == 2 || var5.k == 6)) {
               return;
            }
         }

         if ((c.g & 524288) != 0) {
            c.e();
            if ((c.g & 262144) == 0) {
               if (c.k == 40) {
                  c.g |= 131072;
                  c.a(17);
                  c.k = 1;
                  return;
               }

               c.a(63, 1);
               return;
            }

            c.a(47);
            c.k = 1;
         }
      }
   }

   public final void k() {
      if (!a) {
         int[] var1 = c.a();
         this.a();
         if (this.l > 0) {
            this.l--;
         }

         if (this.l <= 0 && a(this.a, var1) && c.b() && c.a(this) ^ c.n == 74) {
            int[] var2 = new int[]{0, 1073741824, 1};
            new c(12, 17, this.a >> 8, this.b >> 8, var2);
            if (this.m > 0) {
               d.a(-2);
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
               this.a(1);
               if (this.a(4)) {
                  this.b[4] = this.a;
                  this.k = 2;
                  return;
               }
               break;
            case 1:
               short var8 = 768;
               short var11 = 768;
               if (Math.abs(this.b[4] - this.a) < 1024 && Math.abs(this.b[3] - this.b) < 1024) {
                  this.a = this.b[4];
                  this.b = this.b[3];
                  this.k = 0;
               }

               if (this.b[4] < this.a) {
                  var8 = -768;
               }

               if (this.b[3] < this.b) {
                  var11 = -768;
               }

               if (var8 < 0) {
                  this.g |= 1;
               } else {
                  this.g &= -2;
               }

               this.a += var8;
               this.b += var11;
               return;
            case 2:
               if (a(this.a, var1)) {
                  c.b(20);
                  this.k = 1;
                  return;
               }

               this.a(1);
               short var7 = 1024;
               short var10 = 1024;
               int var4 = c.b - 4096;
               if (c.a < this.a) {
                  var7 = -1024;
               }

               if (var4 < this.b) {
                  var10 = -1024;
               }

               if (var7 < 0) {
                  this.g |= 1;
               } else {
                  this.g &= -2;
               }

               this.a += var7;
               this.b += var10;
               if (Math.abs(this.a - c.a) > 90112 || Math.abs(this.b - var4) > 106496) {
                  this.k = 1;
                  return;
               }
            case 3:
            default:
               break;
            case 4:
               this.a(2);
               int var6 = this.a >> 12;
               int var9 = this.b >> 12;
               if (h(a(var6, var9))) {
                  this.k = 5;
               } else {
                  if ((this.g & 1) == 0) {
                     this.a -= 256;
                  } else {
                     this.a += 256;
                  }

                  this.b += 2048;
               }

               c = true;
               return;
            case 5:
               this.a(2);
               if (this.a()) {
                  d.b(this);
               }
               break;
            case 6:
               short var5 = 1792;
               boolean var3 = false;
               this.a(1);
               if (this.l <= 0) {
                  this.k = 0;
               }

               if (c.a > this.a) {
                  var5 = -1792;
               }

               this.a += var5;
               this.b += -768;
               return;
         }
      }
   }

   public final void l() {
      if (!a) {
         int[] var1 = c.a();
         this.a();
         var1[0] += 2048;
         var1[2] -= 2048;
         var1[1] += 2048;
         var1[3] -= 2048;
         if (a(this.a, var1) && c.a(this)) {
            if (c.b() && this.k == 0) {
               this.g ^= 1;
               this.k = 2;
            } else if (c.c()) {
               this.k = 1;
            }
         }

         switch (this.k) {
            case 0:
               boolean var2 = false;
               if (a(this.a, var1)) {
                  c.b(50);
                  this.k = 1;
                  return;
               }
            case 2:
               for (int var5 = 0; var5 < d.as; var5++) {
                  if (d.e[var5].a(1) && (d.e[var5] != this.a || this.k != 0)) {
                     int[] var4;
                     (var4 = d.e[var5].a())[0] += 2048;
                     var4[2] -= 2048;
                     var4[1] += 2048;
                     var4[3] -= 2048;
                     if (a(this.a, var4)) {
                        d.e[var5].b(1000);
                        this.k = 1;
                        break;
                     }
                  }
               }

               if (this.a(4) && !d.a()) {
                  d.a(-2);
               }

               this.a(101);
               if ((this.g & 1) == 0) {
                  this.a += 2304;
               } else {
                  this.a -= 2304;
               }

               if (Math.abs(this.a - c.a) > 51200) {
                  this.k = 1;
                  return;
               }
               break;
            case 1:
               this.a(101);
               if (this.a()) {
                  int[] var3 = new int[]{1, this.g & 1 | 1073741824, 1};
                  new c(12, 14, this.a >> 8, (this.b >> 8) - 8 - 24, var3);
                  d.b(this);
               }
         }
      }
   }

   public final boolean b() {
      int var1 = this.n;
      return this.n == 69 || var1 == 74 || var1 == 70 || var1 == 71 || var1 == 73 || var1 == 78 || var1 == 72 || var1 == 59;
   }

   public final boolean c() {
      return this.n == 85 || this.n == 86;
   }

   public final int a() {
      if ((c.g & 262144) != 0) {
         if (Math.abs(this.a - c.a) > 8192) {
            return 0;
         }

         if (Math.abs(this.b - c.b) > 8192) {
            return 0;
         }
      }

      if (this.n != 74 && this.n != 95 && this.n != 77) {
         int var1 = c.n;
         if (c.n == 44 || var1 == 85 || var1 == 86) {
            return 2;
         } else if (c.k == 45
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
            return this == d ? 0 : 2;
         }
      } else {
         return 0;
      }
   }

   public final boolean a(int var1, boolean var2) {
      int var3 = this.a >> 12;
      int var4 = 1;
      boolean var5 = false;
      if ((this.g & 1) == 0) {
         var4 = -1;
      }

      int var6 = (this.b >> 12) + 1;
      if (var2) {
         var4 = -var4;
      }

      for (int var7 = 0; var7 < var1; var7++) {
         if (!g(a(var3, var6))) {
            return false;
         }

         if (h(a(var3, var6 - 1))) {
            return false;
         }

         if (h(a(var3, var6 - 2))) {
            return false;
         }

         if (h(a(var3, var6 - 3))) {
            return false;
         }

         var3 += var4;
      }

      return true;
   }

   private int e() {
      switch (this.b[8]) {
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

   public static final int b() {
      return Math.abs(d.a.nextInt()) % 100;
   }

   public static final boolean c(int var0) {
      return b() < var0;
   }
}
