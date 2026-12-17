public final class zInput {
   private static final int MARK = 4194304;
   private static final int ENABLED = 8388608;
   private static final int KEYS = 4194303;
   private static final int[] modes = new int[]{1, 1};

   private zInput() {
   }

   public static int localMode() {
      return b.zzSprintLocal() == 0 ? 0 : 1;
   }

   public static void encode(byte[] var0) {
      if (var0.length == 3) {
         var0[2] = (byte)(var0[2] & 63 | 64 | localMode() << 7);
      }
   }

   public static int decode(int var0, int var1) {
      modes[var1] = (var0 & 4194304) == 0 ? localMode() : (var0 & 8388608) >>> 23;
      return var0 & 4194303;
   }

   public static int sprintMask(int var0) {
      return modes[var0] << 17;
   }

   public static int goalkeeperMask(int var0) {
      return 1 - modes[var0] << 17;
   }
}
