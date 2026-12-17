/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class FontStyles {
    public static final String[] LABELS = new String[]{"PES CLASSIC", "TV BROADCAST", "KIT NUMBER", "STADIUM LED", "RETRO CUP", "CLEAN MINIMAL"};
    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-.'/?:+() ";
    private static final String[] LARGE = new String[]{"0E11111F111111", "1E11111E11111E", "0F10101010100F", "1E11111111111E", "1F10101E10101F", "1F10101E101010", "0F10101711110F", "1111111F111111", "0E04040404040E", "0702020212120C", "11121418141211", "1010101010101F", "111B1515111111", "11191513111111", "0E11111111110E", "1E11111E101010", "0E11111115120D", "1E11111E141211", "0F10100E01011E", "1F040404040404", "1111111111110E", "11111111110A04", "11111115151B11", "11110A040A1111", "11110A04040404", "1F01020408101F", "0E11131519110E", "040C040404040E", "0E11010204081F", "1E01010E01011E", "02060A121F0202", "1F10101E01011E", "0E10101E11110E", "1F010204080808", "0E11110E11110E", "0E11110F01010E", "0000001F000000", "00000000000C0C", "04040800000000", "01010204081010", "0E110102040004", "00040000000400", "0004041F040400", "02040808080402", "08040202020408", "00000000000000"};
    private static final String[] SMALL = new String[]{"25755", "65656", "34443", "65556", "74647", "74644", "34453", "55755", "72227", "11152", "55655", "44447", "57755", "57555", "25552", "65644", "25573", "65655", "34216", "72222", "55557", "55552", "55575", "55255", "55222", "71247", "75757", "26227", "61247", "61216", "55711", "74616", "34752", "71222", "25252", "25316", "00700", "00002", "22000", "11244", "61202", "02020", "02720", "24442", "21112", "00000"};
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
        int n = b.zzFontStyle();
        return n >= 0 && n < LABELS.length ? n : 0;
    }

    public static void text(String string, int n, int n2, int n3) {
        FontStyles.name(b.zzCameraGraphics(), string, n, n2, n3);
    }

    public static void name(Graphics graphics, String string, int n, int n2, int n3) {
        if (zPlayer.namesVisible()) {
            FontStyles.draw(graphics, string, n, n2, n3, 0);
        }
    }

    public static void smallMarker(Graphics graphics, Image image, int[] nArray, int n, int n2) {
        if (!FontStyles.marker(graphics, image, nArray[0], nArray[1], nArray[2], nArray[3], nArray[4], n, n2, nArray[7])) {
            throw new IllegalArgumentException("marker bridge");
        }
    }

    public static boolean marker(Graphics graphics, Image image, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        if (FontStyles.style() != 0 && !zArrow.enabled() && n3 == 10 && n4 == 6 && image.getWidth() == 10 && image.getHeight() == 18) {
            if (zPlayer.visible()) {
                FontStyles.draw(graphics, n2 == 6 ? "P2" : "P1", n6, n7, n8, n2 == 6 ? 2 : 1);
            }
            return true;
        }
        return false;
    }

    public static boolean markerBridge(Graphics graphics, Image image, int[] nArray, int n, int n2) {
        return FontStyles.marker(graphics, image, nArray[0], nArray[1], nArray[2], nArray[3], nArray[4], n, n2, nArray[7]);
    }

    private static char normal(char c2) {
        if (c2 >= 'a' && c2 <= 'z') {
            return (char)(c2 - 32);
        }
        if ("\u00c0\u00c1\u00c2\u00c3\u00c4\u00c5\u00e0\u00e1\u00e2\u00e3\u00e4\u00e5".indexOf(c2) >= 0) {
            return 'A';
        }
        if ("\u00c8\u00c9\u00ca\u00cb\u00e8\u00e9\u00ea\u00eb".indexOf(c2) >= 0) {
            return 'E';
        }
        if ("\u00cc\u00cd\u00ce\u00cf\u00ec\u00ed\u00ee\u00ef".indexOf(c2) >= 0) {
            return 'I';
        }
        if ("\u00d2\u00d3\u00d4\u00d5\u00d6\u00d8\u00f2\u00f3\u00f4\u00f5\u00f6\u00f8".indexOf(c2) >= 0) {
            return 'O';
        }
        if ("\u00d9\u00da\u00db\u00dc\u00f9\u00fa\u00fb\u00fc".indexOf(c2) >= 0) {
            return 'U';
        }
        if (c2 == '\u00d1' || c2 == '\u00f1') {
            return 'N';
        }
        if (c2 == '\u00c7' || c2 == '\u00e7') {
            return 'C';
        }
        if (c2 == '\u0160' || c2 == '\u0161') {
            return 'S';
        }
        if (c2 == '\u017d' || c2 == '\u017e') {
            return 'Z';
        }
        if (c2 == '\u00dd' || c2 == '\u00fd' || c2 == '\u00ff') {
            return 'Y';
        }
        if (c2 == '\u2019') {
            return '\'';
        }
        return CHARS.indexOf(c2) < 0 ? (char)'?' : (char)c2;
    }

    private static int row(int n, int n2, boolean bl) {
        return Integer.parseInt((bl ? SMALL[n] : LARGE[n]).substring(n2 * (bl ? 1 : 2), n2 * (bl ? 1 : 2) + (bl ? 1 : 2)), bl ? 8 : 16);
    }

    private static boolean ink(int n, int n2, int n3, int n4, int n5, boolean bl) {
        int n6 = bl ? 3 : 5;
        int n7 = bl ? 5 : 7;
        int n8 = n2 * n6 / n4;
        int n9 = ((n2 + 1) * n6 + n4 - 1) / n4;
        int n10 = n3 * n7 / n5;
        int n11 = ((n3 + 1) * n7 + n5 - 1) / n5;
        int n12 = n10;
        while (n12 < n11) {
            int n13 = n8;
            while (n13 < n9) {
                if ((FontStyles.row(n, n12, bl) & 1 << n6 - 1 - n13) != 0) {
                    return true;
                }
                ++n13;
            }
            ++n12;
        }
        return false;
    }

    static Image render(String string, int n, int n2, int n3) {
        int n4;
        int n5;
        int n6;
        int n7;
        boolean bl = n2 == 0;
        int n8 = WIDTH[n2];
        int n9 = HEIGHT[n2];
        if (n == 4) {
            int n10 = n2 == 0 ? 3 : (n8 = n2 == 1 ? 4 : 3 + n2 - 1);
            int n11 = n2 == 0 ? 5 : (n9 = n2 == 1 ? 6 : 5 + (n2 - 1) * 2);
        }
        if (n == 2 && n2 == 1) {
            n8 = 5;
        }
        int n12 = n == 2 ? 2 : 1;
        int n13 = n == 2 && n2 >= 2 ? 1 : 0;
        int n14 = n == 2 && n2 >= 2 ? 1 : 0;
        int n15 = n == 5 ? 1 : 2;
        int n16 = n8 + n12 + n14;
        int n17 = string.length() * n16 - n12 + n13;
        while (n17 + 2 * n15 > 238 && string.length() > 1) {
            string = string.substring(0, string.length() - 1);
            n17 = string.length() * n16 - n12 + n13;
        }
        int n18 = n17 + 2 * n15;
        int n19 = n9 + 2 * n15 + (n != 1 && n != 3 ? 0 : 1);
        int[] nArray = new int[n18 * n19];
        int n20 = n3 == 2 ? -40354 : (n3 == 1 ? -9655 : (n7 = n == 3 ? -7998836 : -7939089));
        if (n == 1 || n == 2 || n == 3) {
            int n21 = n == 3 ? -15719141 : (n == 2 ? -15194826 : -15719374);
            n6 = 0;
            while (n6 < n19) {
                n5 = 0;
                while (n5 < n18) {
                    if (n5 != 0 && n5 != n18 - 1 || n6 != 0 && n6 != n19 - 1) {
                        nArray[n6 * n18 + n5] = n21;
                    }
                    ++n5;
                }
                ++n6;
            }
            if (n == 1) {
                n6 = 1;
                while (n6 < n19 - 1) {
                    nArray[n6 * n18] = n7;
                    ++n6;
                }
            }
            if (n == 3) {
                n6 = 1;
                while (n6 < n18 - 1) {
                    nArray[(n19 - 1) * n18 + n6] = -13278400;
                    ++n6;
                }
            }
        }
        boolean[] blArray = new boolean[nArray.length];
        n6 = 0;
        while (n6 < string.length()) {
            n5 = CHARS.indexOf(FontStyles.normal(string.charAt(n6)));
            if (n5 < 0) {
                n5 = CHARS.indexOf(63);
            }
            n4 = 0;
            while (n4 < n9) {
                int n22 = 0;
                while (n22 < n8) {
                    if (FontStyles.ink(n5, n22, n4, n8, n9, bl)) {
                        int n23 = n15 + n6 * n16 + n22 + (n13 != 0 && n4 < n9 / 2 ? 1 : 0);
                        int n24 = n15 + n4;
                        blArray[n24 * n18 + n23] = true;
                        if (n14 != 0 && n23 + 1 < n18 - n15) {
                            blArray[n24 * n18 + n23 + 1] = true;
                        }
                    }
                    ++n22;
                }
                ++n4;
            }
            ++n6;
        }
        if (n == 4 || n == 5) {
            n6 = 1;
            while (n6 < n19 - 1) {
                n5 = 1;
                while (n5 < n18 - 1) {
                    if (blArray[n6 * n18 + n5]) {
                        nArray[(n6 + 1) * n18 + n5] = -16314346;
                        nArray[(n6 - 1) * n18 + n5] = -16314346;
                        nArray[n6 * n18 + n5 + 1] = -16314346;
                        nArray[n6 * n18 + n5 - 1] = -16314346;
                    }
                    ++n5;
                }
                ++n6;
            }
        }
        n6 = 0;
        while (n6 < n19) {
            n5 = 0;
            while (n5 < n18) {
                if (blArray[n6 * n18 + n5]) {
                    int n25 = n4 = n3 != 0 ? n7 : -393985;
                    if (n == 2 && n6 == n15 + n9 - 1) {
                        int n26 = n4 = n3 != 0 ? n7 : -2956563;
                    }
                    if (n == 3) {
                        int n27 = n4 = (n6 & 1) == 0 ? n7 : -4785733;
                    }
                    if (n == 4) {
                        n4 = n3 != 0 ? n7 : -6998;
                    }
                    nArray[n6 * n18 + n5] = n4;
                }
                ++n5;
            }
            ++n6;
        }
        return Image.createRGBImage((int[])nArray, (int)n18, (int)n19, (boolean)true);
    }

    static void draw(Graphics graphics, String string, int n, int n2, int n3, int n4) {
        if (string != null && string.length() != 0) {
            int n5 = FontStyles.style();
            int n6 = b.zzPlayerSize();
            if (n6 < 0 || n6 > 4) {
                n6 = 2;
            }
            int n7 = 0;
            int n8 = string.length();
            while (n7 < n8 && (string.charAt(n7) <= ' ' || string.charAt(n7) == '\u00a0')) {
                ++n7;
            }
            while (n8 > n7 && (string.charAt(n8 - 1) <= ' ' || string.charAt(n8 - 1) == '\u00a0')) {
                --n8;
            }
            if (n7 != n8) {
                String string2 = string.substring(n7, n8);
                if (string2.length() > 48) {
                    string2 = string2.substring(0, 48);
                }
                int n9 = n5 * 100 + n6 * 10 + n4;
                Image image = null;
                int n10 = 0;
                while (n10 < 24) {
                    if (ids[n10] == n9 && string2.equals(keys[n10])) {
                        image = images[n10];
                        break;
                    }
                    ++n10;
                }
                if (image == null) {
                    image = FontStyles.render(string2, n5, n6, n4);
                    FontStyles.keys[FontStyles.next] = string2;
                    FontStyles.ids[FontStyles.next] = n9;
                    FontStyles.images[FontStyles.next] = image;
                    next = (next + 1) % 24;
                }
                n10 = image.getWidth();
                int n11 = image.getHeight();
                if ((n3 & 8) != 0) {
                    n -= n10;
                } else if ((n3 & 1) != 0) {
                    n -= n10 / 2;
                }
                if ((n3 & 0x20) != 0 || (n3 & 0x40) != 0) {
                    n2 -= n11;
                } else if ((n3 & 2) != 0) {
                    n2 -= n11 / 2;
                }
                if (n < 0) {
                    n = 0;
                }
                if (n > 240 - n10) {
                    n = 240 - n10;
                }
                if (n2 < 0) {
                    n2 = 0;
                }
                if (n2 > 320 - n11) {
                    n2 = 320 - n11;
                }
                int n12 = graphics.getColor();
                graphics.drawImage(image, n, n2, 20);
                graphics.setColor(n12);
            }
        }
    }
}

