import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

public final class zCamera {
   private static final String STORE = "pes2016_camera";
   private static Graphics screen;
   private static Image world;
   private static int[] row;
   private static int[] pixels;
   private static boolean active;
   private static int vw = 240;
   private static int vh = 320;
   private static int saved = -1;
   private static int cacheW;
   private static int cacheH;
   private static final int OVERLAY_CAPACITY = 512;
   private static final byte TEXT_WORLD = 1;
   private static final byte TEXT_SCREEN = 2;
   private static final byte IMAGE_WORLD = 3;
   private static int overlayCount;
   private static final byte[] overlayKind = new byte[512];
   private static final String[] overlayText = new String[512];
   private static final Image[] overlayImage = new Image[512];
   private static final int[][] overlayArgs = new int[512][8];
   private static int[] sampleRows;
   private static Image smallTextCanvas;
   private static int[] smallSource;
   private static int[] smallOutput;

   public static int[] state(int[] var0) {
      if (var0.length != 38) {
         throw new IllegalArgumentException("camera state base");
      }

      int[] var1 = new int[40];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      var1[38] = 0;
      var1[39] = 4;
      return zPlayer.state(var1);
   }

   public static short[] table(short[] var0) {
      if (var0.length != 366) {
         throw new IllegalArgumentException("camera table base");
      }

      short[] var1 = new short[369];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      var1[366] = 463;
      var1[367] = 464;
      var1[368] = 609;
      return zPlayer.table(var1);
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
                     var7[var5++] = 122;
                  }
               }

               var0[var1] = var7;
            }
         }
      }

      return zPlayer.menus(var0);
   }

   public static String[] labels(String[] var0) {
      if (var0 != null && var0.length == 463) {
         String[] var1 = new String[468];
         System.arraycopy(var0, 0, var1, 0, var0.length);
         var1[463] = "CAMERA VIEW";
         var1[464] = "NORMAL";
         var1[465] = "Tele";
         var1[466] = "Dynamic Wide";
         var1[467] = "Blimp";
         return zPlayer.labels(var1);
      } else {
         return zPlayer.labels(var0);
      }
   }

   public static void load() {
      byte var0 = 0;
      RecordStore var1 = null;

      try {
         var1 = RecordStore.openRecordStore("pes2016_camera", true);
         if (var1.getNumRecords() > 0) {
            byte[] var2 = var1.getRecord(1);
            if (var2.length > 0 && var2[0] >= 0 && var2[0] < 4) {
               var0 = var2[0];
            }
         }
      } catch (Throwable var11) {
         var0 = 0;
      } finally {
         if (var1 != null) {
            try {
               var1.closeRecordStore();
            } catch (Throwable var10) {
            }
         }
      }

      b.zzCameraSetMode(var0);
      saved = var0;
      zPlayer.load();
   }

   public static void save() {
      int var0 = b.zzCameraMode();
      if (var0 == saved) {
         zPlayer.save();
      } else {
         RecordStore var1 = null;

         try {
            var1 = RecordStore.openRecordStore("pes2016_camera", true);
            byte[] var2 = new byte[]{(byte)var0};
            if (var1.getNumRecords() > 0) {
               var1.setRecord(1, var2, 0, 1);
            } else {
               var1.addRecord(var2, 0, 1);
            }

            saved = var0;
         } catch (Throwable var11) {
         } finally {
            if (var1 != null) {
               try {
                  var1.closeRecordStore();
               } catch (Throwable var10) {
               }
            }
         }

         zPlayer.save();
      }
   }

   public static int width() {
      return active ? vw : 240;
   }

   public static int height() {
      return active ? vh : 320;
   }

   public static int halfWidth() {
      return width() / 2;
   }

   public static int halfHeight() {
      return height() / 2;
   }

   public static int tileWidth() {
      return cacheW;
   }

   public static int tileHeight() {
      return cacheH;
   }

   public static int rightLast() {
      return 988 + width();
   }

   public static int bottomLast() {
      return 445 + height();
   }

   public static int rightExtra() {
      return 992 + width();
   }

   public static int bottomExtra() {
      return 449 + height();
   }

   public static int minX() {
      return -991 + width();
   }

   public static int minY() {
      return -414 + height();
   }

   public static int followX() {
      return width() - 45;
   }

   public static int followY() {
      return height() - 45;
   }

   public static void begin() {
      zMatchHud.begin();
      if (zPerf.trim()) {
         FontStyles.zzPerfTrim();
         zPlayer.zzPerfTrim();
      }

      if (zLowMemory.enabled() && !active) {
         world = null;
         row = null;
         pixels = null;
         sampleRows = null;
         smallTextCanvas = null;
         smallSource = null;
         smallOutput = null;
      }

      zArrow.reset();
      if (active) {
         throw new RuntimeException("nested camera");
      }

      int var0 = zPerf.camera(b.zzCameraMode());
      if (var0 != 0) {
         int var1 = var0 == 1 ? 300 : 352;
         int var2 = var0 == 1 ? 400 : 470;
         if (var0 == 3) {
            var1 = 480;
            var2 = 640;
         }

         try {
            if (world == null || vw != var1 || vh != var2) {
               Image var3 = Image.createImage(var1, var2);
               int[] var4 = new int[var1];
               int[] var5 = new int[76800];
               world = var3;
               row = var4;
               pixels = var5;
               vw = var1;
               vh = var2;
            }
         } catch (OutOfMemoryError var6) {
            world = null;
            row = null;
            pixels = null;
            return;
         }

         screen = b.zzCameraGraphics();
         active = true;
         Graphics var7 = world.getGraphics();
         var7.setClip(0, 0, vw, vh);
         var7.setColor(0);
         var7.fillRect(0, 0, vw, vh);
         b.zzCameraSetGraphics(var7);
      }
   }

   private static int addOverlay(int var0) {
      if (overlayCount >= 512) {
         return -1;
      }

      int var1 = overlayCount++;
      overlayKind[var1] = (byte)var0;
      return var1;
   }

   private static void clearOverlays() {
      for (int var0 = 0; var0 < overlayCount; var0++) {
         overlayText[var0] = null;
         overlayImage[var0] = null;
      }

      overlayCount = 0;
   }

   private static int mapX(int var0, int var1) {
      return (int)(var0 * 240L / var1);
   }

   private static int mapY(int var0, int var1) {
      return (int)(var0 * 320L / var1);
   }

   public static void label(String var0, int var1, int var2, int var3) {
      if (!active) {
         b.a(var0, var1, var2, var3);
      } else {
         int var4 = addOverlay(1);
         if (var4 < 0) {
            b.a(var0, var1, var2, var3);
         } else {
            overlayText[var4] = var0;
            overlayArgs[var4][0] = var1;
            overlayArgs[var4][1] = var2;
            overlayArgs[var4][2] = var3;
         }
      }
   }

   public static void fixedLabel(String var0, int var1, int var2, int var3) {
      if (zPlayer.namesVisible()) {
         if (!active) {
            zPlayer.text(var0, var1, var2, var3);
         } else {
            int var4 = addOverlay(2);
            if (var4 < 0) {
               zPlayer.text(var0, var1, var2, var3);
            } else {
               overlayText[var4] = var0;
               overlayArgs[var4][0] = var1;
               overlayArgs[var4][1] = var2;
               overlayArgs[var4][2] = var3;
            }
         }
      }
   }

   public static void playerMarker(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (zPlayer.visible()) {
         if (active && var0 == b.zzCameraGraphics()) {
            int var10 = addOverlay(3);
            if (var10 >= 0) {
               overlayImage[var10] = var1;
               overlayArgs[var10][0] = var2;
               overlayArgs[var10][1] = var3;
               overlayArgs[var10][2] = var4;
               overlayArgs[var10][3] = var5;
               overlayArgs[var10][4] = var6;
               overlayArgs[var10][5] = var7;
               overlayArgs[var10][6] = var8;
               overlayArgs[var10][7] = var9;
               return;
            }
         }

         zPlayer.region(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   private static void replayOverlays(Graphics var0, int var1, int var2) {
      int var3 = overlayCount;

      try {
         for (int var4 = 0; var4 < var3; var4++) {
            int[] var5 = overlayArgs[var4];
            if (overlayKind[var4] == 1) {
               b.a(overlayText[var4], mapX(var5[0], var1), mapY(var5[1], var2), var5[2]);
            } else if (overlayKind[var4] == 2) {
               b.a(overlayText[var4], var5[0], var5[1], var5[2]);
            } else if (overlayKind[var4] == 3) {
               var0.drawRegion(overlayImage[var4], var5[0], var5[1], var5[2], var5[3], var5[4], mapX(var5[5], var1), mapY(var5[6], var2), var5[7]);
            }
         }
      } finally {
         clearOverlays();
      }
   }

   public static Image terrainImage() {
      cacheW = zPerf.terrainW();
      cacheH = zPerf.terrainH();
      return Image.createImage(cacheW, cacheH);
   }

   public static void region(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (var2 >= 0 && var3 >= 0 && var4 >= 0 && var5 >= 0 && var2 + var4 <= var1.getWidth() && var3 + var5 <= var1.getHeight()) {
         var0.drawRegion(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      } else {
         throw new IllegalArgumentException(
            "Camera terrain region " + var2 + "," + var3 + "," + var4 + "," + var5 + " image " + var1.getWidth() + "x" + var1.getHeight()
         );
      }
   }

   public static void clip(Graphics var0, int var1, int var2, int var3, int var4) {
      if (active && var0 == b.zzCameraGraphics() && var1 == 0 && var2 == 0 && var3 == 240 && var4 == 320) {
         var3 = vw;
         var4 = vh;
      }

      var0.setClip(var1, var2, var3, var4);
   }

   public static int edgeRight() {
      return width() - 5;
   }

   public static int edgeBottom() {
      return height() - 5;
   }

   public static void edgeMarker(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (zArrow.enabled()) {
         var1 = zArrow.sprite();
         var2 = 0;
         var3 = var3 != 0 ? 6 : 0;
      }

      int var10 = overlayCount;
      zMatchHud.edgeWorld(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      if (active && var0 == b.zzCameraGraphics() && overlayCount > var10) {
         overlayKind[var10] = 4;
      }
   }

   private static void filteredWorld() {
      if (sampleRows == null || sampleRows.length < vw * 3) {
         sampleRows = new int[vw * 3];
      }

      int var0 = vw * vh;

      for (int var1 = 0; var1 < 320; var1++) {
         int var2 = var1 * vh;
         int var3 = var2 + vh;
         int var4 = var2 / 320;
         int var5 = (var3 - 1) / 320;
         world.getRGB(sampleRows, 0, vw, 0, var4, vw, var5 - var4 + 1);

         for (int var6 = 0; var6 < 240; var6++) {
            int var7 = var6 * vw;
            int var8 = var7 + vw;
            int var9 = var7 / 240;
            int var10 = (var8 - 1) / 240;
            int var11 = 0;
            int var12 = 0;
            int var13 = 0;

            for (int var14 = var4; var14 <= var5; var14++) {
               int var15 = var14 * 320;
               if (var15 < var2) {
                  var15 = var2;
               }

               int var16 = (var14 + 1) * 320;
               if (var16 > var3) {
                  var16 = var3;
               }

               int var17 = var16 - var15;
               int var18 = (var14 - var4) * vw;

               for (int var19 = var9; var19 <= var10; var19++) {
                  int var20 = var19 * 240;
                  if (var20 < var7) {
                     var20 = var7;
                  }

                  int var21 = (var19 + 1) * 240;
                  if (var21 > var8) {
                     var21 = var8;
                  }

                  int var22 = (var21 - var20) * var17;
                  int var23 = sampleRows[var18 + var19];
                  var11 += (var23 >> 16 & 0xFF) * var22;
                  var12 += (var23 >> 8 & 0xFF) * var22;
                  var13 += (var23 & 0xFF) * var22;
               }
            }

            pixels[var1 * 240 + var6] = 0xFF000000 | (var11 + var0 / 2) / var0 << 16 | (var12 + var0 / 2) / var0 << 8 | (var13 + var0 / 2) / var0;
         }
      }
   }

   public static void end() {
      if (!active) {
         zMatchHud.flush(b.zzCameraGraphics());
      } else {
         Graphics var0 = screen;
         int var1 = vw;
         int var2 = vh;
         boolean var3 = false;

         try {
            filteredWorld();
            var0.setClip(0, 0, 240, 320);
            var0.drawRGB(pixels, 0, 240, 0, 0, 240, 320, false);
            var3 = true;
         } finally {
            active = false;
            screen = null;
            b.zzCameraSetGraphics(var0);
            if (!var3) {
               clearOverlays();
            }
         }

         replayFixedOverlays(var0, var1, var2);
         zMatchHud.flush(b.zzCameraGraphics());
      }
   }

   public static void playerName(String var0, int var1, int var2, int var3) {
      if (zPlayer.namesVisible()) {
         int var4 = var1 - 36;
         int var5 = var2 + 14;
         if (active) {
            var4 = mapX(var4, vw);
            var5 = mapY(var5, vh);
            int var6 = addOverlay(5);
            if (var6 >= 0) {
               overlayText[var6] = var0;
               overlayArgs[var6][0] = var4;
               overlayArgs[var6][1] = var5 - 2;
               overlayArgs[var6][2] = 33;
            } else {
               smallName(b.zzCameraGraphics(), var0, var4, var5 - 2, 33);
            }
         } else {
            smallName(b.zzCameraGraphics(), var0, var4, var5 - 2, 33);
         }
      }
   }

   static void smallName(Graphics var0, String var1, int var2, int var3, int var4) {
      if (FontStyles.style() != 0) {
         FontStyles.name(var0, var1, var2, var3, var4);
      } else if (zPlayer.namesVisible()) {
         if (smallTextCanvas == null) {
            smallTextCanvas = Image.createImage(256, 32);
         }

         Graphics var5 = b.zzCameraGraphics();
         Graphics var6 = smallTextCanvas.getGraphics();
         var6.setClip(0, 0, 256, 32);
         var6.setColor(16711935);
         var6.fillRect(0, 0, 256, 32);

         try {
            b.zzCameraSetGraphics(var6);
            b.a(var1, 128, 4, 17);
         } finally {
            b.zzCameraSetGraphics(var5);
         }

         if (smallSource == null) {
            smallSource = new int[8192];
         }

         smallTextCanvas.getRGB(smallSource, 0, 256, 0, 0, 256, 32);
         int var7 = 256;
         int var8 = -1;
         int var9 = 32;
         int var10 = -1;

         for (int var11 = 0; var11 < 32; var11++) {
            for (int var12 = 0; var12 < 256; var12++) {
               int var13 = var11 * 256 + var12;
               int var14 = smallSource[var13];
               if ((var14 & 16777215) == 16711935) {
                  smallSource[var13] = 0;
               } else {
                  if (var12 < var7) {
                     var7 = var12;
                  }

                  if (var12 > var8) {
                     var8 = var12;
                  }

                  if (var11 < var9) {
                     var9 = var11;
                  }

                  if (var11 > var10) {
                     var10 = var11;
                  }
               }
            }
         }

         if (var8 >= var7) {
            smallPixels(var0, 256, var7, var9, var8 - var7 + 1, var10 - var9 + 1, var2, var3, var4, false);
         }
      }
   }

   private static void smallMarker(Graphics var0, Image var1, int[] var2, int var3, int var4) {
      if (!FontStyles.markerBridge(var0, var1, var2, var3, var4)) {
         Image var5 = Image.createImage(var1, var2[0], var2[1], var2[2], var2[3], var2[4]);
         int var6 = var5.getWidth();
         int var7 = var5.getHeight();
         if (smallSource == null || smallSource.length < var6 * var7) {
            smallSource = new int[var6 * var7 > 8192 ? var6 * var7 : 8192];
         }

         var5.getRGB(smallSource, 0, var6, 0, 0, var6, var7);
         smallPixels(var0, var6, 0, 0, var6, var7, var3, var4, var2[7], false);
      }
   }

   private static void smallPixels(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      zPlayer.namePixels(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private static void replayFixedOverlays(Graphics var0, int var1, int var2) {
      zArrow.flush(var0);
      int var3 = overlayCount;

      try {
         for (int var4 = 0; var4 < var3; var4++) {
            int[] var5 = overlayArgs[var4];
            byte var6 = overlayKind[var4];
            if (var6 == 1) {
               zPlayer.text(overlayText[var4], mapX(var5[0], var1), mapY(var5[1], var2), var5[2]);
            } else if (var6 == 2) {
               zPlayer.text(overlayText[var4], var5[0], var5[1], var5[2]);
            } else if (var6 == 5) {
               smallName(var0, overlayText[var4], var5[0], var5[1], var5[2]);
            } else if (var6 == 3 || var6 == 4) {
               int var7 = mapX(var5[5], var1);
               int var8 = mapY(var5[6], var2);
               int var9 = var5[7];
               if (var6 == 3 && var1 == 480 && var2 == 640) {
                  smallMarker(var0, overlayImage[var4], var5, var7, var8);
               } else {
                  if (var6 == 4) {
                     int var10 = var5[4] >= 4 ? var5[3] : var5[2];
                     int var11 = var5[4] >= 4 ? var5[2] : var5[3];
                     if ((var9 & 8) != 0) {
                        var7 -= var10;
                     } else if ((var9 & 1) != 0) {
                        var7 -= var10 / 2;
                     }

                     if ((var9 & 32) != 0) {
                        var8 -= var11;
                     } else if ((var9 & 2) != 0) {
                        var8 -= var11 / 2;
                     }

                     if (var7 < 0) {
                        var7 = 0;
                     }

                     if (var7 > 240 - var10) {
                        var7 = 240 - var10;
                     }

                     if (var8 < 0) {
                        var8 = 0;
                     }

                     if (var8 > 320 - var11) {
                        var8 = 320 - var11;
                     }

                     var9 = 20;
                  }

                  zPlayer.region(var0, overlayImage[var4], var5[0], var5[1], var5[2], var5[3], var5[4], var7, var8, var9);
               }
            }
         }
      } finally {
         clearOverlays();
      }
   }

   public static int[] zzPlayerSource() {
      return smallSource;
   }

   public static void zzPlayerText(Graphics var0, String var1, int var2, int var3, int var4) {
      smallName(var0, var1, var2, var3, var4);
   }

   public static boolean zzArrowActive() {
      return active;
   }

   public static int zzArrowX(int var0) {
      return active ? mapX(var0, vw) : var0;
   }

   public static int zzArrowY(int var0) {
      return active ? mapY(var0, vh) : var0;
   }
}
