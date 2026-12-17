public final class zLocal {
   static boolean lan;

   static boolean a(String var0, int var1, boolean var2) {
      int var3 = b.zzSel();
      if (var3 >= 117 && var3 <= 119) {
         lan = true;
         return zLan.start(var0, var3 - 117);
      } else {
         lan = false;
         return f.a(var0, var1, var2);
      }
   }

   static int a() {
      return lan ? zLan.status() : f.a();
   }

   static boolean a(int var0) {
      return lan ? zLan.select(var0) : f.a(var0);
   }

   static boolean a(byte[] var0) {
      return lan ? zLan.send(var0) : f.a(var0);
   }

   static boolean b(byte[] var0) {
      return lan ? zLan.recv(var0) : f.b(var0);
   }

   static boolean a() {
      return lan ? zLan.ready() : f.a();
   }

   static void a() {
      if (lan) {
         zLan.close();
      } else {
         f.a();
      }
   }

   static Object sess() {
      return lan ? zLan.self : f.a;
   }

   static String[] names() {
      if (lan) {
         return zLan.names();
      }

      f var0 = f.a;
      return var0 == null ? null : var0.a;
   }

   static int sprintMode() {
      return lan ? zLan.sprintMode() : (b.zzSprintLocal() == 0 ? 0 : 1);
   }

   static short[] ext(short[] var0) {
      if (var0 != null && var0.length == 351) {
         short[] var1 = new short[var0.length + 9];
         System.arraycopy(var0, 0, var1, 0, var0.length);
         int var2 = var0.length;

         for (int var3 = 0; var3 < 3; var3++) {
            var1[var2++] = (short)(458 + var3);
            var1[var2++] = -1;
            var1[var2++] = 1088;
         }

         return var1;
      } else {
         return var0;
      }
   }

   static short[][] extMenu(short[][] var0) {
      if (var0 != null && var0.length > 49 && var0[49] != null && var0[49].length == 3 && var0[49][0] == 86) {
         short[] var1 = new short[]{121, 117, 118, 119, 86, 87, 88};
         var0[49] = var1;
      }

      return var0;
   }
}
