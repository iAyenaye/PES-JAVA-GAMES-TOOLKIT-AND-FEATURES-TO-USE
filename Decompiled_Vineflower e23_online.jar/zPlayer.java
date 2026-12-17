import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class zPlayer {
   public static final String STORE = "pes2016_player";
   private static int savedMode = -1;
   private static int savedSize = -1;
   private static int savedStyle = -1;
   private static int[] output;

   public static int[] state(int[] var0) {
      int[] var1 = new int[46];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      var1[40] = 1;
      var1[41] = 6;
      var1[42] = 2;
      var1[43] = 5;
      var1[44] = 0;
      var1[45] = 6;
      return zLowMemory.state(var1);
   }

   public static short[] table(short[] var0) {
      short[] var1 = new short[378];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      var1[369] = 468;
      var1[370] = 478;
      var1[371] = 641;
      var1[372] = 472;
      var1[373] = 473;
      var1[374] = 673;
      var1[375] = 469;
      var1[376] = 484;
      var1[377] = 705;
      return zLowMemory.table(var1);
   }

   public static short[][] menus(short[][] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         short[] var2 = var0[var1];
         if (var2 != null) {
            int var3 = 0;

            for (int var4 = 0; var4 < var2.length; var4++) {
               if (var2[var4] == 122) {
                  var3++;
               }
            }

            if (var3 != 0) {
               short[] var7 = new short[var2.length + 3 * var3];
               int var5 = 0;

               for (int var6 = 0; var6 < var2.length; var6++) {
                  var7[var5++] = var2[var6];
                  if (var2[var6] == 122) {
                     var7[var5++] = 123;
                     var7[var5++] = 124;
                     var7[var5++] = 125;
                  }
               }

               var0[var1] = var7;
            }
         }
      }

      return zLowMemory.menus(var0);
   }

   public static String[] labels(String[] var0) {
      if (var0 != null && var0.length == 468) {
         String[] var1 = new String[490];
         System.arraycopy(var0, 0, var1, 0, var0.length);
         var1[468] = "PLAYER";
         var1[469] = "FONT STYLE";
         var1[470] = "OFF";
         var1[471] = "P1/P2 ONLY";
         var1[472] = "SIZE";
         var1[473] = "50%";
         var1[474] = "75%";
         var1[475] = "100%";
         var1[476] = "125%";
         var1[477] = "150%";
         var1[478] = "P1/P2";
         var1[479] = "P1/P2 + NAME";
         var1[480] = "INDICATOR";
         var1[481] = "INDICATOR + NAME";
         var1[482] = "OFF";
         var1[483] = "NAME";

         for (int var2 = 0; var2 < 6; var2++) {
            var1[484 + var2] = FontStyles.LABELS[var2];
         }

         return zLowMemory.labels(var1);
      } else {
         return zLowMemory.labels(var0);
      }
   }

   public static boolean visible() {
      int var0 = b.zzPlayerMode();
      return var0 == 0 || var0 == 2 || var0 == 3 || var0 == 4;
   }

   public static boolean namesVisible() {
      return zLowMemory.enabled() ? false : b.zzPlayerMode() == 0 || b.zzPlayerMode() == 3 || b.zzPlayerMode() == 5;
   }

   public static int percent() {
      if (zLowMemory.enabled()) {
         return 100;
      }

      int var0 = b.zzPlayerSize();
      return var0 >= 0 && var0 < 5 ? 50 + 25 * var0 : 100;
   }

   public static int dimension(int var0) {
      int var1 = (var0 * percent() + 50) / 100;
      return var1 < 1 ? 1 : var1;
   }

   public static void load() {
      byte var0 = 0;
      byte var1 = 2;
      byte var2 = 0;
      RecordStore var3 = null;

      try {
         var3 = RecordStore.openRecordStore("pes2016_player", true);
         if (var3.getNumRecords() > 0) {
            byte[] var4 = var3.getRecord(1);
            if (var4.length >= 2) {
               if (var4[0] >= 0 && var4[0] < 6) {
                  var0 = var4[0];
               }

               if (var4[1] >= 0 && var4[1] < 5) {
                  var1 = var4[1];
               }

               if (var4.length >= 3 && var4[2] >= 0 && var4[2] < 6) {
                  var2 = var4[2];
               }
            }
         }
      } catch (Throwable var12) {
      } finally {
         if (var3 != null) {
            try {
               var3.closeRecordStore();
            } catch (Throwable var11) {
            }
         }
      }

      b.zzPlayerSetMode(var0);
      b.zzPlayerSetSize(var1);
      b.zzFontSetStyle(var2);
      savedMode = var0;
      savedSize = var1;
      savedStyle = var2;
      zLowMemory.load();
   }

   public static void save() {
      zLowMemory.save();
      int var0 = b.zzPlayerMode();
      int var1 = b.zzPlayerSize();
      int var2 = FontStyles.style();
      if (var0 != savedMode || var1 != savedSize || var2 != savedStyle) {
         RecordStore var3 = null;

         try {
            var3 = RecordStore.openRecordStore("pes2016_player", true);
            byte[] var4 = new byte[]{(byte)var0, (byte)var1, (byte)var2};
            if (var3.getNumRecords() > 0) {
               var3.setRecord(1, var4, 0, 3);
            } else {
               var3.addRecord(var4, 0, 3);
            }

            savedMode = var0;
            savedSize = var1;
            savedStyle = var2;
         } catch (Throwable var13) {
         } finally {
            if (var3 != null) {
               try {
                  var3.closeRecordStore();
               } catch (Throwable var12) {
               }
            }
         }
      }
   }

   public static void pixels(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      if (visible() && var1 > 0 && var4 > 0 && var5 > 0) {
         int var10 = dimension(var4);
         int var11 = dimension(var5);
         int var12 = var10 * var11;
         int[] var13 = zCamera.zzPlayerSource();
         if (output == null || output.length < var12) {
            output = new int[var12 > 8192 ? var12 : 8192];
         }

         for (int var14 = 0; var14 < var11; var14++) {
            int var15 = (int)((2L * var14 + 1L) * var5 / (2L * var11));
            if (var15 >= var5) {
               var15 = var5 - 1;
            }

            for (int var16 = 0; var16 < var10; var16++) {
               int var17 = (int)((2L * var16 + 1L) * var4 / (2L * var10));
               if (var17 >= var4) {
                  var17 = var4 - 1;
               }

               output[var14 * var10 + var16] = var13[(var3 + var15) * var1 + var2 + var17];
            }
         }

         if ((var8 & 8) != 0) {
            var6 -= var10;
         } else if ((var8 & 1) != 0) {
            var6 -= var10 / 2;
         }

         if ((var8 & 32) != 0) {
            var7 -= var11;
         } else if ((var8 & 2) != 0) {
            var7 -= var11 / 2;
         }

         if (var9 && !zArrow.centeredPair()) {
            if (var6 > 240 - var10) {
               var6 = 240 - var10;
            }

            if (var7 > 320 - var11) {
               var7 = 320 - var11;
            }

            if (var6 < 0) {
               var6 = 0;
            }

            if (var7 < 0) {
               var7 = 0;
            }
         }

         var0.drawRGB(output, 0, var10, var6, var7, var10, var11, true);
      }
   }

   public static void region(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (zLowMemory.enabled()) {
         if (visible()) {
            var0.drawRegion(var1, var2, var3, var4, var5, var6, var7, var8, var9);
         }
      } else if (visible()) {
         if (!FontStyles.marker(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9)) {
            if (percent() == 100 && !zArrow.enabled()) {
               var0.drawRegion(var1, var2, var3, var4, var5, var6, var7, var8, var9);
            } else {
               Image var10 = Image.createImage(var1, var2, var3, var4, var5, var6);
               int var11 = var10.getWidth();
               int var12 = var10.getHeight();
               int[] var13 = new int[var11 * var12];
               var10.getRGB(var13, 0, var11, 0, 0, var11, var12);
               int var14 = dimension(var11);
               int var15 = dimension(var12);
               int[] var16 = new int[var14 * var15];

               for (int var17 = 0; var17 < var15; var17++) {
                  for (int var18 = 0; var18 < var14; var18++) {
                     int var19 = (int)((2L * var17 + 1L) * var12 / (2L * var15));
                     int var20 = (int)((2L * var18 + 1L) * var11 / (2L * var14));
                     var16[var17 * var14 + var18] = var13[var19 * var11 + var20];
                  }
               }

               if ((var9 & 8) != 0) {
                  var7 -= var14;
               } else if ((var9 & 1) != 0) {
                  var7 -= var14 / 2;
               }

               if ((var9 & 32) != 0) {
                  var8 -= var15;
               } else if ((var9 & 2) != 0) {
                  var8 -= var15 / 2;
               }

               if (!zArrow.centeredPair()) {
                  if (var7 > 240 - var14) {
                     var7 = 240 - var14;
                  }

                  if (var8 > 320 - var15) {
                     var8 = 320 - var15;
                  }

                  if (var7 < 0) {
                     var7 = 0;
                  }

                  if (var8 < 0) {
                     var8 = 0;
                  }
               }

               var0.drawRGB(var16, 0, var14, var7, var8, var14, var15, true);
            }
         }
      }
   }

   public static void text(String var0, int var1, int var2, int var3) {
      if (namesVisible()) {
         if (FontStyles.style() != 0) {
            FontStyles.text(var0, var1, var2, var3);
         } else {
            if (percent() == 100) {
               b.a(var0, var1, var2, var3);
            } else {
               zCamera.zzPlayerText(b.zzCameraGraphics(), var0, var1, var2, var3);
            }
         }
      }
   }

   public static void zzPerfTrim() {
      output = null;
   }

   public static void namePixels(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      if (namesVisible() && var1 > 0 && var4 > 0 && var5 > 0) {
         int var10 = dimension(var4);
         int var11 = dimension(var5);
         int var12 = var10 * var11;
         int[] var13 = zCamera.zzPlayerSource();
         if (output == null || output.length < var12) {
            output = new int[var12 > 8192 ? var12 : 8192];
         }

         for (int var14 = 0; var14 < var11; var14++) {
            int var15 = (int)((2L * var14 + 1L) * var5 / (2L * var11));
            if (var15 >= var5) {
               var15 = var5 - 1;
            }

            for (int var16 = 0; var16 < var10; var16++) {
               int var17 = (int)((2L * var16 + 1L) * var4 / (2L * var10));
               if (var17 >= var4) {
                  var17 = var4 - 1;
               }

               output[var14 * var10 + var16] = var13[(var3 + var15) * var1 + var2 + var17];
            }
         }

         if ((var8 & 8) != 0) {
            var6 -= var10;
         } else if ((var8 & 1) != 0) {
            var6 -= var10 / 2;
         }

         if ((var8 & 32) != 0) {
            var7 -= var11;
         } else if ((var8 & 2) != 0) {
            var7 -= var11 / 2;
         }

         if (var9 && !zArrow.centeredPair()) {
            if (var6 > 240 - var10) {
               var6 = 240 - var10;
            }

            if (var7 > 320 - var11) {
               var7 = 320 - var11;
            }

            if (var6 < 0) {
               var6 = 0;
            }

            if (var7 < 0) {
               var7 = 0;
            }
         }

         var0.drawRGB(output, 0, var10, var6, var7, var10, var11, true);
      }
   }
}
