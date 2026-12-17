import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class zArrow {
   private static final int LIMIT = 32;
   private static String[] names = new String[32];
   private static int[] xs = new int[32];
   private static int[] ys = new int[32];
   private static boolean[] reds = new boolean[32];
   private static boolean[] greens = new boolean[32];
   private static int count;
   private static boolean centered;
   private static Image image;
   private static Image greenImage;

   private zArrow() {
   }

   public static boolean enabled() {
      int var0 = b.zzPlayerMode();
      return var0 == 3 || var0 == 4;
   }

   public static boolean centeredPair() {
      return centered;
   }

   public static Image sprite() {
      if (image == null) {
         try {
            image = Image.createImage("/og_arrows.png");
         } catch (IOException var1) {
            throw new RuntimeException("Original arrow resource missing");
         }
      }

      return image;
   }

   public static Image controlledSprite() {
      if (greenImage == null) {
         Image var0 = sprite();
         int var1 = var0.getWidth();
         int var2 = var0.getHeight();
         int[] var3 = new int[var1 * var2];
         var0.getRGB(var3, 0, var1, 0, 0, var1, var2);

         for (int var4 = 0; var4 < 6; var4++) {
            for (int var5 = 0; var5 < var1; var5++) {
               int var6 = var4 * var1 + var5;
               int var7 = var3[var6] & 16777215;
               if (var3[var6] >>> 24 != 0) {
                  if (var7 == 6702080) {
                     var7 = 1330458;
                  } else if (var7 == 16750848) {
                     var7 = 2541894;
                  } else if (var7 == 16777028) {
                     var7 = 5698164;
                  } else if (var7 == 16777113) {
                     var7 = 12058565;
                  }

                  var3[var6] = var3[var6] & 0xFF000000 | var7;
               }
            }
         }

         greenImage = Image.createRGBImage(var3, var1, var2, true);
      }

      return greenImage;
   }

   public static void reset() {
      for (int var0 = 0; var0 < count; var0++) {
         names[var0] = null;
      }

      count = 0;
   }

   public static boolean actor(Object var0, Object var1, Object var2, boolean var3, boolean var4, String var5, int var6, int var7) {
      return actorWithReceiver(var0, var1, var2, var3, var4, var5, var6, var7, null);
   }

   public static boolean actorWithReceiver(Object var0, Object var1, Object var2, boolean var3, boolean var4, String var5, int var6, int var7, Object var8) {
      if (!enabled()) {
         return false;
      }

      boolean var9 = var3 && var0 != null && var0 == var1;
      boolean var10 = var4 && var0 != null && var0 == var2;
      boolean var11 = var4 && var0 != null && var0 == var8;
      if (!var9 && !var10 && !var11) {
         return true;
      }

      int var12 = zCamera.zzArrowX(var6);
      int var13 = zCamera.zzArrowY(var7 - 36);
      boolean var14 = !var9 && var10;
      if (!zPlayer.namesVisible()) {
         var5 = null;
      }

      if (zCamera.zzArrowActive()) {
         if (count < 32) {
            names[count] = var5;
            xs[count] = var12;
            ys[count] = var13;
            reds[count] = var14;
            greens[count] = var9;
            count++;
         }
      } else {
         draw(b.zzCameraGraphics(), var5, var12, var13, var14, var9);
      }

      return true;
   }

   public static void flush(Graphics var0) {
      try {
         for (int var1 = 0; var1 < count; var1++) {
            draw(var0, names[var1], xs[var1], ys[var1], reds[var1], greens[var1]);
         }
      } finally {
         reset();
      }
   }

   private static void draw(Graphics var0, String var1, int var2, int var3, boolean var4, boolean var5) {
      centered = true;

      try {
         if (zPlayer.namesVisible() && var1 != null && var1.length() > 0) {
            zCamera.zzPlayerText(var0, var1, var2, var3 - 2, 33);
         }

         zPlayer.region(var0, var5 ? controlledSprite() : sprite(), 0, var4 ? 6 : 0, 10, 6, 0, var2 - zPlayer.dimension(10) / 2, var3, 20);
      } finally {
         centered = false;
      }
   }
}
