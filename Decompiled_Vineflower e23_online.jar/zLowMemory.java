import javax.microedition.rms.RecordStore;

public final class zLowMemory {
   private static int[] values;
   private static int saved = -1;

   public static int[] state(int[] var0) {
      if (var0.length != 46) {
         throw new IllegalArgumentException("low memory state");
      }

      int[] var1 = new int[48];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      var1[46] = 0;
      var1[47] = 2;
      values = var1;
      return var1;
   }

   public static short[] table(short[] var0) {
      if (var0.length == 378 && var0[162] == 250) {
         short[] var1 = new short[381];
         System.arraycopy(var0, 0, var1, 0, var0.length);
         var1[378] = 490;
         var1[379] = 261;
         var1[380] = 737;
         return var1;
      } else {
         throw new IllegalArgumentException("low memory table");
      }
   }

   public static short[][] menus(short[][] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         short[] var2 = var0[var1];
         if (var2 != null) {
            int var3 = 0;

            for (int var4 = 0; var4 < var2.length; var4++) {
               if (var2[var4] == 54) {
                  var3++;
               }
            }

            if (var3 != 0) {
               short[] var7 = new short[var2.length + var3];
               int var5 = 0;

               for (int var6 = 0; var6 < var2.length; var6++) {
                  var7[var5++] = var2[var6];
                  if (var2[var6] == 54) {
                     var7[var5++] = 126;
                  }
               }

               var0[var1] = var7;
            }
         }
      }

      return var0;
   }

   public static String[] labels(String[] var0) {
      if (var0 != null && var0.length == 490) {
         String[] var1 = new String[491];
         System.arraycopy(var0, 0, var1, 0, var0.length);
         var1[490] = "LOW MEMORY";
         return var1;
      } else {
         return var0;
      }
   }

   public static boolean enabled() {
      return values != null && values[46] == 1;
   }

   public static void load() {
      byte var0 = 0;
      RecordStore var1 = null;

      try {
         var1 = RecordStore.openRecordStore("pes2016_low_memory", false);
         if (var1.getNumRecords() > 0) {
            byte[] var2 = var1.getRecord(1);
            if (var2.length == 1 && (var2[0] == 0 || var2[0] == 1)) {
               var0 = var2[0];
            }
         }
      } catch (Exception var11) {
      } finally {
         if (var1 != null) {
            try {
               var1.closeRecordStore();
            } catch (Exception var10) {
            }
         }
      }

      if (values != null) {
         values[46] = var0;
      }

      saved = var0;
   }

   public static void save() {
      if (values != null && saved != values[46]) {
         RecordStore var0 = null;

         try {
            var0 = RecordStore.openRecordStore("pes2016_low_memory", true);
            byte[] var1 = new byte[]{(byte)values[46]};
            if (var0.getNumRecords() > 0) {
               var0.setRecord(1, var1, 0, 1);
            } else {
               var0.addRecord(var1, 0, 1);
            }

            saved = values[46];
         } catch (Exception var10) {
         } finally {
            if (var0 != null) {
               try {
                  var0.closeRecordStore();
               } catch (Exception var9) {
               }
            }
         }
      }
   }
}
