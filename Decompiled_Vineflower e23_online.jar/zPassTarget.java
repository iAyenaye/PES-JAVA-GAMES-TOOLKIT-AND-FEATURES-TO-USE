import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class zPassTarget {
   private zPassTarget() {
   }

   public static void draw(Object var0, Object var1, Object var2, Object var3, boolean var4, boolean var5, Graphics var6, Image var7, int var8, int var9) {
      if (zPlayer.visible() && var5 && var0 != null && var0 == var1) {
         if ((!var4 || var0 != var2) && var0 != var3) {
            if (var6 != null && var7 != null) {
               zCamera.playerMarker(var6, var7, 0, 0, 10, 6, 0, var8, var9 - 36, 17);
            }
         }
      }
   }
}
