public final class b {
   public static byte[][] a = new byte[5][];
   public static short[][] a = new short[5][];

   public static final boolean a(int var0, byte[] var1, byte[] var2) {
      if (var0 < 0 || var0 >= 5 || var1 == null) {
         throw new IllegalArgumentException();
      }

      if (a[var0] != null) {
         return false;
      }

      a[var0] = var1;
      if (var2 != null) {
         int var3 = var2[0] & 255 | (var2[1] & 255) << 8;
         a[var0] = new short[var3];

         for (int var4 = 0; var4 < var3; var4++) {
            a[var0][var4] = (short)((var2[var4 * 2 + 2] & 255) + ((var2[var4 * 2 + 3] & 255) << 8));
         }
      } else {
         a(var0);
      }

      return true;
   }

   public static final boolean a(int var0) {
      if (var0 >= 0 && var0 < 5) {
         if (a[var0] != null) {
            a[var0] = null;
         }

         if (a[var0] == null) {
            return false;
         }

         a[var0] = null;
         return true;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static final void a(int var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < a[var0].length; var2++) {
         if (a[var0][var2] == 0) {
            var1++;
         }
      }

      a[var0] = new short[var1];
      int var4 = 0;
      int var3 = 0;

      while (var4 < a[var0].length) {
         if (a[var0][var4] == 0) {
            a[var0][var3++] = (short)(var4 + 1);
         }

         var4++;
      }
   }

   public static final String a(int var0, int var1) {
      if (var0 < 0 || var0 >= 5 || a[var0] == null) {
         return "";
      } else if (var1 >= 0 && var1 < a[var0].length) {
         int var2 = var1 == 0 ? 0 : a[var0][var1 - 1] & 65535;
         int var3;
         return (var3 = (a[var0][var1] & '\uffff') - var2 - 1) == 0 ? "" : new String(a[var0], var2, var3);
      } else {
         return "";
      }
   }
}
