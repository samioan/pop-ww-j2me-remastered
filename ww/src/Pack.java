// $VF: renamed from: b
public final class Pack {
   // $VF: renamed from: a byte[][]
   public static byte[][] a_AAb = new byte[5][];
   // $VF: renamed from: a short[][]
   public static short[][] a_AAs = new short[5][];

   public static final boolean a(int var0, byte[] var1, byte[] var2) {
      if (var0 < 0 || var0 >= 5 || var1 == null) {
         throw new IllegalArgumentException();
      }

      if (a_AAb[var0] != null) {
         return false;
      }

      a_AAb[var0] = var1;
      if (var2 != null) {
         int var3 = var2[0] & 255 | (var2[1] & 255) << 8;
         a_AAs[var0] = new short[var3];

         for (int var4 = 0; var4 < var3; var4++) {
            a_AAs[var0][var4] = (short)((var2[var4 * 2 + 2] & 255) + ((var2[var4 * 2 + 3] & 255) << 8));
         }
      } else {
         a_v(var0);
      }

      return true;
   }

   // $VF: renamed from: a (int) boolean
   public static final boolean a_z(int var0) {
      if (var0 >= 0 && var0 < 5) {
         if (a_AAs[var0] != null) {
            a_AAs[var0] = null;
         }

         if (a_AAb[var0] == null) {
            return false;
         }

         a_AAb[var0] = null;
         return true;
      } else {
         throw new IllegalArgumentException();
      }
   }

   // $VF: renamed from: a (int) void
   public static final void a_v(int var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < a_AAb[var0].length; var2++) {
         if (a_AAb[var0][var2] == 0) {
            var1++;
         }
      }

      a_AAs[var0] = new short[var1];
      int var4 = 0;
      int var3 = 0;

      while (var4 < a_AAb[var0].length) {
         if (a_AAb[var0][var4] == 0) {
            a_AAs[var0][var3++] = (short)(var4 + 1);
         }

         var4++;
      }
   }

   public static final String a(int var0, int var1) {
      if (var0 < 0 || var0 >= 5 || a_AAb[var0] == null) {
         return "";
      } else if (var1 >= 0 && var1 < a_AAs[var0].length) {
         int var2 = var1 == 0 ? 0 : a_AAs[var0][var1 - 1] & 65535;
         int var3;
         return (var3 = (a_AAs[var0][var1] & '\uffff') - var2 - 1) == 0 ? "" : new String(a_AAb[var0], var2, var3);
      } else {
         return "";
      }
   }
}
