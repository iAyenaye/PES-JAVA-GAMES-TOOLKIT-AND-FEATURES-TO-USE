import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class zMatchHud {
   private static final int[] PARTS = new int[]{1, 2, 3, 4, 5, 7};
   private static final int[] x = new int[3];
   private static final int[] y = new int[3];
   private static final int[] kind = new int[3];
   private static final boolean[] used = new boolean[3];
   private static final String[] name = new String[3];
   private static final Image[] badge = new Image[2];
   private static int badgeKey = -1;
   private static int precipitation;
   private static int phase;
   private static final int[][] edges = new int[32][6];
   private static int edgeCount;
   private static Image barSource;
   private static Image barBlank;
   private static final Image[] barBadge = new Image[2];
   private static int barStyle = -1;
   private static final int P1 = 1;
   private static final int P2 = 2;
   private static final int BLINK = 3;
   private static final int GREEN = 4;
   private static final int RED = 5;
   private static final int WHITE = 6;
   private static final int AWAY_NAME_LEFT = 120;
   private static final int AWAY_NAME_RIGHT = 218;
   private static final int AWAY_NAME_TOP = 297;
   private static final int AWAY_NAME_BOTTOM = 308;
   private static final int NAME_CENTER_Y = 303;

   static void begin() {
      precipitation = 0;
      edgeCount = 0;
      if (zLowMemory.enabled()) {
         barSource = null;
         barBlank = null;
         barBadge[0] = null;
         barBadge[1] = null;
         barStyle = -1;
      }

      for (int var0 = 0; var0 < used.length; var0++) {
         used[var0] = false;
         name[var0] = null;
      }

      if (zLowMemory.enabled()) {
         badge[0] = null;
         badge[1] = null;
         badgeKey = -1;
      }
   }

   static void weather(int var0, boolean var1, boolean var2) {
      precipitation = var0;
      if (!var1 || var2) {
         phase = (phase + 1) % 320;
      }
   }

   private static c at(c[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : null;
   }

   static void offer(c var0, int var1, int var2) {
      boolean var3 = zArrow.enabled();
      boolean var4 = zPlayer.visible();
      boolean var5 = zPlayer.namesVisible();
      if (var4 || var5) {
         byte var6;
         int var7;
         if (g.zzHudLocalActive() && var0 == at(g.zzHudLocalPlayers(), b.zzHudP1Index())) {
            var6 = 0;
            var7 = var3 ? 4 : 1;
         } else if (g.zzHudRemoteActive() && var0 == at(g.zzHudRemotePlayers(), b.zzHudP2Index())) {
            var6 = 1;
            var7 = var3 ? 5 : ((var0.zzHudStatus() & 1) == 0 ? 2 : 3);
         } else {
            if (!g.zzHudRemoteActive() || var0 != at(g.zzHudReceivers(), b.zzHudP1Index())) {
               return;
            }

            if (!var4 && (!var5 || b.zzPlayerMode() != 0)) {
               return;
            }

            var6 = 2;
            var7 = var3 ? 6 : 1;
            var5 = var5 && b.zzPlayerMode() == 0;
         }

         d var8 = var0.zzHudSprite();
         byte[][] var9 = var8.zzHudRegions();
         int var10 = Integer.MAX_VALUE;
         int var11 = var1;

         for (int var12 = 0; var12 < PARTS.length; var12++) {
            int var13 = PARTS[var12];
            if (var9 != null && var13 < var9.length && var9[var13] != null) {
               int var14 = var8.zzHudFrame(var13);
               int var15 = var8.zzHudAtlas(var14);
               byte[] var16 = var9[var13];
               if (var15 >= 0 && var15 + 3 < var16.length) {
                  int var17 = var16[var15 + 2] & 255;
                  int var18 = var16[var15 + 3] & 255;
                  if (var17 != 0 && var18 != 0) {
                     int var19 = var2 + var8.zzHudY(var13);
                     if (var19 < var10) {
                        var10 = var19;
                        int var20 = (var8.zzHudTransform(var14, true) & 4) == 0 ? var17 : var18;
                        var11 = var1 + var8.zzHudX(var13) + var20 / 2;
                     }
                  }
               }
            }
         }

         if (var10 == Integer.MAX_VALUE) {
            var10 = var2 - 36;
         }

         record(var6, zCamera.zzArrowX(var11), zCamera.zzArrowY(var10), var5 && var7 != 3 ? var0.zzHudName() : null, var4 ? var7 : 0);
      }
   }

   static void record(int var0, int var1, int var2, String var3, int var4) {
      x[var0] = var1;
      y[var0] = var2;
      name[var0] = var3;
      kind[var0] = var4;
      used[var0] = true;
   }

   private static Image badge(int var0, int var1) {
      int var2 = b.zzPlayerSize();
      if (var2 < 0 || var2 > 4) {
         var2 = 2;
      }

      int var3 = var1 * 5 + var2;
      if (badgeKey != var3) {
         badge[0] = null;
         badge[1] = null;
         badgeKey = var3;
      }

      if (badge[var0 - 1] == null) {
         badge[var0 - 1] = FontStyles.render(var0 == 1 ? "P1" : "P2", var1, var2, var0);
      }

      return badge[var0 - 1];
   }

   private static void drawPlayer(Graphics var0, int var1) {
      int var2 = x[var1];
      int var3 = y[var1];
      int var4 = kind[var1];
      if (var2 >= 0 && var2 < 240 && var3 >= 0 && var3 < 320) {
         int var5 = var3 - 2;
         int var6 = 0;
         if (var4 == 1 || var4 == 2 || var4 == 3) {
            int var9 = zLowMemory.enabled() ? 0 : FontStyles.style();
            if (var9 != 0) {
               Image var8 = badge(var4 == 1 ? 1 : 2, var9);
               var6 = var8.getHeight();
               var0.drawImage(var8, var2 - var8.getWidth() / 2, var5 - var6, 20);
            } else if (g.zzHudBadges() != null) {
               zPlayer.region(var0, g.zzHudBadges(), 0, (var4 - 1) * 6, 10, 6, 0, var2, var5, 33);
               var6 = zPlayer.dimension(6);
            }
         } else if (var4 != 0) {
            Image var7 = var4 == 4 ? zArrow.controlledSprite() : zArrow.sprite();
            zPlayer.region(var0, var7, 0, var4 == 5 ? 6 : 0, 10, 6, 0, var2, var5, 33);
            var6 = zPlayer.dimension(6);
         }

         if (name[var1] != null && name[var1].length() != 0) {
            int var10 = var5 - (var6 == 0 ? 0 : var6 + 2);
            if (var10 > 0) {
               zCamera.smallName(var0, name[var1], var2, var10, 33);
            }
         }
      }
   }

   private static int clamp(int var0, int var1) {
      return var0 < 0 ? 0 : (var0 > var1 ? var1 : var0);
   }

   private static void edge(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      Image var7 = badge(var1 == 0 ? 1 : 2, var6);
      int var8 = var7.getWidth();
      int var9 = var7.getHeight();
      if (var2 == 5) {
         var3 = 0;
      } else if (var2 == 6) {
         var3 = 240 - var8;
      } else if ((var5 & 8) != 0) {
         var3 -= var8;
      } else if ((var5 & 1) != 0) {
         var3 -= var8 / 2;
      }

      if ((var5 & 32) != 0) {
         var4 -= var9;
      } else if ((var5 & 2) != 0) {
         var4 -= var9 / 2;
      }

      var0.drawImage(var7, clamp(var3, 240 - var8), clamp(var4, 320 - var9), 20);
   }

   static void edgeWorld(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      int var10 = FontStyles.style();
      if (var10 != 0 && !zLowMemory.enabled() && !zArrow.enabled() && zPlayer.visible() && var4 == 10 && var5 == 6 && (var3 == 0 || var3 == 6 || var3 == 12)) {
         if (!zCamera.zzArrowActive() || var0 != b.zzCameraGraphics()) {
            edge(var0, var3, var6, var7, var8, var9, var10);
         } else if (edgeCount < edges.length) {
            int[] var11 = edges[edgeCount++];
            var11[0] = var3;
            var11[1] = var6;
            var11[2] = zCamera.zzArrowX(var7);
            var11[3] = zCamera.zzArrowY(var8);
            var11[4] = var9;
            var11[5] = var10;
         }
      } else {
         zCamera.playerMarker(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   static void drawBar(Graphics var0, Image var1, int var2, int var3, int var4) {
      int var5 = FontStyles.style();
      if (var5 != 0 && !zLowMemory.enabled() && !zArrow.enabled() && zPlayer.visible() && var4 == 20 && var1.getWidth() == 240 && var1.getHeight() == 22) {
         if (barSource != var1) {
            int[] var6 = new int[5280];
            var1.getRGB(var6, 0, 240, 0, 0, 240, 22);

            for (int var7 = 7; var7 <= 14; var7++) {
               for (int var8 = 0; var8 < 15; var8++) {
                  var6[var7 * 240 + 3 + var8] = 0;
                  var6[var7 * 240 + 222 + var8] = 0;
               }
            }

            barBlank = Image.createRGBImage(var6, 240, 22, true);
            barSource = var1;
         }

         if (barStyle != var5) {
            for (int var9 = 0; var9 < 2; var9++) {
               String var11 = var9 == 0 ? "P1" : "P2";
               Image var13 = FontStyles.render(var11, var5, 1, var9 + 1);
               if (var13.getWidth() > 15 || var13.getHeight() > 10) {
                  var13 = FontStyles.render(var11, var5, 0, var9 + 1);
               }

               barBadge[var9] = var13;
            }

            barStyle = var5;
         }

         var0.drawImage(barBlank, var2, var3, 20);

         for (int var10 = 0; var10 < 2; var10++) {
            Image var12 = barBadge[var10];
            var0.drawImage(var12, var2 + (var10 == 0 ? 10 : 229) - var12.getWidth() / 2, var3 + 11 - var12.getHeight() / 2, 20);
         }
      } else {
         var0.drawImage(var1, var2, var3, var4);
      }
   }

   static void flush(Graphics var0) {
      if (var0 != null) {
         int var1 = var0.getColor();

         try {
            drawWeather(var0);

            for (int var2 = 0; var2 < used.length; var2++) {
               if (used[var2]) {
                  drawPlayer(var0, var2);
               }
            }

            for (int var7 = 0; var7 < edgeCount; var7++) {
               int[] var3 = edges[var7];
               edge(var0, var3[0], var3[1], var3[2], var3[3], var3[4], var3[5]);
            }
         } finally {
            var0.setColor(var1);
            begin();
         }
      }
   }

   static void drawOpponent(Graphics var0) {
      if (var0 != null) {
         String var1 = g.zzOpponentHudName();
         if (var1 != null) {
            var1 = var1.trim();
            if (var1.length() != 0) {
               int var2 = var0.getClipX();
               int var3 = var0.getClipY();
               int var4 = var0.getClipWidth();
               int var5 = var0.getClipHeight();
               int var6 = var0.getColor();
               Graphics var7 = b.zzCameraGraphics();

               try {
                  var0.setClip(120, 297, 98, 11);
                  b.zzCameraSetGraphics(var0);
                  b.a(var1, 218, 303, 10);
               } finally {
                  b.zzCameraSetGraphics(var7);
                  var0.setClip(var2, var3, var4, var5);
                  var0.setColor(var6);
               }
            }
         }
      }
   }

   private static void drawWeather(Graphics var0) {
      if (precipitation == 1 || precipitation == 2) {
         boolean var1 = precipitation == 1;
         boolean var2 = zLowMemory.enabled();
         int var3 = var1 ? (var2 ? 28 : 56) : (var2 ? 25 : 48);
         var0.setColor(var1 ? 11122382 : 16186111);

         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = var4 * 73 + var4 * var4 * 13;
            int var6 = (var5 + phase * (var1 ? 5 + var4 % 5 : 1 + var4 % 3)) % 320;
            int var7 = (var4 * 67 + var4 * var4 * 11 + var6 / (var1 ? 3 : 13)) % 240;
            if (var1) {
               var0.drawLine(var7, var6, var7 + 2, var6 + 6 + var4 % 4);
            } else {
               int var8 = var4 % 7 == 0 ? 2 : 1;
               var0.fillRect(var7, var6, var8, var8);
            }
         }
      }
   }
}
