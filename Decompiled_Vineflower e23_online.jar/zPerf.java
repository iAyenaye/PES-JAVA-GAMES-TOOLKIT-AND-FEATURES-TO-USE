public final class zPerf {
   private static boolean trimmed;

   private zPerf() {
   }

   public static int camera(int var0) {
      return zLowMemory.enabled() ? 0 : var0;
   }

   public static int terrainW() {
      return zLowMemory.enabled() ? 280 : 520;
   }

   public static int terrainH() {
      return zLowMemory.enabled() ? 360 : 680;
   }

   public static boolean trim() {
      if (!zLowMemory.enabled()) {
         trimmed = false;
         return false;
      }

      if (trimmed) {
         return false;
      }

      trimmed = true;
      return true;
   }
}
