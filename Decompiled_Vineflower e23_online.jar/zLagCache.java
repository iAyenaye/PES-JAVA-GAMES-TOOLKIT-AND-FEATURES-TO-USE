import java.io.IOException;
import javax.microedition.lcdui.Image;

final class zLagCache {
   static final String WIPE = "/Latifanz/G/BG Kedip.png";
   private static Image full;
   private static String fullPath;
   private static final Image[] overlay = new Image[6];

   private zLagCache() {
   }

   static Image background(String var0) throws IOException {
      if (full != null && var0.equals(fullPath)) {
         return full;
      }

      full = null;
      fullPath = null;
      full = Image.createImage(var0);
      fullPath = var0;
      return full;
   }

   private static Image fixed(String var0, int var1) throws IOException {
      Image var2 = overlay[var1];
      if (var2 == null) {
         overlay[var1] = var2 = Image.createImage(var0);
      }

      return var2;
   }

   static Image profile(String var0) throws IOException {
      return fixed(var0, 0);
   }

   static Image kit(String var0) throws IOException {
      return fixed(var0, 1);
   }

   static Image floor(String var0) throws IOException {
      return fixed(var0, 2);
   }

   static Image formation(String var0) throws IOException {
      return fixed(var0, 3);
   }

   static Image commentator(String var0) throws IOException {
      return fixed(var0, 4);
   }

   static Image score(String var0) throws IOException {
      return fixed(var0, 5);
   }

   static void transitionFinished(int var0) {
      if (var0 <= 0 && "/Latifanz/G/BG Kedip.png".equals(fullPath)) {
         full = null;
         fullPath = null;
      }
   }

   static void reset() {
      full = null;
      fullPath = null;

      for (int var0 = 0; var0 < overlay.length; var0++) {
         overlay[var0] = null;
      }
   }
}
