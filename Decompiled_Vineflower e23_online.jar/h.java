import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class h {
   public static final byte[] a = new byte[18];
   private static final int[] a = new int[]{100352, 105675, 110998, 5323, 5323, 5323, 64, 64, 64};
   private static final byte[] b = new byte[]{1, 0, 2, 0, 1};
   private static Image a;
   private static byte[] c;
   private static byte[] d;
   private static Image b;
   private static byte[] e;
   private static byte[] f;
   private static Image c;
   private static byte[] g;
   private static int a;
   private static int b;
   private static int c;
   private static int d;
   private static Image d;
   private static Image e;
   private static Graphics a;
   private static int e;
   private static int f;
   private static int g;
   private static int h;
   private static int zzTerrainWidth;
   private static int zzTerrainHeight;

   public h() {
      b.a("/w");
      b.a(0, 9884);
      System.arraycopy(a, 0, b.a, 44, 18);
      int var4 = b.b[12];
      if (1 == var4) {
         System.arraycopy(b.a(9884, 522), 0, b.a, 62, 522);
      } else if (2 == var4) {
         System.arraycopy(b.a(10406, 522), 0, b.a, 62, 522);
      }

      a = b.a(584);
      c = b.a(10928, 4257);
      d = b.a(15185, 4257);
      switch (var4) {
         case 0:
            b = Image.createImage("/Latifanz/H/tribun.png");
            e = b.a(44129, 4257);
            f = b.a(56900, 4257);
            break;
         case 1:
            b = Image.createImage("/Latifanz/H/tribun.png");
            e = b.a(48386, 4257);
            f = b.a(61157, 4257);
            break;
         case 2:
            b = Image.createImage("/Latifanz/H/tribun.png");
            e = b.a(52643, 4257);
            f = b.a(65414, 4257);
      }

      if (4 == b.a) {
         c = Image.createImage("/Latifanz/H/iklan1.png");
         g = b.a(91838, 4257);
      } else if (5 == b.a) {
         c = Image.createImage("/Latifanz/H/iklan2.png");
         g = b.a(96095, 4257);
      } else {
         c = Image.createImage("/Latifanz/H/iklan3.png");
         g = b.a(87581, 4257);
      }

      byte var1 = b[b.b[16]];
      int var2 = a[var1];
      int var3 = a[var1 + 3];
      b = (a = a[var1 + 6]) - 1;
      a -= 4;
      b.a(var2, var3);
      if (var4 == 2) {
         d = Image.createImage("/Latifanz/H/lapangan salju.png");
      } else if (var4 == 1) {
         d = Image.createImage("/Latifanz/H/lapangan hujan.png");
      } else {
         d = Image.createImage("/Latifanz/H/lapangan cerah.png");
      }

      c = 50;
      d = 200;
      b.a();
      a = (e = zCamera.terrainImage()).getGraphics();
      e = 0;
      g = 0;
      f = 0;
      h = 0;
   }

   public static final void a(boolean var0) {
      c = null;
      d = null;
      e = null;
      f = null;
      g = null;
      if (var0) {
         a = null;
         b = null;
         c = null;
      }

      d = null;
      e = null;
      a = null;
   }

   public static final void a() {
      if (g.g > 989) {
         g.g = 989;
      } else if (g.g < zCamera.minX()) {
         g.g = zCamera.minX();
      }

      if (g.h > 446) {
         g.h = 446;
      } else {
         if (g.h < zCamera.minY()) {
            g.h = zCamera.minY();
         }
      }
   }

   private static final void a(int var0, int var1, int var2, int var3) {
      if (var3 >= c && var1 < d) {
         if (var1 < c) {
            var1 = c;
         }

         if (var3 > d) {
            var3 = d;
         }

         if (var0 != var2 && var1 != var3) {
            int var4 = var0 << 2;
            int var5 = var1 << 2;
            int var6 = var4 % zCamera.tileWidth();
            int var7 = var5 % zCamera.tileHeight();
            var4 -= 989;
            var5 -= 446;
            int var8 = var5 * -37744;
            var5 = 302666 + var5 * 208;
            var1 = var3 - var1;

            while (var1-- > 0) {
               int var9 = (((var3 = (var8 << 6) / var5) * 208 << 8) - -618397696) / 520018;
               int var10 = var4 * var9 >> 2;
               if ((var3 = var3 >> 3 & b) > a) {
                  var3 -= 4;
               }

               int var11 = var6;
               int var12 = var2 - var0;

               while (var12-- > 0) {
                  if (var10 >= -243712 && var10 < 243712) {
                     int var13;
                     if ((var13 = var10 >> 9 & b) > a) {
                        var13 -= 4;
                     }

                     zCamera.region(a, d, var13, var3, 4, 4, 0, var11, var7, 20);
                  }

                  var10 += var9;
                  var11 += 4;
                  if (var11 >= zCamera.tileWidth()) {
                     var11 -= zCamera.tileWidth();
                  }
               }

               var8 -= 150976;
               var5 += 832;
               var7 += 4;
               if (var7 >= zCamera.tileHeight()) {
                  var7 -= zCamera.tileHeight();
               }
            }
         }
      }
   }

   private static final void b(int var0, int var1, int var2, int var3) {
      if (var0 != var2 && var1 != var3) {
         int var4 = (var0 << 2) / 20;
         int var5 = (var1 << 2) / 20;
         int var6 = var4 * 20 % zCamera.tileWidth();
         int var7 = var5 * 20 % zCamera.tileHeight();
         int var8 = ((var2 << 2) + 19) / 20 - var4;
         int var9 = ((var3 << 2) + 19) / 20 - var5;
         int var10 = (var0 << 2) % zCamera.tileWidth();
         int var11 = (var1 << 2) % zCamera.tileHeight();
         var0 = var2 - var0 << 2;
         var1 = var3 - var1 << 2;
         var2 = var4 + var5 * 99;
         var3 = var9;

         while (var3-- > 0) {
            var4 = var6;
            var5 = var10;
            zCamera.clip(a, var5, var11, var0, var1);
            var9 = var8;

            while (var9-- > 0) {
               int var12 = c[var2] & 255;
               if (255 != var12) {
                  zCamera.region(a, a, 0, var12 * 20, 20, 20, d[var2], var4, var7, 20);
               }

               var12 = g[var2] & 255;
               if (255 != var12) {
                  zCamera.region(a, c, 0, var12 * 20, 20, 20, 0, var4, var7, 20);
               }

               var12 = e[var2] & 255;
               if (255 != var12) {
                  byte var13 = f[var2];
                  if (0 == (var13 & 8)) {
                     zCamera.region(a, b, 0, var12 * 20, 20, 20, var13 & 7, var4, var7, 20);
                  }
               }

               var2++;
               var4 += 20;
               if (var4 >= zCamera.tileWidth()) {
                  var4 -= zCamera.tileWidth();
                  var5 -= zCamera.tileWidth();
                  zCamera.clip(a, var5, var11, var0, var1);
               }
            }

            var2 += 99 - var8;
            var7 += 20;
            if (var7 >= zCamera.tileHeight()) {
               var7 -= zCamera.tileHeight();
               var11 -= zCamera.tileHeight();
               zCamera.clip(a, var5, var11, var0, var1);
            }
         }

         zCamera.clip(a, 0, 0, zCamera.tileWidth(), zCamera.tileHeight());
      }
   }

   public static final void b() {
      if (!zLowMemory.enabled()) {
         int var0 = (989 - g.g) / 20;
         int var1 = (446 - g.h) / 20;
         int var2 = (zCamera.rightLast() - g.g) / 20;
         int var3 = (zCamera.bottomLast() - g.h) / 20;
         int var4 = var2 - var0;
         int var5 = var1 * 99 + var0;
         var2 = var3 * 99 + var2;
         var3 = var5;
         var5 += var4;
         int var8;
         int var6 = var8 = var0 * 20 - (989 - g.g);
         var1 = var1 * 20 - (446 - g.h);

         while (true) {
            byte var7 = f[var3];
            if (0 != (var7 & 8)) {
               zCamera.region(b.a, b, 0, (e[var3] & 255) * 20, 20, 20, var7 & 7, var6, var1, 20);
            }

            if (var5 == var3) {
               if (var2 == var3) {
                  return;
               }

               var5 = (var3 += 99 - var4) + var4;
               var6 = var8;
               var1 += 20;
            } else {
               var3++;
               var6 += 20;
            }
         }
      }
   }

   public static final void c() {
      zzPerfSync();
      if (zCamera.width() != zzTerrainWidth || zCamera.height() != zzTerrainHeight) {
         f = Integer.MIN_VALUE;
         h = Integer.MIN_VALUE;
         zzTerrainWidth = zCamera.width();
         zzTerrainHeight = zCamera.height();
      }

      int var0 = 989 - g.g >> 2;
      int var1 = 446 - g.h >> 2;
      int var2 = zCamera.rightExtra() - g.g >> 2;
      int var3 = zCamera.bottomExtra() - g.h >> 2;
      if (var0 != e || var1 != g || var2 != f || var3 != h) {
         if (var0 < f && var2 > e && var1 < h && var3 > g) {
            int var4;
            int var5;
            if (var1 < g) {
               a(var0, var1, var2, g);
               b(var0, var1, var2, g);
               var4 = g;
               var5 = var3;
            } else {
               a(var0, h, var2, var3);
               b(var0, h, var2, var3);
               var4 = var1;
               var5 = h;
            }

            if (var0 < e) {
               a(var0, var4, e, var5);
               b(var0, var4, e, var5);
            } else {
               a(f, var4, var2, var5);
               b(f, var4, var2, var5);
            }
         } else {
            a(var0, var1, var2, var3);
            b(var0, var1, var2, var3);
         }

         e = var0;
         f = var2;
         g = var1;
         h = var3;
      }

      int var11;
      if ((var11 = (g.g - 989) % zCamera.tileWidth()) < 0) {
         var11 += zCamera.tileWidth();
      }

      int var12;
      if ((var12 = (g.h - 446) % zCamera.tileHeight()) < 0) {
         var12 += zCamera.tileHeight();
      }

      var0 = zCamera.width() - var11;
      var1 = zCamera.height() - var12;
      var2 = zCamera.tileWidth() - var11;
      var3 = zCamera.tileHeight() - var12;
      int var6 = var12;
      if (var1 >= 0) {
         if (var0 >= 0) {
            zCamera.region(b.a, e, 0, 0, var0, var1, 0, var11, var6, 20);
         }

         zCamera.region(b.a, e, var2, 0, var11, var1, 0, var11, var6, 24);
      }

      if (var0 >= 0) {
         zCamera.region(b.a, e, 0, var3, var0, var12, 0, var11, var6, 36);
      }

      zCamera.region(b.a, e, var2, var3, var11, var12, 0, var11, var6, 40);
   }

   private static void zzPerfSync() {
      if (e != null && (e.getWidth() != zPerf.terrainW() || e.getHeight() != zPerf.terrainH())) {
         e = null;
         a = null;
         a = (e = zCamera.terrainImage()).getGraphics();
         e = 0;
         g = 0;
         f = Integer.MIN_VALUE;
         h = Integer.MIN_VALUE;
         zzTerrainWidth = 0;
         zzTerrainHeight = 0;
      }
   }
}
