public final class zEdgeTarget {
   private zEdgeTarget() {
   }

   public static int row(Object var0, Object var1, Object var2, Object var3, boolean var4, boolean var5, int var6) {
      if (var0 == null || !zPlayer.visible()) {
         return -1;
      } else if (var4 && var0 == var1) {
         return 0;
      } else if (var5 && var0 == var3) {
         return (var6 & 1) == 0 ? 6 : 12;
      } else {
         return var5 && var0 == var2 ? 0 : -1;
      }
   }
}
