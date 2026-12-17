import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public final class b extends Canvas implements Runnable {
   private static int[] d = new int[]{279, 221, 259};
   private static int r;
   private static int s;
   private static int t;
   private static int u;
   private static Image c;
   private static Image d;
   private static Image e;
   private static Image f;
   private static Image g;
   private static Image h;
   private static Image i;
   private static Image j;
   private static Image k;
   private static Image l;
   private static Image m;
   private static boolean c = false;
   private static int v;
   private static byte[] i = new byte[]{0, 9, 15};
   private static byte[] j = new byte[]{1, 2, 3, 0, 0, 1, 2, 3, 2, 0, 1, 3, 0, 2, 3, 1, 2, 1, 0, 3, 1, 0, 3, 2};
   private static final int[][] b = new int[][]{
      {58, 0, -23, 0, -2, 0, -19, 0, -1},
      {63, 22, -5, 7, -5, 19, -3, 5, -1},
      {59, 12, 22, 12, 1, 8, 18, 6, 8},
      {61, -12, 22, -12, 1, -8, 18, -6, 8},
      {62, -22, -5, -7, -5, -19, -3, -5, -1}
   };
   private static final int[] e = new int[]{156, 0, 16};
   public static final int[] a;
   private static int w;
   private static int x;
   private static int y;
   private static final int[] f = new int[]{220, 398, 572, 830, 1170};
   private static final String[] b = new String[]{"PERISIC", "HAZARD", "H. KANE", "MBAPPE", "MULLER"};
   private static final int[] g = new int[]{21499, 15420, 13602, 10513, 8250};
   private static final String[] c = new String[]{"KRAMARIC", "LUKAKU", "STERLING", "BENZEMA", "GNABRY"};
   private static int[] h = new int[]{
      191,
      191,
      198,
      198,
      196,
      195,
      186,
      186,
      188,
      187,
      192,
      192,
      183,
      183,
      201,
      184,
      184,
      322,
      197,
      322,
      183,
      183,
      200,
      184,
      199,
      322,
      190,
      322,
      202,
      202,
      189,
      185,
      185,
      185,
      194,
      193
   };
   private static final int[] i = new int[]{239, 1, 240, 3, 243, 1, 244, 3};
   private static final int[] j = new int[]{221, 1, 222, 1, 223, 1, 224, 1, 225, 1, 226, 1, 227, 1, 228, 1, 229, 1, 230, 2, 232, 1, 233, 2, 235, 2, 237, 1};
   private static final int[] k;
   private static final int z = (k = new int[]{-1, 0, 452, 0, 351, 0, 22, 0, 23, 0, 24, 1}).length >> 1;
   private static short[] a;
   private static int[] l = new int[]{2, 25, 26, 27, 28, 6, 114, 14, 18, 19, 50, 51, 93, 57, 115, 97, 91, 95, 94};
   public static final int[] b = zCamera.state(
      new int[]{1, 3, 0, 3, 0, 6, 0, 2, 1, 2, 0, 2, 0, 3, 1, 2, 0, 5, 0, 2, 1, 2, 1, 12, 0, 16, 0, 16, 0, 16, 0, 16, 0, 16, 0, 16, 1, 2}
   );
   private static short[][] a;
   private static final int[] m = new int[]{104, 103, 98, 99, 100, 101, 449, 450, 270, 265, 266, 267, 268, 269, 382, 380};
   private static final int[] n = new int[]{0, 96, 255};
   private static int A;
   public static final int[] c = new int[20];
   private static MIDlet a;
   public static Graphics a;
   public static boolean a;
   private static String b;
   private static byte b;
   private static boolean d;
   private static String c;
   public static Image a;
   private static Image n;
   private static Image o;
   private static Image p;
   private static Image q;
   private static Image r;
   private static Image s;
   private static Image t;
   private static Image u;
   private static Image v;
   private static Image w;
   private static Image[] b;
   private static Image x;
   private static Image y;
   private static Image z;
   private static Image A;
   private static Image B;
   private static Image C;
   private static Image D;
   private static Image E;
   public static Image b;
   public static Image[] a = new Image[2];
   private static Image F;
   private static Image G;
   private static Image H;
   private static Image I;
   private static Image J;
   private static Image K;
   private static InputStream a;
   private static int B;
   public static byte[] a;
   public static byte[] b;
   private static int[] o;
   private static RecordStore a;
   private static int C;
   private static byte c;
   private static short c;
   private static int[][] c = new int[][]{
      {16497, 1256},
      {17753, 1478},
      {19231, 1835},
      {19231, 1835},
      {19231, 1835},
      {19231, 1835},
      {13401, 1282},
      {14683, 1814},
      {7580, 1731},
      {5640, 1940},
      {11086, 2315},
      {9311, 1775},
      {9311, 1775},
      {9311, 1775},
      {25532, 1655},
      {27187, 2179}
   };
   private static byte d;
   public static byte a;
   private static int D;
   private static int E;
   private static int F;
   private static int G;
   private static String d;
   private static int[] p;
   public static int a = -1;
   private static final int[] q = new int[]{0, 312, 1, 267, 2, 266, 3, 269, 4, 268, 5, 65};
   private static final int[] r = new int[]{15654161, 3394781, 1162086, 16720435};
   private static final int[] s = new int[]{278, 279, 273, 277, 276, 274, 275};
   public static int b;
   private static byte e;
   public static int c;
   private static int H;
   private static int I;
   private static String e;
   private static boolean e;
   private static int[] t;
   public static String[] a;
   private static String[] d;
   private static String[] e;
   private static d c;
   public static d a;
   public static d b;
   private static d d;
   private static byte[] k;
   public static final byte[] c = new byte[256];
   public static final byte[] d = new byte[256];
   private static byte[] l = new byte[256];
   public static int d;
   private static int J = 93;
   private static int K;
   private static int L;
   public static int e;
   private static int M;
   private static int N;
   private static int O;
   private static int[] u;
   private static int P;
   private static int Q;
   private static int R;
   private static short[] b;
   private static byte[] m;
   public static byte[] e;
   private static byte[] n;
   private static int S;
   private static byte f;
   private static boolean f;
   private static int T;
   private static byte[] o;
   private static int[] v;
   private static boolean g;
   private static boolean h;
   private static int[] w;
   public static int f;
   private static int U;
   public static String a;
   public static int g;
   public static int h;
   private static int V;
   private static boolean i;
   private static short[] c;
   private static byte[] p;
   private static String[] f;
   private static int W;
   private static int X;
   private static boolean j;
   private static int Y;
   private static long a;
   private static int Z = -1;
   public static int i = -1;
   private static int aa = -1;
   private static int ab;
   private static String f;
   public static short a;
   public static short b;
   private static int ac;
   private static int ad;
   private static String[] g;
   private static int[] x;
   private static int ae;
   public static int j;
   private static int af;
   public static int k;
   private static int[] y = new int[2];
   private static int[] z = new int[2];
   public static int[][] a = new int[2][];
   private static String[] h = new String[4];
   private static int ag;
   private static int ah;
   private static int ai;
   private static int aj;
   private static int ak;
   private static int[] A = new int[2];
   private static int al;
   private static int am;
   private static int an;
   private static boolean k;
   private static int ao;
   private static int ap = -1;
   public static int l;
   public static byte[] f;
   public static byte[] g;
   public static byte[] h;
   private static int[][] d = new int[2][];
   private static int aq;
   private static int ar;
   private static int as;
   private static int at;
   private static long b;
   private static int au;
   private static int av;
   public static int m;
   public static int n;
   public static int o;
   public static int p;
   public static c[] a;
   private static String g;
   private static int[] B;
   private static int aw;
   private static int ax;
   private static int ay;
   private static short d;
   private static short e;
   private static short f;
   private static int[] C;
   private static String[] i;
   private static char[] a;
   private static byte[] q;
   private static byte[] r;
   public static int q;
   private static long c;
   public static boolean b;
   private static int az;
   private static int aA;
   private static final byte[] s = new byte[3];
   private static Image Liga;
   private static Image player;
   private static Image prs;

   private static void a(Graphics var0, Image var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < var4; var5++) {
         var0.drawImage(var1, var2, var3 + var5, 20);
      }
   }

   private static void a(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6) {
      zCamera.clip(var0, var2, var3, var4, var5);
      var0.drawImage(var1, var2, var3 - var6, 20);
      zCamera.clip(var0, 0, 0, 240, 320);
   }

   private static final void c(int var0) {
      c[var0] = 0;
      c[var0 + 2] = 0;
      c[var0 + 4] = 0;
      c[var0 + 6] = ~c[var0];
      c[var0 + 8] = 0;
      c[var0 + 10] = 0;
      c[var0 + 12] = 0;
      c[var0 + 14] = 0;
      c[var0 + 16] = 0;
      c[var0 + 18] = 0;
   }

   private static void d(int var0) {
      c[var0] = zInput.decode(c[var0], var0);
      c[var0 + 6] = ~c[var0];
      c[var0 + 8] = c[var0 + 8] & c[var0];
      c[var0 + 18] = c[var0 + 18] & c[var0 + 6];
      c[var0 + 10] = 0;
      c[var0 + 12] = 0;
      if (c[var0 + 8] != 0) {
         if (c[var0 + 8] != c[var0 + 14]) {
            c[var0 + 14] = c[var0 + 8];
         } else if (c[var0 + 16] < 6) {
            c[var0 + 12] = c[var0 + 14];
         }

         c[var0 + 16] = 0;
      } else {
         c[var0 + 16]++;
         if (c[var0 + 16] == 6) {
            c[var0 + 10] = c[var0 + 14];
         }
      }

      if ((c[var0] & 131072 & zInput.sprintMask(var0)) != 0) {
         c[var0 + 8] = c[var0 + 8] & -131073;
         c[var0 + 12] = c[var0] & 126735;
      }

      int var1;
      if ((var1 = c[var0] & 126735) != 0) {
         c[var0 + 2] = var1;
         c[var0 + 4] = 14;
      } else if (c[var0 + 4] != 0) {
         c[var0 + 4]--;
      } else {
         c[var0 + 2] = 0;
      }
   }

   private static void e(int var0) {
      c[var0 + 8] = c[var0 + 6];
      c[var0 + 18] = c[var0];
   }

   private static void f(int var0) {
      c[var0 + 8] = 0;
   }

   public static final void a(int var0) {
      c[var0 + 4] = 0;
   }

   private static final int b(int var0) {
      switch (var0) {
         case -11:
            return 64;
         case -10:
         case -9:
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         default:
            return 0;
         case -8:
            return 64;
         case -7:
            return 64;
         case -6:
            return 32;
         case -5:
            return 16;
         case -4:
            return 8;
         case -3:
            return 4;
         case -2:
            return 2;
         case -1:
            return 1;
         case 35:
            return 131072;
         case 42:
            return 262144;
         case 48:
            return 128;
         case 49:
            return 256;
         case 50:
            return 512;
         case 51:
            return 1024;
         case 52:
            return 2048;
         case 53:
            return 4096;
         case 54:
            return 8192;
         case 55:
            return 16384;
         case 56:
            return 32768;
         case 57:
            return 65536;
      }
   }

   public final void keyPressed(int var1) {
      if (!zOnlineEditor.openEditors(var1, this)) {
         A = A | b(var1);
      }
   }

   public final void keyReleased(int var1) {
      A = A & ~b(var1);
   }

   public b(MIDlet var1) {
      a = var1;
      String var4;
      if ((var4 = var1.getAppProperty("ms-demoMode")) != null && (b = a.getAppProperty("ms-demoUrl")) != null) {
         try {
            int var5;
            if ((var5 = Integer.parseInt(var4)) == 2) {
               a = true;
            } else if (var5 == 1) {
               a = true;
               b = null;
            }

            String var6;
            if ((var6 = a.getAppProperty("Glu-Demo-Type")) != null && Byte.parseByte(var6) == 1) {
               b = 1;
            }
         } catch (Throwable var3) {
         }
      }

      if (a) {
         int var7 = l.length;

         while (var7-- > 0) {
            b(l[var7], true);
         }

         switch (b) {
            case 0:
               l(3, 82);
               l(5, 82);
               break;
            case 1:
               a[33][0] = 0;
               b[0] = 0;
         }
      }

      l = null;
      String var8;
      if ((var8 = a.getAppProperty("ms-upSell")) != null && (c = a.getAppProperty("ms-upSellUrl")) != null) {
         try {
            int var9;
            if ((var9 = Integer.parseInt(var8)) == 2) {
               d = true;
            } else if (var9 == 1) {
               d = true;
               c = null;
            }
         } catch (Throwable var2) {
         }
      }

      A = 0;
      c(0);
      c(1);
      b(66);
      this.setFullScreenMode(true);
      zzSprintLoad();
   }

   public static final void a() {
      System.gc();
   }

   public static final byte[] a(int var0, int var1) {
      try {
         B = (int)(B + a.skip(var0 - B));
      } catch (Throwable var4) {
      }

      byte[] var5 = new byte[var1];
      int var2 = 0;

      while (var2 != var1) {
         try {
            var2 += a.read(var5, var2, var1 - var2);
         } catch (Throwable var3) {
         }
      }

      B += var1;
      return var5;
   }

   public static final void a(int var0, int var1) {
      a = null;
      System.gc();
      a = a((int)var0, var1);
   }

   public static final void b(int var0, int var1) {
      b = null;
      System.gc();
      b = a((int)var0, var1);
   }

   public static final void b() {
      c();
      a = null;
      b = null;
      o = null;
      System.gc();
   }

   public static final void c() {
      if (a != null) {
         try {
            a.close();
         } catch (Exception var0) {
         }
      }

      a = null;
      System.gc();
   }

   public static final Image a(int var0) {
      if (null == o) {
         o = new int[256];

         for (int var1 = 0; var1 != 256; var1++) {
            int var2 = var1;

            for (int var3 = 8; var3 != 0; var3--) {
               if (0 == (var2 & 1)) {
                  var2 >>>= 1;
               } else {
                  var2 = -306674912 ^ var2 >>> 1;
               }
            }

            o[var1] = var2;
         }
      }

      int var4 = -1;

      for (int var6 = 37; var6 != var0; var6++) {
         var4 = o[(var4 ^ a[var6]) & 0xFF] ^ var4 >>> 8;
      }

      var4 = ~var4;
      a[var0] = (byte)(var4 >> 24);
      a[var0 + 1] = (byte)(var4 >> 16);
      a[var0 + 2] = (byte)(var4 >> 8);
      a[var0 + 3] = (byte)var4;
      return Image.createImage(a, 0, a.length);
   }

   public static final void a(String var0) {
      a = a.a.getClass().getResourceAsStream(var0);
      B = 0;
   }

   private static final void a(boolean var0, boolean var1) {
      af = 16 * j;
      a[0][2] = a[0][2] | 4096;
      if (var0) {
         a[1][2] = a[1][2] | 4096;
      }

      a("/o");
      a((int)0, 23532);
      c();
      byte var2 = 16;
      if (var0) {
         var2 = 32;
      }

      int[] var13 = new int[var2];
      int var3 = 0;
      int var4 = 0;

      for (int var5 = 0; var5 < var2; var5++) {
         if (var5 == 0) {
            var4 = 0;
            var3 = a[0][0] + 116;
         } else if (var5 == 16) {
            var4 = 0;
            var3 = a[1][0] + 116;
         }

         var13[var5] = (a[var3 + var4++] & 255) << 8 | a[var3 + var4++] & 255;
      }

      b();
      a = new c[var2];
      int var17 = 0;
      var3 = 0;
      byte var16 = 0;
      byte var6 = 0;
      a("/p");
      a((int)0, 65535);
      c();

      for (int var7 = 0; var7 < var2; var7++) {
         if (var1 && (var7 == 0 || var7 == 16)) {
            var17 = 3 + i.c(0, 3);
            var3 = 8 - var17;
         }

         if (var7 == 16) {
            var16 = 1;
            var6 = 11;
         }

         a[var7] = new c(var7 & 15);
         c var8 = a[var7];
         int var9 = var13[var7];
         var8.a = var16;
         var8.d = var7;
         var8.b = var6;
         int var10;
         if (a == 8192 && var7 >= af && var7 < af + 16) {
            var10 = C[var7 - af];
            var9 += 3;
         } else {
            var10 = (a[var9++] & 255) << 16 | (a[var9++] & 255) << 8 | a[var9++] & 255;
         }

         int var11 = 6;

         while (var11-- > 0) {
            var8.a[var11] = (byte)(var10 >> (var11 << 2) & 15);
         }

         var8.g = 1 << ((a[var9] & 240) >> 4);
         var8.f = a[var9++] & 15;
         var8.a = a[var9++];

         try {
            var11 = ((a[var9] & 255) << 8 | a[var9 + 1] & 255) + 2;
            if (a == 8192 && var7 >= af && var7 < af + 16 && i[var7 - af] != null) {
               var8.a = i[var7 - af];
            } else {
               var8.a = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, var9, var11)));
            }
         } catch (Throwable var12) {
         }

         if (var1) {
            var11 = i.c(0, 3);
            if (var17 > 0 && var11 == 1) {
               var8.d = 0;
               var17--;
            } else if (var3 > 0 && var11 == 2) {
               var8.d = 2;
               var3--;
            } else {
               var8.d = 1;
            }
         } else {
            var8.d = 1;
         }
      }

      b();
   }

   private static final void h() {
      c.b = new byte[44];
      a(true, (a & 448) == 0);
      if (a != 64) {
         if (w != null) {
            int var0 = u[L * 3];
            int var1 = w.length;

            while (var1-- > 0) {
               int var2;
               byte var3;
               if (((var2 = w[var1]) & 1048560) >> 4 == var0 && (var3 = (byte)((var2 & 7340032) >> 20)) != 0) {
                  var2 &= 15;
                  int var4 = 16;

                  while (var4-- > 0) {
                     c var5 = a[af + var4];
                     if (var2 == var5.e) {
                        var5.c = var3;
                        if ((var3 & 4) == 4 || (var3 & 3) == 3) {
                           var5.a = true;
                        }
                        break;
                     }
                  }
               }
            }
         }

         int var15 = a(a[j][2]);
         int var6 = 0;
         var6 = var15 << 5;

         for (int var8 = 0; var8 < 11; var8++) {
            if (a[af + var8].a) {
               int var10 = 0;

               for (int var11 = 0; var11 < 3; var11++) {
                  if (var11 == 0) {
                     if (var8 == 0) {
                        var10 = 1;
                     } else {
                        var10 = 1 << h[var6 + var8 * 3 - 1];
                     }
                  } else if (var11 == 1) {
                     if ((var10 & 192) != 0) {
                        var10 = 192;
                     } else if ((var10 & 56) != 0) {
                        var10 = 56;
                     } else {
                        var10 = 6;
                     }
                  } else {
                     var10 = -1;
                  }

                  for (int var12 = 11; var12 < 16; var12++) {
                     c var13;
                     if (!(var13 = a[af + var12]).a && (var13.g & var10) != 0) {
                        c(af + var8, af + var12);
                        var11 = 3;
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   public static final Image b(int var0) {
      a("/o");
      b(a[1][0] + 67, 45);
      c();
      var0 = a[1][3] >> 20 & 3;
      a("/q");
      a((int)g.b[var0][0], g.b[var0][1]);
      System.arraycopy(b, 0, a, 44, 45);
      Image var2 = a(89);
      b();
      return var2;
   }

   public static final Image a(int var0, int var1) {
      a((int)var0, var1);
      return Image.createImage(a, 0, a.length);
   }

   public static final Image a(int var0, int var1, int var2) {
      System.arraycopy(b, var1, a, var0, var2);
      return a(var0 + var2);
   }

   private static final byte[] a(String var0) {
      byte[] var1;
      if (var0.equals("fkcp")) {
         var1 = new byte[9];
      } else if (var0.equals("fgc")) {
         var1 = new byte[25];
      } else if (var0.equals("fkc")) {
         var1 = new byte[25];
      } else if (var0.equals("cnf")) {
         var1 = new byte[21];
      } else if (var0.equals("cup")) {
         var1 = new byte[D];
      } else if (var0.equals("sc")) {
         var1 = new byte[F];
      } else if (var0.equals("lg")) {
         var1 = new byte[E];
      } else if (var0.equals("uefa")) {
         var1 = new byte[G];
      } else {
         var1 = new byte[262];
      }

      try {
         if ((a = RecordStore.openRecordStore(var0, true)).getNumRecords() > 0) {
            a.getRecord(1, var1, 0);
         } else if (var0.equals("fgc")) {
            var1 = a(true);
            a("fgc", var1, 25);
         } else if (var0.equals("fkc")) {
            var1 = a(false);
            a("fkc", var1, 25);
         } else {
            var1 = a();
            a("cnf", var1, 21);
         }

         a.closeRecordStore();
      } catch (Throwable var2) {
      }

      return var1;
   }

   private static final void a(String var0, byte[] var1, int var2) {
      try {
         if ((a = RecordStore.openRecordStore(var0, true)).getNumRecords() > 0) {
            a.setRecord(1, var1, 0, var2);
         } else {
            a.addRecord(var1, 0, var2);
         }

         a.closeRecordStore();
      } catch (Throwable var3) {
      }
   }

   private static final void b(String var0) {
      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Throwable var1) {
      }
   }

   private static final void e(int var0, int var1) {
      a[var0] = new int[5];
      a[var0][0] = var1;
      a[var0][1] = a[var1] & 255;
      a[var0][2] = (a[var1 + 112] & 255) << 6;
      a[var0][3] = (a[var1 + 113] & 255) << 16 | (a[var1 + 113 + 1] & 255) << 8 | a[var1 + 113 + 2] & 255;
      a[var0][4] = a[var1 + 148] & 255;

      try {
         var1 += 149;
         int var2 = ((a[var1] & 255) << 8 | a[var1 + 1] & 255) + 2;
         h[var0 << 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, var1, var2)));
         var1 += var2;
         var2 = ((a[var1] & 255) << 8 | a[var1 + 1] & 255) + 2;
         h[(var0 << 1) + 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, var1, var2)));
      } catch (Throwable var3) {
      }
   }

   private static final void g(int var0) {
      a("/m");
      a((int)5476, 911);
      c();
      String[] var1 = new String[(ae = a[p[var0]] & 255) << 1];
      int[] var2 = new int[ae * 5];
      var0 = p[var0] + 1;
      int var3 = 0;
      int var4 = 0;
      a("/o");
      b(0, 23180);
      c();

      for (int var5 = 0; var5 < ae; var5++) {
         int var6 = (a[var0++] & 255) << 8 | a[var0++] & 255;
         var2[var3++] = var6;
         var2[var3++] = b[var6] & 255;
         var2[var3++] = (b[var6 + 112] & 255) << 6;
         var2[var3++] = (b[var6 + 113] & 255) << 16 | (b[var6 + 113 + 1] & 255) << 8 | b[var6 + 113 + 2] & 255;
         var2[var3++] = b[var6 + 148] & 255;

         try {
            var6 += 149;
            int var7 = ((b[var6] & 255) << 8 | b[var6 + 1] & 255) + 2;
            var1[var4 << 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b, var6, var7)));
            var6 += var7;
            var7 = ((b[var6] & 255) << 8 | b[var6 + 1] & 255) + 2;
            var1[(var4 << 1) + 1] = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b, var6, var7)));
         } catch (Throwable var8) {
         }

         var4++;
      }

      b();
      g = var1;
      x = var2;
   }

   private static final int a(int var0, int var1) {
      var0 = var0 + 1 + (var1 << 1);
      return (a[var0++] & 0xFF) << 8 | a[var0] & 0xFF;
   }

   private static final void i() {
      d = a('x', 18);
      e = a('y', 62);
      a("/m");
      a((int)0, 5476);
      c();
      int var0 = 0;
      p = new int[11];

      for (int var1 = 0; var1 < 11; var1++) {
         p[var1] = (a[var0++] & 255) << 8 | a[var0++] & 255;
      }

      D = Image.createImage("/Latifanz/B/Logo Liga.png");
      b();
      a("/n");
      E = Image.createImage("/Latifanz/B/Logo Tim 1.png");
      b();
      a("/k");
      A = Image.createImage("/Latifanz/B/Kemampuan Tim.png");
      if (a) {
         n = a((int)4769, 89);
      }

      a = Image.createImage("/Latifanz/B/Navibar.png");
      G = Image.createImage("/Latifanz/B/galeri.png");
      H = a((int)23572, 1960);
      b();
      D = Image.createImage("/Latifanz/B/Logo Liga.png");
      Liga = Image.createImage("/Latifanz/B/Kursor Liga.png");
      player = Image.createImage("/Latifanz/B/BG Pemain.png");
      prs = Image.createImage("/Latifanz/B/press.png");
   }

   private static final void b(boolean var0) {
      if (var0) {
         e();
      }

      a("/l");
      w = a((int)0, 116);
      if (var0) {
         F = a((int)116, 156);
         K = Image.createImage("/Latifanz/B/Posisi.png");
         C = Image.createImage("/Latifanz/B/Kondisi Pemain.png");
         B = Image.createImage("/Latifanz/B/Kemampuan Pemain.png");
      }

      b();
   }

   private static final void c(boolean var0) {
      g.h();
      b(var0);
      if (var0) {
         d[0] = a(0);
         d[1] = a(1);
      }

      System.gc();
   }

   private static void j() {
      if (r == null && g.v == -1) {
         a("/j");
         if (a == 4) {
            r = Image.createImage("/Latifanz/B/BG UCL.png");
         } else if (a == 5) {
            r = Image.createImage("/Latifanz/B/BG UEL.png");
         } else {
            r = Image.createImage("/Latifanz/B/BG Menu.png");
         }

         b();
      }
   }

   private static final void k() {
      F = null;
      K = null;
      C = null;
      B = null;
      d[0] = null;
      d[1] = null;
   }

   private static final void l() {
      h = null;
      g = null;
      f = null;
      k();
      g.a(true);
      System.gc();
   }

   public static final void a(boolean var0) {
      g.g();
      a = null;
      i();
      if (var0) {
         b(true);
      }

      System.gc();
   }

   private static final void m() {
      a = null;
      y[0] = -1;
      y[1] = -1;
      a[0] = null;
      a[1] = null;
      d[0] = null;
      d[1] = null;
      a = null;
      System.gc();
   }

   private static final void n() {
      b[16] = 0;
      b[12] = 0;
      b[14] = 1;
      if (a == 8192 && (C & 1) == 0 && b[2] == 3) {
         b[2] = 1;
      }

      if (a == 4096) {
         r = null;
      }

      j = 0;
      k = 1;
      b = -1;
      a = 0;
      a = -1;
      j();
      x = null;
      g = null;
      C = null;
      i = null;
      e = null;
      y[0] = -1;
      y[1] = -1;
      z[0] = -1;
      z[1] = -1;
      a = null;
      b = null;
      a = null;
      a[0] = null;
      a[1] = null;
      u();
      System.gc();
   }

   private static final void d(boolean var0) {
      if (aq == 1) {
         b(-1);
         zCamera.save();
      } else if (X >= V) {
         zCamera.save();
      } else if (aq == 0 && c[X] == -1) {
         zCamera.save();
      } else {
         int var1 = a[c[X] * 3 + 2];
         if (aq == 0) {
            if ((var1 & 2) != 0) {
               if (67 == c[X]) {
                  g.i();
               }

               aq = 1;
               b(-1);
            } else {
               b(var1 >> 4 & 127);
            }

            switch (var1 & 12) {
               case 4:
                  b[var1 >> 11 & 15] = X;
                  break;
               case 8:
                  a = (short)(1 << (var1 >> 11 & 15));
                  break;
               case 12:
                  a = var1 >> 11 & 15;
            }
         } else if ((c[8] & 33283) != 0) {
            while (true) {
               if ((c[8] & 32770) != 0) {
                  X = (X + 1) % V;
               } else if (--X < 0) {
                  X = V - 1;
               }

               if ((a[c[X] * 3 + 2] & '耀') == 0) {
                  if (V > 12) {
                     if (X < am) {
                        am = X;
                     } else if (X >= an) {
                        am = X - 12 + 1;
                     }

                     an = am + 12;
                  }

                  a.a(1, false);
                  break;
               }
            }
         } else if ((var1 & 3) == 1 && (c[8] & 10252) != 0) {
            var1 = var1 >> 4 & 127;
            int var2 = b[var1];
            int var3 = b[var1 + 1];
            if ((c[8] & 8200) != 0) {
               var2 = (var2 + 1) % var3;
            } else if (--var2 < 0) {
               var2 = var3 - 1;
            }

            b[var1] = var2;
            if (var1 == 36) {
               zSprint.save(b[36]);
            }

            if (var1 == 6) {
               if (var2 == 1) {
                  a.a(0, false);
               } else {
                  a.c();
               }
            }
         }

         if (var0) {
            if ((a[c[X] * 3 + 2] & 3) != 1) {
               p = 319;
               zCamera.save();
               return;
            }

            p = -1;
         }

         zCamera.save();
      }
   }

   private static final boolean a(int var0) {
      if ((c[8] & 10252) != 0) {
         if ((c[8] & 8200) != 0) {
            if (++ad == var0) {
               ad = 0;
            }
         } else if (--ad < 0) {
            ad = var0 - 1;
         }

         return true;
      } else {
         return false;
      }
   }

   private static final void f(int var0, int var1) {
      int var2 = ad * var0;
      int var3 = M - var2;
      X = 0;

      for (int var4 = 0; var4 < var0; var4++) {
         p[var4] = 0;
         if (var4 > var3) {
            c[var4] = 110;
         } else {
            if (var4 == var3) {
               X = var4;
               p[X] = 20;
            }

            c[var4] = (short)var1;
         }

         f[var4] = g[var2 + var4];
      }

      if (var3 < 0) {
         X = V;
      } else if (var3 >= var0) {
         X = 0;
         p[X] = 20;
      }

      if (var0 > 12) {
         if (X >= 12 && X < V) {
            am = X - 12 + 1;
         } else {
            am = 0;
         }

         an = am + 12;
      }

      p = -1;
   }

   private static final void g(int var0, int var1) {
      d(0, 0, var1, 240, 13, false);
      if ((f & 1) != 0 && M >= O) {
         a(a[108] + ' ' + O, 6, var1 + 7, 6);
      } else {
         a(a[108] + ' ' + (M + 1), 6, var1 + 7, 6);
      }

      byte var2 = 51;

      for (int var3 = 0; var3 < 7; var3++) {
         a(a[s[var3]], var2 + 13, var1 + 7, 3);
         if ((var3 & 1) != 0) {
            a.setColor(7829367);
         } else {
            a.setColor(13421772);
         }

         var2 += 27;
      }

      int var9 = var1 + 16;

      for (int var6 = 0; var6 < var0; var6++) {
         int var4 = am + var6;
         String var7;
         if ((f & 1) != 0) {
            var7 = String.valueOf((am + var6 & 3) + 1);
         } else {
            var7 = String.valueOf(am + var6 + 1);
         }

         a(var7 + '.', 21, var9 + 18, 40);
         b(22, var9 + 2, u[m[var4] * 3 + 1], 0);
         a(g[m[var4]], 32, var9 + 18, 17);
         if (m[var4] == L) {
            a(a, g, 42, var9, 28);
         }

         var2 = 51;

         for (int var5 = 0; var5 < 7; var5++) {
            if (m[var4] == L) {
               if ((var5 & 1) != 0) {
                  a.setColor(7838122);
               } else {
                  a.setColor(10083822);
               }

               a.setColor(2236962);
            }

            a(String.valueOf(b[m[var4] * 7 + var5]), var2 + 13, var9 + 14, 3);
            var2 += 27;
         }

         a.setColor(2236962);
         var9 += 28;
      }
   }

   public static final void d() {
      if (o != -1) {
         a(a[o], 234, 316, 40);
      }

      if (p != -1) {
         a(a[p], 6, 316, 36);
      }
   }

   private static void o() {
      if (p != -1 && (c[8] & 4144) != 0) {
         aq = 0;
         a.a(0, false);
      }

      if (o != -1 && (c[8] & 64) != 0) {
         aq = 1;
         if (o == 4) {
            a.a(2, false);
         }
      }
   }

   private static final int c(int var0) {
      if ((var0 & 1) != 0) {
         return 0;
      } else if ((var0 & 6) != 0) {
         return 1;
      } else if ((var0 & 56) != 0) {
         return 2;
      } else {
         return (var0 & 192) != 0 ? 3 : 0;
      }
   }

   public static final void c(int var0, int var1) {
      c var2;
      (var2 = a[var0]).d = var1;
      a[var1].d = var0;
      a[var0] = a[var1];
      a[var1] = var2;
   }

   private static final void a(int var0, int var1, int var2, int var3, boolean var4) {
      I = a((int)var0, var1);
      if (var4) {
         au = var2;
      } else {
         au = var3;
      }
   }

   private static final void e(boolean var0) {
      int var1 = 0;
      a("/k");
      if (a != 2048 || !h) {
         switch (a) {
            case 0:
               if (a == 512) {
                  a(7580, 1731, 78, 270, var0);
                  var1 = 256;
               } else {
                  a(25532, 1655, 80, 381, var0);
                  var1 = 16384;
               }
               break;
            case 1:
               if (a == 512) {
                  a(5640, 1940, 73, 265, var0);
                  var1 = 512;
               } else {
                  a(27187, 2179, 79, 379, var0);
                  var1 = 0 | '耀';
               }
               break;
            case 2:
               a(16497, 1256, 72, 104, var0);
               var1 = 1;
               break;
            case 3:
               a(17753, 1478, 71, 103, var0);
               var1 = 2;
               break;
            case 4:
               a(13401, 1282, 81, 449, var0);
               var1 = 64;
               break;
            case 5:
               a(14683, 1814, 82, 450, var0);
               var1 = 128;
               break;
            case 6:
            case 7:
            case 8:
            case 9:
               var1 = a - 6;
               if (a == 1024) {
                  a(19231, 1835, var1 + 67, var1 + 98, var0);
                  var1 = 0 | 4 << var1;
               } else {
                  if (a == 6) {
                     a(11086, 2315, var1 + 74, var1 + 266, var0);
                  } else {
                     a(9311, 1775, var1 + 74, var1 + 266, var0);
                  }

                  var1 = 0 | 1024 << var1;
               }
         }
      } else if (!g) {
         I = a((int)29366, 2315);
      }

      if (var0) {
         c = (short)(c | var1);
      }

      b();
   }

   private static final void p() {
      switch (a) {
         case 512:
            au = 157;
            return;
         case 1024:
            au = 156;
            return;
         case 2048:
            au = 158;
            return;
         case 4096:
            au = 159;
            return;
         default:
            au = 286;
      }
   }

   private static final void h(int var0, int var1) {
      a[var0] = new int[5];

      for (int var2 = 0; var2 < 5; var2++) {
         a[var0][var2] = x[var1 * 5 + var2];
      }

      h[var0 << 1] = g[var1 << 1];
      h[(var0 << 1) + 1] = g[(var1 << 1) + 1];
      h(var0);
   }

   private static void h(int var0) {
      if (a == null) {
         a = new Image[2];
      }

      a[var0] = a(E, a[var0][1], 22, 22, 20);
   }

   public static final Image a(Image var0, int var1, int var2, int var3, int var4) {
      Image var5;
      Graphics var6;
      (var6 = (var5 = Image.createImage(var2, var3)).getGraphics()).drawImage(var0, 1, 1 + var1 * -var4, 20);
      var6.setColor(7829367);
      var6.drawRect(0, 0, var2 - 1, var3 - 1);
      return var5;
   }

   public static final void e() {
      a("/r");
      a((int)0, 808);
      c();
      int var0 = 0;
      g = new byte[20];
      f = new byte[30];
      int var1 = 0;
      int var2 = 0;
      int var3 = 0;

      while (var3 < 10) {
         if (!var2) {
            var2 = var3 * 3;
            f[var2++] = a[var1++];
            f[var2++] = a[var1++];
            f[var2] = a[var1++];
            var2 = 1;
         } else {
            g[var3] = a[var1++];
            g[var3 + 10] = (byte)var0;
            var0 += g[var3];
            var3++;
            var2 = 0;
         }
      }

      h = new byte[var2 = var0 << 5];
      var0 = 0;

      while (var2 != var0) {
         h[var0++] = a[var1++];
      }

      b();
   }

   public static final int a(int var0) {
      return (var0 & 4096) != 0 ? g[(var0 >> 8 & 15) + 10] + (var0 >> 6 & 3) : g[(var0 >> 2 & 15) + 10] + (var0 & 3);
   }

   private static final int[] a(int var0) {
      int[] var1 = new int[33];
      var0 = a(a[var0][2]);
      int var2 = 0;
      var2++;
      var1[0] = -42;
      var2++;
      var1[1] = 0;
      var2++;
      var1[2] = 1;
      var0 <<= 5;

      for (int var3 = 1; var3 < 11; var3++) {
         var1[var2++] = h[var0++] * 47 + 64 >> 7;
         var1[var2++] = h[var0++] * 27 + 64 >> 7;
         var1[var2++] = 1 << h[var0++];
      }

      return var1;
   }

   private static final void a(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      var0 *= 7;
      t[var0] = var1;
      t[var0 + 4] = b(a[var1]);
      t[var0 + 5] = var2 + 1;
      byte var6;
      byte var7;
      if (var1 != 240 && var1 != 244) {
         var6 = 1;
         var7 = 120;
      } else {
         var6 = 4;
         var7 = 10;
      }

      if (var4 > 1) {
         t[var0 + 1] = var7;

         for (int var9 = 1; var9 < var4; var9++) {
            t[var0 + 4] = t[var0 + 4] + 8 + b(a[var1 + var9]);
         }

         if (t[var0 + 4] > var3) {
            av = var3;
            t[var0 + 2] = t[var0 + 5] + 1;
         } else {
            if (var5) {
               av = t[var0 + 4] + 10;
            } else {
               av = var3;
            }

            t[var0 + 2] = t[var0 + 5] + (av - t[var0 + 4] >> 1);
         }

         t[var0 + 3] = 16 | var6;
      } else {
         t[var0 + 1] = var7;
         if (t[var0 + 4] > var3) {
            av = var3;
            t[var0 + 2] = t[var0 + 5] + 1;
            t[var0 + 3] = 17;
         } else {
            if (var5) {
               av = t[var0 + 4] + 10;
            } else {
               av = var3;
            }

            t[var0 + 2] = var2 + (av >> 1);
            t[var0 + 3] = 2 | var6;
         }
      }

      t[var0 + 6] = av - 1;
      at = 45;
   }

   private static final void i(int var0) {
      var0 *= 7;
      if (t[var0 + 4] > t[var0 + 6]) {
         if (at == 0) {
            int var1 = t[var0 + 2];
            if (q % 2 == 0) {
               var1--;
            }

            if (var1 + t[var0 + 4] < t[var0 + 5] + 1) {
               var1 = t[var0 + 5] + t[var0 + 6];
            }

            t[var0 + 2] = var1;
            return;
         }

         at--;
      }
   }

   private static final void q() {
      h();
      d[0] = a(0);
      d[1] = a(1);
      System.gc();
   }

   private static final void r() {
      a("/k");
      if ((c & 1 << ad) != 0) {
         I = a((int)c[ad][0], c[ad][1]);
      } else {
         I = a((int)31681, 254);
      }

      b();
   }

   public static final boolean a(boolean var0) {
      if (16 == a) {
         if (var0) {
            if (j == (g.d & 3)) {
               switch (I) {
                  case 0:
                  default:
                     e = true;
                     break;
                  case 1:
                  case 2:
                  case 3:
                     e = I - 1 + 2 <= g.c[0];
                     break;
                  case 4:
                     e = 3 <= g.c[0] - g.c[1];
               }
            } else {
               e = false;
            }

            b(90);
            return true;
         }

         if (H < g.c) {
            e = false;
            b(90);
            return true;
         }
      }

      return false;
   }

   private static final void a(byte[] var0, int var1, int var2) {
      a((int)var1, var2);

      for (int var3 = 0; var3 < var0.length; var3++) {
         var0[var3] = -1;
      }

      for (int var4 = 0; var4 < var2; var4++) {
         var0[a[var4] & 0xFF] = (byte)var4;
      }
   }

   public static final void a(d var0, byte[] var1) {
      c = var0;
      k = var1;
      d = var0.b(0, 0);
   }

   public static final int a(char var0) {
      return c.a(0, k[var0]);
   }

   public static final int a(String var0) {
      if (var0 == null) {
         return 0;
      }

      int var1;
      if ((var1 = var0.length()) == 0) {
         return 0;
      }

      char[] var2 = new char[var1];
      var0.getChars(0, var1, var2, 0);
      short var5 = 0;
      int var3 = var1;

      while (var3-- > 0) {
         char var4;
         if ((var4 = var2[var3]) != ' ' && var4 != '|') {
            byte var6;
            if ((var6 = k[var4]) == -1) {
               var6 = k[90];
            }

            var5 += c.a(0, var6);
         } else {
            var5 += 4;
         }
      }

      return var5 - (var1 - 1);
   }

   private static final String[] a(char var0, int var1) {
      String[] var2 = new String[var1];
      DataInputStream var11 = new DataInputStream(a.a.getClass().getResourceAsStream('/' + String.valueOf(var0)));
      int var3 = 0;

      for (int var4 = 0; var4 < var1; var4++) {
         try {
            var2[var4] = var11.readUTF();
            if (var4 == 176) {
               var3 = 1;
            }
         } catch (Throwable var10) {
            return zCamera.labels(null);
         }
      }

      try {
         if (var3) {
            int var17 = null;
            switch (b[4]) {
               case 0:
                  var17 = "gmg_en.txt";
                  break;
               case 1:
                  var17 = "gmg_fr.txt";
                  break;
               case 2:
                  var17 = "gmg_de.txt";
                  break;
               case 3:
                  var17 = "gmg_es.txt";
                  break;
               case 4:
                  var17 = "gmg_it.txt";
                  break;
               case 5:
                  var17 = "gmg_pt.txt";
                  break;
               default:
                  var17 = "gmg_en.txt";
            }

            String var12;
            a(var12 = new DataInputStream(a.a.getClass().getResourceAsStream("/" + var17)).readUTF());
            a(a, c);
            String var13;
            if ((var13 = var12.trim()).indexOf(124, 0) > -1) {
               var13.replace('|', ' ');
            }

            var3 = var13.length();
            var17 = 0;
            int var5 = 0;
            String var6 = "";

            while (var17 < var3) {
               var1 = var3;
               int var7 = var17 - 1;
               var7 = var13.indexOf(32, var7 + 1);
               boolean var8 = false;
               if (var7 == -1) {
                  var8 = true;
                  var7 = var1;
               } else {
                  var8 = false;
               }

               String var15 = "";
               if (var17 >= 0 && var7 <= var13.length() && var17 <= var7) {
                  var15 = var13.substring(var17, var7);
               }

               var17 = a(var15);
               if (var5 > 0) {
                  if (var5 + var17 + 5 < 240 * J / 100) {
                     var6 = var6 + " ";
                     var5 += 5;
                  } else {
                     var6 = var6 + "|";
                     var5 = 0;
                     if (var17 + 5 >= 240 * J / 100) {
                        if (var15.equals("Weltmeisterschaft")) {
                           var15 = "Weltmeister-";
                           var7 -= 7;
                        }

                        if (var15.equals("Mittelfeldspielern")) {
                           var15 = "Mittelfeld-";
                           var7 -= 9;
                        }

                        if (var15.equals("ausschlaggebender")) {
                           var15 = "ausschlagge-";
                           var7 -= 7;
                        }

                        if (var15.equals("AuÃŸenverteidigern")) {
                           var15 = "AuÃŸenvertei-";
                           var7 -= 7;
                        }
                     }
                  }
               }

               var6 = var6 + var15;
               if (var8) {
                  var6 = var6 + "|";
                  var5 = 0;
               } else {
                  var5 += var17;
               }

               var17 = var7 + 1;
            }

            var6 = var6.substring(0, var6.length() - 1);
            var2[176] = var6;
         }
      } catch (Throwable var9) {
         return zCamera.labels(var2);
      }

      return zCamera.labels(var2);
   }

   private static final int a(String var0, char var1) {
      var1 = 0;
      int var2 = 0;

      do {
         var2 = var0.indexOf(124, var2);
         var1++;
         if (var2 != -1) {
            var2++;
         }
      } while (var2 != -1);

      return var1;
   }

   public static final int b(String var0) {
      return a(var0, (char)124) * (d + 4) - 4;
   }

   private static final String a(StringBuffer var0, int var1) {
      var1 = var0.length();
      int var2 = 0;
      int var3 = var1;

      for (int var4 = 1; var1 != var4; var4++) {
         if (' ' == var0.charAt(var4)) {
            var3 = var4;
         }

         if (222 < a(var0.toString().substring(var2, var4 + 1))) {
            var0.setCharAt(var3, '|');
            var2 = var3 + 1;
         }
      }

      return var0.toString();
   }

   private static final void j(int var0) {
      int var1 = var0 * 7;
      a(a[t[var1]], '|', t[var1 + 1], t[var1 + 2], t[var1 + 3], var0);
   }

   public static final void a(String var0, char var1, int var2, int var3, int var4, int var5) {
      var1 = a(var0, '|');
      int var6 = var0.length();
      int var7 = 0;
      if ((var4 & 66) != 0) {
         var3 -= var1 * d + (var1 - 1 << 2) >> 1;
      } else if ((var4 & 32) != 0) {
         var3 -= var1 * d + (var1 - 1 << 2);
      }

      var4 ^= var4 & 50;
      int var8;
      if (var5 == -1) {
         var5 = 0;
         var8 = 320;
      } else {
         var1 = var5 * 7;
         var5 = t[var1 + 5];
         var8 = t[var1 + 6];
      }

      zCamera.clip(a, 0, var5, 240, var8);

      while (var7 < var6 && var3 < var5 + var8) {
         if ((var1 = var0.indexOf(124, var7)) == -1) {
            var1 = var6;
         }

         if (var3 + d >= var5) {
            a(var0.substring(var7, var1), var2, var3, var4 | 16);
         }

         var7 = var1 + 1;
         var3 += d + 4;
      }

      zCamera.clip(a, 0, 0, 240, 320);
   }

   public static final void a(String var0, int var1, int var2, int var3) {
      int var4;
      char[] var5 = new char[var4 = var0.length()];
      int[][] var6 = new int[var4][2];
      int var7 = 0;
      var0.getChars(0, var4, var5, 0);

      for (int var9 = 0; var9 < var4; var9++) {
         if (var5[var9] != ' ' && var5[var9] != '|') {
            byte var8;
            if ((var8 = k[var5[var9] & 0xFF]) == -1) {
               var8 = k[90];
            }

            var6[var9][0] = var8;
            var6[var9][1] = c.a(0, var8);
            var7 += var6[var9][1];
         } else {
            var6[var9][0] = -1;
            var6[var9][1] = 4;
            var7 += 4;
         }
      }

      var7 -= var4 - 1;
      if ((var3 & 66) != 0) {
         var2 -= d >> 1;
      } else if ((var3 & 32) != 0) {
         var2 -= d;
      }

      if ((var3 & 1) != 0) {
         var1 -= var7 >> 1;
      } else if ((var3 & 8) != 0) {
         var1 -= var7;
      }

      for (int var10 = 0; var10 < var4; var10++) {
         if (var6[var10][0] != -1) {
            int var12 = var6[var10][0];
            d var11 = c;
            c.a = var12;
            var11.d = var11.b + var11.a * 4 * var11.i;
            c.a(var1, var2, 0, false);
         }

         var1 += var6[var10][1] + -1;
      }
   }

   private static final byte[] a() {
      int var0 = a.getAppProperty("MIDlet-Version").hashCode();
      byte[] var1;
      (var1 = new byte[21])[0] = (byte)(var0 >> 24);
      var1[1] = (byte)(var0 >> 16);
      var1[2] = (byte)(var0 >> 8);
      var1[3] = (byte)var0;
      var1[4] = c;
      var1[5] = (byte)b[4];
      var1[6] = (byte)(b[10] + (b[8] << 1) + (b[2] << 2) + (b[0] << 4));
      var1[7] = a;
      var1[8] = e;
      var1[9] = (byte)C;
      var1[10] = d;
      var1[11] = (byte)(D >> 8);
      var1[12] = (byte)D;
      var1[13] = (byte)(E >> 8);
      var1[14] = (byte)E;
      var1[15] = (byte)(F >> 8);
      var1[16] = (byte)F;
      var1[17] = (byte)(G >> 8);
      var1[18] = (byte)G;
      var1[19] = (byte)(c >> 8);
      var1[20] = (byte)c;
      return var1;
   }

   public static final void f() {
      a("cnf", a(), 21);
   }

   private static final void s() {
      byte[] var0;
      (var0 = new byte[262])[0] = (byte)M;
      var0[1] = (byte)(d >> 8);
      var0[2] = (byte)d;
      int var1 = a[j][3];
      var0[3] = (byte)(var1 >> 16);
      var0[4] = (byte)(var1 >> 8);
      var0[5] = (byte)var1;
      var1 = 6;
      int var2 = 54;

      for (int var3 = 0; var3 < 16; var3++) {
         int var4 = C[var3];
         var0[var1++] = (byte)(var4 >> 16);
         var0[var1++] = (byte)(var4 >> 8);
         var0[var1++] = (byte)var4;
         if (i[var3] != null) {
            byte[] var5;
            var4 = (var5 = i[var3].getBytes()).length;
            var0[var2++] = (byte)var4;
            System.arraycopy(var5, 0, var0, var2, var4);
         } else {
            var2++;
            var4 = 0;
         }

         var2 += var4;
      }

      a("et", var0, 262);
      d = (byte)(d | 32);
      f();
   }

   private static final void t() {
      d = (byte)(d & -33);
      C &= -5;
      String var0 = "et";

      try {
         RecordStore.deleteRecordStore(var0);
      } catch (Throwable var1) {
      }

      f();
   }

   private static final byte[] a(boolean var0) {
      byte[] var1 = new byte[25];
      a("/m");
      a((int)5476, 911);
      c();
      ae = a[p[0]] & 255;
      int var2 = p[0] + 1;
      a("/o");
      b(0, 23180);
      c();
      int[] var3 = new int[5];
      int[] var4 = new int[5];

      for (int var5 = 0; var5 < 5; var5++) {
         var4[var5] = i.c(0, ae);
      }

      int var12 = 0;

      for (int var6 = 0; var6 < ae; var6++) {
         for (int var7 = 0; var7 < 5; var7++) {
            if (var4[var7] == var6) {
               var3[var12++] = (a[var2++] & 255) << 8 | a[var2++] & 255;
            }
         }
      }

      b();
      int[] var9 = var3;
      byte var10 = 0;

      for (int var11 = 0; var11 < 5; var11++) {
         var1[var10] = (byte)var11;
         var1[var10 + 1] = (byte)(var9[var11] >> 8);
         var1[var10 + 2] = (byte)var9[var11];
         if (var0) {
            var1[var10 + 3] = (byte)(f[var11] >> 8);
            var1[var10 + 4] = (byte)f[var11];
         } else {
            var1[var10 + 3] = (byte)(g[var11] >> 8);
            var1[var10 + 4] = (byte)g[var11];
         }

         var10 += 5;
      }

      return var1;
   }

   private static final void f(boolean var0) {
      byte[] var3;
      if (var0) {
         var3 = a("fgc");
      } else {
         var3 = a("fkc");
      }

      B = new int[15];
      byte var1 = 0;

      for (byte var2 = 0; var2 < 25; var2 += 5) {
         B[var1] = var3[var2];
         B[var1 + 1] = ((var3[var2 + 1] & 255) << 8) + (var3[var2 + 2] & 255);
         B[var1 + 2] = ((var3[var2 + 3] & 255) << 8) + (var3[var2 + 4] & 255);
         var1 += 3;
      }
   }

   private static final void a(byte var0) {
      f = false;
      S = 0;
      O = 0;
      Q = 0;
      f = 0;
      w = null;
      int var1;
      if ((a & 5120) != 0) {
         byte var2;
         if (a >= 6) {
            var2 = 3;
            var1 = 16;
            P = 16;
            N = 4;
            T = 3;
            b[14] = 1;
         } else {
            f = (byte)(f | 1);
            switch (a) {
               case 2:
               default:
                  var1 = 32;
                  N = 7;
                  T = 3;
                  O = 3;
                  break;
               case 3:
                  var1 = 16;
                  N = 6;
                  T = 2;
                  O = 3;
                  break;
               case 4:
                  var1 = 32;
                  N = 10;
                  T = 1;
                  O = 6;
                  f = (byte)(f | 6);
                  break;
               case 5:
                  var1 = 48;
                  Q = 8;
                  N = 11;
                  T = 1;
                  O = 6;
                  f = (byte)(f | 6);
            }

            if (var0 != -1) {
               f = (byte)var0;
            }

            if ((f & 1) == 0) {
               var2 = 3;
               var1 = (var1 >> 1) + Q;
               Q = 0;
               if ((f & 32) != 0) {
                  if (M >= N - 2) {
                     P = var1 >> N - 2 - O;
                  } else {
                     P = var1 >> M - O;
                  }

                  m = new byte[P];
               } else {
                  P = var1;
               }

               if ((f & 4) == 0) {
                  b[14] = 1;
               } else {
                  b[14] = 0;
               }
            } else {
               var2 = 7;
               P = var1;
               m = new byte[var1];
               var0 = P;

               while (var0-- > 0) {
                  m[var0] = (byte)var0;
               }

               if ((f & 2) != 0) {
                  o = new byte[(P >> 2) * 18];
               }

               b[14] = 0;
            }
         }

         var0 = var1 * var2;
      } else {
         if (a != 2048) {
            if (a >= 6) {
               var1 = 20;
               N = 38;
               f = (byte)(f | 4);
            } else {
               var1 = 16;
               N = 15;
            }

            var0 = var1 * 7;
            m = new byte[var1];
            int var6 = var1;

            while (var6-- > 0) {
               m[var6] = (byte)var6;
            }
         } else {
            var1 = 16;
            var0 = 112;
            N = 15;
            g = false;
            v = new int[16];
            m = new byte[16];
            int var5 = 16;

            while (var5-- > 0) {
               m[var5] = (byte)var5;
            }

            h = false;
         }

         P = var1;
         T = 0;
         b[14] = 0;
      }

      u = new int[(R = var1 + Q) * 3];
      b = new short[var0];
   }

   private static final void u() {
      u = null;
      b = null;
      m = null;
      e = null;
      n = null;
      o = null;
      v = null;
      w = null;
      f = 0;
      h = false;
      g = false;
   }

   private static final int a() {
      switch (a) {
         case 0:
         case 2:
            return 0;
         case 1:
         case 4:
         case 5:
         default:
            return -1;
         case 3:
            return 8;
         case 6:
            return 2;
         case 7:
            return 1;
         case 8:
            return 4;
         case 9:
            return 3;
      }
   }

   private static final void a(int var0, int var1, String[] var2, int[] var3, int var4) {
      if (var0 == var4) {
         L = var1;
      }

      var2[var1] = g[var0];
      var0 *= 3;
      var1 *= 3;
      var3[var1] = u[var0];
      var3[var1 + 1] = u[var0 + 1];
      var3[var1 + 2] = u[var0 + 2];
   }

   private static final void a(int var0, String[] var1, int[] var2) {
      P = var0;
      Q = 0;
      R = P + Q;
      g = var1;
      u = var2;
      b = new short[var0 * 3];
   }

   private static final String a(int var0) {
      try {
         var0 += 149;
         int var1 = ((a[var0] & 255) << 8 | a[var0 + 1] & 255) + 2;
         var0 += var1;
         var1 = ((a[var0] & 255) << 8 | a[var0 + 1] & 255) + 2;
         return DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, var0, var1)));
      } catch (Throwable var2) {
         return null;
      }
   }

   private static final void v() {
      if (g == null) {
         a("/o");
         a((int)0, 23180);
         c();
         g = new String[R];

         for (int var0 = 0; var0 < R; var0++) {
            g[var0] = a(u[var0 * 3]);
         }

         b();
      }
   }

   private static final void a(int var0, int var1, int[] var2) {
      var0 = u[var0 * 3 + 2];
      var1 = u[var1 * 3 + 2];
      int var3 = 5;
      int var4 = 5;

      for (int var5 = 0; var5 < 5; var5++) {
         var3 += var0 >> (var5 << 2) & 15;
         var4 += var1 >> (var5 << 2) & 15;
      }

      int var13;
      if (i.c(0, 6) == 5) {
         var13 = i.c(0, 3);
      } else {
         var13 = 0;
      }

      var0 = var3 + var4 >> 1;
      if ((var0 = i.c(0, var3 + var4 + var0)) < var3) {
         var0 = (var1 = i.c(0, 2)) + 1 + i.c(0, 3 - var1 + var13);
      } else if (var0 < var3 + var4) {
         var1 = (var0 = i.c(0, 2)) + 1 + i.c(0, 3 - var0 + var13);
      } else {
         var1 = var0 = i.c(0, 2);
      }

      var2[0] = var0;
      var2[1] = var1;
      if (var0 != 0) {
         while (var0-- > 0) {
            var2[4 + i.c(0, 3)]++;
         }
      }

      if (var1 != 0) {
         var0 = var1;

         while (var0-- > 0) {
            var2[7 + i.c(0, 3)]++;
         }
      }
   }

   private static final void g(boolean var0) {
      if (a == 1024 || var0) {
         d = (byte)(d & -3);
         D = 0;
         String var1 = "cup";

         try {
            RecordStore.deleteRecordStore(var1);
         } catch (Throwable var5) {
         }
      }

      if (a == 512 || var0) {
         d = (byte)(d & -2);
         E = 0;
         String var6 = "lg";

         try {
            RecordStore.deleteRecordStore(var6);
         } catch (Throwable var4) {
         }
      }

      if (a == 2048 || var0) {
         d = (byte)(d & -5);
         F = 0;
         String var7 = "sc";

         try {
            RecordStore.deleteRecordStore(var7);
         } catch (Throwable var3) {
         }
      }

      if (a == 4096 || var0) {
         d = (byte)(d & -9);
         G = 0;
         String var8 = "uefa";

         try {
            RecordStore.deleteRecordStore(var8);
         } catch (Throwable var2) {
         }
      }

      f();
   }

   private static final String a(int var0, int var1, String var2) {
      if ((f & 1) != 0 && M < var1) {
         return a[88] + " - " + var2;
      } else if (var0 == 1) {
         return a[83];
      } else {
         String var3 = "1/" + String.valueOf(var0) + ' ' + a[83];
         if ((f & 4) != 0) {
            return (f & 8) != 0 ? var3 + " - " + a[87] : var3 + " - " + a[86];
         } else {
            return var3;
         }
      }
   }

   private static final void w() {
      int var2 = 0;
      byte[] var0;
      if (a == 1024) {
         var0 = a("cup");
      } else if (a == 512) {
         var0 = a("lg");
      } else if (a == 2048) {
         var0 = a("sc");
      } else {
         var0 = a("uefa");
      }

      a = (var0[0] & 240) >> 4;
      var2++;
      b[2] = var0[0] & 15;
      var2++;
      M = var0[1] & 255;
      var2++;
      a(f = var0[2]);
      var2++;
      L = var0[3] & 255;
      a("/o");
      a((int)0, 23180);
      c();
      g = new String[R];

      for (int var3 = 0; R != var3; var3++) {
         int var1 = (var0[var2++] & 255) << 8 | var0[var2++] & 255;
         int var4 = var3 * 3;
         u[var4] = var1;
         u[var4 + 1] = a[var1] & 255;
         u[var4 + 2] = (a[var1 + 113] & 255) << 16 | (a[var1 + 113 + 1] & 255) << 8 | a[var1 + 113 + 2] & 255;
         g[var3] = a(var1);
      }

      b();
      if ((a & 5120) != 0) {
         if ((f & 1) != 0) {
            if ((f & 2) != 0) {
               for (int var20 = 0; var20 < o.length; var20++) {
                  o[var20] = var0[var2++];
               }
            }

            var2 = a(var0, var2);
         } else {
            if ((f & 32) != 0) {
               for (int var21 = 0; var21 < m.length; var21++) {
                  m[var21] = var0[var2++];
               }
            }

            for (int var22 = 0; R != var22; var22++) {
               int var5 = var22 * 3;
               b[var5] = (short)(var0[var2++] & 0xFF);
               b[var5 + 1] = (short)(var0[var2++] & 0xFF);
               b[var5 + 2] = (short)(var0[var2++] & 0xFF);
            }
         }
      } else {
         if (a != 512) {
            for (int var23 = 0; P != var23; var23++) {
               v[var23] = (var0[var2++] & 255) << 8 | var0[var2++] & 255;
            }

            if (var0[var2++] == 15) {
               g = true;
            }
         }

         var2 = a(var0, var2);
      }

      int var6;
      if ((var6 = var0[var2++] & 255) != 0) {
         w = new int[var6];

         for (int var24 = 0; var6 != var24; var24++) {
            w[var24] = (var0[var2++] & 255) << 24 | (var0[var2++] & 255) << 16 | (var0[var2++] & 255) << 8 | var0[var2++] & 255;
         }
      }

      if ((f & 1) != 0) {
         int var25 = P >> 2;

         for (int var7 = 0; var25 != var7; var7++) {
            i(var7 << 2, (var7 << 2) + 4);
         }
      } else if ((a & 2560) != 0) {
         i(0, P);
         if (a == 2048 && M == N && (!g && (m[0] == L || m[1] == L) || g && (m[15] == L || m[14] == L))) {
            h = true;
         }
      }

      if (a == 4096) {
         r = null;
         j();
      }
   }

   private static final void a(int var0, int var1, int var2) {
      a.drawImage(G, var0, var1, var2);
   }

   private static final void h(boolean var0) {
      if ((f & 4) == 0 || (f & 8) != 0) {
         M++;
      }

      if (M == N - 1) {
         f = (byte)(f & 32);
         b[14] = 1;
      }

      if (var0 && (f & 24) == 24) {
         int[] var1 = new int[var0 = P >> 1];
         int var2 = 0;

         for (int var3 = 0; var3 < P; var3++) {
            byte var4 = m[var3];
            if (b[var4 * 3] == M - O) {
               var1[var2++] = var4;
            }
         }

         m = new byte[var0];

         for (int var7 = 0; var7 < var0; var7++) {
            int var8;
            do {
               var2 = i.c(0, var0);
            } while ((var8 = var1[var2]) == -1);

            var1[var2] = -1;
            m[var7] = (byte)var8;
         }

         P = var0;
      }

      if ((f & 16) != 0 && M == N - 2) {
         f = (byte)(f & -17);
      }

      if ((f & 4) != 0) {
         f = (byte)(f & -9 | f & 8 ^ 8);
      } else {
         f = (byte)(f & -9);
      }
   }

   private static final int d(int var0) {
      return var0 == L ? 10083822 : 15658734;
   }

   private static final void b(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = var3;
      if ((f & 32) != 0) {
         var6 = m[var6];
      }

      if ((var6 = b[var6 * 3] - (N - O - (T + 1))) > 0) {
         a.setColor(16711680);

         for (int var7 = 0; var7 < var6; var7++) {
            if (var7 >= var4) {
               if (!var5) {
                  a.fillRect(var0, var1, 37, 1);
               } else {
                  a.fillRect(var0 - 37, var1, 37, 1);
               }
            } else {
               if (var5) {
                  var0 -= 7;
               }

               a.fillRect(var0, var1, 7, 1);
               if (!var5) {
                  var0 += 7;
               }

               if ((var3 & 1 << var7) != 0) {
                  a.drawLine(var0, var1, var0, var1 - var2);
                  var1 -= var2;
               } else {
                  a.drawLine(var0, var1, var0, var1 + var2);
                  var1 += var2;
               }

               var2 <<= 1;
            }
         }
      }
   }

   private static final void c(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = 128 >> var3;
      int var7 = var1 - (var6 >> 1);
      var1 += var6 >> 1;
      a.setColor(6710886);
      a.drawLine(var0, var7, var0, var1);
      if (!var5) {
         var0 -= 7;
      }

      a.fillRect(var0, var7, 7, 1);
      a.fillRect(var0, var1, 7, 1);
      if (var5) {
         var0 += 7;
      }

      var2 <<= 1;
      if (++var3 >= var4) {
         if (var5) {
            var2 += 1 << var4;
         }

         var3 = var2++;
         b(var0, var7, var6 >> 1, var3, var4, var5);
         b(var0, var1, var6 >> 1, var2, var4, var5);
         if (!var5) {
            var0 -= 23;
         }

         var4 = var7 - 8;
         var1 -= 8;
         if ((f & 32) != 0) {
            var3 = m[var3];
            var2 = m[var2];
         }

         a.setColor(d(var3));
         a.drawRect(var0, var4, 22, 15);
         b(var0 + 1, var4 + 1, u[var3 * 3 + 1], 0);
         a.setColor(d(var2));
         a.drawRect(var0, var1, 22, 15);
         b(var0 + 1, var1 + 1, u[var2 * 3 + 1], 0);
      } else {
         c(var0, var7, var2, var3, var4, var5);
         c(var0, var1, var2 + 1, var3, var4, var5);
      }
   }

   private static final void a(int var0, int var1, short var2, short var3) {
      int var4;
      short var5;
      short var7;
      if (var0 < var1) {
         var4 = var0;
         var5 = (short)var2;
         var0 = var1;
         var7 = (short)var3;
         var2 = -var3;
      } else {
         var4 = var1;
         var5 = (short)var3;
         var7 = (short)var2;
         var2 = var3;
      }

      var0 = (var3 = var4 >> 2) * 18 + i[var4 - (var3 << 2)] + (var0 - var4 - 1) * 3;
      if (var5 > var7) {
         o[var0] = (byte)(o[var0] + 3);
      } else if (var5 < var7) {
         o[var0] = (byte)(o[var0] - 3);
      }

      o[var0 + 1] = (byte)(o[var0 + 1] + (byte)(var5 - var7));
      o[var0 + 2] = (byte)(o[var0 + 2] + var2);
   }

   public static final boolean a() {
      return (f & 14) == 14;
   }

   public static final int a(int var0, int var1, int[] var2) {
      int var3 = 0;
      int var4 = 0;
      if (var2 != null) {
         var3 = var2[0];
         var4 = var2[1];
      }

      int var6;
      if ((var6 = b[var0 + 1] + b[var0 + 2] + var3 - (b[var1 + 1] + b[var1 + 2] + var4)) > 0) {
         return 0;
      } else if (var6 < 0) {
         return 1;
      } else if ((var0 = b[var0 + 2] - (b[var1 + 2] + var4)) > 0) {
         return 32;
      } else {
         return var0 < 0 ? 33 : -1;
      }
   }

   private static final void i(int var0, int var1) {
      int var2 = 0;

      for (int var3 = var0; var1 != var3; var3++) {
         short var4 = -1;
         short var5 = -128;
         short var6 = -1;
         int var7 = -1;

         for (int var8 = var0; var1 != var8; var8++) {
            if ((var2 & 1 << var8) == 0) {
               int var9 = var8 * 7;
               short var10 = b[var9];
               short var11 = b[var9 + 6];
               short var15 = b[var9 + 4];
               if (var10 > var4) {
                  var4 = var10;
                  var5 = var11;
                  var6 = var15;
                  var7 = var8;
               } else if (var10 == var4) {
                  boolean var10000;
                  label48: {
                     var4 = var10;
                     int var13 = var8;
                     int var12 = var7;
                     if ((f & 2) != 0 && M == O - 1) {
                        int var14;
                        var12 = (var14 = var12 >> 2) * 18 + i[var12 - (var14 << 2)] + (var13 - var12 - 1) * 3;
                        if (o[var12] < 0 || o[var12 + 1] < 0 || o[var12 + 2] < 0) {
                           var10000 = true;
                           break label48;
                        }
                     }

                     var10000 = false;
                  }

                  if (var10000 || var11 > var5) {
                     var5 = var11;
                     var6 = var15;
                     var7 = var8;
                  } else if (var11 == var5) {
                     var5 = var11;
                     if (var15 > var6) {
                        var6 = var15;
                        var4 = var10;
                        var7 = var8;
                     }
                  }
               }
            }
         }

         m[var3] = (byte)var7;
         var2 |= 1 << var7;
      }
   }

   private static final void b(int var0, int var1, short var2, short var3) {
      b[var0 + 4] = (short)(b[var0 + 4] + var2);
      b[var0 + 5] = (short)(b[var0 + 5] + var3);
      b[var0 + 6] = (short)(b[var0 + 6] + var2);
      b[var0 + 6] = (short)(b[var0 + 6] - var3);
      b[var1 + 4] = (short)(b[var1 + 4] + var3);
      b[var1 + 5] = (short)(b[var1 + 5] + var2);
      b[var1 + 6] = (short)(b[var1 + 6] + var3);
      b[var1 + 6] = (short)(b[var1 + 6] - var2);
      if (var2 > var3) {
         b[var0 + 1]++;
         b[var0] = (short)(b[var0] + 3);
         b[var1 + 3]++;
      } else if (var3 > var2) {
         b[var1 + 1]++;
         b[var1] = (short)(b[var1] + 3);
         b[var0 + 3]++;
      } else {
         b[var1 + 2]++;
         b[var1]++;
         b[var0 + 2]++;
         b[var0]++;
      }
   }

   private static final byte[] a(int var0) {
      int var1 = var0 << 1;
      byte[] var2 = new byte[var0];
      byte[] var3 = new byte[var0];
      byte[] var4 = new byte[var1];
      byte var5 = (byte)(var1 - M % var1);
      var2[0] = 0;

      for (int var6 = 1; var6 < var0; var6++) {
         if (var5 == var1) {
            var5 = 1;
         }

         var2[var6] = var5++;
      }

      for (int var8 = var0; var8-- > 0; var3[var8] = var5++) {
         if (var5 == var1) {
            var5 = 1;
         }
      }

      for (int var9 = 0; var9 < var0; var9++) {
         var1 = var9 << 1;
         if ((f & 8) != 0) {
            var4[var1] = var3[var9];
            var4[var1 + 1] = var2[var9];
         } else {
            var4[var1] = var2[var9];
            var4[var1 + 1] = var3[var9];
         }
      }

      return var4;
   }

   private static final int a(byte[] var0, int var1) {
      for (int var2 = 0; P != var2; var2++) {
         short var3 = (short)(var0[var1++] & 0xFF);
         short var4 = (short)(var0[var1++] & 0xFF);
         short var5 = (short)((var0[var1++] & 255) << 8 | var0[var1++] & 0xFF);
         short var6 = (short)((var0[var1++] & 255) << 8 | var0[var1++] & 0xFF);
         int var7 = var2 * 7;
         b[var7 + 1] = var3;
         b[var7 + 2] = var4;
         b[var7 + 4] = var5;
         b[var7 + 5] = var6;
         b[var7 + 3] = (short)(M - var3 - var4);
         b[var7] = (short)(var3 * 3 + var4);
         b[var7 + 6] = (short)(var5 - var6);
      }

      return var1;
   }

   private static final int b(byte[] var0, int var1) {
      for (int var3 = 0; P != var3; var3++) {
         int var4 = var3 * 7;
         var0[var1++] = (byte)b[var4 + 1];
         var0[var1++] = (byte)b[var4 + 2];
         short var2 = b[var4 + 4];
         var0[var1++] = (byte)(var2 >> 8);
         var0[var1++] = (byte)var2;
         var2 = b[var4 + 5];
         var0[var1++] = (byte)(var2 >> 8);
         var0[var1++] = (byte)var2;
      }

      return var1;
   }

   private static final void i(boolean var0) {
      if (w != null) {
         int var1 = w.length;
         int var2 = 0;

         for (int var3 = 0; var3 < var1; var3++) {
            int var4 = w[var3];
            byte var5;
            if (var0 && ((var5 = (byte)((var4 & 7340032) >> 20)) & 4) != 4 && (var5 & 3) != 3) {
               var4 &= -7340033;
            }

            if ((var4 & -1048576) != 0) {
               w[var2++] = var4;
            }
         }

         int[] var6 = new int[var2];
         System.arraycopy(w, 0, var6, 0, var2);
         w = var6;
      }
   }

   private static final void x() {
      int var0 = a[j][0];
      int var1 = a[k][0];
      int var2;
      if (g.a[0] != null) {
         var2 = g.c[0] + g.c[1];
      } else {
         var2 = 0;
      }

      for (int var3 = 0; var2 + 16 != var3; var3++) {
         int var4;
         int var10;
         if (var3 < 16) {
            int var5 = a[af + var3].c;
            if (a[af + var3].c == 0) {
               continue;
            }

            var4 = (var0 << 4) + a[af + var3].e;
            if ((var5 & 4) == 4 || (var5 & 3) == 3) {
               var5 = 0;
            } else if ((var5 & 16) != 0) {
               var5 = 4;
            } else {
               if ((var5 & 1) != 0) {
                  var5 |= 2;
               }

               if ((var5 & 8) != 0) {
                  var5 |= 1;
               } else {
                  var5 &= -2;
               }
            }

            var10 = (var5 & -25) << 20;
         } else {
            c var6;
            if ((var6 = g.a[var3 - 16]).a == j) {
               var4 = (var0 << 4) + var6.e;
            } else {
               var4 = (var1 << 4) + var6.e;
            }

            var10 = 8388608;
         }

         if (w == null) {
            (w = new int[1])[0] = var10 | var4;
         } else {
            int var11;
            int var7 = var11 = w.length;

            while (var7-- > 0) {
               int var13 = w[var7] & 1048575;
               boolean var8 = false;
               if (var13 == var4) {
                  if (var3 < 16) {
                     w[var7] = w[var7] & -7340033;
                     w[var7] = w[var7] | var10;
                  } else {
                     w[var7] = w[var7] + var10;
                  }
                  break;
               }
            }

            if (var7 < 0) {
               int[] var12 = w;
               w = new int[var11 + 1];
               System.arraycopy(var12, 0, w, 0, var11);
               w[var11] = var10 | var4;
            }
         }
      }
   }

   private static final void a(int[] var0, int var1, int var2) {
      if (var0[0] != 0 || var0[1] != 0) {
         int var3;
         if (w == null) {
            var3 = 0;
         } else {
            var3 = w.length;
         }

         var1 = u[var1 * 3];
         var2 = u[var2 * 3];

         for (int var4 = 0; var4 < 6; var4++) {
            int var5;
            if ((var5 = var0[var4 + 4]) != 0) {
               int var6;
               if (var4 < 3) {
                  var6 = (var1 << 4) + 10 - var4;
               } else {
                  var6 = (var2 << 4) + 10 - (var4 - 3);
               }

               int var7;
               for (var7 = 0; var7 < var3; var7++) {
                  int var10000 = w[var7] & 1048575;
                  boolean var8 = false;
                  if (var10000 == var6) {
                     w[var7] = w[var7] + (var5 << 23);
                     break;
                  }
               }

               if (var7 == var3) {
                  int[] var11 = w;
                  w = new int[++var3];
                  if (var7 != 0) {
                     System.arraycopy(var11, 0, w, 0, var7);
                  }

                  w[var7] = var6 | var5 << 23;
               }
            }
         }
      }
   }

   private static final void y() {
      if (w != null) {
         int var0 = w.length;

         while (var0-- > 1) {
            int var1 = w[var0] >>> 23;
            int var2 = var0;

            while (var2-- > 0) {
               int var3 = w[var2] >>> 23;
               if (var1 > var3) {
                  var1 = var3;
                  var3 = w[var0];
                  w[var0] = w[var2];
                  w[var2] = var3;
               }
            }
         }
      }
   }

   public static final void d(int var0, int var1) {
      a = a[var0];
      h = var1;
      switch (var1) {
         case 1:
            f = 36;
            U = 32;
            return;
         case 2:
            f = 36;
            U = 22;
            return;
         case 3:
            f = 81;
            U = 40;
            return;
         case 4:
            f = 36;
            U = 22 + b(a[g]) + 16;
            return;
         default:
            f = 54;
            U = 22;
      }
   }

   public static final void a(int var0, boolean var1) {
      if (0 != f) {
         byte var5;
         if (h == 3) {
            var5 = 36;
         } else if (h == 4) {
            var5 = -16;
         } else {
            var5 = 0;
         }

         if (f - var5 <= 36) {
            int var2;
            if (f - var5 >= 32) {
               var2 = (36 - f + var5) * U / 4;
            } else if (4 < f) {
               var2 = U;
            } else {
               var2 = f * U / 4;
            }

            int var3;
            var2 = (var3 = 160 - (var2 >> 1)) + var2;

            for (int var4 = var3; var4 < var2; var4++) {
               a.drawImage(a, 0, var4, 20);
            }

            if (4 < f && f - var5 < 32) {
               int var10;
               if (f - var5 >= 27) {
                  var10 = (32 - f + var5 << 7) / 5;
               } else if (9 < f) {
                  var10 = 128;
               } else {
                  var10 = (f - 4 << 7) / 5;
               }

               a.setColor(13421772);
               a.fillRect(240 - var10, var3 - 1, var10, 1);
               a.fillRect(240 - var10 + 2, var3 - 3, var10, 1);
               a.fillRect(0, var2, var10, 1);
               a.fillRect(0, var2 + 2, var10 - 2, 1);
               a.setColor(16777215);
               a.fillRect(240 - var10 + 1, var3 - 2, var10, 1);
               a.fillRect(0, var2 + 1, var10 - 1, 1);
               if (9 < f && f - var5 < 27) {
                  switch (h) {
                     case 1:
                        a.drawImage(g.a, 120, 160, 3);
                        break;
                     case 2:
                     default:
                        a(d, l);
                        a(a, 120, 160, 3);
                        a(a, c);
                        break;
                     case 3:
                        var5 = var3 + (d | 1);
                        var2 = var2 - 1 - d;
                        a.drawImage(a[0], 15, var5, 3);
                        a.drawImage(a[1], 225, var2, 3);
                        a(h[0], 30, var5, 6);
                        a(h[2], 210, var2, 10);
                        break;
                     case 4:
                        a(d, l);
                        a(a, 120, var3 + 8, 17);
                        var5 = var3 + 16 + d;
                        a(a, c);
                        a(a[g], '|', 120, var5, 17, -1);
                  }
               }
            }
         }

         if (!var1 || !g.a) {
            if (4 == h && 10 == f && 0 == (c[8 + j] & 4144)) {
               p = 319;
               o = -1;
               d();
               return;
            }

            if (4 == h && 10 == f) {
               a.a(2, false);
            }

            f--;
            if (32 == a) {
               if (0 == f) {
                  if (4 == h) {
                     if (0 == g.m || 7 == g.m || 11 == g.m) {
                        g.k();
                        return;
                     }
                  } else if (a[420] == a) {
                     g.n = ++g.m;
                     g.o = g.m;
                     if (7 < g.m) {
                        g.l();
                        return;
                     }

                     g.j();
                     return;
                  }
               } else if (27 == f && a[420] == a) {
                  a.a(9, false);
               }
            }
         }
      }
   }

   private static final void k(int var0) {
      am = var0;
      var0 = k[(am << 1) + 1];

      for (int var1 = am; var1 < z; var1++) {
         if (k[(var1 << 1) + 1] > var0) {
            an = var1;
            return;
         }
      }

      an = z;
   }

   private static final void l(int var0) {
      an = var0;
      var0 = k[(an << 1) - 1];
      int var1 = an;

      while (var1-- > 0) {
         if (k[(var1 << 1) + 1] < var0) {
            am = var1 + 1;
            return;
         }
      }

      am = 0;
   }

   private static final void a(int var0, int var1, int var2, boolean var3) {
      if ((c[8] & 8200) != 0) {
         if (++X % var1 == 0) {
            X -= var1;
            return;
         }

         if (X >= var0) {
            X -= var0 % var1;
            return;
         }
      } else if ((c[8] & 2052) != 0) {
         if (X % var1 != 0) {
            X--;
            return;
         }

         if ((X += var1 - 1) >= var0) {
            X = var0 - 1;
            return;
         }
      } else if ((c[8] & 33283) != 0) {
         if ((c[8] & 513) != 0) {
            if (X >= var1) {
               if ((X -= var1) < am) {
                  am -= var1;
               }
            } else {
               if ((X += var1 * (var2 - 1)) >= var0) {
                  if (!var3 && var2 <= 4) {
                     X -= var1;
                  } else {
                     X = var0 - 1;
                  }
               }

               if (var2 > 4) {
                  am = (var2 - 4) * var1;
               }
            }
         } else if ((X += var1) < var0) {
            if (X >= an) {
               am += var1;
            }
         } else if ((var3 || var2 > 4) && X < var2 * var1) {
            X = var0 - 1;
            if (var2 > 4) {
               am = (var2 - 4) * var1;
            }
         } else {
            X %= var1;
            am = 0;
         }

         an = am + (var1 << 2);
      }
   }

   private static final void a(int var0, int var1, boolean var2) {
      a.setColor(2236962);
      if (var2) {
         a.drawImage(s, 18, var0, 20);
         a.fillRect(33, var0 + 2, var1, 15);
         a.drawRegion(s, 0, 0, 15, 19, 3, var1 + 33, var0, 20);
      }

      a.drawRegion(s, 0, 0, 15, 19, 2, 207, var0, 20);
      a.fillRect(207 - var1, var0 + 2, var1, 15);
      a.drawRegion(s, 0, 0, 15, 19, 1, 192 - var1, var0, 20);
   }

   private static final void d(int var0, int var1, int var2, int var3, int var4, boolean var5) {
      Image var14 = u;
      Image var6 = v;
      int var7 = 2236962;
      int var8 = 11184810;
      int var9 = 13421772;
      int var10 = 15658734;
      int var11 = 7829367;
      var3 += var4;
      int var12 = 0;
      int var13 = var1;
      if (var5) {
         var12 = var4;
         var13 -= var3;
      }

      a.setColor(var7);
      a.fillRect(var13, var2, var3, 1);
      a.setColor(var8);
      a.fillRect(var13, var2 + 1, var3, 11);
      a.setColor(var9);
      a.fillRect(var13, var2 + 3, var3, 7);
      a.setColor(var10);
      a.fillRect(var13, var2 + 5, var3, 3);
      a.setColor(var8);
      a.fillRect(var1 - var12, var2 + 7, var4, 1);
      a.setColor(var11);
      a.fillRect(var1 - var12, var2 + 8, var4, 6);
      a.fillRect(var13, var2 + 12, var3, 2);
      a.setColor(var7);
      a.fillRect(var13, var2 + 14, var3, 1);
      if (!var5) {
         a.drawImage(var14, var13 + var4, var2, 20);
         a.drawImage(var6, var13 + var3, var2, 20);
      } else {
         a.drawRegion(var14, 0, 0, 17, 15, 2, var1 - 17 - var4, var2, 20);
         a.drawRegion(var6, 0, 0, 13, 15, 2, var13 - 13, var2, 20);
      }
   }

   private static final void a(int var0, int var1, int var2, int var3, int var4) {
      if (am > 0) {
         a.drawRegion(x, 0, 0, 11, 8, 1, var1, var2, 16 | var4);
      }

      if (an < var0) {
         a.drawImage(x, var1, var3, 16 | var4);
      }
   }

   private static final void a(int var0, int var1, int var2, int var3) {
      boolean var4 = false;
      if (var0 == X) {
         var4 = true;
      }

      if (var4) {
         byte var5;
         if (a == 4 && i != 29) {
            var5 = 1;
         } else if (a == 5 && i != 29) {
            var5 = 2;
         } else {
            var5 = 0;
         }

         zCamera.clip(a, var1, var3, 8, 8);
         a.drawImage(y, var1 - (var5 << 3), var3, 20);
         zCamera.clip(a, 0, 0, 240, 320);
         a.drawRegion(y, var5 << 3, 0, 8, 8, 2, var2, var3, 20);
      }
   }

   private static final void j(int var0, int var1) {
      if (r != null) {
         a.drawImage(r, 0, 0, 20);
      } else {
         var0 = var1 >> 16 & 0xFF;
         int var2 = var1 >> 8 & 0xFF;
         var1 &= 255;
         int var3 = 0 - var0;
         int var4 = 0 - var2;
         int var5 = 0 - var1;

         for (int var6 = 0; var6 < 55; var6++) {
            int var7;
            int var8 = ((var7 = (var6 << 8) / 55) * var3 >> 8) + var0;
            int var9 = (var7 * var4 >> 8) + var2;
            var7 = (var7 * var5 >> 8) + var1;
            a.setColor(var8, var9, var7);
            a.fillRect(0, var6, 240, 1);
            a.fillRect(0, 319 - var6, 240, 1);
         }

         a.drawImage(zLagCache.background("/Latifanz/B/BG Suara.png"), 0, 0, 20);
      }
   }

   private static final void m(int var0) {
      a.setColor(0);
      int var1 = V * 15 + 4;
      if ((var0 = var0) % 2 != 0) {
         var0--;
      }

      if (var0 < W) {
         var1 += W - var0;
      }

      for (int var2 = var0; var2 < var0 + var1; var2 += 2) {
         a.fillRect(0, var2, 240, 1);
      }

      for (byte var4 = 0; var4 < 240; var4 += 2) {
         a.fillRect(var4, var0, 1, var1);
      }
   }

   private static final void k(int var0, int var1) {
      a(b, d);
      a(a[var0], 120, var1, 3);
      a(a, c);
   }

   private static final void n(int var0) {
      int var1 = W - 19;
      if (av != 0) {
         var1 -= av + 8 + 2;
      } else {
         var1 -= 3;
      }

      a(b, d);
      a(a[var0], 120, var1 + 9, 3);
      a(a, c);
   }

   private static final void o(int var0) {
      a[242] = (short)(a[242] & -4 | var0);
   }

   private static final void l(int var0, int var1) {
      var0 = var0 * 3 + 2;
      a[var0] = (short)(a[var0] & -2033 | var1 << 4);
   }

   private static final void m(int var0, int var1) {
      a[var0 * 3] = (short)var1;
   }

   private static final void b(int var0, boolean var1) {
      var0 = var0 * 3 + 2;
      if (var1) {
         a[var0] = (short)(a[var0] | 32768);
      } else {
         a[var0] = (short)(a[var0] & -32769);
      }
   }

   private static final void a(int var0, byte var1, int var2) {
      if ((d & var1) == 0) {
         l(var0, var2);
      } else {
         l(var0, 28);
      }
   }

   private static final void p(int var0) {
      if (c[0] == -1) {
         i = true;
         V = c[1];
         short var1 = c[2];
         c = new short[V];

         for (int var2 = 0; var2 < V; var2++) {
            c[var2] = var1;
         }
      } else {
         i = false;
         V = c.length;
      }

      p = new byte[V];
      X = 0;

      for (int var3 = 0; var3 < V; var3++) {
         int var5 = c[var3] * 3;
         if (X == var3) {
            if ((a[var5 + 2] & '耀') == 0) {
               if ((a[var5 + 2] & 1) != 0) {
                  p[var3] = 4;
               } else {
                  p[var3] = 20;
               }
               continue;
            }

            X++;
         }

         p[var3] = 0;
      }

      if (X < V && (a[c[X] * 3 + 2] & 3) != 1) {
         p = 319;
      } else {
         p = -1;
      }

      am = 0;
      int var4;
      if (V > 12) {
         an = am + 12;
         var4 = 12;
      } else {
         an = V;
         var4 = V;
      }

      if (var0 == -1) {
         W = 320 - var4 * 15 >> 1;
      } else {
         W = var0;
      }
   }

   private static final void z() {
      if (a) {
         a(a[150], 225, 69, 10);
      }
   }

   private static final void a(String[] var0) {
      String[] var1;
      if (var0 == null) {
         var1 = a;
      } else {
         var1 = var0;
      }

      int var2 = W;

      for (int var3 = am; var3 < an; var3++) {
         int var4 = c[var3] * 3;
         int var5 = p[var3];
         byte var6;
         if ((a[var4 + 2] & 1) != 0) {
            var6 = 4;
         } else {
            var6 = 20;
         }

         if ((a[var4 + 2] & '耀') == 0) {
            if (var3 == X) {
               if (var5 < var6) {
                  var5 += (var6 - var5) * 150 >> 8;
               }
            } else if (var5 > 0) {
               var5 -= 3;
            }
         }

         if (var3 == X) {
            Image var7;
            if (a == 4 && i != 29) {
               var7 = d;
            } else if (a == 5 && i != 29) {
               var7 = k;
            } else {
               var7 = c;
            }

            a(a, var7, 0, var2 + 15 - s, r);
         }

         var6 = 0;
         if (var0 == null) {
            var6 = a[var4];
         }

         if (i) {
            var6 += var3;
         }

         a(var1[var6], var5 + 15, var2 + 8, 6);
         if ((a[var4 + 2] & 1) != 0) {
            a(var3, 117, 205, var2 + 4);
            var6 = null;
            var6 = a[var4 + 2] >> 4 & 127;
            String var11;
            if (a[var4 + 1] != -1) {
               var11 = a[a[var4 + 1] + b[var6]];
            } else {
               var11 = String.valueOf(b[var6]);
            }

            a(var11, 165, var2 + 8, 3);
         }

         p[var3] = (byte)var5;
         var2 += 15;
      }

      if (V > 12) {
         a(V, 228, W - 8, var2, 4);
      }
   }

   private static final void a(int var0, int var1, byte var2) {
      a.setColor(15658734);
      a.fillRect(0, var0 - 3, 240, 1);
      a.fillRect(0, var1 + 2, 240, 1);
      a.setColor(13421772);
      a.fillRect(0, var0 - 2, 240, 2);
      a.fillRect(0, var1, 240, 2);
      if ((var2 & 1) != 0) {
         a.drawImage(w, 0, var1 + 3, 36);
      }

      if ((var2 & 2) != 0) {
         a.drawRegion(w, 0, 0, 13, 16, 3, 227, var0 - 3, 20);
      }
   }

   private static final void b(int var0, int var1, int var2, int var3) {
      a.setColor(var3);
      a.drawRect(var0, var0, 0, 0);
      zCamera.clip(a, var0 + 0, var1 + 1, 20, 20);
      a.drawImage(E, var0 + 0, var1 + 0 - var2 * 20, 20);
      zCamera.clip(a, 0, 0, 240, 320);
   }

   private static final void a(int var0, int var1, int var2, boolean var3, boolean var4) {
      short var5;
      int var6;
      byte var7;
      short var14;
      if ((var2 != -1 || var0 != 0) && var2 != 4) {
         var14 = 201;
         var5 = 193;
         var6 = 2285055;
         var7 = 8;
      } else {
         var14 = 18;
         var5 = 47;
         var6 = 13369361;
         var7 = 4;
      }

      String var15;
      if (var3) {
         b(var14, var1, x[X * 5 + 1], 7829367);
         var15 = g[(X << 1) + 1];
         var0 = x[X * 5 + 3];
      } else {
         a.drawImage(a[var0], var14, var1, 20);
         var15 = h[(var0 << 1) + 1];
         var0 = a[var0][3];
      }

      a(var15, var5, var1 + 8, 2 | var7);
      if (var4) {
         var1 = var0;
         var0 = var6;
         a.setColor(var0);
         var0 = 3 * (var1 >> 16 & 15) + 19;
         var14 = 120 + (var0 * b[4][1] >> 6);
         var3 = 117 + (var0 * b[4][2] >> 6);

         for (int var18 = 0; var18 < 5; var18++) {
            var0 = 3 * (var1 >> (var18 << 2) & 15) + 19;
            var5 = 120 + (var0 * b[var18][1] >> 6);
            var0 = 117 + (var0 * b[var18][2] >> 6);
            a.drawLine(var14, var3, var5, var0);
            var14 = var5;
            var3 = var0;
         }
      }
   }

   private static final void b(int var0, int var1, int var2) {
      a("-", 120, var0 + 8, 3);
      a(String.valueOf(var1), 113, var0 + 8, 10);
      a(String.valueOf(var2), 127, var0 + 8, 6);
   }

   private static final void c(int var0, int var1, int var2, int var3) {
      a.setColor(4473924);
      a.fillRect(var0, var1, var2, var3);
      a.setColor(15658734);
      a.drawRect(var0 - 2, var1 - 3, var2 + 3, var3 + 5);
      a.setColor(8952200);
      a.drawRect(var0 - 1, var1 - 2, var2 + 1, var3 + 3);
      a.fillRect(var0 - 1, var1 - 1, var2 + 1, 1);
      a.fillRect(var0 - 1, var1 + var3, var2 + 1, 1);
   }

   private static final void A() {
      a.drawImage(A, 120, 117, 3);

      for (int var0 = 0; var0 < 5; var0++) {
         a(a[b[var0][0]], 120 + b[var0][1] + b[var0][3], 117 + b[var0][2] + b[var0][4], 33);
      }
   }

   private static final boolean a(c var0) {
      return var0.d == 0 || var0.d >= 11 && var0.g == 1;
   }

   private static final void a(byte[] var0, byte[] var1, int var2, boolean var3) {
      short var4;
      short var5;
      if (var2 == 1) {
         var4 = 120;
         var5 = 98;
         a.drawImage(A, 120, 98, 3);
      } else {
         var4 = 197;
         var5 = 130;
         a.drawImage(B, 197, 130, 3);
      }

      for (int var6 = 0; var6 < 5; var6++) {
         int var7;
         if (var6 == 2 && var3) {
            var7 = 60;
         } else {
            var7 = b[var6][0];
         }

         a(a[var7], var4 + b[var6][var2] + b[var6][var2 + 2], var5 + b[var6][var2 + 1] + b[var6][var2 + 3], 33);
      }

      byte[] var12 = var0;
      a.setColor(14483473);

      while (true) {
         int var13 = 3 * var12[4] + 19;
         int var11 = var4 + (var13 * b[4][var2] >> 6);
         int var8 = var5 + (var13 * b[4][var2 + 1] >> 6);

         for (int var9 = 0; var9 < 5; var9++) {
            byte var14;
            if (var9 == 2 && var3) {
               var14 = var12[5];
            } else {
               var14 = var12[var9];
            }

            var14 = var14 * 3 + 19;
            int var10 = var4 + (var14 * b[var9][var2] >> 6);
            var14 = var5 + (var14 * b[var9][var2 + 1] >> 6);
            a.drawLine(var11, var8, var10, var14);
            var11 = var10;
            var8 = var14;
         }

         if (var12 == var1 || var1 == null) {
            return;
         }

         var12 = var1;
         a.setColor(ao);
      }
   }

   private static final void b(int var0, int var1, int var2, int var3, boolean var4) {
      int[] var5 = d[var0];
      var0 <<= 4;
      a.drawRegion(F, 0, 0, 48, 28, 0, var1 + 1, var2 + 1, 40);
      a.drawRegion(F, 0, 0, 48, 28, 2, var1, var2 + 1, 36);
      a.drawRegion(F, 0, 0, 48, 28, 1, var1 + 1, var2, 24);
      a.drawRegion(F, 0, 0, 48, 28, 3, var1, var2, 20);
      int var6 = 0;

      for (int var7 = 0; var7 < 11; var7++) {
         int var8 = var1 - 4;
         if (var4) {
            var8 -= var5[var6++];
         } else {
            var8 += var5[var6++];
         }

         int var9 = var2 - 4 - var5[var6++];
         int var10;
         if ((q & 4) == 0 && (var3 & 1 << var7) != 0) {
            var10 = 4;
         } else {
            var10 = c(var5[var6]);
         }

         var6++;
         zCamera.clip(a, var8, var9, 9, 9);
         a.drawImage(K, var8 - var10 * 9, var9, 20);
         if (a[var0 + var7].a) {
            a.setColor(0);
            a.drawLine(var8, var9, var8 + 9, var9 + 9);
         }
      }

      zCamera.clip(a, 0, 0, 240, 320);
   }

   private static final void c(int var0, int var1, int var2) {
      a.drawImage(player, var1, var2, 20);
      a.setColor(r[c(var0)]);
      a.fillRect(var1, var2 + 12, 26, 2);
      a(
         a[1 == var0
            ? 335
            : (2 == var0 ? 332 : (4 == var0 ? 337 : (8 == var0 ? 334 : (16 == var0 ? 338 : (32 == var0 ? 336 : (128 == var0 ? 339 : (64 == var0 ? 333 : 0)))))))],
         var1 + 13,
         var2 + 7,
         3
      );
   }

   private static final void B() {
      if ((c[8] & 513) != 0) {
         if (--X < am) {
            if (am > 0) {
               am--;
               an--;
               return;
            }

            an = 16;
            am = 2;
            X = an - 1;
            return;
         }
      } else if ((c[8] & 32770) != 0) {
         if (++X >= an) {
            if (an < 16) {
               am++;
               an++;
               return;
            }

            am = 0;
            an = 14;
            X = 0;
            return;
         }
      } else if ((c[8] & 10252) != 0) {
         k = !k;
      }
   }

   private static final void b(byte var0) {
      int var1 = X + af;
      if ((var0 & 4) != 0) {
         a(30, 42, false);
         a(String.valueOf(e) + ' ' + a[36], 208, 39, 10);
      } else {
         a(30, 35, false);
         a(j, 32, 8, false, false);
      }

      a(16, 151, 85, 295, 8);
      if ((var0 & 2) != 0 && ap != -1) {
         a(a[af + ap].a, a[var1].a, 5, a(a[af + ap]) || a(a[var1]));
      } else {
         a(a[var1].a, null, 5, a(a[var1]));
      }

      short var2 = 227;
      c(a[var1].g, 184, 227);
      int var3 = 0;

      for (int var4 = 0; var4 < 3; var3++) {
         if (var3 >= 8) {
            var2 += 17;
            a.setColor(7829367);
            a.setColor(15658734);
            a.drawRect(183, var2 - 1, 27, 15);
            var4++;
         } else {
            int var5;
            if ((var5 = a[var1].a & 1 << var3) != 0) {
               var2 += 17;
               c(var5, 184, var2);
               var4++;
            }

            a.setColor(15658734);
            a.drawRect(183, var2 - 1, 27, 15);
         }
      }

      byte var11;
      byte var13;
      byte var14;
      if ((var0 & 4) != 0) {
         var13 = 7;
         var14 = 34;
         var11 = 37;
      } else {
         var13 = 24;
         var14 = 51;
         var11 = 54;
      }

      byte var12 = 96;

      for (int var6 = am; var6 < an; var6++) {
         int var7 = af + var6;
         int var8 = 7829367;
         if ((var6 & 1) != 0) {
            var8 = 4473924;
         }

         int var9;
         if (X != var6) {
            if ((var0 & 2) != 0 && ap == var6) {
               var9 = 14483473;
            } else if ((var6 & 1) != 0) {
               if (var6 < 11) {
                  var9 = 7829367;
               } else {
                  var9 = 6719590;
               }
            } else if (var6 < 11) {
               var9 = 13421772;
            } else {
               var9 = 10083720;
            }
         } else {
            var9 = ao;
            if ((var0 & 2) != 0) {
               c var10 = a[var1].a;
               if (a[var1].a != null) {
                  a.setColor(15658734);
                  a.fillRect(105, 60, 129, 16);
                  c(var10.g, 106, 61);
                  if (X < 11) {
                     a.setColor(10083720);
                  } else {
                     a.setColor(13421772);
                  }

                  a.fillRect(133, 61, 100, 14);
                  a(var10.a, 183, 68, 3);
               }
            }
         }

         a.setColor(var8);
         if ((var0 & 4) == 0) {
            zCamera.clip(a, 9, var12 + 1, 12, 12);
            a.drawImage(C, 9 - a[var7].d * 12, var12 + 1, 20);
            zCamera.clip(a, 0, 0, 240, 320);
         } else {
            a.fillRect(139, var12, 16, 14);
            byte var18 = 0;
            var8 = 6;

            while (var8-- > 0) {
               var18 += a[var7].a[var8];
            }

            a(String.valueOf(var18), 147, var12 + 7, 3);
         }

         if (k) {
            a.setColor(3355443);
            a.fillRect(var13, var12, 26, 14);
            a.setColor(12303291);
            a.fillRect(var13, var12 + 3, 26, 7);
            if (a[var7].F < 32768) {
               a.setColor(13378082);
            } else {
               a.setColor(3381555);
            }

            a.fillRect(var13, var12 + 3, 26 * a[var7].F >> 16, 7);
            a.setColor(15658734);
            a.drawRect(var13, var12 + 3, 26, 7);
         } else if (var6 < 11) {
            c(d[j][var6 * 3 + 2], var13, var12);
         } else {
            c(a[var7].g, var13, var12);
         }

         if (X != var6) {
            if ((var0 & 2) != 0 && ap == var6) {
               var9 = 14483473;
               a.setColor(var9);
               a.fillRect(var14, var12, 104, 14);
            } else if (var9 == 6719590 || var9 == 10083720) {
               a(a, i, var14, var12, 14);
            }
         } else {
            Image var19;
            if (a == 4) {
               var19 = e;
            } else if (a == 5) {
               var19 = l;
            } else {
               var19 = h;
            }

            a(a, var19, var14, var12, 14);
         }

         a(a[var7].a, var11, var12 + 7, 6);
         if ((var0 & 1) != 0) {
            byte var20 = a[var7].c;
            byte var16;
            if (a[var7].c == 0) {
               var16 = 0;
            } else if ((var20 & 16) != 0) {
               var16 = 2;
            } else if ((var20 & 4) != 0) {
               var16 = 3;
            } else if ((var20 & 3) == 0) {
               var16 = 4;
            } else if ((var20 & 8) != 0) {
               var16 = 21;
            } else if ((var20 & 3) == 3) {
               var16 = 29;
            } else {
               var16 = 5;
            }

            if ((var16 & 6) != 0 && ((var16 & 1) == 0 || (q & 6) != 0)) {
               if ((var16 & 2) != 0) {
                  a.setColor(16711680);
               } else {
                  a.setColor(16768256);
               }

               a.fillRect(147, var12 + (14 - d >> 1), 6, d);
               a.setColor(0);
               a.drawRect(147, var12 + (14 - d >> 1), 5, d - 1);
            }

            if ((var16 & 16) != 0 && ((var16 & 8) == 0 || (q & 6) != 0)) {
               a.setColor(16768256);
               a.fillRect(145, var12 + (14 - d >> 1) + 2, 6, d);
               a.setColor(0);
               a.drawRect(145, var12 + (14 - d >> 1) + 2, 5, d - 1);
            }
         }

         var12 += 14;
      }
   }

   private static final void C() {
      a(50, 35, true);
      a(0, 52, -1, false, false);
      a(1, 52, -1, false, false);
      a("-", 120, 60, 3);
      a(b, d);
      a(String.valueOf(g.c[0]), 110, 60, 10);
      a(String.valueOf(g.c[1]), 130, 60, 6);
      a(a, c);
   }

   private static final void a(String var0, int var1) {
      a(var0, '|', 120, var1 + (av >> 1), 3, -1);
   }

   private static final int a(int var0, int var1, int var2, String var3, String var4) {
      a(var1 + " .", 19, var0 + 8, 10);
      b(24, var0 + 1, var2, 0);
      a(var3, 49, var0 + 8, 6);
      a(var4, 210, var0 + 8, 3);
      return var0 + 16;
   }

   private static final void D() {
      if (g.c > 3) {
         int var0 = g.c[2] & 0xFF;
         int var1 = g.c[3] & 0xFF;
         if (g.c == 5) {
            var0 += g.c[4];
            var1 += g.c[5];
         }

         String var2 = String.valueOf(var0);
         String var3 = String.valueOf(var1);
         a("-", 173, 78, 3);
         a(var2, 168, 78, 10);
         a(var3, 178, 78, 6);
         a("( ", 168 - a(var2), 78, 10);
         a(" ) " + a[329], 178 + a(var3), 78, 6);
      }
   }

   private static final void E() {
      a.drawImage(zLagCache.background("/Latifanz/B/back.png"), 0, 0, 20);
      if (++at < 8) {
         int var12 = 255 - ((255 - e[0]) * at >> 3);
         int var15 = 255 - ((255 - e[1]) * at >> 3);
         int var20 = 255 - ((255 - e[2]) * at >> 3);
         a.setColor(var12, var15, var20);
         a.fillRect(45, 143, 162, 34);
         a.drawImage(o, 0, 100, 20);
      } else if (at < 18) {
         a.drawImage(p, 45, 143, 20);
      } else if (at < 34) {
         if (at == 18) {
            a("/0");
            p = a((int)1010, 4136);
            b();
         }

         boolean var10 = false;
         Image var14 = p;
         Graphics var11 = a;
         zCamera.clip(a, 0, 0, 240, 320);
         var11.setColor(16777215);
         var11.fillRect(0, 0, 240, 320);
         var11.drawImage(var14, 31, 107, 20);
      } else if (at < 50) {
         if (at == 34) {
            a("/0");
            p = a((int)5146, 5241);
            b();
         }

         boolean var8 = false;
         Image var13 = p;
         Graphics var9 = a;
         zCamera.clip(a, 0, 0, 240, 320);
         var9.setColor(16777215);
         var9.fillRect(0, 0, 240, 320);
         a(var9, var13, 37, 62, 66, 78, 78);
         a(var9, var13, 136, 62, 66, 78, 156);
         a(var9, var13, 37, 179, 66, 78, 234);
         a(var9, var13, 136, 179, 66, 78, 312);
      } else {
         if (at == 50) {
            a("/0");
            p = Image.createImage("/Latifanz/B/05.png");
            b();
         }

         int var10002 = at - 50;
         boolean var3 = c;
         int var2 = var10002;
         boolean var0 = false;
         Image var1 = p;
         Graphics var7 = a;
         int var4 = 0;
         if (!var3 && var2 >= 40) {
            var4 = 1;
         }

         int var5;
         int var6;
         if (!var3) {
            if (!var4) {
               var4 = (320 - v) / 2;
               var5 = 0;
               var6 = v;
            } else {
               var4 = (320 - (559 - v)) / 2;
               var5 = v;
               var6 = 559 - v;
            }
         } else {
            var4 = 0;
            var6 = 320;
            if (var2 < 10) {
               var5 = 0;
            } else {
               var5 = var2 - 10 << 1;
            }
         }

         a(var7, var1, 0, var4, 240, var6, var5);
         if (!var3 ? var2 >= 80 : var5 >= 244) {
            at = 130;
            a("/0");
            a(d, 25672, 58);
            d var10000 = b = new d(1, g.a(25730, (int)232), null);
            Image var16 = g.a(25962, (int)1317);
            var10000.a[0] = var16;
            var10000 = b;
            byte[] var17 = g.a(27279, (int)220);
            var10000.a[0] = var17;
            b.a(0);
            a(l, 27499, 45);
            var10000 = d = new d(1, g.a(27544, (int)180), null);
            Image var18 = g.a(27724, (int)1500);
            var10000.a[0] = var18;
            var10000 = d;
            byte[] var19 = g.a(29224, (int)180);
            var10000.a[0] = var19;
            d.a(0);
            a.a();
            q = Image.createImage("/Latifanz/B/BG Splash.png");
            b();
            ar = 14 + (b.b(0, 0) >> 1);
            as = 8 + (b.b(0, 0) >> 1);
            a("/j");
            x = a((int)0, 109);
            y = Image.createImage("/Latifanz/B/Panah Menu.png");
            a((int)515, 163);
            a((int)678, 124);
            a((int)802, 145);
            u = a((int)947, 106);
            v = a((int)1053, 121);
            a((int)1174, 102);
            a((int)1276, 120);
            s = a((int)1396, 3690);
            t = a((int)5086, 131);
            c = Image.createImage("/Latifanz/B/Kursor 240.png");
            d = Image.createImage("/Latifanz/B/Kursor 240.png");
            e = Image.createImage("/Latifanz/B/Kursor 102.png");
            f = Image.createImage("/Latifanz/B/Kursor 53.png");
            g = a((int)17227, 2815);
            h = Image.createImage("/Latifanz/B/Kursor 102.png");
            i = a((int)23032, 2811);
            j = Image.createImage("/Latifanz/B/Kursor 53.png");
            k = Image.createImage("/Latifanz/B/Kursor 240.png");
            l = Image.createImage("/Latifanz/B/Kursor 102.png");
            m = Image.createImage("/Latifanz/B/Kursor 53.png");
            r = 5;
            t = 34;
            u = 8;
            s = 3;
            g.d = Image.createImage("/Latifanz/B/Kepala Pemain.png");
            b();
            if (c >= b && at >= 130) {
               if (c == 1) {
                  a = a((char)(49 + b[4]), 463);
                  b(1);
               } else {
                  b(0);
               }
            }
         }
      }
   }

   private static final void F() {
      p = 38 + X;
      o();
      d(false);
      j(0, 6583430);
      n(32 + X);
      a((String[])null);
      d();
   }

   private static final void G() {
      o();
      d(true);
      j(0, 6583430);
      n(92);
      a(a[91], '|', 120, 190, 17, -1);
      a((String[])null);
      d();
   }

   private static final void H() {
      o();
      d(true);
      j(0, 6583430);
      n(369);
      a((String[])null);
      d();
   }

   private static final void I() {
      j(0, 6715272);
      a.drawImage(q, 0, 0, 20);
      if (a) {
         a(a[150], 10, 10, 20);
      }

      if (q % 18 < 9) {
         a.drawImage(prs, 3, 263, 20);
      }

      if (c[8] != 0) {
         b(5);
      }
   }

   private static final void J() {
      o();
      if (b != null && aq == 0 && c[X] == 0) {
         g = b;
         d(true);
      } else if (d && c != null && aq == 0 && c[X] == 9) {
         g = c;
         d(true);
      } else {
         g = null;
         d(true);
      }

      j(0, 6715272);
      k(283, ar);
      z();
      a((String[])null);
      d();
   }

   private static final void K() {
      n();
      a(25, (byte)1, 27);
      a(26, (byte)2, 27);
      a(27, (byte)4, 27);
      a(97, (byte)32, 83);
      c = a[7];
      p(90);
      if (X < V && (c[X] == 97 || c[X] == 115)) {
         if (c[X] == 99) {
            f = a[j[24]];
         } else {
            f = a[j[26]];
         }

         av = b(f) + 10;
      } else {
         f = null;
      }

      o = 4;
   }

   private static final void L() {
      o();
      d(true);
      if ((c[8] & 33283) != 0 && X < V) {
         if (c[X] == 97) {
            av = b(f = a[j[24]]) + 10;
         } else if (c[X] == 115) {
            av = b(f = a[j[26]]) + 10;
         } else {
            f = null;
         }
      }

      j(0, 6715272);
      k(366, ar);
      z();
      a((String[])null);
      if (f != null) {
         a(f, '|', 120, 215 + (av >> 1), 3, -1);
      }

      d();
   }

   private static final void M() {
      ac = -1;
      if (a.a() >= 10) {
         a.c();
      }

      a = 0L;
      q(63);
      if (a == 4) {
         q(70);
      }

      if (1 == a) {
         f = a[113] + ' ' + a[114 + b[2]] + '|' + a[152] + ' ' + a[288 + b[0]];
      } else {
         f = null;
      }

      if (b != 2 && (a || (a & 15891) != 0 && a < 3)) {
         b = a;
         a = 32;
         a++;
         f();
      }

      r = null;
   }

   private static final void N() {
      j(0, 6715272);
      switch (ac) {
         case 0:
            if (a == null) {
               if (y[0] == -1) {
                  a("/m");
                  a((int)5476, 911);
                  byte var9;
                  if (i.c(0, 2) == 0) {
                     var9 = 0;
                  } else {
                     var9 = 6;
                  }

                  int var15 = p[var9];
                  int var18 = i.c(0, a[var15] & 255);
                  int var21 = a((int)var15, var18);
                  int var4 = a[var15] & 255;

                  while ((var9 = i.c(0, var4)) == var18) {
                  }

                  var9 = a((int)var15, var9);
                  b();
                  a("/o");
                  a((int)0, 23180);
                  c();
                  e(0, var21);
                  e(1, var9);
                  var15 = var21 + 1;
                  var18 = ++var9 + 33;
                  var21 = 0;
                  var4 = 0;

                  for (int var5 = 0; 33 != var5; var5++) {
                     int var6 = a[var15 + var5] & 255;
                     var21 += i.a(var6 - (a[var9 + var5] & 255));
                     var4 += i.a(var6 - (a[var18 + var5] & 255));
                  }

                  if (var4 < 2112 && var4 < var21) {
                     A[1] = 0;
                  }

                  b();
                  h(0);
                  b[16] = i.c(0, b[17]);
                  int var24;
                  if ((var24 = i.c(0, 10)) <= 4) {
                     b[12] = 0;
                  } else if (var24 <= 7) {
                     b[12] = 1;
                  } else {
                     b[12] = 2;
                  }
               }

               h(1);
               h();
            }
            break;
         case 1:
            w = null;
            A = null;
            E = null;
            n = null;
            G = null;
            H = null;
            D = null;
            I = null;
            b = null;
            c = null;
            x = null;
            g = null;
            d = null;
            e = null;
            k();
            break;
         case 2:
            g.t();
            break;
         case 3:
            g.p();
            break;
         case 4:
            g.a(false);
            break;
         case 5:
            g.r();
            break;
         case 6:
            g.w();
            break;
         case 7:
            g.s();
            break;
         case 8:
            g.x();
            break;
         case 9:
            g.y();
            break;
         case 10:
            e.a();
            break;
         case 11:
            a("/v");
            g.d();
            break;
         case 12:
            (g.a = new Image[3])[2] = g.a(1622, (int)5610);
            b(7232, 12);
            g.a[1] = g.a(44, 0, 6);
            g.a[0] = g.a(44, 6, 6);
            c = g.a(7244, (int)2940);
            (g.b = new Image[3])[2] = g.a(10184, (int)123);
            b(10307, 6);
            g.b[1] = g.a(44, 0, 3);
            g.b[0] = g.a(44, 3, 3);
            d = g.a(10313, (int)48);
            g.c = new Image[3];
            g.a = new byte[3][];
            g.c[2] = Image.createImage("/Latifanz/B/Jersey Kiper.png");
            g.a[2] = g.a(18646, (int)1124);
            break;
         case 13:
            int var8 = (a[0][4] >> (A[0] << 2) & 15) * 6;
            int var14;
            if ((var14 = (a[1][4] >> (A[1] << 2) & 15) * 6) == var8) {
               var14 = (a[1][4] >> (1 - A[1] << 2) & 15) * 6;
            }

            b(19770, 78);
            g.d[0] = (b[var8] & 255) << 16 | (b[var8 + 1] & 255) << 8 | b[var8 + 2] & 255;
            g.d[1] = (b[var8 + 3] & 255) << 16 | (b[var8 + 4] & 255) << 8 | b[var8 + 5] & 255;
            g.d[2] = (b[var14] & 255) << 16 | (b[var14 + 1] & 255) << 8 | b[var14 + 2] & 255;
            g.d[3] = (b[var14 + 3] & 255) << 16 | (b[var14 + 4] & 255) << 8 | b[var14 + 5] & 255;
            b();
            break;
         case 14:
            a("/n");
            b = a((int)6690, 4417);
            g.q();
            b();
            a("/o");
            byte[] var7 = new byte[66];
            int var1 = a[0][0] + 1 + A[0] * 33;
            int var2 = a[1][0] + 1 + A[1] * 33;
            if (a[0][0] == a[1][0]) {
               if (var1 >= var2) {
                  System.arraycopy(a((int)var2, 33), 0, var7, 33, 33);
                  if (var1 == var2) {
                     System.arraycopy(var7, 33, var7, 0, 33);
                  } else {
                     System.arraycopy(a((int)var1, 33), 0, var7, 0, 33);
                  }
               } else {
                  System.arraycopy(a((int)var1, 33), 0, var7, 0, 33);
                  System.arraycopy(a((int)var2, 33), 0, var7, 33, 33);
               }

               b(a[0][0] + 67, 45);
            } else if (a[0][0] > a[1][0]) {
               System.arraycopy(a((int)var2, 33), 0, var7, 33, 33);
               System.arraycopy(a((int)var1, 33), 0, var7, 0, 33);
               b(a[0][0] + 67, 45);
            } else {
               System.arraycopy(a((int)var1, 33), 0, var7, 0, 33);
               b(a[0][0] + 67, 45);
               System.arraycopy(a((int)var2, 33), 0, var7, 33, 33);
            }

            c();
            a("/q");
            System.arraycopy(var7, 0, h.a, 0, 9);
            System.arraycopy(var7, 33, h.a, 9, 9);
            int var3 = a[0][3] >> 20 & 3;
            a((int)g.b[var3][0], g.b[var3][1]);
            System.arraycopy(b, 0, a, 44, 45);
            g.e = a(89);
            b = var7;
            a((int)4015, 12038);
            g.c[0] = g.a(47, 0, 33);
            g.c[1] = g.a(47, 33, 33);
            g.a[0] = g.a(16053, (int)1464);
            g.a[1] = g.a[0];
            b();
            break;
         case 15:
            a("/v");
            int var0 = 22;

            do {
               g.b[--var0].a(var0);
            } while (0 != var0);

            b();
            break;
         case 16:
            new h();
            break;
         case 17:
            g.e();
            break;
         case 18:
            g.a();
            break;
         case 19:
            g.b();
            break;
         case 20:
            g.c();
            break;
         case 21:
            g.a(0);
            break;
         case 22:
            g.u();
            break;
         case 23:
            g.f();
            break;
         case 24:
            b(-1);
      }

      System.gc();
      ac++;
      a.drawImage(Image.createImage("/Latifanz/B/Bg Loading.png"), 15, 90, 20);
      int var13 = 247;
      int var17 = ac * 7;

      for (int var20 = 0; var20 < a.length; var20++) {
         a.setColor(a[var20]);
         a.fillRect(32, var13++, var17, 1);
      }

      if (null != f) {
         a(f, '|', 120, y, 17, -1);
      }
   }

   private static final void O() {
      if (a > 256) {
         c = a[10];
      } else {
         if (a == 4) {
            c = a[15];
         } else {
            c = a[9];
         }

         a("/k");
         z = Image.createImage("/Latifanz/B/Stadion.png");
         b();
      }

      p(90);
      if (zDsp.a() == 6) {
         o = 0;
      } else {
         o = 4;
      }

      p = 319;
   }

   private static final void P() {
      o();
      if (aq == 0) {
         if ((a & 7680) != 0) {
            b(29);
         } else {
            b(41);
         }
      } else {
         d(false);
      }

      j(0, 6715272);
      k(169, ar);
      z();
      if ((a & 7680) == 0) {
         int var0 = W + V * 15 + 6;
         zCamera.clip(a, 77, var0 + 3, 120, 71);
         a.drawImage(z, 60, var0 + 3 - b[16] * 71, 20);
         zCamera.clip(a, 0, 0, 240, 320);
      }

      a((String[])null);
      d();
   }

   private static final void Q() {
      o();
      d(true);
      j(0, 6715272);
      k(160, ar);
      z();
      a((String[])null);
      d();
   }

   private static final void R() {
      if (!b) {
         String var0;
         if (!a) {
            var0 = "A4CE1249EAF90C334496E2F0DA602709";
         } else if (b == 1) {
            var0 = "A4CE1249EAF90C334496E2F0DA602709".substring(1);
         } else {
            var0 = "A4CE1249EAF90C334496E2F0DA602709".substring(2);
         }

         if (c[X] == 86) {
            b = !zDsp.a(var0, 0, true);
         } else if (c[X] == 87) {
            b = !zDsp.a(var0, 1, true);
         } else {
            b = !zDsp.a(var0, 2, true);
         }
      }

      p = -1;
   }

   private static final void S() {
      j(0, 6715272);
      a(0, (int)160, (int)6);
      k(160, ar);
      int var0;
      if (b) {
         var0 = zDsp.a();
      } else {
         var0 = -1;
      }

      if (var0 == 7) {
         b(69);
      } else if (var0 >= 6) {
         if (var0 == 8) {
            j = 1;
            k = 0;
            b(41);
         } else {
            j = 0;
            k = 1;
            b(27);
         }

         ck();
      } else {
         if (var0 <= 0) {
            o = 4;
         } else {
            o = 0;
            cl();
         }

         o();
         a(a[var0 + 8], 120, 160, 3);
         d();
         if (aq == 1) {
            zDsp.a();
            b = false;
            b(-1);
         }
      }
   }

   private static final void T() {
      o();
      if (aq != -1) {
         if (aq == 1 || zDsp.a(X)) {
            zDsp.a();
            b = false;
            b();
         }

         b(-1);
      }

      j(0, 6715272);
      if (f != null && f.length != 0) {
         if (aq == -1) {
            d(true);
         }

         a(f);
      } else {
         a(0, (int)160, (int)6);
         a(a[6], 120, 160, 3);
      }

      k(160, ar);
      d();
   }

   private static final void U() {
      j(0, 6715272);
      short var0;
      if (zDsp.a() < 6) {
         var0 = 307;
         o = -1;
         p = 319;
      } else {
         boolean var10000;
         label58: {
            cl();
            var0 = 311;
            int var1 = ab;
            label57:
            if (zDsp.a()) {
               byte[] var2;
               if (!zDsp.b(var2 = new byte[5])) {
                  if (var2[0] == zDsp.a()) {
                     var10000 = var1 == (var2[1] & 255 | (var2[2] & 255) << 8 | (var2[3] & 255) << 16 | (var2[4] & 255) << 24);
                     break label58;
                  }

                  if (!zDsp.a(var2)) {
                     break label57;
                  }
               }

               zDsp.a();
               b = false;
            }

            var10000 = false;
         }

         if (var10000) {
            o = -1;
            b(-1);
         } else if (Z != 70 && Z != 7) {
            o = 4;
         } else {
            o = 0;
         }

         p = -1;
      }

      o();
      a(a[var0], '|', 120, 160, 3, -1);
      d();
      if (aq == 1 && o == 4) {
         g.e = Z == 64;
         b(Z);
      } else {
         if (aq == 1 || aq == 0) {
            a(true);
            b(5);
         }
      }
   }

   private static final void V() {
      o();
      d(true);
      j(0, 6715272);
      k(66, ar);
      a((String[])null);
      z();
      d();
   }

   private static final void W() {
      c = a[36];
      if (a == 64) {
         au = 25;
         m(29, 49);
         l(29, 41);
         l(30, 7);
         byte[] var0;
         aw = (var0 = a("fkcp"))[0] & 255;
         ax = var0[1] & 255;
         ay = ((var0[2] & 255) << 8) + (var0[3] & 255);
         f = a[23] + ' ' + (aw + 1) + " - " + a[44] + ' ' + ax + '|' + a[40] + ' ' + ay + " - " + a[27] + ' ' + a[28 + (var0[8] & 255)];
      } else if (a == 8192) {
         au = 166;
         m(29, 316);
         l(29, 83);
         l(30, 83);
         f = null;
      } else {
         u();
         p();
         a = -1;
         byte[] var3;
         if (a == 1024) {
            var3 = a("cup");
         } else if (a == 512) {
            var3 = a("lg");
         } else if (a == 2048) {
            var3 = a("sc");
         } else {
            var3 = a("uefa");
         }

         byte var1 = (byte)((var3[0] & 240) >> 4);
         int var2 = var3[0] & 15;
         M = var3[1] & 255;
         f = var3[2];
         String var4 = a[108] + ' ' + (M + 1);
         switch (var1) {
            case 0:
            default:
               if (a == 512) {
                  f = a[270] + " - " + var4;
               } else {
                  f = a[381] + " - " + var4;
               }
               break;
            case 1:
               if (a == 512) {
                  f = a[64] + " - " + var4;
               } else {
                  f = a[379] + " - " + var4;
               }
               break;
            case 2:
               f = a[104] + '|' + a(16 >> M - 3 + 1, 3, var4);
               break;
            case 3:
               f = a[103] + '|' + a(8 >> M - 3 + 1, 3, var4);
               break;
            case 4:
               f = a[449] + '|' + a(16 >> M - 6 + 1, 6, var4);
               break;
            case 5:
               f = a[450] + '|' + a(32 >> M - 6 + 1, 6, var4);
               break;
            case 6:
            case 7:
            case 8:
            case 9:
               if (a == 1024) {
                  f = a[98 + (var1 - 6)] + '|' + a(16 >> M + 1, 0, var4);
               } else {
                  f = a[64] + " - " + var4;
               }
         }

         f = f + '|' + a[113] + ' ' + a[var2 + 114];
         if (a == 4096) {
            r = null;
            j();
         }

         if ((a & 5120) != 0) {
            if (a == 1024) {
               m(29, 315);
            } else {
               m(29, 318);
            }

            if ((f & 1) != 0) {
               l(30, 38);
            } else if ((f & 16) != 0) {
               l(30, 31);
            } else {
               l(30, 36);
            }
         } else if (a == 2048 && M == 15) {
            m(29, 317);
            l(30, 55);
         } else {
            m(29, 317);
            l(30, 37);
         }

         l(29, 27);
         a[0] = null;
         a[1] = null;
      }

      p(90);
      X = 1;
      p = 319;
      o = 4;
   }

   private static final void X() {
      o();
      d(true);
      j(0, 6715272);
      k(au, ar);
      String var0;
      if (c[X] == 30) {
         var0 = f;
      } else if (a == 64) {
         var0 = a[46];
      } else {
         var0 = a[314];
      }

      if (var0 != null) {
         av = b(var0) + 10;
         a.setColor(13421772);
         a(var0, '|', 120, 175, 17, -1);
      }

      a((String[])null);
      d();
   }

   private static final void Y() {
      if (4 == a) {
         a.c();
      }

      M = 0;
      if (a == 4096) {
         r = null;
      }

      a = -1;
      j();
      p();
      z[j] = -1;
      switch (a) {
         case 512:
            c = a[38];
            break;
         case 1024:
            c = a[37];
            break;
         case 2048:
            c = a[39];
            break;
         case 4096:
            c = a[40];
            ab = 0;
      }

      p(90);
      Y = X;
      o = 4;
   }

   private static final void Z() {
      o();
      d(true);
      j(0, 6715272);
      k(au, ar);
      if (a == 4096) {
         if (c[X] == c[Y]) {
            if (ab < 94) {
               ab += 10;
            }
         } else if (ab > 0) {
            ab -= 20;
         } else {
            Y = X;
         }

         if (ab >= 94) {
            a.drawRegion(H, 0, Y * 94, 94, 94, 0, 120, 280, 33);
         } else if (ab > 0) {
            int var0 = 240 - ab >> 1;
            int var1 = ab;

            while (var1-- > 0) {
               a.drawRegion(H, var1 * 94 / ab, Y * 94, 1, 94, 0, var0 + var1, 280, 36);
            }
         }
      }

      a((String[])null);
      d();
   }

   private static final void aa() {
      z[j] = -1;
      if (i == 34) {
         if (a == 1024) {
            c = a[42];
         } else {
            c = a[43];
         }
      } else {
         c = a[41];
      }

      p(90);
      o = 4;
   }

   private static final void ab() {
      o();
      d(true);
      j(0, 6715272);
      if (a == 1024) {
         k(358, ar);
      } else {
         k(360, ar);
      }

      a((String[])null);
      d();
   }

   private static final void ac() {
      p = 367;
      o = 4;
      e(false);
      d(au, 2);
      a((byte)-1);
      int var0 = (L = i.c(0, P)) * 3;
      u[var0] = a[j][0];
      u[var0 + 1] = a[j][1];
      u[var0 + 2] = a[j][3];
      (g = new String[R])[L] = h[(j << 1) + 1];
      var0 = u[L * 3];
      a("/m");
      a((int)5476, 911);
      c();
      int var3;
      if ((var3 = a()) == -1) {
         var3 = 6;
      }

      int var4 = p[var3] + 1;
      int var1;
      int[] var2;
      if (b[18] == 0) {
         var2 = new int[var1 = a[p[var3]] & 0xFF];

         for (int var5 = 0; var5 < var1; var5++) {
            var2[var5] = (a[var4++] & 255) << 8 | a[var4++] & 255;
         }

         if (a == 2048) {
            int var14 = P;

            while (var14-- > 0) {
               int var6;
               do {
                  var6 = i.c(0, var1);
               } while ((var3 = var2[var6]) == -1 || var3 == var0);

               v[var14] = var3;
               var2[var6] = -1;
            }
         }
      } else {
         int var15 = a[p[var3]] & 255;
         int var17;
         if (a == 2048) {
            var17 = P << 1;
         } else {
            var17 = R;
         }

         var2 = new int[var1 = R - 1];
         if (var15 > var17 && var3 != 6) {
            var4 += var15 << 1;
         }

         for (int var10 = 0; var10 < var17 - 1; var10++) {
            int var7;
            while ((var7 = (a[var4++] & 255) << 8 | a[var4++] & 255) == var0) {
            }

            if (a != 2048) {
               var2[var10] = var7;
            } else if (var10 < P) {
               v[var10] = var7;
            } else {
               var2[var10 - P] = var7;
            }
         }
      }

      a("/o");
      a((int)0, 23180);
      c();
      int var16 = R;

      while (var16-- > 0) {
         if (var16 != L) {
            int var18;
            do {
               var18 = i.c(0, var1);
            } while ((var3 = var2[var18]) == -1 || var3 == var0);

            int var19 = var16 * 3;
            u[var19] = var3;
            u[var19 + 1] = a[var3] & 255;
            u[var19 + 2] = (a[var3 + 113] & 255) << 16 | (a[var3 + 113 + 1] & 255) << 8 | a[var3 + 113 + 2] & 255;
            g[var16] = a(var3);
            var2[var18] = -1;
         }
      }

      b();
   }

   private static final void ad() {
      if (f <= 0) {
         aq = 0;
      } else {
         o();
      }

      if (aq == 1) {
         u();
         b(-1);
      } else if (aq == 0) {
         if ((a & 2560) != 0) {
            b(37);
         } else if ((f & 1) != 0) {
            b(38);
         } else {
            b(36);
         }
      }

      j(0, 6715272);
      a(0, (int)160, (int)6);
      a.drawImage(I, 120, 160, 3);
      a(d, l);
      a(160, false);
      a(a, c);
      d();
   }

   private static final void ae() {
      p = 319;
      o = 4;
      a("/k");
      J = a((int)21066, 2506);
      b();
      System.gc();
   }

   private static final void af() {
      o();
      if (aq == 1) {
         b(-1);
      } else if (aq == 0) {
         if (w != null && !f) {
            b(31);
         } else {
            b(39);
         }
      }

      j(0, 6715272);
      k(102, as);
      int var0 = T * 14 + 124;
      int var1 = 20;

      for (int var2 = 0; var2 < T; var2++) {
         var1 += 128 >> var2;
      }

      int var4 = 120 - (var0 >> 1);
      int var3 = 160 - (var1 >> 1);
      c(var4, var3, var0, var1);
      a.setColor(2236962);
      a.fillRect(var4, var3, var0, var1);
      a.setColor(6710886);
      a.fillRect(83, 160, 74, 1);
      c(83, 160, 0, 0, T, false);
      c(157, 160, 0, 0, T, true);
      zCamera.clip(a, 96, 133, 48, 55);
      byte var10004;
      switch (a) {
         case 2:
            var10004 = 2;
            break;
         case 3:
            var10004 = 3;
            break;
         case 4:
            var10004 = 0;
            break;
         case 5:
            var10004 = 1;
            break;
         default:
            var10004 = 4;
      }

      a.drawImage(J, 120, 133 - var10004 * 55, 17);
      zCamera.clip(a, 0, 0, 240, 320);
      d();
   }

   private static final void ag() {
      if (a == 512) {
         ab = 8;
      } else {
         ab = 7;
      }

      int var0 = 0;

      for (int var1 = 0; var1 < P; var1++) {
         if (m[var1] == L) {
            var0 = var1;
            break;
         }
      }

      am = 0;
      int var2 = ab >> 1;
      if ((ab & 1) == 0) {
         var2--;
      }

      if (var0 >= var2) {
         if (var0 < P - 1 - var2) {
            am = var0 - var2;
         } else {
            am = P - ab;
         }
      }

      an = am + ab;
      o = 4;
      if (M == N && n == null) {
         p = -1;
      } else {
         p = 319;
      }

      v();
   }

   private static final void ah() {
      o();
      if (aq == 1) {
         b(-1);
      } else if (aq == 0) {
         if (w != null && (w[0] & -8388608) >>> 23 != 0 && M < N) {
            b(31);
         } else {
            b(39);
         }
      } else if ((c[8] & 513) != 0 && am > 0) {
         an = --am + ab;
      } else if ((c[8] & 32770) != 0 && an < P) {
         an = ++am + ab;
      }

      j(0, 6715272);
      k(272, ar);
      byte var1;
      short var2;
      byte var4;
      if (a == 2048) {
         String var0 = a[118] + ' ';
         String var3;
         if (g) {
            var3 = var0 + String.valueOf(1);
         } else {
            var3 = var0 + String.valueOf(2);
         }

         a(a, c, 0, 48, u);
         a(var3, 120, 48 - u, 3);
         var4 = 56;
         var1 = 46;
         var2 = 273;
      } else {
         var4 = 40;
         var1 = 30;
         var2 = 285;
      }

      g(ab, var4);
      a(P, 234, var1, var2, 1);
      d();
   }

   private static final void ai() {
      X = 0;
      am = L >> 2 << 2;
      p = 319;
      o = 4;
      v();
   }

   private static final void aj() {
      int var0 = P >> 2;
      o();
      if (aq == 1) {
         b(-1);
      } else if (aq == 0) {
         if (M != O) {
            if (w != null && !f) {
               b(31);
            } else {
               b(39);
            }
         } else {
            if (!f) {
               if ((f & 2) != 0) {
                  var0 = (P >> 1) + Q;
                  int var1 = P >> 2;
                  int var2;
                  int[] var3 = new int[var2 = var0 >> 1];
                  int[] var4 = new int[var2];

                  for (int var5 = 0; var5 < var1; var5++) {
                     var3[var5] = m[var5 << 2];
                     var4[var5] = m[(var5 << 2) + 1];
                  }

                  for (int var25 = 0; var25 < Q >> 1; var25++) {
                     var3[var1 + var25] = P + (var25 << 1);
                     var4[var1 + var25] = P + (var25 << 1) + 1;
                  }

                  int var26 = var0 >> 1;
                  String[] var6 = new String[var0];
                  int[] var19 = new int[var0 * 3];
                  m = new byte[var0];
                  int var7 = L;
                  i.a((long)L);

                  for (int var8 = 0; var8 < var26 - 2; var8++) {
                     int var9 = var8 << 1;

                     int var10;
                     int var11;
                     do {
                        var10 = i.c(0, var2);
                     } while ((var11 = var3[var10]) == -1);

                     var3[var10] = -1;

                     int var12;
                     int var13;
                     do {
                        var12 = i.c(0, var2);
                     } while ((var13 = var4[var12]) == -1 || var10 == var12);

                     var4[var12] = -1;
                     m[var9] = (byte)var9;
                     a(var11, var9, var6, var19, var7);
                     m[var9 + 1] = (byte)(var9 + 1);
                     a(var13, var9 + 1, var6, var19, var7);
                  }

                  int[] var29 = new int[]{-1, -1};
                  int var30 = 0;
                  int[] var32 = new int[]{-1, -1};
                  int var33 = 0;

                  for (int var34 = 0; var34 < var26; var34++) {
                     if (var3[var34] != -1) {
                        var29[var30] = var3[var34];
                        var3[var34] = -1;
                        if (var4[var34] != -1) {
                           if (var32[1 - var30] != -1) {
                              var32[var30] = var32[1 - var30];
                           } else {
                              var33 = var30;
                           }

                           var32[1 - var30] = var4[var34];
                           var4[var34] = -1;
                        }

                        var30++;
                     } else if (var4[var34] != -1) {
                        var32[var33++] = var4[var34];
                        var4[var34] = -1;
                     }
                  }

                  var30 = 0;

                  for (int var35 = var26 - 2; var35 < var26; var35++) {
                     int var36 = var35 << 1;
                     m[var36] = (byte)var36;
                     a(var29[var30], var36, var6, var19, var7);
                     m[var36 + 1] = (byte)(var36 + 1);
                     a(var32[var30++], var36 + 1, var6, var19, var7);
                  }

                  a(var0, var6, var19);
                  o = null;
                  f = (byte)(f & -10 | 16 | 32);
               } else {
                  b[14] = 1;
                  int[] var20 = new int[var0 = (P >> 1) + Q];
                  byte var21 = 0;

                  for (byte var22 = 0; var22 < P; var22 += 8) {
                     var20[var21] = m[var22];
                     var20[var21 + 1] = m[var22 + 5];
                     var20[var21 + (var0 >> 1)] = m[var22 + 1];
                     var20[var21 + (var0 >> 1) + 1] = m[var22 + 4];
                     var21 += 2;
                  }

                  String[] var23 = new String[var0];
                  int[] var24 = new int[var0 * 3];
                  int var27 = L;

                  for (int var28 = 0; var28 < var0; var28++) {
                     a(var20[var28], var28, var23, var24, var27);
                  }

                  a(var0, var23, var24);
                  m = null;
                  f = (byte)(f & -10);
               }

               if ((f & 16) != 0) {
                  b(30);
               } else {
                  b(36);
               }

               i(true);
               ck();
               return;
            }

            b(39);
         }
      } else if ((c[8] & 2052) != 0) {
         if ((am -= 4) < 0) {
            am = var0 - 1 << 2;
         }
      } else if ((c[8] & 8200) != 0 && (am += 4) > var0 - 1 << 2) {
         am = 0;
      }

      j(0, 6715272);
      k(102, ar);
      Image var16;
      if (a == 4) {
         var16 = d;
      } else if (a == 5) {
         var16 = k;
      } else {
         var16 = c;
      }

      a(a, var16, 0, 83, u);
      char var17 = '\u0000';
      var17 = (char)(65 + (am >> 2));
      a(a[180] + ' ' + var17, 120, 83 - u, 3);
      a(0, 62, 170, 79 - u);
      g(4, 91);
      d();
   }

   private static final void ak() {
      j(0, 6715272);
      a(0, (int)160, (int)6);
      a(a[119], 120, 160, 3);
      if (at != 0) {
         at--;
      } else {
         if ((f & 16) != 0) {
            b(31);
         } else {
            b(36);
         }

         ck();
      }
   }

   private static final void al() {
      p();
      c = a[44];
      p(90);
      o = 4;
   }

   private static final void am() {
      o();
      d(true);
      j(0, 6715272);
      k(au, ar);
      a((String[])null);
      d();
   }

   private static final void an() {
      p = -1;
      o = 4;
      a("/o");
      a((int)0, 23532);
      c();
      a("/p");
      b(0, 65535);
      c();
   }

   private static final void ao() {
      o();
      if (aq == 1) {
         b(-1);
      }

      j(0, 6715272);
      k(357, ar);
      int var0 = 90;
      int var1;
      if (w.length > 5) {
         var1 = 5;
      } else {
         var1 = w.length;
      }

      int var3;
      for (int var2 = 0; var2 < var1 && ((var3 = w[var2]) & -8388608) >>> 23 != 0; var2++) {
         int var4;
         int var5 = (var4 = (var3 & 1048560) >> 4) + 116 + ((var3 & 15) << 1);
         var5 = ((a[var5] & 255) << 8 | a[var5 + 1] & 255) + 5;

         try {
            int var6 = ((b[var5] & 255) << 8 | b[var5 + 1] & 255) + 2;
            String var9 = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(b, var5, var6)));
            var0 = a(var0, var2 + 1, a[var4] & 255, var9, Integer.toString((var3 & -8388608) >>> 23));
         } catch (Throwable var7) {
         }
      }

      d();
   }

   private static final void ap() {
      if (!f && M != N) {
         p = 319;
      } else {
         p = -1;
      }

      if (a != 0L) {
         if (e == null) {
            if ((a & 5120) != 0) {
               int var10000;
               if ((f & 17) != 0) {
                  S = P >> 1;
                  var10000 = -1;
               } else {
                  int var0 = P >> N - M;
                  S = (byte)(P / (var0 << 1));
                  var10000 = var0;
               }

               int var8 = var10000;
               if ((f & 1) != 0) {
                  var8 = P >> 2;
                  e = new byte[S << 1];
                  Object var1 = null;
                  if ((f & 2) != 0) {
                     int var5 = M << 2;
                     byte[] var25 = new byte[]{j[var5], j[var5 + 1], j[var5 + 2], j[var5 + 3]};
                     Object var6 = null;
                     var1 = var25;
                  } else {
                     var1 = a(2);
                  }

                  for (int var2 = 0; var8 != var2; var2++) {
                     int var3 = var2 << 2;

                     for (int var4 = 0; 4 != var4; var4++) {
                        e[var3 + var4] = (byte)(((Object[])var1)[var4] + var3);
                     }
                  }
               } else if ((f & 16) != 0) {
                  e = new byte[S << 1];

                  for (int var10 = 0; var10 < S; var10++) {
                     int var15 = var10 << 1;
                     if ((f & 8) != 0) {
                        e[var15] = m[var15 + 1];
                        e[var15 + 1] = m[var15];
                     } else {
                        e[var15] = m[var15];
                        e[var15 + 1] = m[var15 + 1];
                     }
                  }
               } else {
                  int var16;
                  e = new byte[var16 = S << 1];
                  int var18 = M - O;
                  int var21 = 0;

                  for (int var22 = 0; var16 != var22; var21 += var8) {
                     for (int var23 = 0; var8 != var23; var23++) {
                        int var24;
                        if ((f & 32) != 0) {
                           var24 = m[var21 + var23];
                        } else {
                           var24 = var21 + var23;
                        }

                        int var7 = var24 * 3;
                        if (b[var7] >= var18) {
                           if ((f & 8) != 0 && (var22 & 1) != 0) {
                              e[var22] = e[var22 - 1];
                              e[var22 - 1] = (byte)var24;
                           } else {
                              e[var22] = (byte)var24;
                           }

                           var22++;
                           break;
                        }
                     }
                  }
               }
            } else {
               if (a == 512) {
                  if (a >= 6) {
                     S = 10;
                  } else {
                     S = 8;
                  }
               } else {
                  S = 8;
               }

               e = a(S);
            }

            for (int var11 = 0; var11 < S; var11++) {
               if (e[var11 << 1] == L || e[(var11 << 1) + 1] == L) {
                  e = var11;
                  break;
               }
            }
         }

         o = 4;
      } else {
         o = -1;
      }

      byte var12;
      byte var17;
      if (n != null && n[0] != -1) {
         if ((f & 2) != 0) {
            var12 = 3;
            var17 = 56;
         } else {
            var12 = 5;
            var17 = 39;
         }
      } else if (n == null && (f & 14) == 14) {
         var12 = 5;
         var17 = 39;
      } else {
         var12 = 8;
         var17 = 22;
      }

      am = 0;
      if (S > var12) {
         int var19 = (var12 = var12) >> 1;
         if ((var12 & 1) == 0) {
            var19--;
         }

         if (e >= var19) {
            if (e < S - 1 - var19) {
               am = e - var19;
            } else {
               am = S - var12;
            }
         }
      } else {
         var12 = S;
      }

      an = am + var12;
      ab = (W = 176 - (var12 * var17 - 6 >> 1)) + var12 * var17 - 6;
      String var20 = a[108] + ' ' + (M + 1);
      switch (a) {
         case 512:
         default:
            f = var20;
            break;
         case 1024:
         case 4096:
            f = a(S, O, var20);
            break;
         case 2048:
            f = a[118] + ' ';
            if (g) {
               f = f + String.valueOf(1);
            } else {
               f = f + String.valueOf(2);
            }

            f = f + " - " + var20;
      }

      v();
   }

   private static final void aq() {
      int var0 = an - am;
      o();
      if (aq == 1) {
         b(-1);
      } else {
         if (aq == 0) {
            if (a == 0L) {
               if ((a & 2560) != 0) {
                  b(37);
                  M++;
               } else if ((f & 1) != 0) {
                  b(38);
                  M++;
               } else {
                  if ((f & 16) != 0) {
                     if ((f & 8) != 0) {
                        b(30);
                     } else {
                        b(31);
                     }
                  } else {
                     b(36);
                  }

                  h(false);
               }

               e = null;
               n = null;
               ck();
               return;
            }

            int var8 = e << 1;
            j = 0;
            if (e[var8 + 1] == L) {
               j = 1;
            }

            k = 1 - j;
            y[j] = e[var8 + j];
            y[k] = e[var8 + k];
            a("/o");
            a((int)0, 23180);
            c();
            e(j, u[L * 3]);
            e(k, u[y[k] * 3]);
            b();
            h(j);
            h(k);
            b(43);
            return;
         }

         if ((c[8] & 33283) != 0) {
            if ((c[8] & 513) != 0 && am > 0) {
               am--;
            } else if ((c[8] & 32770) != 0 && an < S) {
               am++;
            }

            an = am + var0;
         }
      }

      j(0, 6715272);
      k(285, ar);
      Image var1;
      if (a == 4) {
         var1 = d;
      } else if (a == 5) {
         var1 = k;
      } else {
         var1 = c;
      }

      a(a, var1, 0, W + -24, u);
      a(f, 120, W + -24 - u, 3);
      int var7 = W;

      for (int var2 = 0; var2 < var0; var2++) {
         int var3;
         int var4 = (var3 = var2 + am) << 3;
         byte var5 = e[var3 << 1];
         byte var6 = e[(var3 << 1) + 1];
         if (var3 == e) {
            a.setColor(10083822);
            a(a, g, 0, var7, 16);
         } else if ((n == null || n[0] == -1) && (f & 14) != 14) {
            a.setColor(13421772);
         } else {
            a.setColor(7829367);
         }

         b(30, var7 + 1, u[var5 * 3 + 1], 0);
         a(g[var5], 55, var7 + 8, 6);
         b(189, var7 + 1, u[var6 * 3 + 1], 0);
         a(g[var6], 185, var7 + 8, 10);
         if (n != null) {
            b(var7, n[var4 + 2], n[var4 + 3]);
            if (n[var4] != -1 && S != 1) {
               a.setColor(13421772);
               if ((f & 2) != 0) {
                  var7 += 17;
                  a(a[2], 90, var7 + 8, 10);
                  b(var7, n[var4 + 6], n[var4 + 7]);
               }

               var7 += 17;
               String var9 = g[n[var4]] + " (Q)";
               if (n[var4 + 1] != 0) {
                  if (n[var4 + 1] == 16) {
                     a(var9, 90, var7 + 8, 10);
                     a(a[347], 150, var7 + 8, 6);
                     b(var7, n[var4 + 4], n[var4 + 5]);
                  } else {
                     a("-", 120, var7 + 8, 3);
                     a(var9, 105, var7 + 8, 10);
                     a(a[3], 135, var7 + 8, 6);
                  }
               } else {
                  a(var9, 120, var7 + 8, 3);
               }
            }
         } else {
            a("-", 120, var7 + 8, 3);
            if ((f & 14) == 14) {
               var7 += 17;
               a.setColor(13421772);
               a.fillRect(0, var7, 240, 16);
               a(a[2], 90, var7 + 8, 10);
               b(var7, b[var5 * 3 + 2], b[var6 * 3 + 1]);
            }
         }

         var7 += 22;
      }

      d();
   }

   private static final void ar() {
      c = a[63];
      p(90);
      p = -1;
      o = 4;
   }

   private static final void as() {
      o();
      d(true);
      j(0, 6715272);
      k(394, ar);
      z();
      a((String[])null);
      d();
   }

   private static final void at() {
      if (8 == a) {
         c = a[12];
      } else if (32 == a) {
         c = a[13];
      } else {
         if (a == 0L) {
            ck();
            q(72);
            q(41);
            q(42);
            if (a == 64) {
               q(73);
            } else {
               q(41);
               q(42);
               q(43);
            }

            q();
         }

         c = a[14];
      }

      p(90);
      p = 319;
      o = 4;
   }

   private static final void au() {
      o();
      if (aq == 0) {
         if (a == 64) {
            g.A = 0;
            g.G = 1;
            g.L = 0;
         }

         b(7);
      } else {
         d(false);
      }

      j(0, 6715272);
      k(169, ar);
      a((String[])null);
      d();
   }

   private static final void av() {
      if (a == 0) {
         c = a[16];
         p(90);
      } else {
         if (a == 8) {
            c = a[26];
         } else if (a == 256) {
            c = a[27];
         } else {
            c = a[25];
         }

         p(-1);
      }

      o = 4;
   }

   private static final void aw() {
      o();
      d(true);
      if (a == 0) {
         j(0, 6715272);
         k(326, ar);
         z();
      } else {
         g.v();
         n(326);
         m(W);
      }

      a((String[])null);
      d();
   }

   private static final void ax() {
      if (i == 19) {
         c = a[54];
         ab = 92;
      } else if (i == 17) {
         c = a[53];
         ab = 153;
      } else {
         c = a[55];
         ab = 251;
      }

      p(90);
      o = 4;
   }

   private static final void ay() {
      o();
      d(true);
      j(0, 6715272);
      k(ab, ar);
      z();
      a((String[])null);
      d();
   }

   private static final void az() {
      t = new int[14];
      int var0 = X << 1;
      a(0, h[var0], 80, 68, 0, false);
      a(1, h[var0 + 1], 188, 68, 0, false);
      p = -1;
      o = 4;
   }

   private static final void aA() {
      o();
      if (aq == 1) {
         b(-1);
      } else if ((c[8] & 10252) != 0) {
         if ((c[8] & 8200) != 0) {
            X = (X + 1) % V;
         } else if (--X < 0) {
            X = V - 1;
         }

         int var0 = X << 1;
         a(0, h[var0], 80, 68, 0, false);
         a(1, h[var0 + 1], 188, 68, 0, false);
      } else {
         i(0);
         i(1);
      }

      j(0, 6715272);
      Image var1;
      if (a == 4) {
         var1 = d;
      } else if (a == 5) {
         var1 = k;
      } else {
         var1 = c;
      }

      a(a, var1, 0, 38 + u, u);
      a(a[203 + X], 120, 38, 3);
      a(X, 42, 190, 34);
      d(0, 0, 62, 192, 0, false);
      a(a[94], 15, 69, 6);
      j(0);
      d(0, 0, 170, 192, 0, false);
      a(a[93], 15, 177, 6);
      j(1);
      d();
   }

   private static final void aB() {
      if (Z == 62) {
         c(false);
      }

      if (e != null && d != null) {
         c = a[51];
      } else {
         c = a[52];
      }

      p(90);
      o = 4;
   }

   private static final void aC() {
      o();
      d(true);
      j(0, 6715272);
      k(182, ar);
      z();
      a((String[])null);
      d();
   }

   private static final void aD() {
      t = new int[7];
      if (i == 21) {
         ab = i[(X << 1) + 1];
         a(0, i[X << 1], 81, 200, ab, true);
         au = 247;
      } else {
         ab = j[(X << 1) + 1];
         a(0, j[X << 1], 81, 200, ab, true);
         au = 154;
      }

      p = -1;
      o = 4;
   }

   private static final void aE() {
      o();
      if (aq == 1) {
         b(-1);
      } else if ((c[8] & 10252) != 0) {
         if ((c[8] & 8200) != 0) {
            X = (X + 1) % V;
         } else if (--X < 0) {
            X = V - 1;
         }

         if (i == 21) {
            ab = i[(X << 1) + 1];
            a(0, i[X << 1], 81, 200, ab, true);
         } else {
            ab = j[(X << 1) + 1];
            a(0, j[X << 1], 81, 200, ab, true);
         }
      } else {
         i(0);
      }

      j(0, 6715272);
      Image var0;
      if (a == 4) {
         var0 = d;
      } else if (a == 5) {
         var0 = k;
      } else {
         var0 = c;
      }

      a(a, var0, 0, 58, u);
      a(a[au + X], 120, 58 - u, 3);
      a(X, 42, 190, 54 - u);
      if (ab > 1) {
         int var4 = t[0];
         int var1 = t[2];

         for (int var2 = 0; var2 < ab; var2++) {
            int var3 = t[1];
            switch (var4 + var2) {
               case 240:
               case 241:
               case 242:
                  zCamera.clip(a, 0, t[5], 240, t[6]);
                  a.clipRect(var3, var1, 10, 6);
                  a.drawImage(g.d, var3, var1 - var2 * 6, 20);
                  var3 = 25;
               case 243:
               case 244:
               default:
                  break;
               case 245:
                  zCamera.clip(a, 0, t[5], 240, t[6]);
                  g.a(var3 + 2, (int)(var1 + 2));
                  var3 = 25;
                  break;
               case 246:
                  zCamera.clip(a, 0, t[5], 240, t[6]);
                  g.a(var3 + 2, var1 + 2, 0);
                  var3 = 25;
            }

            a(a[var4 + var2], '|', var3, var1, t[3], 0);
            var1 += 8 + b(a[var4 + var2]);
         }
      } else {
         j(0);
      }

      d();
   }

   private static final void aF() {
      ad = 0;
      X = 0;
      p = -1;
      o = 4;
      k(0);
   }

   private static final void aG() {
      o();
      if (aq == 1) {
         b(-1);
      } else if ((c[8] & 2052) != 0) {
         switch (ad) {
            case 0:
               if (am == 0) {
                  ad = 2;
               } else {
                  l(am);
               }
               break;
            case 1:
               if (am == 0) {
                  ad = 0;
                  l(z);
               } else {
                  am -= 3;
               }
               break;
            default:
               ad = 1;
               am = 17;
               am = 15;
         }
      } else if ((c[8] & 8200) != 0) {
         switch (ad) {
            case 0:
               if (an >= z) {
                  ad = 1;
                  am = 0;
               } else {
                  k(an);
               }
               break;
            case 1:
               if (am >= 15) {
                  ad = 2;
               } else {
                  am += 3;
               }
               break;
            default:
               ad = 0;
               k(0);
         }
      } else if (aq == 1) {
         b(-1);
      }

      j(0, 6715272);
      k(1, ar);
      a(a, c, 0, 75, u);
      a(0, 47, 185, 75 - u);
      a.setColor(7829367);
      int var0 = 90;
      label84:
      switch (ad) {
         case 0:
            a(a[251], 120, 78 - u, 3);

            for (int var4 = am; var4 < an; var4++) {
               String var5 = "";
               if (var4 == 0) {
                  var5 = a.getAppProperty("MIDlet-Name");
               } else {
                  int var7;
                  if ((var7 = k[var4 << 1]) == 452) {
                     var5 = var5 + a[var7] + ' ' + a.getAppProperty("MIDlet-Version");
                     String var8;
                     if ((var8 = a.getAppProperty("MIDlet-Build")) != null) {
                        var5 = var5 + " - " + a[18] + ' ' + var8;
                     }
                  } else if (var7 == 351) {
                     var5 = var5 + a[var7] + ' ' + 240 + 'x';
                  } else {
                     var5 = e[var7];
                  }
               }

               av = b(var5) + 10;
               a(var5, '|', 12, var0 + (av >> 1), 6, -1);
               var0 += av;
            }
            break;
         case 1:
            a(a[97], 120, 78 - u, 3);
            int var1 = 3;

            for (int var2 = am << 1; var2 < 36; var2++) {
               String var3;
               if ((var2 & 1) != 0) {
                  var3 = d[var2 >> 1];
               } else {
                  if (var1-- <= 0) {
                     break label84;
                  }

                  var3 = e[44 + (var2 >> 1)];
               }

               av = b(var3) + 8;
               if ((var2 & 1) != 0) {
                  a(var3, '|', 120, var0 + (av >> 1), 3, -1);
                  var0 += av + 8;
               } else {
                  a(var3, '|', 12, var0 + (av >> 1), 6, -1);
                  var0 += av;
               }
            }
            break;
         default:
            a(a[97], 120, 78 - u, 3);
            av = b(a[109]) + 32;
            a(a[109], '|', 120, 90 + (av >> 1), 3, -1);
      }

      d();
   }

   private static final void aH() {
      V = 0;
      t = new int[7];
      short var0;
      if (i == 25) {
         if (g != null) {
            var0 = 170;
            p = 264;
            o = 263;
         } else {
            var0 = 176;
            p = -1;
            o = 4;
         }
      } else {
         label27: {
            if ((a & 127L) == Z) {
               if (b == null) {
                  var0 = 174;
                  p = -1;
                  o = 4;
                  break label27;
               }

               var0 = 170;
            } else {
               p = 319;
               if (b == null) {
                  var0 = 174;
                  o = -1;
                  break label27;
               }

               var0 = 172;
               if (Z == 26) {
                  o = 133;
               } else {
                  o = 367;
               }
            }

            p = 264;
            o = 263;
            g = b;
         }
      }

      a(0, var0, 90, 130, 0, true);
   }

   private static final void aI() {
      o();
      if (aq == -1) {
         i(0);
      } else if (aq == 0 && g != null) {
         String var0 = g;

         try {
            a.c();
            a.platformRequest(var0);
         } catch (Throwable var1) {
         }

         b(65);
      } else {
         b(-1);
      }

      j(0, 6715272);
      if (i == 25) {
         k(175, ar);
      } else {
         k(173, ar);
      }

      a.setColor(7829367);
      a.fillRect(0, 90, 240, av);
      j(0);
      a(90, 90 + av, (byte)1);
      d();
   }

   private static final void aJ() {
      c = a[17];
      short var0;
      if (i == 26) {
         l(13, 65);
         au = 133;
         if (a == 64) {
            var0 = 33;
         } else if (a == 4) {
            var0 = 135;
         } else {
            var0 = 134;
         }
      } else {
         l(13, 5);
         au = 283;
         if (a == 64) {
            var0 = 38;
         } else if (a == 4) {
            var0 = 356;
         } else {
            var0 = 355;
         }
      }

      if (a == 64) {
         f = a[var0];
      } else if (a == 4) {
         f = a[var0];
      } else if (a == 0 || (a & 296) != 0 || a) {
         f = a[var0].substring(0, a[var0].indexOf(42));
      } else if ((a & 8211) != 0) {
         f = a[var0].substring(0, a[var0].lastIndexOf(42)).replace('*', ' ');
      } else {
         f = a[var0].replace('*', ' ');
      }

      av = b(f) + 10;
      if (Z != 62) {
         p(90 + av + 8);
      } else {
         p(-1);
         W = W + (av + 8 >> 1);
      }

      o = 4;
   }

   private static final void aK() {
      o();
      d(true);
      if (Z != 62) {
         j(0, 6715272);
         k(au, ar);
         a(f, 93);
      } else {
         g.v();
         n(au);
         m(W - av - 5);
         a(f, W - av - 5);
      }

      a((String[])null);
      d();
   }

   private static final void aL() {
      if ((a & 7680) != 0) {
         ak = 3;
         ah = 5;
         aj = 62;
         ai = 25;
      } else {
         ak = 3;
         ah = 6;
         aj = 63;
         ai = 25;
      }

      ag = ah / ak;
      if (ah % ak != 0) {
         ag++;
      }

      if (zDsp.a() == 8) {
         o = 0;
      } else {
         o = 4;
      }

      p = 319;
      ab = 0;
      X = 0;
      if (a == 0L) {
         a[0] = null;
         a[1] = null;
         z[0] = -1;
         z[1] = -1;
         y[0] = -1;
         y[1] = -1;
         System.gc();
         ck();
         if (a == 2) {
            q(27);
         } else if ((a & 448) != 0) {
            q(72);
         }
      } else if (z[j] != -1) {
         int var0;
         if (z[k] != -1) {
            var0 = z[k];
            z[k] = -1;
         } else if (a[j] == null) {
            var0 = z[j];
            z[j] = -1;
         } else {
            var0 = -1;
         }

         if (!a && var0 > -1) {
            for (int var1 = 0; var0 != q[var1 << 1]; var1++) {
               if ((aj & 1 << var1) != 0) {
                  ab = var1;
                  X++;
               }
            }
         }
      }

      if (z[j] != -1) {
         au = 361;
      } else if (a == 512) {
         au = 360;
      } else {
         au = 362;
      }
   }

   private static final void aM() {
      o();
      if (aq == 1) {
         b(-1);
      } else if (aq == 0) {
         b(42);
      } else if (!a) {
         a(ah, ak, ag, true);
      }

      j(0, 6715272);
      k(au, ar);
      if (a[j] != null) {
         a(50, 35, true);
         a(j, 52, -1, false, false);
      }

      int var0 = ag * 54;
      a(110, var0 + -126, (byte)3);
      var0 = ai;
      byte var1 = 117;
      int var2 = 0;

      for (int var3 = 0; var3 < ah; var2++) {
         if ((aj & 1 << var2) != 0) {
            if (X == var3) {
               ab = var2;
               a.drawImage(Liga, var0 - 3, var1 - 3, 20);
               a.drawImage(Liga, var0 - 2, var1 - 2, 20);
            }

            int var6 = var2;
            byte var5 = var1;
            int var4 = var0;
            a.setColor(6715238);
            zCamera.clip(a, var4, var5, 60, 60);
            a.drawImage(D, var4, var5 - var6 * 60, 20);
            if (a && var6 != 0) {
               byte var10 = var5;

               do {
                  a.drawImage(n, var4, var10, 20);
                  var10 += 12;
               } while (var10 < var5 + 60);
            }

            zCamera.clip(a, 0, 0, 240, 320);
            if (++var3 % ak != 0) {
               var0 += 68;
            } else {
               var0 = ai;
               if (ah - var3 < ak) {
                  var0 += 25;
               }

               var1 += 74;
            }
         }
      }

      Image var8;
      if (a == 4) {
         var8 = d;
      } else if (a == 5) {
         var8 = k;
      } else {
         var8 = c;
      }

      a(a, var8, 0, 99, u);
      a(X, 47, 185, 95 - u);
      var0 = q[(ab << 1) + 1];
      a(a[var0], 120, 99 - u, 3);
      d();
   }

   private static final void aN() {
      p = 319;
      o = 4;
      if (y[k] != -1) {
         if ((a & 40) != 0) {
            X = y[j];
            y[j] = -1;
            a[j] = null;
            a = null;
         } else {
            X = y[k];
            a[k] = null;
         }

         y[k] = -1;
         a[k] = null;
      } else if (y[j] != -1 && z[k] == -1) {
         X = y[j];
         y[j] = -1;
         a[j] = null;
         a = null;
      } else {
         X = 0;
      }

      if (y[j] == -1) {
         au = 362;
         g(z[j]);
      } else {
         au = 361;
         g(z[k]);
      }

      ag = ae / 8;
      if (ae % 8 != 0) {
         ag++;
      }

      int var0;
      if (!a) {
         var0 = ag;
      } else {
         var0 = 1;
      }

      if (var0 > 4) {
         if ((am = X / 8 << 3) + 32 > ae) {
            am = var0 - 4 << 3;
         }
      } else {
         am = 0;
      }

      if ((an = am + 32) > ae) {
         an = ae;
      }

      if (Z == 70) {
         b();
         b();
         if (zDsp.a() == 8) {
            b();
         }
      }
   }

   private static final void aO() {
      o();
      if (aq == 1) {
         b(-1);
      } else {
         if (aq == 0) {
            if (a == 4) {
               y[j] = X;
               if (zDsp.a() == 8) {
                  q(7);
                  q(71);
               } else {
                  q(43);
               }

               q(70);
               b(-1);
               return;
            }

            if (a[j] == null) {
               y[j] = X;
               h(j, y[j]);
               if ((a & 7680) != 0) {
                  b(35);
               } else if ((a & 40) != 0) {
                  y[k] = y[j];
                  h(k, y[k]);
                  b(13);
               } else if ((a & 192) != 0) {
                  y[k] = 0;
                  a("/m");
                  a((int)5476, 911);
                  int var6 = p[7] + 1;
                  var6 = (a[var6] & 255) << 8 | a[var6 + 1] & 255;
                  b();
                  a("/o");
                  a((int)0, 23180);
                  e(k, var6);
                  b();
                  h(k);
                  if (a == 64) {
                     b(73);
                  } else {
                     b(44);
                  }
               } else {
                  b(41);
               }
            } else {
               y[k] = X;
               h(k, y[k]);
               b(43);
            }

            x = null;
            return;
         }

         if (!a) {
            a(ae, 8, ag, false);
         } else if (b != 1) {
            a(7, 8, 1, false);
         } else {
            a(2, 8, 1, false);
         }
      }

      j(0, 6715272);
      k(au, ar);
      a(50, 35, true);
      A();
      if (a[j] == null) {
         a(j, 52, -1, true, true);
      } else {
         a(j, 52, -1, false, true);
         a(k, 52, -1, true, true);
      }

      Image var0;
      if (a == 4) {
         var0 = d;
      } else if (a == 5) {
         var0 = k;
      } else {
         var0 = c;
      }

      a(a, var0, 0, 171, u);
      a(g[X << 1], 120, 171 - u, 3);
      a(X, 42, 190, 167 - u);
      int var5;
      if (ag > 4) {
         var5 = 88;
      } else {
         var5 = 22 * ag;
      }

      for (int var3 = 0; var3 + am < ae && var3 + am < an; var3++) {
         int var4 = var3 + am;
         int var1 = 8 + 29 * (var3 % 8);
         int var2 = 186 + 22 * (var3 / 8);
         if (y[0] == var4 && z[0] == z[1]) {
            a.setColor(15658734);
            a.drawRect(var1 - 3, var2 - 3, 0, 0);
            a.setColor(14483473);
            a.drawRect(var1 - 2, var2 - 2, 23, 23);
            a.setColor(6684672);
            a.drawRect(var1 - 1, var2 - 1, 0, 0);
         }

         if (X == var4) {
            a.setColor(16777215);
            a.drawRect(var1 - 2, var2 - 2, 23, 23);
         }

         b(var1, var2, x[var4 * 5 + 1], 0);
         if (a && (b != 1 && var3 >= 7 || b == 1 && var3 >= 2)) {
            zCamera.clip(a, var1 + 1, var2 + 1, 19, 12);
            a.drawImage(n, var1 + 1, var2 + 1, 20);
            zCamera.clip(a, 0, 0, 240, 320);
         }
      }

      a(ae, 228, 169, var5 + 182 + 5, 4);
      d();
      a.drawImage(zLagCache.profile("/Latifanz/B/Profil Tim.png"), 0, 100, 20);
   }

   private static final void aP() {
      if (a == null) {
         al = 1;
         A[0] = 0;
         A[1] = 1;
      }

      if (b == null) {
         a("/o");
         b = new Image[8];
         b = new byte[132];
         int var0 = a[0][0] + 1;
         int var1 = a[1][0] + 1;
         if (var0 >= var1) {
            System.arraycopy(a((int)var1, 66), 0, b, 66, 66);
            if (var1 == var0) {
               System.arraycopy(b, 66, b, 0, 66);
            } else {
               System.arraycopy(a((int)var0, 66), 0, b, 0, 66);
            }
         } else {
            System.arraycopy(a((int)var0, 66), 0, b, 0, 66);
            System.arraycopy(a((int)var1, 66), 0, b, 66, 66);
         }

         c();
         a("/q");
         a((int)0, 682);
         b[0] = a(56, (int)0, (int)33);
         b[1] = a(56, (int)33, (int)33);
         b[4] = a(56, (int)66, (int)33);
         b[5] = a(56, (int)99, (int)33);
         a((int)682, 249);
         b[2] = a(50, (int)0, (int)27);
         b[3] = a(50, (int)33, (int)27);
         b[6] = a(50, (int)66, (int)27);
         b[7] = a(50, (int)99, (int)27);
         b();
         System.gc();
      }

      if (a == 4) {
         o = 0;
      } else {
         o = 4;
      }

      p = 319;
   }

   private static final void aQ() {
      o();
      if (aq == 1) {
         if (a == 4) {
            b(5);
         } else {
            b = null;
            a = null;
            System.gc();
            if (a > 256) {
               a[k] = null;
               a[k] = null;
               y[k] = -1;
            }

            b(-1);
         }
      } else {
         if (aq == 0) {
            if (a == 4) {
               q(7);
               q(70);
               b(-1);
            } else if (a == 256) {
               b(13);
            } else {
               b(44);
            }
         } else if ((c[8] & 10252) != 0) {
            if ((c[8] & 8200) != 0) {
               al--;
            } else if ((c[8] & 2052) != 0) {
               al++;
            }

            A[0] = al >> 1 & 1;
            A[1] = al + 1 >> 1 & 1;
         }

         if (q % 2 == 0) {
            ab = ++ab % 6;
         }

         j(0, 6715272);
         k(363, ar);
         a(50, 35, true);
         A();
         a(0, 52, -1, false, true);
         a(1, 52, -1, false, true);
         Image var0;
         if (a == 4) {
            var0 = d;
         } else if (a == 5) {
            var0 = k;
         } else {
            var0 = c;
         }

         a(a, var0, 0, 163 + u, u);
         a(a[451], 120, 171 - u, 3);
         a(X, 48, 184, 167 - u);
         a.drawImage(zLagCache.kit("/Latifanz/B/BG Kostum.png"), 20, 80, 20);
         a(182, 242, (byte)3);
         a(a[383 + A[0]], 50, 127, 24);
         a(a[383 + A[1]], 190, 127, 20);
         a.drawImage(zLagCache.floor("/Latifanz/B/Lantai.png"), 20, 178, 20);
         a.drawImage(b[2 + A[0]], 37, 90, 17);
         a.drawRegion(b[6 + A[1]], 0, 0, 19, 28, 2, 203, 90, 17);
         zCamera.clip(a, 77, 191, 17, 33);
         a.drawImage(b[0 + A[0]], 77, 191 - ab * 33, 20);
         zCamera.clip(a, 146, 191, 17, 33);
         a.drawImage(b[4 + A[1]], 146, 191 - ab * 33, 20);
         zCamera.clip(a, 0, 0, 240, 320);
         d();
      }
   }

   private static final void aR() {
      if (a == 0L) {
         ck();
         if (a == 8192) {
            q(83);
            q(87);
            q(43);
         } else {
            if (a == 128) {
               q(72);
            } else {
               q(27);
            }

            q(41);
            q(42);
            if (a != 128) {
               q(41);
               q(42);
               q(43);
            }
         }
      }

      if (a == null) {
         q();
      }

      l(21, 7);
      c = a[11];
      boolean var2;
      if ((a & 7680) != 0) {
         var2 = 0;
         int var1 = 11;

         while (var1-- > 0) {
            if (!a[af + var1].a) {
               var2++;
            }
         }

         var2 = var2 >= 7;
      } else {
         var2 = 1;
      }

      if (var2) {
         c[0] = 21;
      } else {
         c[0] = 78;
      }

      p(90);
      o = 4;
   }

   private static final void aS() {
      o();
      if (a == 128 && (c[8] & 64) != 0) {
         m();
         b(-1);
      } else {
         d(true);
         j(0, 6715272);
         k(287, ar);
         z();
         a((String[])null);
         d();
      }
   }

   private static final void aT() {
      X = 0;
      p = -1;
      o = 4;
      am = 0;
      an = 14;
      ap = -1;
      ao = 14483473;
      k = false;
   }

   private static final void aU() {
      o();
      if ((c[8] & 64) != 0) {
         b(-1);
      } else if ((c[8] & 4112) != 0) {
         if (ap == -1) {
            ap = X;
            ao = 8960972;
         } else {
            if (ap != X) {
               int var0 = X + af;
               int var1 = ap + af;
               if (ap < 11 ^ X >= 11) {
                  c(var1, var0);
               } else {
                  c var2;
                  c var3;
                  if (ap < 11) {
                     var2 = a[var1];
                     var3 = a[var0];
                  } else {
                     var2 = a[var0];
                     var3 = a[var1];
                  }

                  if (var3.b == 2 || var2.a || var3.a) {
                     return;
                  }

                  if (g.b == null) {
                     c(var1, var0);
                  } else if (var2.a != null) {
                     if (var3.a != var2) {
                        return;
                     }

                     var2.b = 0;
                     var2.a = null;
                     var3.b = 0;
                     var3.a = null;
                     l--;
                  } else {
                     if (var3.a != null || l >= 3) {
                        return;
                     }

                     var2.b = 2;
                     var2.a = var3;
                     var3.b = 1;
                     var3.a = var2;
                     l++;
                  }
               }
            }

            ap = -1;
            ao = 14483473;
         }
      } else {
         B();
      }

      j(0, 6715272);
      k(57, as);
      b((byte)3);
      b(j, 53, 58, 1 << X | 1 << ap, false);
      d();
   }

   private static final void aV() {
      int var0;
      int var1;
      if (((var0 = a[j][2]) & 4096) != 0) {
         var1 = var0 >> 8 & 15;
         X = 0;
      } else {
         X = (var1 = var0 >> 2 & 15) + 1;
      }

      (c = new short[55])[0] = 110;
      c[1] = (short)(var0 >> 8 & 15);
      c[2] = 1;
      c[3] = (short)(var0 >> 6 & 3);
      c[4] = 0;

      for (int var2 = 0; var2 < 10; var2++) {
         int var3 = (var2 + 1) * 5;
         c[var3] = -1;
         c[var3 + 1] = (short)var2;
         c[var3 + 2] = g[var2];
         if (X == var2 + 1) {
            c[var3 + 3] = (short)(var0 & 3);
         } else {
            c[var3 + 3] = 0;
         }

         c[var3 + 4] = 0;
      }

      an = (am = i.a(0, X - 9)) + 10;
      (t = new int[7])[0] = var1 + 138;
      t[1] = 123;
      t[2] = 155;
      t[3] = 20;
      t[4] = b(a[t[0]]);
      t[5] = 155;
      t[6] = 127;
      at = 45;
      p = -1;
      o = 4;
   }

   private static final void aW() {
      int var0 = 5 * X;
      o();
      if (aq == 1) {
         b(-1);
      } else if (((c[8] & 513) == 0 || X <= 0) && ((c[8] & 32770) == 0 || X >= 10)) {
         if ((c[8] & 10252) != 0 && c[var0 + 2] > 1) {
            int var8 = c[var0 + 3];
            if ((c[8] & 2052) != 0) {
               if (var8 > 0) {
                  var8--;
               } else {
                  var8 = c[var0 + 2] - 1;
               }
            } else {
               var8 = ++var8 % c[var0 + 2];
            }

            a[j][2] = a[j][2] & -4 | var8;
            d[j] = a(j);
            c[var0 + 3] = (short)var8;
         } else {
            i(0);
         }
      } else {
         a.a(1, false);
         if (X != 0) {
            c[var0 + 3] = 0;
         }

         if ((c[8] & 32770) != 0) {
            if (++X > 10) {
               X--;
            }

            if (an < 11 && X == an) {
               an = ++am + 10;
            }
         } else {
            X--;
            if (am > 0 && X < am) {
               an = --am + 10;
            }
         }

         var0 = 5 * X;
         short var1 = c[var0 + 1];
         a[j][2] = a[j][2] & 4032;
         if (X == 0) {
            a[j][2] = a[j][2] | 4096;
         } else {
            a[j][2] = a[j][2] | var1 << 2;
         }

         d[j] = a(j);
         t[0] = var1 + 138;
         t[2] = 155;
         t[4] = b(a[t[0]]);
         at = 45;
      }

      j(0, 6715272);
      k(56, as);
      a(30, 35, true);
      a(0, 32, -1, false, false);
      a(1, 32, -1, false, false);
      b(0, 62, 81, 0, false);
      b(1, 178, 81, 0, true);
      short var11 = 135;

      for (int var2 = am; var2 < an; var2++) {
         var0 = var2 * 5;
         int var3 = c[var0 + 4];
         if (c[var0 + 2] != 0) {
            if (var2 == X) {
               if (var3 < 6) {
                  var3 += (6 - var3) * 150 >> 8;
               }
            } else if (var3 > 0) {
               var3 -= 3;
            }
         }

         if (var2 == X) {
            Image var4;
            if (a == 4) {
               var4 = f;
            } else if (a == 5) {
               var4 = m;
            } else {
               var4 = j;
            }

            a(a, var4, 60 - t / 2, var11, 15);
         }

         String var13;
         if (c[var0] != -1) {
            var13 = a[c[var0]];
         } else {
            int var5 = c[var0 + 1] * 3;
            var13 = String.valueOf(f[var5]) + '-' + f[var5 + 1] + '-' + f[var5 + 2];
         }

         if (c[var0 + 2] > 1) {
            char var15 = '\u0000';
            var15 = (char)(65 + c[var0 + 3]);
            var13 = var13 + ' ';
            var13 = var13 + var15;
            a(var2, var3 + 27, var3 + 85, var11 + 4);
         }

         a(var13, var3 + 60, var11 + 8, 3);
         c[var0 + 4] = (short)var3;
         var11 += 15;
      }

      a(11, 120, 126, 286, 1);
      Image var12;
      if (a == 4) {
         var12 = e;
      } else if (a == 5) {
         var12 = l;
      } else {
         var12 = h;
      }

      a(a, var12, 129, 142, u);
      a(a[112], 174, 142 - u, 3);
      c(122, 154, 116, 129);
      a.drawImage(zLagCache.formation("/Latifanz/B/BG Formasi.png"), 122, 154, 20);
      j(0);
      d();
   }

   private static final void aX() {
      if (Z == 62) {
         c(true);
      }

      c = a[28];
      p(90);
      o = 4;
   }

   private static final void aY() {
      o();
      d(true);
      j(0, 6715272);
      k(137, ar);
      a((String[])null);
      d();
   }

   private static final void aZ() {
      if (aq == -1) {
         c(true);
      }

      if (a == 4) {
         if (a && b != 2) {
            c = a[32];
         } else {
            c = a[31];
         }
      } else if (a && b != 2) {
         c = a[30];
      } else {
         c = a[29];
      }

      b(64, a && b == 0);
      m(64, n);
      p(90);
      o = -1;
   }

   private static final void ba() {
      o();
      if (b != null && aq == 0 && c[X] == 0) {
         g = b;
      }

      d(true);
      j(0, 6715272);
      k(m, ar);
      C();
      D();
      a((String[])null);
      d();
   }

   private static final void bb() {
      if (aq == -1) {
         if (a != 256 && (g.d & 2) == 0) {
            if ((g.d & 3) == j) {
               a.a(12);
            } else {
               a.a(13);
            }
         }

         c(true);
         p = 319;
         o = -1;
      } else {
         p = -1;
         o = 4;
      }
   }

   private static final void bc() {
      o();
      if (aq == 0) {
         b(52);
      } else if (aq == 1) {
         b(-1);
      }

      j(0, 6715272);
      k(284, ar);
      C();
      D();
      int var0 = 105;

      for (byte var1 = 0; var1 < 18; var1 += 3) {
         int var2 = g.b[var1];
         int var3 = g.b[var1 + 1];
         String var4;
         if (var1 != 0) {
            var4 = "";
         } else {
            if (var2 == 0 && var3 == 0) {
               var2 = 50;
               var3 = 50;
            } else {
               var2 = var2 * 100 / (var2 + var3);
               var3 = 100 - var2;
            }

            var4 = " %";
         }

         if ((var1 & 1) != 0) {
            a.setColor(7829367);
         } else {
            a.setColor(13421772);
         }

         var0 += 10;
         a(a[g.b[var1 + 2]], 120, var0, 3);
         a(var2 + var4, 40, var0, 3);
         a(var3 + var4, 200, var0, 3);
         var0 += 10;
      }

      d();
   }

   private static final void bd() {
      p = -1;
      o = 4;
      am = 0;
      an = 9;
   }

   private static final void be() {
      o();
      if (aq == 1) {
         b(-1);
      } else {
         if ((c[8] & 513) != 0 && am > 0) {
            an = --am + 9;
         } else if ((c[8] & 32770) != 0 && an < g.c[0] + g.c[1]) {
            an = ++am + 9;
         }

         j(0, 6715272);
         k(178, ar);
         C();
         D();
         int var0 = am;
         if (g.a[var0] != null) {
            int var5 = 108;

            do {
               int var2 = g.a[var0 << 1] & 255;
               byte var3 = g.a[(var0 << 1) + 1];
               a.drawImage(a[var3], 22, var5 + 2, 20);
               String var4 = g.a[var0].a;
               if (var3 != g.a[var0].a) {
                  var4 = var4 + " ( " + a[179] + " )";
               }

               a(var4, 50, var5 + 9, 6);
               String var6;
               if (var2 >= 128) {
                  var6 = var2 - 128 + " ' +";
               } else {
                  var6 = var2 + " '";
               }

               a(var6, 210, var5 + 9, 3);
               var5 += 18;
               a.setColor(2236962);
               var5++;
               var0++;
            } while (var0 < g.a.length && g.a[var0] != null && var0 < am + 9);

            a(g.c[0] + g.c[1], 236, 95, var5 - 1 + 3 + 2, 8);
         }

         d();
      }
   }

   private static final void bf() {
      if (aq == -1) {
         c(true);
      }

      if (a && b != 2) {
         c = a[33];
      } else if (a == 2) {
         c = a[34];
         l(73, 44);
      } else if (a == 256) {
         c = a[35];
         l(73, 13);
      } else if (a == 8192) {
         if ((g.d & 1) == j) {
            c = a[62];
         } else {
            c = a[61];
         }
      } else {
         c = a[33];
         if ((a & 7680) != 0) {
            c[0] = 79;
            if ((a & 5120) != 0) {
               m(79, 105);
            } else {
               m(79, 271);
            }

            if (M < N - 1) {
               l(79, 39);
            } else {
               l(79, 55);
            }
         } else {
            c[0] = 72;
            if (a == 4) {
               l(72, 41);
            } else {
               l(72, 7);
            }
         }
      }

      p(90);
      p = 319;
      o = -1;
   }

   private static final void bg() {
      o();
      if (b != null && aq == 0 && c[X] == 0) {
         g = b;
      }

      d(true);
      j(0, 6715272);
      k(286, ar);
      C();
      D();
      a((String[])null);
      d();
   }

   private static final void bh() {
      a.a(14);
      p = 319;
      o = -1;
      ad = 0;
      if (a == 8192) {
         d(90, 2);
         f = a[121];
      } else {
         d(au, 2);
         e(true);
         if (!h) {
            f = a[89] + '|' + a[au];
         } else if (!g) {
            f = a[85];
         } else {
            f = a[84];
         }
      }

      f();
      j();
   }

   private static final void bi() {
      o();
      if (aq == 0) {
         if (f > 0) {
            f = 0;
            aq = -1;
         } else if (d != null && ad == 0) {
            ad++;
            aq = -1;
         } else {
            b(-1);
         }
      }

      j(0, 6715272);
      a(0, (int)160, (int)6);
      if (I != null) {
         a.drawImage(I, 120, 160, 3);
      }

      if (f > 0) {
         a(d, l);
         a(160, false);
         a(a, c);
      } else if (ad == 0) {
         a(f, '|', 120, 160, 3, -1);
      } else if (d != null) {
         a(d, l);
         a(a[14], 120, 150, 33);
         a(a, c);
         a(d, '|', 120, 154, 17, -1);
      }

      d();
   }

   private static final void bj() {
      f();
      a.a(14);
      p = 319;
      o = -1;
      ad = 0;
      j();
   }

   private static final void bk() {
      o();
      if (aq == 0) {
         b(-1);
      }

      j(0, 6715272);
      a(0, (int)160, (int)6);
      a(d, l);
      a(a[14], 120, 150, 33);
      a(a, c);
      a(d, '|', 120, 154, 17, -1);
      d();
   }

   private static final void bl() {
      v();
      if ((a & 5120) != 0) {
         au = 105;
      } else {
         au = 271;
      }

      label33: {
         if (a == 2048 && !f) {
            c = a[46];
         } else {
            c = a[45];
            if ((a & 5120) != 0) {
               if ((f & 1) != 0) {
                  l(77, 38);
               } else if ((f & 16) != 0) {
                  l(77, 39);
               } else {
                  l(77, 36);
               }

               m(77, 102);
               break label33;
            }
         }

         m(77, 272);
         l(77, 37);
      }

      p(90);
      o = -1;
      j();
   }

   private static final void bm() {
      o();
      d(true);
      j(0, 6715272);
      k(au, ar);
      a((String[])null);
      d();
   }

   private static final void bn() {
      j(0, 6715272);
      a(0, (int)160, (int)6);
      a(a[107], 120, 160, 3);
      if (at != 0) {
         at--;
      } else {
         b(-1);
      }
   }

   private static final void bo() {
      c = a[56];
      p(90);
      o = 4;
   }

   private static final void bp() {
      o();
      d(true);
      j(0, 6715272);
      k(282, ar);
      z();
      a((String[])null);
      d();
   }

   private static final void bq() {
      p = -1;
      o = 4;
      ad = 0;
      r();
   }

   private static final void br() {
      o();
      if (aq == 1) {
         b(-1);
      } else if (a(16)) {
         r();
      } else {
         j(0, 6715272);
         k(151, ar);
         a(a, c, 0, 69, u);
         a(a[m[ad]], 120, 69 - u, 3);
         a(X, 37, 195, 65 - u);
         a(120, (int)80, (int)17);
         a.drawImage(I, 120, 154, 3);
         a.setColor(13421772);
         a.fillRect(0, 236, 240, 14);
         a(236, 250, (byte)0);
         byte var0 = 3;

         for (int var1 = 0; var1 < 16; var1++) {
            int var2;
            if (ad == var1) {
               a.setColor(10031377);
               var2 = 15636753;
            } else if ((c & 1 << var1) != 0) {
               a.setColor(4500189);
               var2 = 30651;
            } else {
               a.setColor(8952200);
               var2 = 7829367;
            }

            a.drawRect(var0, 238, 8, 8);
            a.setColor(var2);
            a.fillRect(var0 + 1, 239, 7, 7);
            var0 += 15;
         }

         d();
      }
   }

   private static final void bs() {
      c = a[17];
      l(13, 60);
      av = b(a[350]) + 10;
      p(90 + av + 8);
      o = 4;
   }

   private static final void bt() {
      o();
      d(true);
      j(0, 6715272);
      k(132, ar);
      a(a[350], 93);
      a((String[])null);
      d();
   }

   private static final void bu() {
      c = 0;
      C = 0;
      a = 0;
      e = 0;
      if (b[2] == 3) {
         b[2] = 0;
      }

      b[3] = 3;
      b(91, true);
      b(95, true);
      d = (byte)(d & -17);
      byte[] var0 = a(true);
      a("fgc", var0, 25);
      var0 = a(false);
      a("fkc", var0, 25);
      g(true);
      t();
      at = 27;
      b();
   }

   private static final void bv() {
      j(0, 6715272);
      a(0, (int)160, (int)6);
      a(a[106], '|', 120, 160, 3, -1);
      if (at != 0) {
         at--;
      } else {
         b(-1);
      }
   }

   private static final void bw() {
      c = a[0];
      p(90);
      if ((X = ab = b[4]) >= an) {
         am = X - 12 + 1;
         an = X + 1;
      }

      o = 4;
   }

   private static final void bx() {
      o();
      d(true);
      j(0, 6715272);
      k(254, ar);
      z();
      a((String[])null);
      d();
   }

   private static final void by() {
      c = a[47];
      a(50, (byte)16, 41);
      p(90);
      if (X < V) {
         av = b(f = a[j[18 + (X << 1)]]) + 10;
      }

      o = 4;
   }

   private static final void bz() {
      o();
      d(true);
      if ((c[8] & 33283) != 0 && X < V) {
         av = b(f = a[j[18 + (X << 1)]]) + 10;
      }

      j(0, 6715272);
      k(19, ar);
      z();
      if (X < V) {
         a(f, '|', 120, 200 + (av >> 1), 3, -1);
      }

      a((String[])null);
      d();
   }

   private static final void bA() {
      if (g.v != -1) {
         if (a == 64) {
            X = g.M;
         } else {
            X = g.e.c;
         }

         c(true);
      } else {
         X = 0;
         q();
      }

      p = 319;
      o = 4;
      am = 0;
      an = 14;
      ao = 14483473;
      k = false;
   }

   private static final void bB() {
      o();
      if ((c[8] & 64) != 0) {
         if (g.v == -1) {
            m();
         }

         b(-1);
      } else {
         label76:
         if ((c[8] & 4144) != 0) {
            if (a == 64) {
               ao = 8960972;
               if (g.v == -1) {
                  if (X >= 11) {
                     if (X == 11) {
                        ap = 0;
                     } else {
                        ap = 10;
                     }

                     c(ap, X);
                     g.M = ap;
                  } else {
                     g.M = X;
                  }

                  b(13);
                  break label76;
               }

               if (X >= 11) {
                  if (X == 11) {
                     ap = 0;
                  } else {
                     ap = 10;
                  }

                  c var0 = a[ap + af];
                  c var1 = a[X + af];
                  var0.a = var1;
                  g.a(var0);
                  g.M = ap;
               } else {
                  g.M = X;
               }

               g.e.a = true;
               g.f = true;
               (g.e = g.b[g.M]).a = false;
            } else {
               if (X == 0 || X >= 11 || a[X + af].a) {
                  break label76;
               }

               ao = 8960972;
               if (X != g.e.d) {
                  if (g.v == 10) {
                     g.c(a[X + af]);
                  } else if (g.v == 6) {
                     g.d(a[X + af]);
                  } else if (g.v == 14) {
                     g.e(a[X + af]);
                  }

                  g.c(true);
               }
            }

            b(-1);
         }

         B();
         if (a != 64) {
            if (X != 0 && X < 11) {
               p = 319;
            } else {
               p = -1;
            }
         }

         j(0, 6715272);
         k(359, as);
         b((byte)1);
         b(j, 53, 58, 1 << X, false);
         d();
      }
   }

   private static final void bC() {
      c(true);
      p = 319;
      o = -1;
      g.z();
      d = (byte)(d & -17);
      f();
   }

   private static final void bD() {
      o();
      if (aq == 0) {
         if (g.A >= g.a - 1) {
            a(true);
            f(false);
            b(78);
            if (g.L > B[14]) {
               q(aa);
               q(57);
               aa = 76;
            }

            B = null;
         } else {
            b(-1);
         }
      }

      j(0, 6715272);
      k(26, ar);
      int var0 = 16 + d * 3;
      a(a, c, 0, 68 + u, u);
      a(a[163], 20, 68, 6);
      a(Integer.toString(g.A + 1) + '/' + Integer.toString(g.a), 150, 68, 10);
      a(a[32], 20, 92, 20);
      a(Integer.toString(g.C >> 8) + a[34], 90, 92, 20);
      a(Integer.toString(g.B), 195, 92, 24);
      int var1 = 92 + d + 4;
      a(a[24], 20, var1, 20);
      a(Integer.toString(90 - g.E * 90 / 64) + '°', 90, var1, 20);
      a(Integer.toString(g.D), 195, var1, 24);
      var1 += d + 4;
      a(a[54], 20, var1, 20);
      a(g.a(), 90, var1, 20);
      a(Integer.toString(g.F), 195, var1, 24);
      var1 = var0 + 101;
      d(0, 240, var1, 212, 0, true);
      a(a[41], 60, var1 + 8, 6);
      a(Integer.toString(g.H), 195, var1 + 8, 10);
      a(' ' + a[36], 195, var1 + 8, 6);
      var1 += 28;
      a(a[44], 20, var1, 20);
      a('#' + Integer.toString(g.G), 90, var1, 20);
      a("/ " + Integer.toString(g.G), 145, var1, 20);
      a(Integer.toString(g.I), 195, var1, 24);
      var1 += 4 + d;
      byte var2;
      byte var3;
      String var4;
      if (g.c[g.A][3] == 1 && g.c[g.A][2] == 1) {
         var2 = 47;
         var3 = 47;
         var4 = "x 1.0";
      } else if (g.c[g.A][3] == 1 && g.c[g.A][2] == 0) {
         var2 = 47;
         var3 = 48;
         var4 = "x 0.7";
      } else if (g.c[g.A][3] == 0 && g.c[g.A][2] == 1) {
         var2 = 48;
         var3 = 47;
         var4 = "x 0.5";
      } else {
         var2 = 48;
         var3 = 48;
         var4 = "x 0.3";
      }

      a(a[60], 20, var1, 20);
      a(a[var2], 90, var1, 20);
      var1 += d + 4 >> 1;
      a(var4, 145, var1, 20);
      a(Integer.toString(g.J), 195, var1, 24);
      var1 += d + 4 >> 1;
      a(a[45], 20, var1, 20);
      a(a[var3], 90, var1, 20);
      var1 += 4 + d;
      String var5;
      switch (b[2]) {
         case 0:
            var5 = "x 0.8";
            break;
         case 1:
            var5 = "x 1.0";
            break;
         case 2:
            var5 = "x 1.2";
            break;
         default:
            var5 = "x 1.4";
      }

      a(a[27], 20, var1, 20);
      a(a[28 + b[2]], 90, var1, 20);
      a(var5, 145, var1, 20);
      a(Integer.toString(g.K), 195, var1, 24);
      var1 += d + 17;
      d(0, 240, var1, 212, 0, true);
      a(a[42], 60, var1 + 8, 6);
      a(Integer.toString(g.K), 195, var1 + 8, 10);
      a(' ' + a[36], 195, var1 + 8, 6);
      var1 += 25;
      a(a, c, 0, var1 + 8 + u, u);
      var1 += 8;
      a(a[43], 60, var1, 6);
      a(Integer.toString(g.L), 195, var1, 10);
      a(' ' + a[36], 195, var1, 6);
      d();
   }

   private static final void bE() {
      a(true);
      p = 319;
      o = -1;
      j();
   }

   private static final void bF() {
      o();
      if (aq == 0) {
         if (g.c[j] == 0) {
            b(77);
         } else {
            b(79);
            f(true);
            if (g.z < B[14]) {
               q(aa);
               q(57);
               aa = 76;
            }

            B = null;
         }
      }

      j(0, 6715272);
      a(0, (int)160, (int)6);
      k(165, ar);
      if (g.c[j] == 0) {
         a(d, l);
         a(a[22], 120, 155, 33);
         a(a, c);
         a(a[20], '|', 120, 159, 17, -1);
      } else {
         a(d, l);
         a(a[457], 120, 155, 33);
         a(a, c);
         a(g.a(), 120, 159, 17);
      }

      d();
   }

   private static final void bG() {
      int var0;
      if (a == 128) {
         f(true);
         var0 = g.z;
      } else {
         f(false);
         var0 = g.L;
      }

      byte var1;
      for (var1 = 9; var1 >= 0; var1 -= 3) {
         int var2 = B[var1 + 2];
         if (a == 128 && var0 > var2 || a == 64 && var0 < var2) {
            break;
         }

         B[var1 + 3] = B[var1];
         B[var1 + 3 + 1] = B[var1 + 1];
         B[var1 + 3 + 2] = var2;
      }

      B[var1 + 3] = 5;
      B[var1 + 3 + 1] = a[j][0];
      B[var1 + 3 + 2] = var0;
      byte[] var7 = new byte[25];
      byte var3 = 0;

      for (int var4 = 0; var4 < 15; var3 += 5) {
         var7[var3] = (byte)B[var4++];
         var7[var3 + 1] = (byte)(B[var4] >> 8);
         var7[var3 + 2] = (byte)B[var4++];
         var7[var3 + 3] = (byte)(B[var4] >> 8);
         var7[var3 + 4] = (byte)B[var4++];
      }

      if (a == 128) {
         a("fgc", var7, 25);
         ab = 165;
      } else {
         a("fkc", var7, 25);
         ab = 37;
      }

      B = null;
      p = 319;
      o = -1;
      j();
   }

   private static final void bH() {
      o();
      if (aq == 0) {
         b(-1);
      }

      j(0, 6715272);
      k(ab, ar);
      a(0, (int)160, (int)6);
      a(d, l);
      a(a[90], 120, 155, 33);
      a(a, c);
      String var0 = a[35] + '|';
      if (a == 128) {
         var0 = var0 + g.a();
      } else {
         var0 = var0 + Integer.toString(g.L) + ' ' + a[36];
      }

      a(var0, '|', 120, 159, 17, -1);
      d();
   }

   private static final void bI() {
      c = a[48];
      if (a == 64) {
         l(74, 13);
         c[2] = 94;
         ab = 163;
      } else {
         l(74, 44);
         c[2] = 95;
         ab = 165;
      }

      p(90);
      o = -1;
   }

   private static final void bJ() {
      o();
      d(true);
      j(0, 6715272);
      k(ab, ar);
      a((String[])null);
      d();
   }

   private static final void bK() {
      if (i == 79) {
         ab = 165;
         f(true);
      } else {
         ab = 39;
         f(false);
      }

      if (Z != 58 && Z != 77) {
         p = 319;
         o = -1;
      } else {
         p = -1;
         o = 4;
      }

      a("/o");
      a((int)0, 23180);
      c();
   }

   private static final void bL() {
      o();
      if (aq == 0) {
         b(77);
      } else if (aq == 1) {
         b(-1);
      } else {
         j(0, 6715272);
         k(ab, ar);
         int var0 = 90;

         for (int var1 = 0; var1 < 5; var1++) {
            int var2 = var1 * 3;
            int var3;
            String var5;
            if ((var3 = B[var2]) == 5) {
               var5 = a[55];
            } else if (i == 79) {
               var5 = b[var3];
            } else {
               var5 = c[var3];
            }

            String var4;
            if (i == 79) {
               var4 = g.a(B[var2 + 2]);
            } else {
               var4 = Integer.toString(B[var2 + 2]) + ' ' + a[36];
            }

            var0 = a(var0, var1 + 1, a[B[var2 + 1]] & 255, var5, var4);
         }

         d();
      }
   }

   private static final void bM() {
      c = a[17];
      if (a == 64) {
         l(13, 13);
      } else {
         l(13, 44);
      }

      av = b(a[51]) + 10;
      p(-1);
      W = W + (av + 8 >> 1);
      o = 4;
   }

   private static final void bN() {
      o();
      d(true);
      g.v();
      n(52);
      a(a[51], W - av - 5);
      a((String[])null);
      d();
   }

   private static final void bO() {
      if (a == 0L) {
         ck();
      }

      ap = 0;
      a = null;
      g = null;
      System.gc();
      if ((d & 32) != 0) {
         c = a[58];
      } else {
         M = 0;
         C = new int[16];
         i = new String[16];
         c = a[57];
      }

      p(90);
      o = 4;
   }

   private static final void bP() {
      o();
      d(true);
      if (aq == 0 && c[X] != 100) {
         a("/m");
         if (c[X] == 98) {
            if (X == 3) {
               d = 540;
            } else {
               a((int)6387, 219);
               int var0 = 75 + X * 48;

               for (int var1 = 0; var1 < 16; var1++) {
                  C[var1] = (a[var0++] & 255) << 16 | (a[var0++] & 255) << 8 | a[var0++] & 255;
               }

               d = 0;
            }
         }

         a((int)6606, 56);
         a = new char[56];

         for (int var4 = 0; var4 < 56; var4++) {
            a[var4] = (char)(a[var4] & 0xFF);
         }

         b();
         e = d;
         a(false, false);
         d[0] = a(0);
      }

      j(0, 6715272);
      if ((d & 32) != 0) {
         k(166, ar);
      } else {
         k(341, ar);
      }

      a((String[])null);
      d();
   }

   private static final void bQ() {
      an = (am = (X = ap) - 7) + 14;
      if (am < 0) {
         am = 0;
         an = 14;
      } else if (an > 16) {
         an = 16;
         am = 2;
      }

      ao = 14483473;
      k = false;
      p = 319;
      o = 4;
   }

   private static final void bR() {
      o();
      if ((c[8] & 64) != 0) {
         b(-1);
      } else if ((c[8] & 32) != 0) {
         d = e;

         for (int var0 = 0; var0 < 16; var0++) {
            byte[] var1 = a[af + var0].a;
            int var2 = 0;

            for (int var3 = 0; var3 < 6; var3++) {
               var2 |= (var1[var3] & 15) << (var3 << 2);
            }

            C[var0] = var2;
            i[var0] = a[af + var0].a;
         }

         a("/m");
         a((int)6387, 219);
         c();
         int var6 = 0;
         int var7 = 0;

         for (int var8 = 0; 5 != var8; var8++) {
            byte var9 = 0;

            for (int var4 = 0; 16 != var4; var4++) {
               var9 += a[af + var4].a[var8];
            }

            int var10 = 0;

            for (int var5 = var6 + 15; var5 != var6; var6++) {
               if ((a[var6] & 255) <= var9) {
                  var10++;
               }
            }

            var7 |= var10 << (var8 << 2);
         }

         a[j][3] = var7;
         b();
         s();
         b(-1);
         q(aa);
         aa = 57;
      } else if ((c[8] & 4112) != 0) {
         ap = X;
         b(85);
      } else {
         B();
      }

      j(0, 6715272);
      k(166, as);
      b((byte)4);
      b(j, 53, 58, 1 << X, false);
      d();
   }

   private static final void bS() {
      X = 0;
      ao = 8960972;
      if (r == null) {
         ab = 0;
         f = 0;
         f = a[ap].a;
         r = new byte[6];
         System.arraycopy(a[ap].a, 0, r, 0, 6);

         for (int var0 = 0; var0 < 6; var0++) {
            byte var1 = r[var0];
            b[24 + (var0 << 1)] = var1;
            f = (short)(f + var1);
            if (var1 + e < 15) {
               b[24 + (var0 << 1) + 1] = var1 + e + 1;
            } else {
               b[24 + (var0 << 1) + 1] = 16;
            }
         }
      }

      c = a[59];
      p(143);
      p = -1;
      o = 4;
   }

   private static final void bT() {
      o();
      if (c[X] == 108 && aq == 0) {
         ab = f;

         for (int var3 = 0; var3 < 6; var3++) {
            b[24 + (var3 << 1)] = 0;
            r[var3] = 0;
            if (e + ab < 15) {
               b[24 + (var3 << 1) + 1] = e + ab + 1;
            } else {
               b[24 + (var3 << 1) + 1] = 16;
            }
         }

         aq = -1;
      } else {
         if (aq == 0 && c[X] == 109) {
            e = (short)(e + ab);
            ab = 0;
            System.arraycopy(r, 0, a[ap].a, 0, 6);
            a[ap].a = f;
         }

         d(true);
         if (c[X] >= 101 && c[X] <= 106 && (c[8] & 10252) != 0) {
            r[X] = (byte)b[24 + (X << 1)];
            int var0 = 0;

            for (int var1 = 0; var1 < 6; var1++) {
               var0 += r[var1];
            }

            ab = f - var0;

            for (int var4 = 0; var4 < 6; var4++) {
               if ((var0 = b[24 + (var4 << 1)]) + e + ab < 15) {
                  b[24 + (var4 << 1) + 1] = var0 + e + ab + 1;
               } else {
                  b[24 + (var4 << 1) + 1] = 16;
               }
            }
         }
      }

      j(0, 6715272);
      k(126, as);
      a(30, 42, false);
      a(f, 20, 39, 6);
      a(String.valueOf(e + ab) + ' ' + a[36], 208, 39, 10);
      a(a[ap].a, r, 1, c[X] == 106);
      a((String[])null);
      d();
   }

   private static final void bU() {
      X = 0;
      p = 319;
      o = 4;
      int var0;
      char[] var1 = new char[var0 = f.length()];
      f.getChars(0, var0, var1, 0);
      q = new byte[12];

      for (int var2 = 0; var2 < 12 && var2 < var0; var2++) {
         int var3 = 0;

         while (a[var3++] != var1[var2]) {
         }

         q[var2] = (byte)(var3 - 1);
      }
   }

   private static final void bV() {
      o();
      if (aq == -1) {
         if ((c[8] & 8200) != 0) {
            X = (X + 1) % 12;
         } else if ((c[8] & 2052) != 0) {
            if (X == 0) {
               X = 12;
            }

            X--;
         } else if ((c[8] & 33283) != 0) {
            int var2 = q[X];
            if ((c[8] & 32770) != 0) {
               var2 = (var2 + 1) % 56;
            } else {
               if (var2 == 0) {
                  var2 = 56;
               }

               var2--;
            }

            q[X] = (byte)var2;
         }

         j(0, 6715272);
         k(125, as);
         a.setColor(7829367);
         a.fillRect(0, 128, 240, 65);
         a(128, 193, (byte)3);
         a.setColor(10066329);
         a(b, d);
         byte var4 = 25;

         for (int var6 = 0; var6 < 12; var6++) {
            a(String.valueOf(a[q[var6]]), var4 + 7, 165, 33);
            a.fillRect(var4, 167, 14, 2);
            if (X == var6) {
               a.drawRegion(x, 0, 0, 11, 8, 1, var4 + 1, 138, 20);
               a.drawImage(x, var4 + 1, 171, 20);
            }

            var4 += 16;
         }

         a(a, c);
         d();
      } else {
         b(-1);
         if (aq == 0) {
            String var0 = "";

            for (int var1 = 0; var1 < 12; var1++) {
               var0 = var0 + a[q[var1]];
            }

            String var5;
            if ((var5 = var0.trim()).length() > 0) {
               f = var5;
            }
         }
      }
   }

   private static final void bW() {
      ad = M / 8;
      c = a[60];
      p(90);
      if (g == null) {
         a("/o");
         a((int)0, 23180);
         c();
         g = new String[32];
         int var0 = 32;

         while (var0-- > 0) {
            int var1 = u[var0];

            try {
               var1 += 149;
               int var2 = ((a[var1] & 255) << 8 | a[var1 + 1] & 255) + 2;
               String var5 = DataInputStream.readUTF(new DataInputStream(new ByteArrayInputStream(a, var1, var2)));
               g[var0] = var5;
            } catch (Throwable var3) {
            }
         }
      }

      b();
      f = new String[8];
      f(8, 111);
      o = 4;
   }

   private static final void bX() {
      o();
      if (a(4)) {
         f(8, 111);
      } else {
         d(true);
         if (aq == 0) {
            b[2] = ad;
            k = 1 - j;
            int var0 = (ad << 3) + X;
            y[k] = var0;
            a("/o");
            a((int)0, 23180);
            c();
            e(k, u[var0]);
            b();
            h(k);
         }
      }

      j(0, 6715272);
      k(124, ar);
      a(a, c, 0, 68, u);
      a(a[114 + ad], 120, 68 - u, 3);
      a(X, 42, 190, 64 - u);
      a(f);
      d();
   }

   private static final void bY() {
      if (a == 0L) {
         ck();
      }

      g.a = null;
      g.a = null;
      g.a = null;
      g.c = null;
      e = null;
      m();
      ad = (M = e) / 5;
      c = a[64];
      p(90);
      if (g == null) {
         g = new String[20];
         int var0 = 20;

         while (var0-- > 0) {
            g[var0] = a[291] + " " + (var0 + 1);
         }
      }

      f = new String[20];
      f(5, 116);
      o = 4;
   }

   private static final void bZ() {
      o();
      if (a(4)) {
         f(5, 116);
      } else {
         d(true);
         if (aq == 0) {
            int var0;
            b = var0 = X + ad * 5;
            a("/m");
            byte[] var1 = a((int)6662, 198);
            b();
            int var8 = 0;

            while (0 != var0) {
               var8 += 7;
               var8 += var1[var8] << 1;
               var8++;
               var0--;
            }

            a("/o");
            a((int)0, 23180);
            c();
            e(0, (var1[var8++] & 255) << 8 | var1[var8++] & 255);
            y[0] = a[0][1];
            h(0);
            e(1, (var1[var8++] & 255) << 8 | var1[var8++] & 255);
            y[1] = a[1][1];
            h(1);
            q();
            A[0] = 0;
            A[1] = 1;
            g.a = new c[5];
            g.a = new byte[10];
            g.c = new c[2];
            g.c[0] = 0;
            g.c[1] = 0;
            g.c[2] = 0;
            g.c[3] = 0;
            g.c[4] = 5;
            g.c[5] = 5;
            c = var1[var8++];
            H = var1[var8++];
            I = var1[var8++];

            for (int var5 = var1[var8++]; 0 != var5; var5--) {
               byte var3 = var1[var8++];
               c var4;
               (var4 = a[var3]).a = var3 / 16;
               g.a(var4.a, var4, var1[var8++]);
            }

            b();
            a(a, c);
            e = "";
            StringBuffer var6 = new StringBuffer();
            if (0 != c) {
               var6.append(a[291 + c].replace('|', ' '));
               var6.append(' ');
               if (g.c[0] < g.c[1]) {
                  var6.append(a[305].replace('|', ' '));
               } else {
                  var6.append(a[306].replace('|', ' '));
               }

               e = e + a(var6, 222) + "||";
               var6.delete(0, var6.length());
            }

            var6.append(a[300 + I].replace('|', ' '));
            var6.append(' ');
            var6.append(a[297 + (H >> 1)].replace('|', ' '));
            e = e + a(var6, 222);
         }
      }

      j(0, 6715272);
      k(291, ar);
      a(a, c, 0, 68, u);
      a(a[114 + ad], 120, 68 - u, 3);
      a(X, 42, 190, 64 - u);
      a(f);
      d();
   }

   private static final void ca() {
      if (aq == -1) {
         a = 0L;
         c(true);
         o = -1;
         if (e) {
            f = a[296];
            if (e < 19 && b == e) {
               e++;
               f();
            }

            a.a(12);
         } else {
            f = a[295];
            a.a(13);
         }
      } else {
         o = 4;
      }

      a(b, d);
      int var0 = a(a[291]);
      a(a, c);
      ab = 120 - (var0 + 6 + 30 >> 1) + var0 + 3;
      (t = new int[7])[0] = -1;
      t[1] = 9;
      t[4] = b(e);
      t[5] = 180;
      t[6] = 78;
      if (t[4] < t[6]) {
         t[2] = 219;
         t[3] = 6;
      } else {
         t[2] = 180;
         t[3] = 20;
      }

      at = 45;
      p = 319;
   }

   private static final void cb() {
      o();
      if (aq == 1) {
         b(-1);
      } else if (aq == 0) {
         if (a == 0L) {
            q(89);
            aa = 57;
         } else {
            b(7);
         }
      } else {
         i(0);
         j(0, 6715272);
         a.setColor(15658734);
         a.fillRect(ab + 3, ar + -10, 30, 20);
         a.setColor(7829367);
         a.fillRect(ab + 4, ar + -9, 28, 18);
         a.setColor(13421772);
         a.fillRect(ab + 5, ar + -8, 26, 8);
         a.setColor(11184810);
         a.fillRect(ab + 5, ar, 26, 8);
         a(b, d);
         a(a[291], ab - 3, ar, 10);
         a(String.valueOf(b + 1), ab + 18, ar, 3);
         a(a, c);
         C();
         D();
         if (0L == a) {
            a(d, l);
            a(f, 120, 116, 3);
            a(a, c);
         } else {
            a.setColor(7829367);
            a.fillRect(0, 72, 240, 59);
            a(72, 131, (byte)0);
            b(0, 62, 101, 0, false);
            b(1, 178, 101, 0, true);
         }

         a(a, c, 0, 167, u);
         a(a[112], 120, 167 - u, 3);
         a(e, '|', t[1], t[2], t[3], 0);
         d();
      }
   }

   private static final void cc() {
      if (a == 128 && Z == 63) {
         K = q;
      }

      av = 0;
      if (a == 32) {
         if (b == -1) {
            c = a[21];
         } else {
            c = a[20];
         }
      } else if ((a & 264) != 0) {
         c = a[19];
      } else {
         if (a == 4) {
            c = a[24];
         } else if (a == 64) {
            c = a[22];
            b(92, g.x > 2);
         } else if (a == 128) {
            c = a[23];
         } else {
            c = a[18];
            b(92, g.i != j || g.e == null || g.e.H != 8 && g.e.I != 8 && g.e.H != 3 && g.e.I != 3 && g.e.H != 7 && g.e.I != 7 || c.b[6 + j] > 0);
         }

         if (g.r > 0 && g.f != null) {
            b(65, false);
         } else {
            b(65, true);
         }
      }

      if ((a & 448) != 0) {
         m(64, 53);
      } else if (a == 8) {
         m(64, 353);
      } else if (a == 32) {
         m(64, 354);
      } else {
         m(64, 352);
      }

      p(-1);
      o = 4;
      at = 0;
   }

   private static final void cd() {
      if (a == 64) {
         if (at > 0) {
            at--;
         } else {
            o = 4;
         }
      }

      if (at == 0) {
         o();
         if (aq == 0 && c[X] == 96) {
            at = 27;
            aq = -1;
            o = -1;
            p = -1;
            byte[] var0;
            (var0 = new byte[9])[0] = (byte)g.A;
            var0[1] = (byte)g.G;
            var0[2] = (byte)(g.L >> 8);
            var0[3] = (byte)g.L;
            var0[4] = (byte)z[j];
            var0[5] = (byte)(a[j][0] >> 8);
            var0[6] = (byte)a[j][0];
            var0[7] = (byte)g.e.e;
            var0[8] = (byte)b[2];
            a("fkcp", var0, 9);
            d = (byte)(d | 16);
            f();
         } else {
            d(true);
         }
      }

      g.v();
      n(327);
      m(W);
      a((String[])null);
      if (at > 0) {
         a.setColor(7829367);
         a.fillRect(0, 145, 240, 30);
         a(145, 175, (byte)0);
         a(a[107], '|', 120, 160, 3, -1);
      }

      d();
   }

   private static final void ce() {
      a = 0L;
      g.a = false;
      g.b[az] = b[10] == 0;
      if ((a & 296) == 0) {
         if (g.v == 0 || g.v == 16) {
            a.a(9, true);
            return;
         }

         if (g.w == 3 && 0 != (g.y & 12)) {
            a.a(9, false);
         }
      }
   }

   private static final void cf() {
      if (a == 4 && zDsp.a() < 6) {
         b(70);
      } else if (g.e) {
         b(64);
      } else if (g.a) {
         b(62);
      }

      if (b) {
         int var0 = c[0 + az];
         s[0] = (byte)var0;
         s[1] = (byte)(var0 >> 8);
         s[2] = (byte)(var0 >> 16);
         if (zDsp.a(s)) {
            zDsp.a();
            b = false;
         }
      }

      g.o();
      g.v();
      j(true);
   }

   private static final void cg() {
      if (g.e) {
         g.v();
      } else {
         b(-1);
      }
   }

   private static final void ch() {
      a("/0");
      a(c, 23264, 127);
      d var10000 = a = new d(1, g.a(23391, (int)508), null);
      Image var2 = Image.createImage("/Latifanz/B/Font 1.png");
      int var1 = 0;
      byte[] var0 = null;
      var10000.a[0] = var2;
      var10000 = a;
      byte[] var9 = g.a(25228, (int)444);
      var10000.a[0] = var9;
      a.a(0);
      a(a, c);
      b();
      f = null;
      a("/disclaimer");
      if (a != null) {
         InputStream var13 = a;

         try {
            var0 = new byte[var13.available()];
            a.read(var0);
            f = new String(var0);
         } catch (IOException var5) {
         }
      }

      b();
      if (f == null) {
         b(3);
      } else {
         int var7 = 0;
         var1 = 0;
         int var10 = f.length();

         for (int var3 = 0; var3 < var10; var3++) {
            if (f.indexOf(13, var3) == var3) {
               var10 = (f = f.substring(0, var3) + f.substring(var3 + 1, var10)).length();
            }

            if (f.indexOf(10, var3) == var3) {
               var10 = (f = f.substring(0, var3) + '|' + f.substring(var3 + 1, var10)).length();
               var1 = var3;
            } else if (f.charAt(var3) == ' ' || f.charAt(var3) == '|') {
               int var4 = f.indexOf(32, var7 + 1);
               String var14 = f.substring(var1, var4);
               Object var11 = null;
               if (a(var14) > 225) {
                  var1 = var7;
                  f = f.substring(0, var1) + '|' + f.substring(var1 + 1, var10);
               }

               var7 = var4;
               var3 = var4;
            }
         }

         at = 54;
      }
   }

   private static final void ci() {
      if (f == null) {
         a.setColor(16777215);
         a.fillRect(0, 0, 240, 320);
      } else {
         a.drawImage(zLagCache.background("/Latifanz/B/BG Disclaimer.png"), 0, 0, 20);
         a(f, '|', 120, 160, 3, -1);
         if (--at < 0) {
            b(3);
         }
      }
   }

   private static final void cj() {
      o();
      if (aq == 0) {
         if (a == 4) {
            b(67);
         } else {
            b(27);
         }

         b();
      } else if (aq == 1) {
         b(-1);
      }

      j(0, 6715272);
      k(150, ar);
      z();
      a(a[111], 160 - (av >> 1));
      d();
   }

   public static final void b(int var0) {
      if (var0 == -1) {
         aa = b();
      } else {
         aa = var0;
         q(i);
      }
   }

   private static final void q(int var0) {
      a = a << 7 | var0;
   }

   private static final int b() {
      int var0 = (int)(a & 127L);
      a >>>= 7;
      return var0;
   }

   private static final void ck() {
      a = 0L;
      q(5);
      if ((a & 12243) != 0) {
         q(6);
      }

      j();
   }

   public final void run() {
      this.repaint();
      long var1 = c + 52L;

      try {
         long var3;
         if ((var3 = var1 - System.currentTimeMillis()) < 2L) {
            var3 = 2L;
         }

         Thread.sleep(var3);
      } catch (Exception var5) {
      }

      c = System.currentTimeMillis();
   }

   public final void paint(Graphics var1) {
      a = var1;
      q++;
      if (aa == 63) {
         az = j;
         aA = k;
      } else {
         az = 0;
         aA = 1;
      }

      label961: {
         c[0 + az] = A;
         d(az);
         if (aa != i) {
            if (!j && (8796093022208L & 1L << aa) != 0L) {
               j = true;
               a.drawImage(t, 239, 1, 24);
               break label961;
            }

            j = false;
            switch (i) {
               case 0:
                  a = a((char)(49 + b[4]), 463);
                  m(80, 255);
                  o(2);
                  l(80, 0);
               case 1:
               case 5:
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 15:
               case 17:
               case 18:
               case 19:
               case 23:
               case 24:
               case 25:
               case 30:
               case 31:
               case 37:
               case 38:
               case 39:
               case 40:
               case 42:
               case 43:
               case 45:
               case 49:
               case 50:
               case 56:
               case 57:
               case 58:
               case 59:
               case 60:
               case 64:
               case 65:
               case 67:
               case 68:
               case 75:
               case 76:
               case 82:
               case 83:
               case 84:
               case 88:
               default:
                  break;
               case 2:
                  c = 1;
                  f();
                  break;
               case 3:
                  o = null;
                  p = null;
                  i();
                  b(true);
                  System.gc();
                  break;
               case 4:
                  q = null;
                  System.gc();
                  break;
               case 6:
                  if (aq != 0 || a != 8192) {
                     break;
                  }

                  j = 0;
                  y[j] = 2;
                  a("/m");
                  a((int)5476, 911);
                  c();
                  int var23 = p[7] + 1 + 2;
                  int var33 = (a[var23] & 255) << 8 | a[var23 + 1] & 255;
                  int var24 = p[6] + 1 + ((a[p[6]] & 255) << 1);
                  u = new int[32];
                  int var43 = 32;

                  while (var43-- > 0) {
                     u[var43] = (a[var24++] & 255) << 8 | a[var24++] & 255;
                  }

                  b();
                  a("/o");
                  a((int)0, 23532);
                  c();
                  e(j, var33);
                  h(j);
                  b();
                  break;
               case 7:
                  f = null;
                  A = 0;
                  break;
               case 14:
                  f();
                  break;
               case 16:
                  if (aa == 62) {
                     l();
                  }
                  break;
               case 20:
               case 21:
                  t = null;
                  break;
               case 22:
                  t = null;
                  break;
               case 26:
               case 51:
                  f = null;
                  if (aq == 0 && Z != 5) {
                     a(true);
                     if (a && b != 2) {
                        q(aa);
                        aa = 24;
                     }
                  }
                  break;
               case 27:
                  if (a != 4) {
                     f();
                  }

                  if ((a & 7680) == 0) {
                     z = null;
                     System.gc();
                  }
                  break;
               case 28:
                  f = null;
                  if (aq != 0) {
                     break;
                  }

                  if (a == 64) {
                     if (c[X] != 29) {
                        byte[] var22 = a("fkcp");
                        z[j] = var22[4] & 255;
                        int var32 = ((var22[5] & 255) << 8) + (var22[6] & 255);
                        int var42 = var22[7] & 255;
                        a("/m");
                        a((int)5476, 911);
                        int var49 = p[7] + 1;
                        int var57 = (a[var49] & 255) << 8 | a[var49 + 1] & 255;
                        b();
                        a("/o");
                        a((int)0, 23532);
                        c();
                        e(j, var32);
                        e(k, var57);
                        b();
                        q();
                        h(j);
                        h(k);
                        if (var42 >= 11) {
                           if (var42 == 11) {
                              ap = 0;
                           } else {
                              ap = 10;
                           }

                           c(ap, var42);
                           g.M = ap;
                        } else {
                           g.M = var42;
                        }

                        g.A = aw;
                        g.G = ax;
                        g.L = ay;
                        b[2] = var22[8] & 255;
                     }
                  } else if (a == 8192) {
                     if (c[X] == 29) {
                        t();
                        ck();
                        break;
                     }

                     byte[] var21;
                     M = (var21 = a("et"))[0];
                     d = (short)(((var21[1] & 255) << 8) + (var21[2] & 255));
                     a[j][3] = (var21[3] & 255) << 16 | (var21[4] & 255) << 8 | var21[5] & 255;
                     C = new int[16];
                     i = new String[16];
                     int var29 = 6;
                     int var40 = 54;

                     for (int var48 = 0; var48 < 16; var48++) {
                        C[var48] = (var21[var29++] & 255) << 16 | (var21[var29++] & 255) << 8 | var21[var29++] & 255;
                        byte var56;
                        if ((var56 = var21[var40++]) > 0) {
                           i[var48] = new String(var21, var40, var56);
                        }

                        var40 += var56;
                     }
                  } else if (c[X] == 29) {
                     g(false);
                     ck();
                  } else {
                     w();
                  }
                  break;
               case 29:
                  if (aq == 0) {
                     if (a == 0) {
                        z[j] = 0;
                     } else if (a == 4096) {
                        r = null;
                        if (4 == a) {
                           a.a(11);
                        }

                        j();
                     }
                  }
                  break;
               case 32:
                  b();
                  break;
               case 33:
               case 34:
                  if (aq == 0) {
                     au = a[c[X] * 3];
                     z[j] = a();
                     M = 0;
                  }
                  break;
               case 35:
                  if (aq == 0) {
                     ck();
                  }

                  I = null;
                  a();
                  break;
               case 36:
                  J = null;
                  a();
                  break;
               case 41:
                  if (aq == 0) {
                     int var20;
                     if (!a) {
                        var20 = q[ab << 1];
                     } else if (b != 1) {
                        var20 = 9;
                     } else {
                        var20 = 10;
                     }

                     if (a[j] == null) {
                        z[j] = var20;
                     } else {
                        z[k] = var20;
                     }
                  }
                  break;
               case 44:
                  if (aq == 0 && c[X] == 78) {
                     g.a(3);
                  }
                  break;
               case 46:
                  t = null;
                  break;
               case 47:
                  if (aa == 62) {
                     l();
                  }
                  break;
               case 48:
                  b(64, false);
                  if (aq == 1) {
                     g.e(true);
                     l();
                  }
                  break;
               case 52:
                  short var19;
                  if ((var19 = c[X]) == 70 || var19 == 71 || var19 == 0) {
                     break;
                  }

                  a = 0L;
                  if (a && b != 2) {
                     q(aa);
                     aa = 24;
                  }

                  if (a == 8192) {
                     if ((C & 4) == 0 && (g.d & 1) == j && y[k] == M) {
                        if (M < 31) {
                           M++;
                        } else {
                           C |= 4;
                        }

                        d = (short)(d + 5);
                        s();
                        q(aa);
                        q(57);
                        aa = 53;
                     }
                  } else if ((a & 7680) != 0) {
                     int var28 = M;
                     byte var47 = 0;
                     byte var37;
                     if ((a & 2560) == 0 && (f & 1) == 0) {
                        var47 = f;
                        byte var52 = 0;
                        n = new byte[S << 3];

                        for (int var60 = 0; S != var60; var60++) {
                           int var68 = var60 << 3;
                           var37 = e[var60 << 1];
                           byte var71 = e[(var60 << 1) + 1];
                           int var9 = -1;
                           if (e == var60) {
                              byte var91 = e[(e << 1) + k];
                              int var94 = L * 3;
                              int var96 = var91 * 3;
                              n[var68 + 2 + j] = (byte)g.c[j];
                              n[var68 + 4 + j] = (byte)((g.c[2 + j] & 0xFF) + g.c[4 + j]);
                              b[var94 + 1 + j] = (short)(b[var94 + 1 + j] + (short)g.c[j]);
                              n[var68 + 2 + k] = (byte)g.c[k];
                              n[var68 + 4 + k] = (byte)((g.c[2 + k] & 0xFF) + g.c[4 + k]);
                              b[var96 + 1 + k] = (short)(b[var96 + 1 + k] + (short)g.c[k]);
                              if ((f & 4) == 0 || (f & 8) != 0) {
                                 int var100;
                                 if ((g.d & 1) == j) {
                                    var100 = var94;
                                    var9 = L;
                                 } else {
                                    var100 = var96;
                                    var9 = var91;
                                    var52 = 1;
                                 }

                                 n[var68 + 1] = (byte)(g.d & 48);
                                 n[var68 + 6 + j] = (byte)(b[var94 + 1] + b[var94 + 2]);
                                 n[var68 + 6 + k] = (byte)(b[var96 + 1] + b[var96 + 2]);
                                 b[var100]++;
                                 b[var100 + 1] = 0;
                                 b[var100 + 2] = 0;
                              }

                              x();
                           } else {
                              int[] var10;
                              int var11;
                              int var12;
                              label893: {
                                 var10 = new int[10];
                                 var11 = var37 * 3;
                                 var12 = var71 * 3;
                                 a(var37, var71, var10);
                                 n[var68 + 2] = (byte)var10[0];
                                 b[var11 + 1] = (short)(b[var11 + 1] + (short)var10[0]);
                                 n[var68 + 3] = (byte)var10[1];
                                 b[var12 + 2] = (short)(b[var12 + 2] + (short)var10[1]);
                                 if (a()) {
                                    if ((var9 = a(var11, var12, (int[])null)) != -1) {
                                       break label893;
                                    }
                                 } else {
                                    if ((f & 4) != 0) {
                                       break label893;
                                    }

                                    if (var10[0] > var10[1]) {
                                       var9 = 0;
                                       break label893;
                                    }

                                    if (var10[0] < var10[1]) {
                                       var9 = 1;
                                       break label893;
                                    }
                                 }

                                 var9 = 2;
                              }

                              if (var9 == 2) {
                                 int[] var13 = var10;
                                 int var14 = var71;
                                 int var73 = var37;
                                 var73 = u[var73 * 3 + 2];
                                 var14 = u[var14 * 3 + 2];
                                 int var15 = 5;
                                 int var16 = 5;

                                 for (int var17 = 0; var17 < 5; var17++) {
                                    var15 += var73 >> (var17 << 2) & 15;
                                    var16 += var14 >> (var17 << 2) & 15;
                                 }

                                 int var110 = i.c(0, var15 + var16);
                                 var14 = (var73 = i.c(0, 8)) + 1;
                                 if (var73 < 4) {
                                    var14 += i.c(0, 2);
                                 }

                                 if (var110 < var15) {
                                    var13[3] = var73;
                                    var13[2] = var14;
                                 } else {
                                    var13[2] = var73;
                                    var13[3] = var14;
                                 }

                                 n[var68 + 4] = (byte)var10[2];
                                 n[var68 + 5] = (byte)var10[3];
                                 if (var10[2] > var10[3]) {
                                    var9 = 16;
                                 } else {
                                    var9 = 17;
                                 }
                              }

                              if (var9 != -1) {
                                 n[var68 + 6] = (byte)(b[var11 + 1] + b[var11 + 2]);
                                 n[var68 + 7] = (byte)(b[var12 + 1] + b[var12 + 2]);
                                 n[var68 + 1] = (byte)(var9 & 48);
                                 int var99;
                                 if ((var9 & 1) == 0) {
                                    var9 = var37;
                                    var99 = var11;
                                 } else {
                                    var9 = var71;
                                    var99 = var12;
                                 }

                                 b[var99]++;
                                 b[var99 + 1] = 0;
                                 b[var99 + 2] = 0;
                              }

                              a(var10, var37, var71);
                           }

                           n[var68] = (byte)var9;
                        }

                        if (var52 == 0) {
                           h(true);
                           if (M == N) {
                              var52 = 2;
                           }
                        }

                        y();
                        i(false);
                        var37 = var52;
                     } else {
                        n = new byte[S << 3];

                        for (int var50 = 0; S != var50; var50++) {
                           int var58 = var50 << 3;
                           byte var65 = e[var50 << 1];
                           var37 = e[(var50 << 1) + 1];
                           n[var58] = -1;
                           if (e == var50) {
                              n[var58 + 2] = (byte)g.c[0];
                              n[var58 + 3] = (byte)g.c[1];
                              b(var65 * 7, var37 * 7, (short)g.c[0], (short)g.c[1]);
                              x();
                              if ((f & 2) != 0) {
                                 a(var65, var37, (short)g.c[0], (short)g.c[1]);
                              }
                           } else {
                              int[] var8 = new int[10];
                              a(var65, var37, var8);
                              n[var58 + 2] = (byte)var8[0];
                              n[var58 + 3] = (byte)var8[1];
                              b(var65 * 7, var37 * 7, (short)var8[0], (short)var8[1]);
                              a(var8, var65, var37);
                              if ((f & 2) != 0) {
                                 a(var65, var37, (short)var8[0], (short)var8[1]);
                              }
                           }
                        }

                        byte var51 = 0;
                        if ((f & 1) != 0) {
                           int var59 = P >> 2;

                           for (int var66 = 0; var59 != var66; var66++) {
                              int var10000 = var66 << 2;
                              int var115 = var66 << 2;
                              boolean var36 = false;
                              i(var10000, var115 + 4);
                           }

                           int var67 = L >> 2 << 2;
                           if (M == O - 1 && m[var67] != L && m[var67 + 1] != L) {
                              var51 = 1;
                           }
                        } else {
                           i(0, P);
                        }

                        if (var51 == 0) {
                           if ((a & 512) != 0 && (f & 4) != 0) {
                              f = (byte)(f & -9 | f & 8 ^ 8);
                           }

                           if (++M == N) {
                              if (m[0] != L || a == 2048 && !g) {
                                 if (a == 2048) {
                                    if (!g && (m[0] == L || m[1] == L) || g && (m[15] == L || m[14] == L)) {
                                       h = true;
                                    }
                                 } else {
                                    var51 = 1;
                                 }
                              } else {
                                 var51 = 2;
                              }
                           }
                        }

                        y();
                        i(false);
                        var37 = var51;
                     }

                     if (var37 != 0) {
                        f = true;
                        g(false);
                     }

                     if (var37 == 1) {
                        aa = 55;
                     }

                     q(aa);
                     aa = 57;
                     if (var37 != 1) {
                        if (var37 != 0) {
                           q(aa);
                           aa = 53;
                        } else {
                           int var53;
                           if (w == null) {
                              var53 = 0;
                           } else {
                              var53 = w.length;
                           }

                           int var61 = 4 + (R << 1) + 1 + (var53 << 2);
                           String var39;
                           byte var69;
                           if (a == 512) {
                              var61 += P * 6;
                              var69 = 1;
                              var39 = "lg";
                           } else if (a == 2048) {
                              var61 += (P << 3) + 1;
                              var69 = 4;
                              var39 = "sc";
                           } else {
                              if ((f & 1) != 0) {
                                 if ((f & 2) != 0) {
                                    var61 += o.length;
                                 }

                                 var61 += P * 6;
                              } else {
                                 if ((f & 32) != 0) {
                                    var61 += m.length;
                                 }

                                 var61 += R * 3;
                              }

                              if (a == 1024) {
                                 var69 = 2;
                                 var39 = "cup";
                              } else {
                                 var69 = 8;
                                 var39 = "uefa";
                              }
                           }

                           byte[] var72 = new byte[var61];
                           int var76 = 0;
                           var76++;
                           var72[0] = (byte)(((a & 15) << 4) + b[2]);
                           var76++;
                           var72[1] = (byte)M;
                           var76++;
                           var72[2] = f;
                           var76++;
                           var72[3] = (byte)L;

                           for (int var92 = 0; R != var92; var92++) {
                              int var95 = var92 * 3;
                              var72[var76++] = (byte)(u[var95] >> 8);
                              var72[var76++] = (byte)u[var95];
                           }

                           if (a == 512) {
                              var76 = b(var72, var76);
                              E = var61;
                           } else if (a == 2048) {
                              int var101 = var76;
                              byte[] var97 = var72;

                              for (int var83 = 0; P != var83; var83++) {
                                 var97[var101++] = (byte)(v[var83] >> 8);
                                 var97[var101++] = (byte)v[var83];
                              }

                              if (g) {
                                 var97[var101++] = 15;
                              } else {
                                 var97[var101++] = 0;
                              }

                              var76 = b(var97, var101);
                              F = var61;
                           } else {
                              int var104 = var76;
                              byte[] var98 = var72;
                              int var111;
                              if ((f & 1) != 0) {
                                 if ((f & 3) == 3) {
                                    for (int var86 = 0; var86 < o.length; var86++) {
                                       var98[var104++] = o[var86];
                                    }
                                 }

                                 var111 = b(var98, var104);
                              } else {
                                 if ((f & 32) != 0) {
                                    for (int var84 = 0; var84 < m.length; var84++) {
                                       var98[var104++] = m[var84];
                                    }
                                 }

                                 for (int var85 = 0; R != var85; var85++) {
                                    int var109 = var85 * 3;
                                    var98[var104++] = (byte)b[var109];
                                    var98[var104++] = (byte)b[var109 + 1];
                                    var98[var104++] = (byte)b[var109 + 2];
                                 }

                                 var111 = var104;
                              }

                              var76 = var111;
                              if (a == 1024) {
                                 D = var61;
                              } else {
                                 G = var61;
                              }
                           }

                           var72[var76++] = (byte)var53;

                           for (int var93 = 0; var53 != var93; var93++) {
                              var72[var76++] = (byte)(w[var93] >> 24);
                              var72[var76++] = (byte)(w[var93] >> 16);
                              var72[var76++] = (byte)(w[var93] >> 8);
                              var72[var76++] = (byte)w[var93];
                           }

                           d |= var69;
                           a(var39, var72, var61);
                           f();
                           if ((a & 5120) != 0 && (f & 1) == 0) {
                              f = var47;
                           }

                           if (a != 2048 || M < N) {
                              M = var28;
                           }
                        }

                        int var54 = C;
                        String var63 = "";
                        if (f) {
                           boolean var70;
                           if ((a & 2560) != 0) {
                              var70 = m[0] == L;
                           } else {
                              var70 = b[L * 3] == N - O;
                           }

                           if (var70) {
                              if ((C & 1) == 0 && b[2] == 2) {
                                 C |= 1;
                                 b[3] = 4;
                                 var63 = var63 + a[17] + '|';
                              }

                              au = 90;
                           }
                        } else if (a == 2048 && h) {
                           if (!g) {
                              au = 90;
                           } else {
                              au = 419;
                           }

                           q(aa);
                           aa = 53;
                        }

                        if (C != var54) {
                           d = a[15] + '|' + var63;
                        }
                     }
                  }

                  if (a == 4) {
                     b = var19 == 72;
                  } else if (!a) {
                     int var55 = C;
                     String var64 = "";
                     if ((C & 2) == 0 && g.c[j] > g.c[k]) {
                        C |= 2;
                        var64 = var64 + a[16] + '|';
                        b(91, false);
                        b(95, false);
                     }

                     if (C != var55) {
                        if (d == null) {
                           if (a == 0L) {
                              q(aa);
                              aa = 57;
                           }

                           q(aa);
                           aa = 54;
                           au = 90;
                           d = a[15] + '|';
                        }

                        d = d + var64;
                     }
                  }

                  a(false);
                  break;
               case 53:
                  I = null;
                  d = null;
                  a();
                  break;
               case 54:
                  d = null;
                  a();
                  break;
               case 55:
                  if (c[X] != 76) {
                     break;
                  }

                  ck();
                  byte var18;
                  if (g) {
                     var18 = 14;
                  } else {
                     var18 = 0;
                  }

                  byte var2 = m[var18];
                  byte var3 = m[var18 + 1];
                  if (h) {
                     g = !g;
                  }

                  a("/o");
                  a((int)0, 23180);
                  c();
                  int var4 = 0;

                  for (int var5 = 0; var5 < P; var5++) {
                     int var6 = u[var4];
                     if (h ^ (var2 == var5 || var3 == var5)) {
                        int var7 = v[var5];
                        u[var4++] = var7;
                        u[var4++] = a[var7] & 255;
                        u[var4++] = (a[var7 + 113] & 255) << 16 | (a[var7 + 113 + 1] & 255) << 8 | a[var7 + 113 + 2] & 255;
                        g[var5] = a(var7);
                        v[var5] = var6;
                     } else {
                        var4 += 3;
                     }

                     m[var5] = (byte)var5;
                  }

                  b();
                  M = 0;
                  b = new short[112];
                  h = false;
                  w = null;
                  break;
               case 61:
                  if (ab != b[4]) {
                     a = a((char)(49 + b[4]), 463);
                     f();
                  }
                  break;
               case 62:
                  if (aq == 1) {
                     if (a == 64 && g.f) {
                        g.e(11);
                        g.f = false;
                     } else if (a == 128) {
                        q = K;
                     } else if (a == 8) {
                        g.a(false, true);
                     } else if (a == 32) {
                        g.b[az] = b[10] == 0;
                        g.j();
                     }
                  } else if (c[X] == 65) {
                     g.d(false);
                  }
                  break;
               case 63:
                  if (b) {
                     q(70);
                  }

                  f(0);
                  f(1);
                  a.c();
                  break;
               case 66:
                  f = null;
                  break;
               case 69:
                  f = null;
                  break;
               case 70:
               case 71:
                  if (aa != 43 && aa != 71) {
                     if (aa == 63) {
                        r(1);
                     } else if (aa == 7) {
                        r(2);
                        h();
                     }
                     break;
                  }

                  r(0);
                  break;
               case 72:
                  f = null;
                  break;
               case 73:
                  if (g.v != -1) {
                     l();
                  }
                  break;
               case 74:
                  if (g.A < g.a - 1) {
                     l();
                  }
                  break;
               case 77:
                  if (c[X] == 74 || c[X] == 75) {
                     a = 0L;
                  }
                  break;
               case 78:
               case 79:
                  b();
                  B = null;
                  break;
               case 80:
                  if (aq == 0) {
                     a(true);
                     a = 0L;
                  }
                  break;
               case 81:
                  I = null;
                  a();
                  break;
               case 85:
                  if (aq == 1) {
                     r = null;
                     a();
                  }
                  break;
               case 86:
                  q = null;
                  break;
               case 87:
                  f = null;
                  break;
               case 89:
                  f = null;
                  break;
               case 90:
                  if (o == -1) {
                     a(false);
                  }
            }

            Z = i;
            switch (i = aa) {
               case 0:
                  a = e;
                  c = a[0];
                  m(80, 26);
                  o(0);
                  l(80, 2);
                  p(-1);
                  p = 38;
                  o = -1;
                  break;
               case 1:
                  a = 0L;
                  c = a[2];
                  p(-1);
                  X = 0;
                  o = -1;
                  break;
               case 2:
                  a = 0L;
                  c = a[1];
                  p(-1);
                  o = -1;
                  break;
               case 3:
                  a("/0");
                  o = Image.createImage("/Latifanz/B/01.png");
                  p = Image.createImage("/Latifanz/B/02.png");
                  b();
                  int var27 = a.getAppProperty("MIDlet-Version").hashCode();
                  byte[] var34;
                  int var44 = (((var34 = a("cnf"))[0] & 255) << 24) + ((var34[1] & 255) << 16) + ((var34[2] & 255) << 8) + (var34[3] & 255);
                  if (var27 != var44) {
                     d = (byte)(d & -17);
                     b("fgc");
                     b("fkc");
                     g(true);
                  } else {
                     c = var34[4];
                     b[4] = var34[5];
                     b[10] = var34[6] & 1;
                     b[8] = var34[6] >> 1 & 1;
                     b[2] = var34[6] >> 2 & 3;
                     b[0] = var34[6] >> 4 & 3;
                     a = var34[7];
                     e = var34[8];
                     C = var34[9] & 255;
                     d = var34[10];
                     D = ((var34[11] & 255) << 8) + (var34[12] & 255);
                     E = ((var34[13] & 255) << 8) + (var34[14] & 255);
                     F = ((var34[15] & 255) << 8) + (var34[16] & 255);
                     G = ((var34[17] & 255) << 8) + (var34[18] & 255);
                     c = (short)(((var34[19] & 255) << 8) + (var34[20] & 255));
                     if (!a) {
                        if ((C & 1) != 0) {
                           b[3] = 4;
                        }

                        if ((C & 2) != 0) {
                           b(91, false);
                           b(95, false);
                        }
                     }
                  }

                  a();
                  at = -1;
                  b = c + 1500L;
                  v = d[2];
                  if (559 - v > 320) {
                     c = true;
                  } else {
                     c = false;
                  }
                  break;
               case 4:
                  a.a(10);
                  break;
               case 5:
                  if (4 == a) {
                     a.c();
                  }

                  a = 0L;
                  if (d) {
                     if (a) {
                        c = a[6];
                     } else {
                        c = a[5];
                     }
                  } else if (a && b != 2) {
                     c = a[4];
                  } else {
                     c = a[3];
                  }

                  p(90);
                  a(28, (byte)8, 27);
                  o = -1;
                  zDsp.a();
                  b = false;
                  n();
                  break;
               case 6:
                  K();
                  break;
               case 7:
                  M();
               case 8:
               case 10:
               case 11:
               case 12:
               case 15:
               case 40:
               case 56:
               case 64:
               default:
                  break;
               case 9:
                  c = a[8];
                  p(90);
                  p = -1;
                  o = 4;
                  break;
               case 13:
                  at();
                  break;
               case 14:
                  av();
                  break;
               case 16:
                  aB();
                  break;
               case 17:
               case 18:
               case 19:
                  ax();
                  break;
               case 20:
               case 21:
                  aD();
                  break;
               case 22:
                  az();
                  break;
               case 23:
                  aF();
                  break;
               case 24:
               case 25:
                  aH();
                  break;
               case 26:
               case 51:
                  aJ();
                  break;
               case 27:
                  O();
                  break;
               case 28:
                  W();
                  break;
               case 29:
                  Y();
                  break;
               case 30:
                  at = 27;
                  break;
               case 31:
                  al();
                  break;
               case 32:
                  an();
                  break;
               case 33:
               case 34:
                  aa();
                  break;
               case 35:
                  ac();
                  break;
               case 36:
                  ae();
                  break;
               case 37:
                  ag();
                  break;
               case 38:
                  ai();
                  break;
               case 39:
                  ap();
                  break;
               case 41:
                  aL();
                  break;
               case 42:
                  aN();
                  break;
               case 43:
                  aP();
                  break;
               case 44:
                  aR();
                  break;
               case 45:
                  aT();
                  break;
               case 46:
                  aV();
                  break;
               case 47:
                  aX();
                  break;
               case 48:
                  aZ();
                  break;
               case 49:
                  bb();
                  break;
               case 50:
                  bd();
                  break;
               case 52:
                  bf();
                  break;
               case 53:
                  bh();
                  break;
               case 54:
                  bj();
                  break;
               case 55:
                  bl();
                  break;
               case 57:
                  at = 27;
                  j();
                  break;
               case 58:
                  bo();
                  break;
               case 59:
                  bs();
                  break;
               case 60:
                  bu();
                  break;
               case 61:
                  bw();
                  break;
               case 62:
                  cc();
                  break;
               case 63:
                  ce();
                  break;
               case 65:
                  zDsp.a();
                  f();
                  break;
               case 66:
                  ch();
                  break;
               case 67:
                  c = a[49];
                  p(90);
                  o = 4;
                  break;
               case 68:
                  R();
                  break;
               case 69:
                  f = zDsp.sess() == null ? null : zDsp.names();
                  p = -1;
                  if (f != null && f.length != 0) {
                     o = 0;
                     (c = a[50])[1] = (short)f.length;
                     p(90);
                     break;
                  }

                  o = 4;
                  break;
               case 70:
               case 71:
                  g.a = true;
                  ab = q;
                  byte[] var26;
                  (var26 = new byte[5])[0] = (byte)zDsp.a();
                  var26[1] = (byte)ab;
                  var26[2] = (byte)(ab >> 8);
                  var26[3] = (byte)(ab >> 16);
                  var26[4] = (byte)(ab >> 24);
                  if (zDsp.a(var26)) {
                     zDsp.a();
                     b = false;
                  }
                  break;
               case 72:
                  by();
                  break;
               case 73:
                  bA();
                  break;
               case 74:
                  bC();
                  break;
               case 75:
                  bE();
                  break;
               case 76:
                  bG();
                  break;
               case 77:
                  bI();
                  break;
               case 78:
               case 79:
                  bK();
                  break;
               case 80:
                  bM();
                  break;
               case 81:
                  bq();
                  break;
               case 82:
                  av = b(a[111]) + 10;
                  p = 319;
                  o = 4;
                  break;
               case 83:
                  bO();
                  break;
               case 84:
                  bQ();
                  break;
               case 85:
                  bS();
                  break;
               case 86:
                  bU();
                  break;
               case 87:
                  bW();
                  break;
               case 88:
                  ar();
                  break;
               case 89:
                  bY();
                  break;
               case 90:
                  ca();
            }

            aq = -1;
         }

         switch (i) {
            case 0:
               F();
               break;
            case 1:
               H();
               break;
            case 2:
               G();
               break;
            case 3:
               E();
               break;
            case 4:
               I();
               break;
            case 5:
               J();
               break;
            case 6:
               L();
               break;
            case 7:
               N();
            case 8:
            case 10:
            case 11:
            case 12:
            case 15:
            case 40:
            case 56:
            default:
               break;
            case 9:
               V();
               break;
            case 13:
               au();
               break;
            case 14:
               aw();
               break;
            case 16:
               aC();
               break;
            case 17:
            case 18:
            case 19:
               ay();
               break;
            case 20:
            case 21:
               aE();
               break;
            case 22:
               aA();
               break;
            case 23:
               aG();
               break;
            case 24:
            case 25:
               aI();
               break;
            case 26:
            case 51:
               aK();
               break;
            case 27:
               P();
               break;
            case 28:
               X();
               break;
            case 29:
               Z();
               break;
            case 30:
               ak();
               break;
            case 31:
               am();
               break;
            case 32:
               ao();
               break;
            case 33:
            case 34:
               ab();
               break;
            case 35:
               ad();
               break;
            case 36:
               af();
               break;
            case 37:
               ah();
               break;
            case 38:
               aj();
               break;
            case 39:
               aq();
               break;
            case 41:
               aM();
               break;
            case 42:
               aO();
               break;
            case 43:
               aQ();
               break;
            case 44:
               aS();
               break;
            case 45:
               aU();
               break;
            case 46:
               aW();
               break;
            case 47:
               aY();
               break;
            case 48:
               ba();
               break;
            case 49:
               bc();
               break;
            case 50:
               be();
               break;
            case 52:
               bg();
               break;
            case 53:
               bi();
               break;
            case 54:
               bk();
               break;
            case 55:
               bm();
               break;
            case 57:
               bn();
               break;
            case 58:
               bp();
               break;
            case 59:
               bt();
               break;
            case 60:
               bv();
               break;
            case 61:
               bx();
               break;
            case 62:
               cd();
               break;
            case 63:
               cf();
               break;
            case 64:
               cg();
               break;
            case 65:
               a.notifyDestroyed();
               break;
            case 66:
               ci();
               break;
            case 67:
               Q();
               break;
            case 68:
               S();
               break;
            case 69:
               T();
               break;
            case 70:
            case 71:
               U();
               break;
            case 72:
               bz();
               break;
            case 73:
               bB();
               break;
            case 74:
               bD();
               break;
            case 75:
               bF();
               break;
            case 76:
               bH();
               break;
            case 77:
               bJ();
               break;
            case 78:
            case 79:
               bL();
               break;
            case 80:
               bN();
               break;
            case 81:
               br();
               break;
            case 82:
               cj();
               break;
            case 83:
               bP();
               break;
            case 84:
               bR();
               break;
            case 85:
               bT();
               break;
            case 86:
               bV();
               break;
            case 87:
               bX();
               break;
            case 88:
               as();
               break;
            case 89:
               bZ();
               break;
            case 90:
               cb();
         }

         j(false);
      }

      a.a.callSerially(this);
      zOnlineEditor.drawEditors(a, a.a);
   }

   public final void hideNotify() {
      a.c();
      if (i == 63) {
         g.a = true;
         zDsp.a();
         b = false;
      }
   }

   public final void showNotify() {
      a.b();
      A = 0;
      this.repaint();
      this.serviceRepaints();
   }

   private static final void r(int var0) {
      byte[] var1;
      byte[] var2;
      if (var0 == 0) {
         (var1 = new byte[6])[4] = (byte)z[j];
         var1[5] = (byte)y[j];
         var2 = var1;
      } else if (var0 == 1) {
         (var1 = new byte[5])[4] = (byte)b[10];
         var2 = var1;
      } else if (zDsp.a() == 8) {
         var1 = new byte[4];
         var2 = new byte[10];
      } else {
         (var1 = new byte[10])[4] = (byte)A[0];
         var1[5] = (byte)A[1];
         var1[6] = (byte)b[0];
         var1[7] = (byte)b[12];
         var1[8] = (byte)b[14];
         var1[9] = (byte)b[16];
         var2 = new byte[4];
      }

      var1[0] = (byte)q;
      var1[1] = (byte)(q >> 8);
      var1[2] = (byte)(q >> 16);
      var1[3] = (byte)(q >> 24);
      if (!zDsp.a(var1) && !zDsp.b(var2)) {
         i.a((long)(q = i.a(q, var2[0] & 255 | (var2[1] & 255) << 8 | (var2[2] & 255) << 16 | (var2[3] & 255) << 24)));
         if (var0 == 0) {
            z[k] = var2[4] & 255;
            y[k] = var2[5] & 255;
            h(j, y[j]);
            g(z[k]);
            h(k, y[k]);
            x = null;
         } else if (var0 == 1) {
            g.b[aA] = var2[4] == 0;
            c(0);
            c(1);
         } else {
            if (zDsp.a() == 8) {
               A[0] = var2[4] & 255;
               A[1] = var2[5] & 255;
               b[0] = var2[6] & 255;
               b[12] = var2[7] & 255;
               b[14] = var2[8] & 255;
               b[16] = var2[9] & 255;
            }
         }
      } else {
         zDsp.a();
         b = false;
      }
   }

   private static final void cl() {
      int var0 = q;
      int var1 = q;

      for (int var2 = 0; var2 < 8; var2++) {
         var0 = (var0 & 7) + 1;
         var1 += 32;
         int var3 = var0 * n[0] >> 3;
         int var4 = var0 * n[1] >> 3;
         int var5 = var0 * n[2] >> 3;
         int var6 = 118 + (20 * i.c(var1) >> 8);
         int var7 = 158 + (20 * i.b(var1) >> 8);
         a.setColor(var3, var4, var5);
         a.fillRect(var6, var7, 4, 4);
      }
   }

   public static final void g() {
      if (!b) {
         c[0 + aA] = 0;
      } else if (zDsp.b(s)) {
         c[0 + aA] = 0;
         zDsp.a();
         b = false;
      } else {
         c[0 + aA] = s[0] & 255 | (s[1] & 255) << 8 | (s[2] & 255) << 16;
      }

      d(aA);
   }

   private static final void j(boolean var0) {
      if (var0) {
         e(aA);
      } else {
         e(az);
      }
   }

   static {
      w = (a = new int[]{13421772, 15658734, 15658734, 7829367, 7829367, 11184810}).length;
      x = 1 + w + 1;
      y = 166 + x + 12;
      zzInitTbl(
         new short[]{
            173,
            -1,
            384,
            366,
            -1,
            96,
            154,
            -1,
            120,
            155,
            -1,
            2488,
            66,
            -1,
            144,
            160,
            -1,
            5176,
            161,
            -1,
            6808,
            326,
            -1,
            224,
            182,
            -1,
            256,
            175,
            -1,
            400,
            1,
            -1,
            368,
            133,
            -1,
            416,
            263,
            -1,
            2,
            264,
            -1,
            0,
            152,
            288,
            1,
            113,
            114,
            33,
            92,
            93,
            161,
            453,
            454,
            193,
            136,
            263,
            225,
            370,
            371,
            257,
            385,
            387,
            289,
            330,
            -1,
            112,
            57,
            -1,
            720,
            56,
            -1,
            736,
            283,
            -1,
            80,
            157,
            -1,
            18872,
            156,
            -1,
            20920,
            158,
            -1,
            22968,
            159,
            -1,
            25016,
            317,
            -1,
            432,
            280,
            -1,
            0,
            313,
            -1,
            684,
            265,
            -1,
            2716,
            266,
            -1,
            12972,
            267,
            -1,
            15020,
            268,
            -1,
            17068,
            269,
            -1,
            19116,
            64,
            -1,
            2716,
            313,
            -1,
            528,
            64,
            -1,
            544,
            104,
            -1,
            4780,
            103,
            -1,
            6828,
            449,
            -1,
            8860,
            450,
            -1,
            10908,
            98,
            -1,
            12972,
            99,
            -1,
            15020,
            100,
            -1,
            17068,
            101,
            -1,
            19116,
            320,
            -1,
            624,
            357,
            -1,
            512,
            163,
            -1,
            12952,
            164,
            -1,
            17048,
            325,
            -1,
            353,
            238,
            261,
            321,
            250,
            261,
            129,
            254,
            -1,
            976,
            282,
            -1,
            928,
            132,
            -1,
            944,
            153,
            -1,
            272,
            92,
            -1,
            304,
            251,
            -1,
            288,
            154,
            -1,
            320,
            203,
            -1,
            352,
            247,
            -1,
            336,
            352,
            -1,
            2,
            348,
            -1,
            1024,
            137,
            -1,
            752,
            368,
            -1,
            2,
            283,
            -1,
            816,
            50,
            -1,
            1280,
            284,
            -1,
            784,
            178,
            -1,
            800,
            331,
            -1,
            112,
            340,
            -1,
            704,
            419,
            -1,
            208,
            386,
            -1,
            656,
            321,
            -1,
            592,
            272,
            -1,
            592,
            286,
            -1,
            832,
            -1,
            -1,
            0,
            255,
            -1,
            8198,
            93,
            -1,
            20500,
            94,
            -1,
            20500,
            262,
            -1,
            12356,
            261,
            -1,
            12356,
            369,
            261,
            97,
            308,
            -1,
            1088,
            309,
            -1,
            1088,
            310,
            -1,
            1088,
            -1,
            -1,
            0,
            19,
            -1,
            1152,
            165,
            -1,
            -17768,
            359,
            -1,
            1168,
            151,
            -1,
            1296,
            39,
            -1,
            1248,
            21,
            -1,
            -31504,
            168,
            -1,
            0,
            166,
            -1,
            27960,
            342,
            -1,
            1344,
            166,
            -1,
            1344,
            320,
            -1,
            1392,
            120,
            -1,
            385,
            130,
            -1,
            417,
            122,
            -1,
            449,
            127,
            -1,
            481,
            129,
            -1,
            513,
            123,
            -1,
            545,
            125,
            -1,
            1376,
            128,
            -1,
            0,
            168,
            -1,
            2,
            -1,
            -1,
            -32768,
            -1,
            -1,
            688,
            166,
            -1,
            1328,
            394,
            -1,
            1408,
            162,
            -1,
            10456,
            167,
            -1,
            9624,
            -1,
            -1,
            1440
         }
      );
      zzInitMenu(
         new short[][]{
            {-1, (short)b[5], 80},
            {81, 82},
            {84, 83},
            {1, 28, 5, 113, 56, 7, 8, 11},
            {0, 1, 28, 5, 113, 56, 7, 8, 11},
            {1, 28, 9, 5, 113, 56, 7, 8, 11},
            {0, 1, 28, 9, 5, 113, 56, 7, 8, 11},
            {2, 3, 4, 115, 97, 90},
            {26, 25, 27},
            {14, 15, 16, 17, 18, 19},
            {14, 15, 16, 20},
            {21, 22, 23, 24},
            {15, 16, 52, 53},
            {16},
            {15, 16},
            {14, 17, 18, 19},
            {14, 15, 85, 54, 16, 55, 57},
            {12, 13},
            {64, 65, 66, 92, 7, 8, 68, 11},
            {64, 7, 68, 11},
            {64, 67, 7, 68, 11},
            {64, 7, 68, 11},
            {64, 65, 96, 92, 7, 8, 69, 68, 11},
            {64, 65, 66, 7, 8, 69, 68, 11},
            {64, 65, 7, 8, 68, 11},
            {85, 54, 16},
            {52, 53, 85, 54, 16},
            {85, 16},
            {22, 23},
            {64, 66, 70, 71, 68, 11},
            {0, 64, 66, 70, 71, 68, 11},
            {64, 70, 71, 68, 11},
            {0, 64, 70, 71, 68, 11},
            {72, 70, 71, 24},
            {73, 75, 70, 71, 24},
            {73, 75, 24},
            {29, 30},
            {38, 39},
            {31, 39},
            {31, 37},
            {42, 43},
            {40, 41},
            {44, 45, 46, 47},
            {32, 33, 34, 35, 36},
            {48, 49},
            {77, 49, 24},
            {76, 77, 49, 24},
            {50, 51, 91},
            {74, 75, 94, 24},
            {86, 87, 88},
            {-1, 0, 89},
            {58, 59, 60, 10},
            {58, 59, 60},
            {-1, (short)(j.length >> 1), 61},
            {-1, 18, 62},
            {-1, (short)(i.length >> 1), 63},
            {93, 94, 95},
            {-1, 4, 98},
            {99, 100},
            {101, 102, 103, 104, 105, 106, 108, 107, 109},
            {-1, 8, 110},
            {73, 112, 70, 71, 24},
            {112, 70, 71, 24},
            {6, 114},
            {-1, 5, 110}
         }
      );
   }

   static int zzSel() {
      return c[X];
   }

   static void zzInitTbl(short[] var0) {
      a = zzSprintTable(zDsp.ext(var0));
   }

   static void zzInitMenu(short[][] var0) {
      a = zzSprintMenu(zDsp.extMenu(var0));
   }

   public static int zzSprintLocal() {
      return b[36];
   }

   public static int zzSprintMask() {
      return zDsp.sprintMode() * 131072;
   }

   public static int zzGoalkeeperMask() {
      return (1 - zDsp.sprintMode()) * 131072;
   }

   public static short[] zzSprintTable(short[] var0) {
      short[] var1 = new short[var0.length + 6];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      var1[var0.length] = (short)461;
      var1[var0.length + 1] = (short)261;
      var1[var0.length + 2] = (short)577;
      var1[var0.length + 3] = (short)462;
      var1[var0.length + 4] = (short)-1;
      var1[var0.length + 5] = (short)1088;
      return zCamera.table(var1);
   }

   public static short[][] zzSprintMenu(short[][] var0) {
      var0[16] = new short[]{(short)14, (short)15, (short)85, (short)120, (short)54, (short)16, (short)55, (short)57};
      var0[25] = new short[]{(short)85, (short)120, (short)54, (short)16};
      var0[26] = new short[]{(short)52, (short)53, (short)85, (short)120, (short)54, (short)16};
      var0[27] = new short[]{(short)85, (short)120, (short)16};
      return zCamera.menus(var0);
   }

   public static void zzSprintLoad() {
      b[36] = zSprint.load();
      zCamera.load();
   }

   public static int zzCameraMode() {
      return b[38];
   }

   public static void zzCameraSetMode(int var0) {
      b[38] = var0;
   }

   public static Graphics zzCameraGraphics() {
      return a;
   }

   public static void zzCameraSetGraphics(Graphics var0) {
      a = var0;
   }

   public static int zzPlayerMode() {
      return PlayerMenuOrder.fromMenu(b[40]);
   }

   public static void zzPlayerSetMode(int var0) {
      b[40] = PlayerMenuOrder.toMenu(var0);
   }

   public static int zzPlayerSize() {
      return b[42];
   }

   public static void zzPlayerSetSize(int var0) {
      b[42] = var0;
   }

   public static int zzFontStyle() {
      return b[44];
   }

   public static void zzFontSetStyle(int var0) {
      b[44] = var0;
   }

   public static boolean zzLanEditable() {
      return i == 67 && aa == 67 && c != null && X >= 0 && X < c.length && zzSel() >= 117 && zzSel() <= 119;
   }

   public static Display zzLanDisplay() {
      return a.a;
   }

   public static void zzLanReset() {
      A = 0;
   }

   public static int[] zzLanKeys() {
      return c;
   }

   public static void zzLanHint() {
      a("USE * TO EDIT", 120, 276, 3);
   }

   public static boolean zzOnlineEditable() {
      return i == 67 && aa == 67 && c != null && X >= 0 && X < c.length && zzSel() >= 121 && zzSel() <= 121;
   }

   static int zzHudP1Index() {
      return j;
   }

   static int zzHudP2Index() {
      return k;
   }
}
