import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class FontStyles {
   public static final String[] LABELS = new String[]{"PES CLASSIC", "TV BROADCAST", "KIT NUMBER", "STADIUM LED", "RETRO CUP", "CLEAN MINIMAL"};
   private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-.'/?:+() ";
   private static final String[] LARGE = new String[]{
      "0E11111F111111",
      "1E11111E11111E",
      "0F10101010100F",
      "1E11111111111E",
      "1F10101E10101F",
      "1F10101E101010",
      "0F10101711110F",
      "1111111F111111",
      "0E04040404040E",
      "0702020212120C",
      "11121418141211",
      "1010101010101F",
      "111B1515111111",
      "11191513111111",
      "0E11111111110E",
      "1E11111E101010",
      "0E11111115120D",
      "1E11111E141211",
      "0F10100E01011E",
      "1F040404040404",
      "1111111111110E",
      "11111111110A04",
      "11111115151B11",
      "11110A040A1111",
      "11110A04040404",
      "1F01020408101F",
      "0E11131519110E",
      "040C040404040E",
      "0E11010204081F",
      "1E01010E01011E",
      "02060A121F0202",
      "1F10101E01011E",
      "0E10101E11110E",
      "1F010204080808",
      "0E11110E11110E",
      "0E11110F01010E",
      "0000001F000000",
      "00000000000C0C",
      "04040800000000",
      "01010204081010",
      "0E110102040004",
      "00040000000400",
      "0004041F040400",
      "02040808080402",
      "08040202020408",
      "00000000000000"
   };
   private static final String[] SMALL = new String[]{
      "25755",
      "65656",
      "34443",
      "65556",
      "74647",
      "74644",
      "34453",
      "55755",
      "72227",
      "11152",
      "55655",
      "44447",
      "57755",
      "57555",
      "25552",
      "65644",
      "25573",
      "65655",
      "34216",
      "72222",
      "55557",
      "55552",
      "55575",
      "55255",
      "55222",
      "71247",
      "75757",
      "26227",
      "61247",
      "61216",
      "55711",
      "74616",
      "34752",
      "71222",
      "25252",
      "25316",
      "00700",
      "00002",
      "22000",
      "11244",
      "61202",
      "02020",
      "02720",
      "24442",
      "21112",
      "00000"
   };
   private static final int[] WIDTH = new int[]{3, 4, 5, 6, 7};
   private static final int[] HEIGHT = new int[]{5, 7, 7, 9, 11};
   private static final int CACHE = 24;
   private static final String[] keys = new String[24];
   private static final Image[] images = new Image[24];
   private static final int[] ids = new int[24];
   private static int next;

   private FontStyles() {
   }

   public static int style() {
      int var0 = b.zzFontStyle();
      return var0 >= 0 && var0 < LABELS.length ? var0 : 0;
   }

   public static void text(String var0, int var1, int var2, int var3) {
      name(b.zzCameraGraphics(), var0, var1, var2, var3);
   }

   public static void name(Graphics var0, String var1, int var2, int var3, int var4) {
      if (zPlayer.namesVisible()) {
         draw(var0, var1, var2, var3, var4, 0);
      }
   }

   public static void smallMarker(Graphics var0, Image var1, int[] var2, int var3, int var4) {
      if (!marker(var0, var1, var2[0], var2[1], var2[2], var2[3], var2[4], var3, var4, var2[7])) {
         throw new IllegalArgumentException("marker bridge");
      }
   }

   public static boolean marker(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (zLowMemory.enabled()) {
         return false;
      }

      if (style() != 0 && !zArrow.enabled() && var4 == 10 && var5 == 6 && var1.getWidth() == 10 && var1.getHeight() == 18) {
         if (zPlayer.visible()) {
            draw(var0, var3 == 6 ? "P2" : "P1", var7, var8, var9, var3 == 6 ? 2 : 1);
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean markerBridge(Graphics var0, Image var1, int[] var2, int var3, int var4) {
      return marker(var0, var1, var2[0], var2[1], var2[2], var2[3], var2[4], var3, var4, var2[7]);
   }

   private static char normal(char var0) {
      if (var0 >= 'a' && var0 <= 'z') {
         return (char)(var0 - ' ');
      } else if ("ÀÁÂÃÄÅàáâãäå".indexOf(var0) >= 0) {
         return 'A';
      } else if ("ÈÉÊËèéêë".indexOf(var0) >= 0) {
         return 'E';
      } else if ("ÌÍÎÏìíîï".indexOf(var0) >= 0) {
         return 'I';
      } else if ("ÒÓÔÕÖØòóôõöø".indexOf(var0) >= 0) {
         return 'O';
      } else if ("ÙÚÛÜùúûü".indexOf(var0) >= 0) {
         return 'U';
      } else if (var0 == 209 || var0 == 241) {
         return 'N';
      } else if (var0 == 199 || var0 == 231) {
         return 'C';
      } else if (var0 == 352 || var0 == 353) {
         return 'S';
      } else if (var0 == 381 || var0 == 382) {
         return 'Z';
      } else if (var0 == 221 || var0 == 253 || var0 == 255) {
         return 'Y';
      } else if (var0 == 8217) {
         return '\'';
      } else {
         return "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-.'/?:+() ".indexOf(var0) < 0 ? '?' : var0;
      }
   }

   private static int row(int var0, int var1, boolean var2) {
      return Integer.parseInt((var2 ? SMALL[var0] : LARGE[var0]).substring(var1 * (var2 ? 1 : 2), var1 * (var2 ? 1 : 2) + (var2 ? 1 : 2)), var2 ? 8 : 16);
   }

   private static boolean ink(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = var5 ? 3 : 5;
      int var7 = var5 ? 5 : 7;
      int var8 = var1 * var6 / var3;
      int var9 = ((var1 + 1) * var6 + var3 - 1) / var3;
      int var10 = var2 * var7 / var4;
      int var11 = ((var2 + 1) * var7 + var4 - 1) / var4;

      for (int var12 = var10; var12 < var11; var12++) {
         for (int var13 = var8; var13 < var9; var13++) {
            if ((row(var0, var12, var5) & 1 << var6 - 1 - var13) != 0) {
               return true;
            }
         }
      }

      return false;
   }

   static Image render(String var0, int var1, int var2, int var3) {
      boolean var4 = var2 == 0;
      int var5 = WIDTH[var2];
      int var6 = HEIGHT[var2];
      if (var1 == 4) {
         var5 = var2 == 0 ? 3 : (var2 == 1 ? 4 : 3 + var2 - 1);
         var6 = var2 == 0 ? 5 : (var2 == 1 ? 6 : 5 + (var2 - 1) * 2);
      }

      if (var1 == 2 && var2 == 1) {
         var5 = 5;
      }

      int var7 = var1 == 2 ? 2 : 1;
      int var8 = var1 == 2 && var2 >= 2 ? 1 : 0;
      int var9 = var1 == 2 && var2 >= 2 ? 1 : 0;
      int var10 = var1 == 5 ? 1 : 2;
      int var11 = var5 + var7 + var9;

      int var12;
      for (var12 = var0.length() * var11 - var7 + var8; var12 + 2 * var10 > 238 && var0.length() > 1; var12 = var0.length() * var11 - var7 + var8) {
         var0 = var0.substring(0, var0.length() - 1);
      }

      int var13 = var12 + 2 * var10;
      int var14 = var6 + 2 * var10 + (var1 != 1 && var1 != 3 ? 0 : 1);
      int[] var15 = new int[var13 * var14];
      int var16 = var3 == 2 ? -40354 : (var3 == 1 ? -9655 : (var1 == 3 ? -7998836 : -7939089));
      if (var1 == 1 || var1 == 2 || var1 == 3) {
         int var17 = var1 == 3 ? -15719141 : (var1 == 2 ? -15194826 : -15719374);

         for (int var18 = 0; var18 < var14; var18++) {
            for (int var19 = 0; var19 < var13; var19++) {
               if (var19 != 0 && var19 != var13 - 1 || var18 != 0 && var18 != var14 - 1) {
                  var15[var18 * var13 + var19] = var17;
               }
            }
         }

         if (var1 == 1) {
            for (int var25 = 1; var25 < var14 - 1; var25++) {
               var15[var25 * var13] = var16;
            }
         }

         if (var1 == 3) {
            for (int var26 = 1; var26 < var13 - 1; var26++) {
               var15[(var14 - 1) * var13 + var26] = -13278400;
            }
         }
      }

      boolean[] var24 = new boolean[var15.length];

      for (int var27 = 0; var27 < var0.length(); var27++) {
         int var30 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-.'/?:+() ".indexOf(normal(var0.charAt(var27)));
         if (var30 < 0) {
            var30 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-.'/?:+() ".indexOf(63);
         }

         for (int var20 = 0; var20 < var6; var20++) {
            for (int var21 = 0; var21 < var5; var21++) {
               if (ink(var30, var21, var20, var5, var6, var4)) {
                  int var22 = var10 + var27 * var11 + var21 + (var8 != 0 && var20 < var6 / 2 ? 1 : 0);
                  int var23 = var10 + var20;
                  var24[var23 * var13 + var22] = true;
                  if (var9 != 0 && var22 + 1 < var13 - var10) {
                     var24[var23 * var13 + var22 + 1] = true;
                  }
               }
            }
         }
      }

      if (var1 == 4 || var1 == 5) {
         for (int var28 = 1; var28 < var14 - 1; var28++) {
            for (int var31 = 1; var31 < var13 - 1; var31++) {
               if (var24[var28 * var13 + var31]) {
                  var15[var28 * var13 + var31 - 1] = var15[var28 * var13 + var31 + 1] = var15[(var28 - 1) * var13 + var31] = var15[(var28 + 1) * var13 + var31] = -16314346;
               }
            }
         }
      }

      for (int var29 = 0; var29 < var14; var29++) {
         for (int var32 = 0; var32 < var13; var32++) {
            if (var24[var29 * var13 + var32]) {
               int var33 = var3 != 0 ? var16 : -393985;
               if (var1 == 2 && var29 == var10 + var6 - 1) {
                  var33 = var3 != 0 ? var16 : -2956563;
               }

               if (var1 == 3) {
                  var33 = (var29 & 1) == 0 ? var16 : -4785733;
               }

               if (var1 == 4) {
                  var33 = var3 != 0 ? var16 : -6998;
               }

               var15[var29 * var13 + var32] = var33;
            }
         }
      }

      return Image.createRGBImage(var15, var13, var14, true);
   }

   private static void draw(Graphics var0, String var1, int var2, int var3, int var4, int var5) {
      if (var1 != null && var1.length() != 0) {
         int var6 = style();
         int var7 = b.zzPlayerSize();
         if (var7 < 0 || var7 > 4) {
            var7 = 2;
         }

         int var8 = 0;
         int var9 = var1.length();

         while (var8 < var9 && (var1.charAt(var8) <= ' ' || var1.charAt(var8) == 160)) {
            var8++;
         }

         while (var9 > var8 && (var1.charAt(var9 - 1) <= ' ' || var1.charAt(var9 - 1) == 160)) {
            var9--;
         }

         if (var8 != var9) {
            String var10 = var1.substring(var8, var9);
            if (var10.length() > 48) {
               var10 = var10.substring(0, 48);
            }

            int var11 = var6 * 100 + var7 * 10 + var5;
            Image var12 = null;

            for (int var13 = 0; var13 < 24; var13++) {
               if (ids[var13] == var11 && var10.equals(keys[var13])) {
                  var12 = images[var13];
                  break;
               }
            }

            if (var12 == null) {
               var12 = render(var10, var6, var7, var5);
               keys[next] = var10;
               ids[next] = var11;
               images[next] = var12;
               next = (next + 1) % 24;
            }

            int var16 = var12.getWidth();
            int var14 = var12.getHeight();
            if ((var4 & 8) != 0) {
               var2 -= var16;
            } else if ((var4 & 1) != 0) {
               var2 -= var16 / 2;
            }

            if ((var4 & 32) != 0 || (var4 & 64) != 0) {
               var3 -= var14;
            } else if ((var4 & 2) != 0) {
               var3 -= var14 / 2;
            }

            if (var2 < 0) {
               var2 = 0;
            }

            if (var2 > 240 - var16) {
               var2 = 240 - var16;
            }

            if (var3 < 0) {
               var3 = 0;
            }

            if (var3 > 320 - var14) {
               var3 = 320 - var14;
            }

            int var15 = var0.getColor();
            var0.drawImage(var12, var2, var3, 20);
            var0.setColor(var15);
         }
      }
   }

   public static void zzPerfTrim() {
      for (int var0 = 0; var0 < 24; var0++) {
         keys[var0] = null;
         images[var0] = null;
      }

      next = 0;
   }
}
