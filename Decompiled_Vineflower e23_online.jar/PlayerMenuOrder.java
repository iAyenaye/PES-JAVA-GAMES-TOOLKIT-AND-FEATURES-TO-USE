public final class PlayerMenuOrder {
   private static final int[] LEGACY = new int[]{2, 0, 4, 3, 1, 5};
   private static final int[] MENU = new int[]{1, 4, 0, 3, 2, 5};

   public static int fromMenu(int var0) {
      return var0 >= 0 && var0 < 6 ? LEGACY[var0] : 0;
   }

   public static int toMenu(int var0) {
      return var0 >= 0 && var0 < 6 ? MENU[var0] : 1;
   }

   public static void receiverName(Object var0, Object var1, Object var2, Object var3, boolean var4, boolean var5, String var6, int var7, int var8) {
      if (b.zzPlayerMode() == 0 && var5 && var0 != null && var0 == var1) {
         if ((!var4 || var0 != var2) && (!var5 || var0 != var3)) {
            if (var6 != null && var6.length() != 0) {
               zCamera.playerName(var6, var7 + 36, var8 - 50, 8);
            }
         }
      }
   }
}
