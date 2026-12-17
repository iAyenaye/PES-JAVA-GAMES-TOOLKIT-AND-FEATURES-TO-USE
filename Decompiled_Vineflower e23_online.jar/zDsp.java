public final class zDsp {
   static boolean lan;
   private static boolean online;

   static boolean a(String var0, int var1, boolean var2) {
      online = b.zzSel() == 121;
      if (online) {
         lan = false;
         return zOnline.start(var0);
      } else {
         int var3 = b.zzSel();
         lan = var3 >= 117 && var3 <= 119;
         return zLocal.a(var0, var1, var2);
      }
   }

   static int a() {
      return online ? zOnline.status() : zLocal.a();
   }

   static boolean a(int var0) {
      return online ? true : zLocal.a(var0);
   }

   static boolean a(byte[] var0) {
      zInput.encode(var0);
      return online ? zOnline.send(var0) : zLocal.a(var0);
   }

   static boolean b(byte[] var0) {
      return online ? zOnline.recv(var0) : zLocal.b(var0);
   }

   static boolean a() {
      return online ? zOnline.ready() : zLocal.a();
   }

   static void a() {
      if (online) {
         zOnline.close();
      } else {
         zLocal.a();
      }
   }

   static Object sess() {
      return online ? zOnline.self : zLocal.sess();
   }

   static String[] names() {
      return online ? null : zLocal.names();
   }

   static int sprintMode() {
      return zInput.localMode();
   }

   static short[] ext(short[] var0) {
      return zLocal.ext(var0);
   }

   static short[][] extMenu(short[][] var0) {
      return zLocal.extMenu(var0);
   }
}
