import javax.microedition.rms.RecordStore;

public final class zSprint {
   private static final String STORE = "pes2016_sprint";

   public static int load() {
      RecordStore var0 = null;
      byte var1 = 1;

      try {
         var0 = RecordStore.openRecordStore("pes2016_sprint", true);
         if (var0.getNumRecords() > 0) {
            byte[] var2 = new byte[1];
            var0.getRecord(1, var2, 0);
            var1 = (byte)(var2[0] == 0 ? 0 : 1);
         }
      } catch (Throwable var4) {
      }

      if (var0 != null) {
         try {
            var0.closeRecordStore();
         } catch (Throwable var3) {
         }
      }

      return var1;
   }

   public static void save(int var0) {
      RecordStore var1 = null;

      try {
         var1 = RecordStore.openRecordStore("pes2016_sprint", true);
         byte[] var2 = new byte[]{(byte)(var0 == 0 ? 0 : 1)};
         if (var1.getNumRecords() > 0) {
            var1.setRecord(1, var2, 0, 1);
         } else {
            var1.addRecord(var2, 0, 1);
         }
      } catch (Throwable var4) {
      }

      if (var1 != null) {
         try {
            var1.closeRecordStore();
         } catch (Throwable var3) {
         }
      }
   }
}
