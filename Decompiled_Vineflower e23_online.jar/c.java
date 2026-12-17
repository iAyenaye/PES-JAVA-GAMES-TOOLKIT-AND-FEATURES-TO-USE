import javax.microedition.lcdui.Image;

public final class c {
   private static int P = i.e(4096);
   private static int Q = i.e(4194304);
   private static final int R = i.c(80);
   private static final int S = i.c(32);
   private static final int T;
   private static final int U = ((T = i.c(32)) - R << 8) / 142;
   private static final int V = i.c(32);
   private static final int W = i.b(32);
   private static final int X = i.c(36);
   public int a;
   public int b;
   public int c;
   public int d;
   public final int e;
   public byte[] a = new byte[6];
   public int f;
   public int g;
   public byte a;
   public byte b;
   public c a;
   public String a;
   public static int h;
   public static int i;
   public int j;
   public int k;
   public int l;
   public int m;
   public int n;
   public int o;
   public int p;
   public int q;
   public int r;
   public int s;
   private static int Y;
   private int Z;
   private int aa;
   public int t;
   private static int ab;
   public c b;
   public byte c;
   public boolean a;
   public int u;
   public static final int[] a = new int[2];
   public static byte[] b;
   private static final byte[][] a = new byte[2][];
   private static final int[][] b = new int[2][];
   public static final int[][] a = new int[2][4];
   public int v;
   public int w;
   private int ac;
   private int ad;
   private boolean c;
   private boolean d;
   private boolean e;
   private static int ae;
   private static boolean f;
   public static int x;
   public static int y;
   public static int z;
   public static int A;
   public int B;
   public static final int[] b = new int[12];
   private static int af;
   private static c d;
   private static boolean g;
   private static int ag;
   private static int ah;
   private static int ai;
   private static int aj;
   private static int ak;
   private static int al;
   public int C;
   public int D;
   public int E;
   private static c e;
   private static c f;
   private static int[] d = new int[2];
   public byte d;
   public int F;
   public boolean b;
   public d a;
   private int am = 2;
   private static byte[] c;
   private static byte[] d;
   private static short[] a;
   private static short[] b;
   public int G = -1;
   public int H = -1;
   public int I = -1;
   private int an = -1;
   private int ao;
   public int J;
   private static final int[] e = new int[]{1024, 0, -512, 512, 0, -1024, -512, 512};
   public static c c;
   public int K;
   public static int L;
   public static int M;
   public static int N;
   public static final int[] c = new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 10};
   private static final int[][] c = new int[][]{
      {16700, 16500, 17400, 16500, 16500, 15000, 17200, 15000, 15800, 11500, 16500, 11500, 14200, 9000, 14700, 8500},
      {-650, 16500, 650, 16500, -650, 15250, 650, 15250, -650, 8022, 650, 8022}
   };
   private static int ap;
   private static int aq;
   public int O;
   private static short[][][] a;
   private int ar;
   private int as;
   private int at;
   private static int[] f = new int[2];
   private c g;
   private int au;
   private int av;
   private int aw;
   private int ax;
   private static int ay;
   private int az;
   private int aA;
   private boolean h;
   private boolean i;
   private int aB;
   private int aC;
   private int aD;
   private int aE;
   private int aF;
   private int aG;
   private int aH;
   private int aI;
   private static final int[][] d = new int[2][4];
   private static int aJ;
   private static final int[] g = new int[2];
   private static int aK;
   private static int aL;

   public c(int var1) {
      this.e = var1;
      this.F = 65536;
   }

   public final void a(int var1) {
      if (var1 < 11) {
         this.c = var1;
      } else {
         this.c = var1 - 11;
      }

      if (this.c == 0) {
         this.j |= 1;
      }

      this.f();
      this.k = 14592;
      this.l = 10200;
      this.s = -1;
      this.o = 0;
      this.p = 0;
      this.aw = 2;
   }

   public static final void a() {
      d = null;
      e = null;
      f = null;
      c = null;
      c = null;
      a = null;
      d = null;
      b = null;
      a[0] = null;
      a[1] = null;
      b[0] = null;
      b[1] = null;
      b = null;
      a = null;
   }

   public final void b() {
      if (this.a) {
         if (this.H == -1) {
            int var7 = ~(1 << this.c + this.b);
            aJ &= var7;
            aK &= var7;
            aL &= var7;
            return;
         }

         this.a(-1, true);
      }

      c var1;
      this.l();
      var1 = this;
      label1126:
      if (this.I != var1.H) {
         switch (var1.H) {
            case 0:
               Object var41 = null;
               var1.aw = 2;
            case 1:
            case 9:
            case 14:
            case 15:
            case 16:
            case 17:
            case 24:
            case 26:
            case 34:
            default:
               break;
            case 2:
               Object var40 = null;
               var1.aw = 2;
               break;
            case 3:
               Object var39 = null;
               boolean var97 = false;
               var1.at = 0;
               break;
            case 4:
               Object var38 = null;
               boolean var3 = false;
               var1.at = 0;
               break;
            case 5:
               c var36 = var1;
               c(var1.a);
               var36.aw = 2;
               byte var37 = 0;
               var36.at = var37;
               break;
            case 6:
               g.c = null;
               break;
            case 7:
               Object var34 = null;
               var34 = 0;
               var1.at = (int)var34;
               break;
            case 8:
               Object var33 = null;
               var1.e(0);
               break;
            case 10:
               Object var32 = null;
               var1.G();
               break;
            case 11:
               Object var31 = null;
               var1.e(0);
               break;
            case 12:
               Object var30 = null;
               var1.e(0);
               break;
            case 13:
               Object var29 = null;
               var1.h();
               break;
            case 18:
               Object var28 = null;
               var1.h();
               break;
            case 19:
               c var27 = var1;
               ap = -1;
               var27.e(0);
               break;
            case 20:
               Object var26 = null;
               var1.e(0);
               break;
            case 21:
               Object var25 = null;
               var1.e(0);
               break;
            case 22:
               Object var24 = null;
               var1.e(0);
               break;
            case 23:
               Object var23 = null;
               var1.e(0);
               break;
            case 25:
               c var22 = var1;
               var1.h();
               var22.e(0);
               break;
            case 27:
               g.c = null;
               break;
            case 28:
               Object var21 = null;
               var1.e(0);
               break;
            case 29:
               Object var20 = null;
               var1.e(0);
               break;
            case 30:
               Object var19 = null;
               var1.e(0);
               break;
            case 31:
               Object var18 = null;
               var1.e(0);
               break;
            case 32:
               c var17 = var1;
               var1.h();
               var17.e(0);
               break;
            case 33:
               Object var16 = null;
               var1.h();
               break;
            case 35:
               var1.G();
               break;
            case 36:
               Object var15 = null;
               var1.e(0);
               break;
            case 37:
               c var2 = var1;
               var1.h();
               var2.e(0);
               break;
            case 38:
               var1.L();
         }

         var1.G = var1.H;
         var1.H = var1.I;
         c var42;
         switch (var1.H) {
            case 0:
               Object var76 = null;
               var1.l(1);
               break label1126;
            case 1:
               var42 = var1;
               var1.l(1);
               var42.m(0);
               c(var42.a);
               if (f != null && f.a == var42.a) {
                  f = null;
               }

               if (e != null && e.a == var42.a) {
                  e = null;
               }
               break label1126;
            case 2:
               Object var74 = null;
               var1.l(1);
               break label1126;
            case 3:
               var42 = var1;
               var1.p();
               var42.l(1);
               var42.m(33);
               var42.a(var42.k, var42.l, true, true);
               var42.ao = 0;
               break label1126;
            case 4:
               var42 = var1;
               var1.r();
               var42.ao = 0;
               break label1126;
            case 5:
               var42 = var1;
               var1.s();
               var42.ao = 0;
               break label1126;
            case 6:
               var42 = var1;
               var1.l(1);
               g.c = var42;
               break label1126;
            case 7:
               var42 = var1;
               var1.e(-1);
               var42.o = 0;
               var42.p = 0;
               c(var42.a);
               break label1126;
            case 8:
               var42 = var1;
               var1.e(96);
               var42.o = 0;
               var42.p = 0;
               var42.l(1);
               var42.m(33);
               var42.a(var42.k, var42.l, true, true);
               aq = var42.r;
               break label1126;
            case 9:
               var42 = var1;
               var1.q();
               var42.l(1);
               var42.m(33);
               var42.a(var42.k, var42.l, true, true);
               break label1126;
            case 10:
               var42 = var1;
               if (var1.G != 35) {
                  var42.I = 35;
                  var42.H = var42.I;
                  var42.E();
               } else {
                  c(var42.a);
                  var42.e(-2);
                  var42.m(33);
               }
               break label1126;
            case 11:
               var42 = var1;
               var1.e(-1);
               var42.l(1);
               var42.m(33);
               var42.o = 0;
               var42.p = 0;
               ae = 0;
               var42.ao = 36;
               f = false;
               break label1126;
            case 12:
               var42 = var1;
               var1.e(-1);
               var42.b = false;
               var42.J = 0;
               var42.k = var42.c + var42.b - 11 << 8;
               var42.l = 8704;
               break label1126;
            case 13:
               var42 = var1;
               var1.l(1);
               var42.m(83);
               var42.ao = -g.d[var42.a][10];
               if (32 == b.a && 7 <= g.m) {
                  g.m();
               }
               break label1126;
            case 14:
               var42 = var1;
               var1.l(1);
               var42.h();
               var42.ao = g.d[var42.a][8];
               if (f != null && f.a == var42.a) {
                  f = null;
               }

               if (e != null && e.a == var42.a) {
                  e = null;
               }
               break label1126;
            case 15:
               Object var61 = null;
               var1.l(1);
            case 16:
            default:
               break label1126;
            case 17:
               Object var60 = null;
               var1.l(1);
               break label1126;
            case 18:
               var42 = var1;
               var1.ao = 9;
               int var100 = 4 - (var42.a[3] >> 2);
               var42.ao -= 9 >> var100;
               var42.m(0);
               var42.l(1);
               var42.f(var42.k + i.c(var42.r), var42.l + i.b(var42.r));
               break label1126;
            case 19:
               var42 = var1;
               var1.l(1);
               var42.e(-1);
               var42.a(e.a, e.b, true, true);
               var42.m(83);
               break label1126;
            case 20:
               var42 = var1;
               var1.p();
               var42.l(0);
               var42.ao = 45;
               break label1126;
            case 21:
               var42 = var1;
               break;
            case 22:
               var42 = var1;
               var1.r();
               var42.ao = 45;
               break label1126;
            case 23:
               var42 = var1;
               var1.l(0);
               var42.e(16);
               var42.k = 0;
               if (var42.a == 0) {
                  var42.l = 960;
                  var42.r = -64;
               } else {
                  var42.l = -960;
                  var42.r = 64;
               }

               var42.l();
               var42.o = 0;
               var42.p = 0;
               var42.ao = 0;
               break label1126;
            case 24:
               var42 = var1;
               var1.e(0);
               var42.l(32);
               if (g.a == null) {
                  c var99 = var42;
                  var42.k = var42.v + i.c(0, 128) - 64;
                  var99.l = var99.w + i.c(0, 128) - 64;
                  var99.o = 0;
                  var99.p = 0;
                  int var131 = (var99.as | f[var99.a]) & ~var99.at;
                  boolean var116 = false;
                  if ((var131 & 32) != 0 && i.h(var99.k, var99.l) < g[var99.a]) {
                     if (var99.a == 0) {
                        var99.k = -g[var99.a];
                     } else {
                        var99.k = g[var99.a];
                     }
                  }

                  var99.l();
                  var99.r = i.e(var99.Z, var99.aa);
               }
               break label1126;
            case 25:
               var42 = var1;
               var1.s();
               var42.ao = 45;
               break label1126;
            case 26:
               var42 = var1;
               var1.l(1);
               var42.m(33);
               var42.e(0);
               var42.ao = 9;
               var42.a(0, 0, false, false);
               break label1126;
            case 27:
               var42 = var1;
               var1.l(1);
               var42.m(83);
               var42.e(0);
               var42.a(0, 0, false, false);
               g.c = var42;
               break label1126;
            case 28:
               var42 = var1;
               var1.e(-1);
               var42.o = 0;
               var42.p = 0;
               var42.ao = 45;
               break label1126;
            case 29:
               var42 = var1;
               var1.e(-1);
               var42.o = 0;
               var42.p = 0;
               var42.ao = 18;
               break label1126;
            case 30:
               var42 = var1;
               var1.l(1);
               var42.e(8);
               var42.m(83);
               var42.J = i.c(0, e.length) & -2;
               var42.ao = i.c(0, 18);
               break label1126;
            case 31:
               var42 = var1;
               var1.e(-1);
               var42.ao = 45;
               break label1126;
            case 32:
               var42 = var1;
               var1.l(1);
               var42.e(64);
               break label1126;
            case 33:
               var42 = var1;
               var1.l(1);
               var42.ao = 0;
               break label1126;
            case 34:
               var42 = var1;
               var1.q();
               var42.l(0);
               var42.ao = 45;
               break label1126;
            case 35:
               var1.E();
               break label1126;
            case 36:
               var42 = var1;
               var1.e(-1);
               var42.l(1);
               var42.m(33);
               var42.o = 0;
               var42.p = 0;
               ae = i.c(0, 5);
               var42.ao = 36;
               f = false;
               break label1126;
            case 37:
               var42 = var1;
               if (g.v == 16) {
                  if (var42.a == (g.d & 3)) {
                     int var4;
                     int var98;
                     if (c == var42) {
                        var98 = L;
                        var4 = M;
                        var42.l(1);
                        var42.e(66);
                     } else {
                        if (i.c(0, 2) == 0) {
                           var98 = L - 1280 + i.c(0, 1024);
                        } else {
                           var98 = L + 256 + i.c(0, 1280);
                        }

                        var4 = M - i.c(0, 2560);
                        var42.l(3);
                        var42.e(64);
                     }

                     var42.a(var98, var4, true, true);
                     var42.f(var98, var4 << 1);
                     var42.m(111);
                     break label1126;
                  }
               } else if (g.c != 4 && g.c != 5 && var42.a == 0 ^ (g.y & 4) != 0) {
                  var42.l(3);
                  var42.e(64);
                  if (c == var42) {
                     var42.a(L, M, true, true);
                  } else {
                     if ((N = -N) >= 0) {
                        N += 800;
                     }

                     var42.a(L + N, M, true, true);
                  }

                  var42.f(L, M << 1);
                  var42.m(111);
                  break label1126;
               }
         }

         var42.e(-1);
         var42.o = 0;
         var42.p = 0;
      }

      label1112:
      switch (var1.H) {
         case 0:
            c var96 = var1;
            if (g.c[var96.a] != var96) {
               if ((var96.j & 1) != 0) {
                  var96.a(32, true);
               } else if (g.i == var96.a) {
                  var96.a(16, true);
               } else {
                  var96.a(17, true);
               }
            } else {
               if (g.v != 3) {
                  if (g.i != var96.a) {
                     var96.a(1, true);
                     break;
                  }

                  if ((var96.B & 2) == 0) {
                     var96.a(2, true);
                     break;
                  }
               }

               if (32 == b.a) {
                  if (0 != b.f) {
                     break;
                  }

                  if (8 != g.m && 10 != g.m) {
                     if (9 == g.m) {
                        g.m();
                     }
                  } else if (1 == g.p) {
                     g.n();
                  } else {
                     g.m();
                  }
               }

               var96.i(-1);
               var96.n();
               var96.m();
               if (g.v == 3) {
                  b[2 + var96.a] = 1;
               } else if (!var96.b(var96.H)) {
                  int var115 = var96.aa;
                  if (b[2 + var96.a] == 512 && ag * i.c(var96.r) + ah * i.b(var96.r) < -(ak * T)) {
                     if (ah > 0) {
                        var115 -= 120;
                     } else {
                        var115 += 120;
                     }

                     if (var96.a == 0) {
                        var96.f(13440, 0);
                     } else {
                        var96.f(-13440, 0);
                     }

                     var96.B &= -5;
                  }

                  var96.a(var96.Z, var115, false, false);
               }
            }
            break;
         case 1:
            c var95 = var1;
            if (g.c[var95.a] != var95) {
               if ((var95.j & 1) != 0) {
                  var95.a(32, true);
               } else if (g.i == var95.a) {
                  var95.a(16, true);
               } else {
                  var95.a(17, true);
               }
            } else if (e.c >= 405) {
               var95.a(2, true);
            } else if ((g.b[var95.a] && (b.c[12 + var95.a] & 4112) != 0 || !g.b[var95.a] && (b.c[8 + var95.a] & 128) != 0) && var95.i(2)) {
               b[2 + var95.a] = 1;
            } else if ((var95.a == b.j || b.b) && !g.b[var95.a] && (b.c[8 + var95.a] & 262144) != 0) {
               g.b(9);
               c[] var114 = g.a(var95.a, 2, 0, true, true);
               c var127;
               if (var95 == var114[0]) {
                  var127 = var114[1];
               } else {
                  var127 = var114[0];
               }

               if (null != var127) {
                  g.b(var127);
                  g.a[var95.a] = true;
                  g.g[var95.a] = 9;
               }
            } else if ((b.c[0 + var95.a] & 4112) == 0) {
               if (!var95.e(0)) {
                  var95.n();
                  var95.m();
               }
            } else {
               if (g.b != null && g.b.a != var95.a && !g.b.a && (g.b.B & 2) != 0) {
                  if (var95.k(2)) {
                     break;
                  }

                  int var110 = g.b.k - var95.k;
                  int var125 = g.b.l - var95.l;
                  int var12 = g.b.o * g.b.o + g.b.p * g.b.p - 12321 >> 8;
                  int var129 = g.b.o * var110 + g.b.p * var125 >> 8;
                  var110 = var110 * var110 + var125 * var125 >> 8;
                  int var13;
                  if (var12 == 0) {
                     if (var129 != 0) {
                        var13 = -var110 / var129;
                     } else {
                        var13 = -1;
                     }
                  } else if ((var110 = var129 * var129 - (var12 * var110 << 2)) < 0) {
                     var13 = -1;
                  } else if (var110 == 0) {
                     var13 = -var129 / (var12 << 1);
                  } else if (var12 > 0) {
                     var13 = (-var129 + i.e(var110)) / (var12 << 1);
                  } else {
                     var13 = (-var129 - i.e(var110)) / (var12 << 1);
                  }

                  int var14;
                  if (var13 > 0) {
                     var110 = g.b.k + g.b.o * var13 - var95.k;
                     var14 = g.b.l + g.b.p * var13 - var95.l;
                  } else {
                     var110 = var95.Z;
                     var14 = var95.aa;
                  }

                  var125 = g.b.k - var95.k;
                  var129 = g.b.l - var95.l;
                  if (g.b.Z * var125 + g.b.aa * var129 > 0 && g.b.t != 0) {
                     int var6 = 51200 / g.b.t;
                     if (g.b.Z * var129 < g.b.aa * var125) {
                        var110 -= g.b.aa * var6 >> 8;
                        var14 += g.b.Z * var6 >> 8;
                     } else {
                        var110 += g.b.aa * var6 >> 8;
                        var14 -= g.b.Z * var6 >> 8;
                     }
                  }

                  var95.a(var110, var14, false, false);
                  if (i.h(var110, var14) < 1024) {
                     var95.m(g.h[0]);
                  } else {
                     var95.m(111);
                  }
               } else {
                  if (var95.e(0)) {
                     break;
                  }

                  if (g.d[var95.a] == var95) {
                     var95.a(g.g[var95.a][0], g.g[var95.a][1], true, false);
                  } else {
                     var95.a(var95.Z, var95.aa, false, false);
                  }

                  var95.m(111);
               }

               var95.j(-8);
            }
            break;
         case 2:
            c var94 = var1;
            if (g.c[var94.a] != var94) {
               if ((var94.j & 1) != 0) {
                  var94.a(32, true);
               } else if (g.i == var94.a) {
                  var94.a(16, true);
               } else {
                  var94.a(17, true);
               }
            } else if (g.v == 3) {
               var94.a(0, true);
            } else if (g.d[var94.a] != null && (g.d[var94.a].j & 1) != 0) {
               var94.a(1, true);
            } else if (!var94.c()) {
               if (g.g[1 - var94.a][5] == 1 && e.c < 405) {
                  var94.a(1, true);
               } else {
                  var94.i(-1);
                  if ((var94.B & 1) != 0 && (b[2 + var94.a] == 256 || b[2 + var94.a] == 512)) {
                     short var108;
                     if (var94.a == 0) {
                        var108 = 13440;
                     } else {
                        var108 = -13440;
                     }

                     int var11 = i.e(e.a - var94.k, e.b - var94.l);
                     int var128 = i.e(var108 - var94.k, 0 - var94.l);
                     var94.f(var94.k + i.c(var11) + i.c(var128), var94.l + i.b(var11) + i.b(var128));
                  } else {
                     var94.h();
                  }

                  if ((b[2 + var94.a] != 1 && b[2 + var94.a] != 2 && b[2 + var94.a] != 32 && b[2 + var94.a] != 256 || !var94.e(0)) && !var94.b(0)) {
                     var94.m(111);
                     if (b[2 + var94.a] == 1 && (b.c[0 + var94.a] & 126735) != 0) {
                        short var109 = 0;
                        short var124 = 0;
                        if ((b.c[0 + var94.a] & h) != 0) {
                           var109 = -256;
                        } else if ((b.c[0 + var94.a] & i) != 0) {
                           var109 = 256;
                        }

                        if ((b.c[0 + var94.a] & 1793) != 0) {
                           var124 = 256;
                        } else if ((b.c[0 + var94.a] & 114690) != 0) {
                           var124 = -256;
                        }

                        if (var94.Z > 0 ^ var109 < 0 || var94.aa > 0 ^ var124 < 0) {
                           var94.a(e.a, e.b, true, true);
                           break;
                        }
                     }

                     if (!var94.d()) {
                        if (g.d[var94.a] == var94) {
                           var94.a(g.g[var94.a][0], g.g[var94.a][1], true, true);
                        } else {
                           var94.a(e.a, e.b, true, true);
                        }
                     }
                  }
               }
            }
            break;
         case 3:
            c var93 = var1;
            label1019:
            if (g.x >= 3 && b.f == 0) {
               if ((b.c[0 + var93.a] & h) != 0) {
                  if (var93.l > 0) {
                     if (var93.k < 0 && aq < 192 || var93.k > 0 && aq < 224) {
                        aq += 4;
                     }
                  } else if (var93.k < 0 && aq > 64 || var93.k > 0 && aq > 32) {
                     aq -= 4;
                  }
               } else if ((b.c[0 + var93.a] & i) != 0) {
                  if (var93.l > 0) {
                     if (var93.k < 0 && aq > 160 || var93.k > 0 && aq > 192) {
                        aq -= 4;
                     }
                  } else if (var93.k < 0 && aq < 96 || var93.k > 0 && aq < 64) {
                     aq += 4;
                  }
               }

               var93.a(e.a - (512 * i.c(aq) >> 8), e.b - (512 * i.b(aq) >> 8), true, true);
               if (aK == 0) {
                  var93.ao = 13;
               } else {
                  if (var93.ao == 0) {
                     break label1019;
                  }

                  var93.ao--;
               }

               var93.i(68);
               if (b[2 + var93.a] == 4) {
                  var93.k(0);
               } else if (b[2 + var93.a] == 64) {
                  var93.k(3);
               }
            }
            break;
         case 4:
            c var92 = var1;
            label970:
            if (0 == b.f) {
               if (aJ == 0 && aK == 0 && aL == 0) {
                  var92.ao = 13;
               } else {
                  if (var92.ao == 0) {
                     break label970;
                  }

                  var92.ao--;
               }

               var92.i(4);
               if (b[2 + var92.a] == 4 || 32 == b.a) {
                  if (var92.a == 0) {
                     var92.a(38, 94);
                  } else {
                     var92.a(-38, -94);
                  }
               }
            }
            break;
         case 5:
            c var91 = var1;
            var1.a(g.c[var91.a]);
            if (aK == 0) {
               var91.ao = 13;
            } else {
               if (var91.ao == 0) {
                  break;
               }

               var91.ao--;
            }

            var91.i(68);
            if (b[2 + var91.a] == 4) {
               var91.c(g.c[var91.a], false, 29);
            } else if (b[2 + var91.a] == 64) {
               var91.a(712, 128 + (b[6 + var91.a] * 184 >> 8), 29);
            }
            break;
         case 6:
            c var90 = var1;
            if (g.v == 2) {
               var90.a(0, true);
            } else {
               if ((b.c[2 + var90.a] & 126735) == 0) {
                  var90.m(0);
               } else if ((b.c[12 + var90.a] & 126735) != 0) {
                  var90.m(111);
               } else if (var90.ax < 83) {
                  var90.m(83);
               }

               if ((b.c[2 + var90.a] & 126735) != 0) {
                  short var107;
                  if ((b.c[2 + var90.a] & h) != 0 && var90.k > e.a - 2560) {
                     var107 = -256;
                  } else if ((b.c[2 + var90.a] & i) != 0 && var90.k < e.a + 2560) {
                     var107 = 256;
                  } else {
                     var107 = 0;
                  }

                  short var123;
                  if ((b.c[2 + var90.a] & 114690) != 0) {
                     var123 = -256;
                  } else if ((b.c[2 + var90.a] & 1793) != 0) {
                     var123 = 256;
                  } else {
                     var123 = 0;
                  }

                  var90.a(var107, var123, false, false);
               }
            }
            break;
         case 7:
            c var89 = var1;
            if (0 == b.f) {
               var89.i(512);
               if (b[2 + var89.a] == 512) {
                  f = true;
                  var89.k(5);
               }
            }
            break;
         case 8:
            c var88 = var1;
            if (g.x >= 3 && b.f == 0) {
               int var105;
               if (var88.a == 0) {
                  var105 = e.a - 13440;
               } else {
                  var105 = e.a + 13440;
               }

               int var122 = aq;
               if (e.b > 0 && i.a(var105) < e.b) {
                  if ((b.c[0 + var88.a] & h) != 0) {
                     var122 += 2;
                  } else if ((b.c[0 + var88.a] & i) != 0) {
                     var122 -= 2;
                  }
               } else if (e.b < 0 && i.a(var105) < -e.b) {
                  if ((b.c[0 + var88.a] & h) != 0) {
                     var122 -= 2;
                  } else if ((b.c[0 + var88.a] & i) != 0) {
                     var122 += 2;
                  }
               } else if (var88.a == 0) {
                  if ((b.c[0 + var88.a] & 114690) != 0) {
                     var122 += 2;
                  } else if ((b.c[0 + var88.a] & 1793) != 0) {
                     var122 -= 2;
                  }
               } else if ((b.c[0 + var88.a] & 114690) != 0) {
                  var122 -= 2;
               } else if ((b.c[0 + var88.a] & 1793) != 0) {
                  var122 += 2;
               }

               int var10 = i.c(var122);
               int var5 = i.b(var122);
               if (var105 * var10 + e.b * var5 < -i.c(32) * i.h(var105, e.b)) {
                  if ((var105 = e.b - (var5 * 1280 >> 8)) < -9270) {
                     var105 = -9270;
                  } else if (var105 > 9310) {
                     var105 = 9310;
                  }

                  var88.a(e.a - (var10 * 1280 >> 8), var105, true, true);
                  aq = var122;
               }

               var88.i(580);
               if (b[2 + var88.a] == 4) {
                  var88.k(8);
               } else if (b[2 + var88.a] == 64) {
                  var88.k(9);
               } else if (b[2 + var88.a] == 512) {
                  var88.k(7);
               }
            }
            break;
         case 9:
            c var87;
            label1198: {
               var87 = var1;
               int var104 = i.b(aq);
               if ((b.c[0 + var87.a] & 1793) != 0 && var104 > -W) {
                  if (var87.a != 0) {
                     aq += 4;
                     break label1198;
                  }
               } else {
                  if ((b.c[0 + var87.a] & 114690) == 0 || var104 >= W) {
                     break label1198;
                  }

                  if (var87.a == 0) {
                     aq += 4;
                     break label1198;
                  }
               }

               aq -= 4;
            }

            var87.a(e.a - (240 * i.c(aq) >> 6), e.b - (240 * i.b(aq) >> 6), true, true);
            var87.i(516);
            if (b[2 + var87.a] == 4) {
               var87.k(0);
            } else if (b[2 + var87.a] == 512) {
               var87.k(1);
            }
            break;
         case 10:
            c var86 = var1;
            var1.ao++;
            if (g.c[var86.a] == var86 && var86.ao <= 108) {
               if ((b.c[0 + var86.a] & h) != 0) {
                  if (var86.a == 0 && var86.k > -12672 || var86.a == 1 && var86.k > 10624) {
                     var86.a(var86.k - 256, var86.l, true, true);
                  }
               } else if ((b.c[0 + var86.a] & i) != 0 && (var86.a == 0 && var86.k < -10624 || var86.a == 1 && var86.k < 12672)) {
                  var86.a(var86.k + 256, var86.l, true, true);
               }

               if (g.v == 8) {
                  var86.i(516);
                  if (b[2 + var86.a] == 4) {
                     var86.a(e.c, 199, 0, 32);
                  } else if (b[2 + var86.a] == 512) {
                     int var103;
                     short var121;
                     if ((var103 = 256 + (b[6 + var86.a] << 8 >> 8)) > 355) {
                        var121 = 2000;
                     } else {
                        var121 = 1100;
                     }

                     var86.b(var121, var103, 32);
                  }
               }
            } else {
               var86.a(35, true);
            }
            break;
         case 11:
            c var85 = var1;
            if (f) {
               var85.e(-2);
               if (var85.a == 0) {
                  var85.a(-13184, 0, true, true);
               } else {
                  var85.a(13184, 0, true, true);
               }
            }

            if (g.b == null) {
               if ((b.c[8 + var85.a] & 1793) != 0) {
                  ae = 1 + i.c(0, 2);
               } else if ((b.c[8 + var85.a] & 114690) != 0) {
                  ae = 3 + i.c(0, 2);
               }
            } else if (ae == 0) {
               if (var85.ao != 0) {
                  var85.ao--;
                  var85.f();
               } else {
                  var85.a(32, true);
               }
            } else {
               if ((ae == 1 || ae == 2) ^ var85.a == 0) {
                  var85.ac = var85.r - 64 & 0xFF;
               } else {
                  var85.ac = var85.r + 64 & 0xFF;
               }

               var85.ad = 256;
               switch (ae) {
                  case 1:
                     var85.a(38, 35, 38);
                     break label1112;
                  case 2:
                     var85.a(38, 34, 38);
                     break label1112;
                  case 3:
                     var85.a(38, 36, 38);
                     break label1112;
                  case 4:
                     var85.a(38, 33, 38);
               }
            }
            break;
         case 12:
            c var84 = var1;
            label947:
            if (g.x >= 2) {
               int var102 = c.length;

               c var118;
               while (var102-- > 0 && (var118 = g.b[var84.b + c[var102]]) != var84) {
                  if (!var118.a && var118.J < 2) {
                     break label947;
                  }
               }

               if (var84.J != c[g.q].length >> 2) {
                  int var119 = (var84.a << 1) + (var84.J << 2);
                  if (var84.J == 0) {
                     var84.b = true;
                     var84.k = c[g.q][var119];
                     var84.l = c[g.q][var119 + 1];
                     var84.l(1);
                     var84.e(-2);
                     var84.m(83);
                  }

                  if (i.a(var84.k - c[g.q][var119]) < 83 && i.a(var84.l - c[g.q][var119 + 1]) < 83) {
                     var84.J++;
                     if (var84.J < c[g.q].length >> 2) {
                        int var120 = (var84.a << 1) + (var84.J << 2);
                        var84.a(c[g.q][var120], c[g.q][var120 + 1], true, false);
                     } else if (var84.a == 0) {
                        var84.a((var102 << 8) - 3328, 6400, true, true);
                     } else {
                        var84.a(3328 - (var102 << 8), 6400, true, true);
                     }
                  }
               }
            }
            break;
         case 13:
            var1.t();
            break;
         case 14:
            var1.u();
            break;
         case 15:
            c var83 = var1;
            if ((var1.j & 1) != 0) {
               var83.a(32, true);
            } else if (g.c[var83.a] == var83) {
               var83.a(2, true);
            } else if (!var83.c() && !var83.e(13)) {
               if (g.d[var83.a] != var83) {
                  if (g.i == var83.a) {
                     var83.a(16, true);
                  } else {
                     var83.a(17, true);
                  }
               } else if (!var83.d() && (g.a == null || g.a.a == var83.a || ab + g.d[var83.a][9] <= b.q)) {
                  if (g.b != null && g.b.a != var83.a && !g.b.a && (g.b.B & 2) != 0) {
                     var83.a(14, true);
                  } else {
                     if (var83.a != b.j && !b.b) {
                        int var101;
                        if (((var101 = var83.c()) & 16) != 0 || e.c >= 140 && (var101 & 8) != 0) {
                           byte var117;
                           if ((var101 & 16) != 0) {
                              var117 = -1;
                           } else {
                              var117 = 0;
                           }

                           if (var83.a(true, var117, 16)) {
                              break;
                           }
                        }

                        if ((var101 & 256) != 0 && var83.a(16, false) || e.c > 405 && var83.a(e.c + 256, 256, 1, 16)) {
                           break;
                        }
                     }

                     var83.a(g.g[var83.a][0], g.g[var83.a][1], true, true);
                     var83.h();
                     var83.m(111);
                  }
               }
            }
            break;
         case 16:
            var1.v();
            break;
         case 17:
            var1.w();
            break;
         case 18:
            c var82 = var1;
            var1.ao--;
            if (var82.ao <= 0) {
               if ((var82.j & 1) != 0) {
                  var82.a(32, true);
               } else if (g.c[var82.a] == var82) {
                  var82.a(1, true);
               } else {
                  var82.a(17, true);
               }
            }
            break;
         case 19:
            var1.J();
            break;
         case 20:
            c var81 = var1;
            if (var1.ao != 0) {
               var81.ao--;
            } else if (g.x >= 3 && aK == 0) {
               var81.k(4);
            }
            break;
         case 21:
            c var80 = var1;
            if (g.a != null) {
               if ((var80.j & 1) != 0) {
                  var80.a(32, true);
               } else if (g.i == var80.a) {
                  var80.a(16, true);
               } else {
                  var80.a(17, true);
               }
            }
            break;
         case 22:
            c var79 = var1;
            if (var1.ao != 0) {
               var79.ao--;
            } else if (aJ == 0 && aK == 0 && aL == 0) {
               if (var79.a == 0) {
                  var79.a(38, 94);
               } else {
                  var79.a(-38, -94);
               }
            }
            break;
         case 23:
            c var78 = var1;
            if ((var1.B & 4) != 0) {
               var78.a(13, true);
               g.e(2);
            } else if (var78.ao == 0 && g.a != null) {
               var78.ao = 1;
               var78.l(1);
               var78.m(83);
            }

            var78.a(e.a, e.b, true, false);
            g.e[var78.a] = var78;
            break;
         case 24:
            c var77 = var1;
            if (g.v == 2) {
               if ((var77.j & 1) != 0) {
                  var77.a(32, true);
               } else {
                  var77.a(17, true);
               }
            }
            break;
         case 25:
            if ((var1 = var1).ao != 0) {
               var1.ao--;
               if (var1.ao >= 18 || aK != 0 || !var1.c(null, true, 29)) {
                  var1.a(var1.a(528, 199, false, false));
               }
            } else if (aK == 0) {
               var1.c(null, false, 29);
            }
            break;
         case 26:
            var1.x();
            break;
         case 27:
            var1.y();
            break;
         case 28:
            if ((var1 = var1).ao != 0) {
               var1.ao--;
            } else {
               f = true;
               var1.k(6);
            }
            break;
         case 29:
            if (g.b != null && ((var1.j & 1) != 0 || g.c != 4 && g.c != 5) && (g.v != 6 || (var1.j & 1) != 0 || g.d[var1.a] == var1) && b.a != 64) {
               if (var1.ao == 0 || g.u != 9 && g.v != 9 && g.u != 10 && g.v != 10) {
                  if ((var1.j & 1) != 0) {
                     var1.a(32, true);
                  } else if (g.i == var1.a) {
                     var1.a(16, true);
                  } else {
                     var1.a(17, true);
                  }
               } else {
                  var1.ao--;
               }
            }
            break;
         case 30:
            var1.z();
            break;
         case 31:
            var1.A();
            break;
         case 32:
            var1.C();
            break;
         case 33:
            var1.B();
            break;
         case 34:
            var1.D();
            break;
         case 35:
            var1.F();
            break;
         case 36:
            var1.H();
            break;
         case 37:
            var1.I();
            break;
         case 38:
            var1.K();
      }

      if (this.H != 38 && this.I != 38) {
         this.N();
      }
   }

   private final int c() {
      int var1;
      if (this.a == 0) {
         var1 = this.k;
      } else {
         var1 = -this.k;
      }

      byte var4;
      if (var1 < -6720) {
         var4 = 1;
      } else if (var1 <= 6400 || this.l >= -5161 && this.l <= 5161) {
         if (var1 > 8320) {
            var4 = 16;
         } else if (var1 > 4480) {
            var4 = 8;
         } else {
            var4 = 2;
         }
      } else {
         var4 = 4;
      }

      int var2 = 1 - this.a;
      c var3;
      boolean var5 = (var3 = g.d[var2]) != null && var3.H != 18 && (g.g[var2][3] - g.g[this.a][3]) * 111 <= 1792;
      if (var4 != 1 || !var5 && e.c < 405) {
         if (!var5) {
            return var4 | 32;
         } else {
            return i.c(this.r) * (var3.k - this.k) + i.b(this.r) * (var3.l - this.l) > 0 ? var4 | 64 : var4 | 128;
         }
      } else {
         return var4 | 256;
      }
   }

   private final int[] a(int var1, int var2, int var3, boolean var4, boolean var5) {
      int[] var6 = new int[3];
      int var7 = 0;
      if (this.am == 0) {
         var7 = this.am;
      } else if (this.am < 4) {
         var7 = this.am - 1;
      } else {
         var7 = this.am - 2;
      }

      if (var4 && var5) {
         var7 = 288 + var7 * 60 + var1 * 6;
      } else if (!var4 && var5) {
         var7 = 108 + var7 * 60 + var1 * 6;
      } else if (var4 && !var5) {
         var7 = 612 + var7 * 48 + var1 * 6;
      } else {
         var7 = 468 + var7 * 48 + var1 * 6;
      }

      var1 = var7 + 3;
      var4 = g.b[var1];
      var5 = g.b[var1 + 1];
      byte var9 = g.b[var1 + 2];
      if (this.a == 1) {
         var4 = -var4;
      }

      var6[2] = (var9 << 16) / 4197;
      var6[1] = var3 + (var5 * -37744 << 8) / (var5 * 208 + 77482682 >> 8);
      var6[0] = var2 + var4 * (var6[1] * 208 - -9662464) / 520018;
      return var6;
   }

   private final boolean a() {
      if (!g.b[this.a] && (b.c[0 + this.a] & zInput.goalkeeperMask(this.a)) != 0 && (this.a == b.j || b.b) && g.g[this.a][5] == 0) {
         return true;
      }

      short var1;
      if (this.a == 1) {
         var1 = 13440;
      } else {
         var1 = -13440;
      }

      int var2 = i.h(e.a - var1, e.b);
      var1 = i.h(this.k - var1, this.l);
      if (var2 >= var1 || g.d[this.a] != null && g.d[this.a] != this && (g.d[this.a].B & 4) != 0) {
         if (g.d[this.a] == this) {
            if (this.a == 0) {
               var1 = g.d[this.a].k - -13440;
            } else {
               var1 = g.d[this.a].k - 13440;
            }

            var2 = g.d[this.a].l;
            int var9 = i.h(var1, var2);
            return g.d[1 - this.a] == null
               || g.g[this.a][3] < g.g[1 - this.a][3]
               || g.g[this.a][3] == 40 && g.g[this.a][4] < g.g[1 - this.a][4]
               || (var1 << 8 < -var9 * i.c(32) && this.a == 1 || var1 << 8 > var9 * i.c(32) && this.a == 0)
                  && var1 * i.c(g.d[1 - this.a].r) + var2 * i.b(g.d[1 - this.a].r) < 0
                  && ((b.a & 40) == 0 || var9 < 1536 + b.b[22] * 6144 / 11);
         } else if (g.d[1 - this.a] != null) {
            if (this.a == 0) {
               var1 = -(g.d[1 - this.a].k - -13440);
            } else {
               var1 = g.d[1 - this.a].k - 13440;
            }

            var2 = g.d[1 - this.a].l;
            int var3 = i.h(var1, var2);
            return g.d[this.a] != this
               && g.d[this.a] != null
               && (this.a == 0 && e.a < -7808 || this.a == 1 && e.a > 7808)
               && (g.d[1 - this.a].B & 2) != 0
               && (var1 << 8 < -var3 * i.c(32) && this.a == 1 || var1 << 8 > var3 * i.c(32) && this.a == 0)
               && e.a < g.e[1 - this.a] + 256
               && e.a > g.e[1 - this.a] - 256
               && i.h(g.d[1 - this.a].k - this.k, g.d[1 - this.a].l - this.l) < i.h(g.d[this.a].k - this.k, g.d[this.a].l - this.l);
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   private final void l() {
      this.Z = e.a - this.k;
      this.aa = e.b - this.l;
      this.t = i.h(this.Z, this.aa);
      this.B = 0;
      this.m = this.k;
      this.n = this.l;
      if (this.ax != 0) {
         int var1;
         int var2;
         if (this.h) {
            var1 = this.az - this.k;
            var2 = this.aA - this.l;
         } else {
            var1 = this.az;
            var2 = this.aA;
         }

         this.aB = i.h(var1, var2);
         if (this.aB != 0) {
            int var3 = (this.ax * 6 << 8) / this.aB;
            this.m += var1 * var3 >> 8;
            this.n += var2 * var3 >> 8;
         }
      }

      int var4;
      if ((var4 = this.Z * i.c(this.r) + this.aa * i.b(this.r)) >= 0 || this.t <= 240) {
         this.B |= 1;
      }

      if (this.t <= 960 && (var4 >= 0 || this.t <= 480)) {
         this.B |= 2;
         if (e.c <= 202 && this.t <= 240 && (var4 >= 0 || this.t <= 120) && (e.a == null || e.a == this)) {
            this.B |= 4;
         }
      }
   }

   public final int a() {
      if ((this.j & 6) != 0) {
         return 3840;
      } else if ((this.j & 56) != 0) {
         return 3840;
      } else {
         return (this.j & 192) != 0 ? 1280 : 0;
      }
   }

   public final int b() {
      if ((this.j & 6) != 0) {
         return 4352;
      } else if ((this.j & 56) != 0) {
         return 4352;
      } else {
         return (this.j & 192) != 0 ? 4352 : 0;
      }
   }

   private final void m() {
      if (g.c[this.a] == this) {
         if ((b.c[2 + this.a] & 126735) != 0 || b[2 + this.a] != 1 && (this.B & 2) != 0 && (this.B & 4) == 0) {
            if ((b.c[12 + this.a] & 126735) != 0) {
               Y = 0;
               this.ax = 111;
               g.b(2);
            } else if (this.ax >= 111 && Y < 18) {
               Y++;
               this.ax = 111;
            } else {
               this.ax = 83;
            }
         } else {
            this.ax = 0;
         }
      }
   }

   private final void n() {
      if (g.c[this.a] == this && b[2 + this.a] == 1 && (b.c[2 + this.a] & 126735) != 0) {
         short var1;
         if ((b.c[2 + this.a] & h) != 0) {
            var1 = -256;
         } else if ((b.c[2 + this.a] & i) != 0) {
            var1 = 256;
         } else {
            var1 = 0;
         }

         short var2;
         if ((b.c[2 + this.a] & 114690) != 0) {
            var2 = -256;
         } else if ((b.c[2 + this.a] & 1793) != 0) {
            var2 = 256;
         } else {
            var2 = 0;
         }

         if (0 != var1 || 0 != var2) {
            this.a(var1, var2, false, false);
            if (32 == b.a && 1 == g.m) {
               int var3 = g.p;
               if (0 < var1) {
                  if (0 < var2) {
                     g.p |= 1;
                  } else if (var2 < 0) {
                     g.p |= 2;
                  } else {
                     g.p |= 4;
                  }
               } else if (var1 < 0) {
                  if (0 < var2) {
                     g.p |= 8;
                  } else if (var2 < 0) {
                     g.p |= 16;
                  } else {
                     g.p |= 32;
                  }
               } else if (0 < var2) {
                  g.p |= 64;
               } else if (var2 < 0) {
                  g.p |= 128;
               }

               var1 = 0;

               for (byte var5 = 1; 256 != var5; var5 <<= 1) {
                  if (0 != (g.p & var5)) {
                     var1++;
                  }
               }

               if (var3 != g.p) {
                  a.a(0, false);
               }

               if (5 <= var1) {
                  g.n();
               }
            }
         }
      }
   }

   private final void i(int var1) {
      if (g.c[this.a] == this || this.H == 5) {
         if (g.b[this.a]) {
            if ((b.c[8 + this.a] & 4112) != 0) {
               if (b[2 + this.a] == 4 && (b.c[12 + this.a] & 4112) != 0 && (var1 & 16) != 0) {
                  b[2 + this.a] = 16;
               } else if (b[2 + this.a] != 256 && b[2 + this.a] != 512 && b[2 + this.a] != 32 && b[2 + this.a] != 64) {
                  b[2 + this.a] = 2;
                  b[6 + this.a] = 0;
                  b[4 + this.a] = 0;
               } else {
                  b[2 + this.a] = 1;
                  b[6 + this.a] = 0;
                  b[4 + this.a] = 0;
               }

               b[0 + this.a] = b.q;
               return;
            }

            if (b[2 + this.a] == 2) {
               if ((b.c[0 + this.a] & 4112) != 0) {
                  boolean var2 = g.g[this.a] != null && (var1 & 128) != 0;
                  boolean var3 = (
                        this.a == 0 && this.k < 4480 && (this.k > -4480 || i.c(this.r) >= 0)
                           || this.a == 1 && this.k > -4480 && (this.k < 4480 || i.c(this.r) <= 0)
                           || (var1 & 512) == 0
                     )
                     && (var1 & 64) != 0;
                  byte var4;
                  if (!var2 && !var3) {
                     var4 = 2;
                  } else {
                     var4 = 3;
                  }

                  if (b[4 + this.a] < var4) {
                     b[4 + this.a]++;
                  } else if (var2) {
                     b[2 + this.a] = 128;
                  } else if (var3) {
                     b[2 + this.a] = 32;
                  } else if ((var1 & 512) != 0) {
                     b[2 + this.a] = 256;
                  }

                  b[0 + this.a] = b.q;
                  return;
               }

               if ((b.c[18 + this.a] & 4112) != 0 && (var1 & 4) != 0) {
                  b[2 + this.a] = 4;
                  b[0 + this.a] = b.q;
                  return;
               }
            } else if (b[2 + this.a] == 32) {
               if ((b.c[18 + this.a] & 4112) != 0 || b[6 + this.a] >= 256) {
                  b[2 + this.a] = 64;
                  b[0 + this.a] = b.q;
                  return;
               }

               if ((b.c[0 + this.a] & 4112) != 0) {
                  b[6 + this.a] = b[6 + this.a] + 25;
                  if (b[6 + this.a] > 256) {
                     b[6 + this.a] = 256;
                  }

                  b[0 + this.a] = b.q;
                  return;
               }
            } else if (b[2 + this.a] == 256) {
               label286: {
                  if ((b.c[18 + this.a] & 4112) == 0 && b[6 + this.a] < 256) {
                     if ((b.c[0 + this.a] & 4112) == 0) {
                        break label286;
                     }

                     b[6 + this.a] = b[6 + this.a] + 51;
                     if (b[6 + this.a] > 256) {
                        b[6 + this.a] = 256;
                     }
                  } else {
                     b[2 + this.a] = 512;
                  }

                  b[0 + this.a] = b.q;
               }

               this.c();
               return;
            }
         } else {
            if ((b.c[8 + this.a] & 4112) != 0) {
               if (b[2 + this.a] == 4 && (b.c[12 + this.a] & 4112) != 0 && (var1 & 8) != 0) {
                  b[2 + this.a] = 8;
               } else if ((b[2 + this.a] == 256 || b[2 + this.a] == 512) && (this.B & 2) != 0 && e.c < 72 && (var1 & 1024) != 0) {
                  b[2 + this.a] = 1024;
               } else if (b[2 + this.a] != 256 && b[2 + this.a] != 512 && b[2 + this.a] != 32 && b[2 + this.a] != 64) {
                  b[2 + this.a] = 2;
                  b[6 + this.a] = 0;
                  b[4 + this.a] = 0;
               } else {
                  b[2 + this.a] = 1;
                  b[6 + this.a] = 0;
                  b[4 + this.a] = 0;
               }

               b[0 + this.a] = b.q;
               return;
            }

            if ((b.c[8 + this.a] & 128) != 0 && (var1 & 512) != 0) {
               b[2 + this.a] = 256;
               b[6 + this.a] = 0;
               b[4 + this.a] = 0;
               b[0 + this.a] = b.q;
               return;
            }

            if ((b.c[8 + this.a] & 393216) != 0 && (var1 & 16) != 0) {
               b[2 + this.a] = 16;
               b[6 + this.a] = 0;
               b[4 + this.a] = 0;
               b[0 + this.a] = b.q;
               return;
            }

            if (b[2 + this.a] == 2) {
               if ((b.c[18 + this.a] & 4112) != 0 && (var1 & 4) != 0) {
                  b[2 + this.a] = 4;
                  b[0 + this.a] = b.q;
                  return;
               }

               if ((b.c[0 + this.a] & 4112) != 0) {
                  if (b[4 + this.a] < 3) {
                     b[4 + this.a]++;
                  } else if (g.g[this.a] != null && (var1 & 128) != 0) {
                     b[2 + this.a] = 128;
                  } else if ((var1 & 64) != 0) {
                     b[2 + this.a] = 32;
                     b[6 + this.a] = 0;
                  }

                  b[0 + this.a] = b.q;
                  return;
               }
            } else if (b[2 + this.a] == 32) {
               if ((b.c[18 + this.a] & 4112) != 0 || b[6 + this.a] >= 256) {
                  b[2 + this.a] = 64;
                  b[0 + this.a] = b.q;
                  return;
               }

               if ((b.c[0 + this.a] & 4112) != 0) {
                  b[6 + this.a] = b[6 + this.a] + 25;
                  if (b[6 + this.a] > 256) {
                     b[6 + this.a] = 256;
                  }

                  b[0 + this.a] = b.q;
                  return;
               }
            } else if (b[2 + this.a] == 256) {
               label289: {
                  if ((b.c[18 + this.a] & 128) == 0 && b[6 + this.a] < 256) {
                     if ((b.c[0 + this.a] & 4240) == 0) {
                        break label289;
                     }

                     b[6 + this.a] = b[6 + this.a] + 51;
                     if (b[6 + this.a] > 256) {
                        b[6 + this.a] = 256;
                     }
                  } else {
                     b[2 + this.a] = 512;
                  }

                  b[0 + this.a] = b.q;
               }

               this.c();
            }
         }
      }
   }

   private final void o() {
      if (g.c[this.a] == this && b[2 + this.a] == 4) {
         if (!g.b[this.a] && (b.c[12 + this.a] & 4112) != 0) {
            this.a(g.e[this.a]);
         }
      }
   }

   public final void c() {
      if ((b.c[0 + this.a] & 1793) != 0) {
         b[8 + this.a]++;
      } else if ((b.c[0 + this.a] & 114690) != 0) {
         b[8 + this.a]--;
      }

      if ((b.c[0 + this.a] & i) != 0) {
         b[10 + this.a]++;
      } else {
         if ((b.c[0 + this.a] & h) != 0) {
            b[10 + this.a]--;
         }
      }
   }

   private final boolean b(int var1) {
      if (g.c[this.a] != this) {
         return false;
      }

      switch (b[2 + this.a]) {
         case 4:
            if (this.a(g.e[this.a], 0, 355, false, var1)) {
               g.c(3);
               return true;
            }
            break;
         case 8:
            if (this.b(g.e[this.a], false, var1)) {
               return true;
            }
            break;
         case 16:
            if (this.a(g.e[this.a], false, var1)) {
               g.c(4);
               return true;
            }
            break;
         case 64:
            if (this.b(950, 256 + (b[6 + this.a] * 99 >> 8), var1)) {
               g.c(5);
               return true;
            }
            break;
         case 128:
            if (this.f(var1)) {
               g.c(5);
               return true;
            }
            break;
         case 512:
            if (this.g(var1)) {
               return true;
            }
            break;
         case 1024:
            if (this.h(var1)) {
               this.a(38, 21, var1);
               return true;
            }
      }

      if (this.q != 0 || b[2 + this.a] == 1) {
         boolean var10000;
         if ((this = this).b() && (this.B & 4) != 0) {
            int var2;
            int var3;
            if (this.h) {
               var2 = this.az - this.k;
               var3 = this.aA - this.l;
            } else {
               var2 = this.az;
               var3 = this.aA;
            }

            int var4;
            if ((var4 = i.h(var2, var3)) == 0) {
               var10000 = false;
            } else {
               label82: {
                  int var5;
                  if ((b.c[0 + this.a] & 126735) == 0) {
                     if ((var5 = i.e((g.j << 1) * this.q * b.c[4 + this.a])) < 33) {
                        var10000 = false;
                        break label82;
                     }
                  } else if (this.q >= 97) {
                     var5 = 155;
                  } else if (this.q > 33) {
                     var5 = 113;
                  } else if (this.q > 14) {
                     var5 = 56;
                  } else {
                     var5 = 0;
                  }

                  var4 = (var5 << 8) / var4;
                  this.C = var2 * var4 >> 8;
                  this.D = var3 * var4 >> 8;
                  this.E = 0;
                  this.j(17);
                  e.a(this, false);
                  this.a(var1, true);
                  var10000 = true;
               }
            }
         } else {
            var10000 = false;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public static final void b(int var0) {
      if (b[var0] + 27 <= b.q) {
         c(var0);
      }
   }

   public static final void c(int var0) {
      b[var0 + 2] = 1;
      b[var0 + 6] = 0;
      b[var0 + 4] = 0;
      b[var0] = b.q;
      b[var0 + 8] = 0;
      b[var0 + 10] = 0;
      g.g[var0] = 0;
   }

   public final int a(int var1, int var2, int var3, int var4, int var5, boolean var6) {
      ag = var1 - this.k;
      ah = var2 - this.l;
      if ((ak = i.h(ag, ah)) == 0) {
         ai = 0;
         aj = 0;
         return 4;
      }

      al = (ag * i.c(this.r) + ah * i.b(this.r)) / ak;
      int var7 = e.c;
      if (ak <= y && var7 <= 36 && var3 <= 36) {
         if (ak > x) {
            int var9 = (i.e((g.j << 1) * ak + z) - A << 8) / ak;
            ag = ag * var9 >> 8;
            ah = ah * var9 >> 8;
            ai = 42;
            aj = i.b(ag, ah, ai);
         } else {
            int var10 = ((aj = i.e((g.j << 1) * ak + 16384)) << 8) / ak;
            ag = ag * var10 >> 8;
            ah = ah * var10 >> 8;
            ai = 0;
         }
      } else {
         if (ak <= y && var3 <= 36) {
            var4 = var7 + 64;
         } else {
            if (var4 <= 36) {
               if (var7 <= 36 && var3 <= 36) {
                  if (var6 && !c(var5)) {
                     return 1;
                  }

                  ai = 0;
                  aj = ak;
                  return 3;
               }

               return 2;
            }

            if (var4 < var7 || var4 < var3) {
               return 2;
            }
         }

         int var8 = i.e(var4 - var7 << 8);
         var1 = i.e(var4 - var3 << 8);
         var1 = (var8 + var1) * Q >> 8;
         ag = (ag << 8) / var1;
         ah = (ah << 8) / var1;
         ai = var8 * P >> 8;
         if ((aj = i.b(ag, ah, ai)) > var5) {
            if (var6 && !c(var5)) {
               return 1;
            }

            return 3;
         }
      }

      return var6 && !c(aj) ? 1 : 0;
   }

   private final boolean b() {
      if (af != b.q) {
         af = b.q;
      } else if (d == this) {
         return g;
      }

      d = this;
      boolean var10000;
      if (b.f == 0 && g.a == null) {
         if (e.a != null) {
            g = e.a == this;
            return g;
         }

         if (this.Z * e.h + this.aa * e.i > 0) {
            g = this.t <= 646;
            return g;
         }

         var10000 = this.t <= 646 + i.h(e.h, e.i) * 15;
      } else {
         var10000 = false;
      }

      g = var10000;
      return g;
   }

   public final boolean a(int var1) {
      int var2 = ak / aj;
      int var3 = aj * aj - 12321 >> 8;

      int var4;
      for (int var5 = (var4 = 11 - this.b) + 11; var4 != var5; var4++) {
         c var6;
         if (!(var6 = g.b[var4]).a) {
            int var7 = var6.k - this.k;
            int var9 = var6.l - this.l;
            int var8;
            if ((var8 = var7 * ag + var9 * ah + 26640 >> 8) >= 0 || var3 <= 0) {
               int var10 = var7 * var7 + var9 * var9 - 57600 >> 8;
               int var11;
               if (var3 == 0) {
                  if (var8 == 0) {
                     continue;
                  }

                  var11 = var10 / (var8 << 1);
               } else {
                  int var12;
                  if ((var12 = var8 * var8 - var3 * var10) < 0) {
                     continue;
                  }

                  var11 = (var8 - i.e(var12)) / var3;
               }

               if ((var11 - var2) * 111 < var1) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private static boolean c(int var0) {
      if (var0 < 170) {
         return true;
      }

      int var1;
      if (var0 > 355) {
         var1 = T;
      } else {
         var1 = R;
         if (var0 > 213) {
            var1 += (var0 - 213) * U >> 8;
         }
      }

      return al >= var1;
   }

   private final boolean d(int var1) {
      int var3 = i.c(this.r);
      int var4 = i.b(this.r);
      byte var2;
      if (this.H == 5 || this.H == 25) {
         var2 = 27;
      } else if (this.H != 35 && this.H != 10) {
         int var6 = var4;
         int var5 = var3;
         c var12 = this;
         boolean var10000;
         if ((this.k <= -9216 || var12.k >= 9216) && var12.l <= 5161 && var12.l >= -5161) {
            label377:
            if (!(var5 >= 0 ^ ag > 0) && i.a(var6) < i.a(var5 << 1) && (!(var5 >= 0 ^ e.h > 0) || i.a(e.i) > i.a(e.h))) {
               if (var12.a.a(28)) {
                  e.a(4);
                  int var7 = e.e - var12.k;
                  var5 = e.f - var12.l;
                  if ((var6 = i.h(var7, var5)) < 240 || var7 >= 0 ^ ag > 0 || i.a(var5) >= i.a(var7 << 1)) {
                     var10000 = 0;
                     break label377;
                  }

                  boolean var8 = false;
                  var6 = 21248 / var6;
                  var7 = var7 * var6 >> 8;
                  var5 = var5 * var6 >> 8;
                  var6 = var12.k + (var7 << 2) + (var7 * 740 >> 8);
                  var2 = var12.l + (var5 << 2) + (var5 * 740 >> 8);

                  for (int var9 = 4; var9 < 8; var9++) {
                     var10000 = i.h(e.e - var6, e.f - var2);
                     boolean var10 = false;
                     if (var10000 <= 160) {
                        if (var9 < 6) {
                           if (e.g >= 312 && e.g <= 405) {
                              var8 = true;
                              break;
                           }
                        } else if (e.g >= 140 && e.g <= 312) {
                           var8 = true;
                           break;
                        }
                     }

                     if (var9 < 8) {
                        e.a(var9 + 1);
                        var6 += var7;
                        var2 += var5;
                     }
                  }

                  if (var8) {
                     int var44 = i.b(e.h, e.i, e.j) + 142;
                     if (aj > var44) {
                        int var47 = (var44 << 8) / aj;
                        ag = ag * var47 >> 8;
                        ah = ah * var47 >> 8;
                        ai = ai * var47 >> 8;
                        aj = var44;
                     }

                     var10000 = 1;
                     break label377;
                  }
               }

               var10000 = 0;
            } else {
               var10000 = 0;
            }
         } else {
            var10000 = 0;
         }

         if (var10000) {
            var2 = 18;
         } else {
            var5 = var3;
            c var14 = this;
            boolean var52;
            if (this.k > -4480 && var14.k < 4480) {
               var52 = false;
            } else if (!var14.a.a(36)) {
               var52 = false;
            } else if (var14.a[0] + var14.a[1] >= 28 && aj > 355 && !(var5 >= 0 ^ ag < 0)) {
               e.a(6);
               var52 = e.g >= 405 && e.g <= 468;
            } else {
               var52 = false;
            }

            byte var22;
            if (var52) {
               var22 = 6;
               var2 = 20;
            } else {
               var6 = var4;
               var22 = var3;
               c var15 = this;
               if (this.a.a(25) && var15.a.a(26)) {
                  if (var22 * e.h + var6 * e.i > 0) {
                     var52 = false;
                  } else {
                     e.a(3);
                     if (e.g >= 405 && e.g <= 468) {
                        int var36 = i.b(e.h, e.i, e.j);
                        if (!(var22 >= 0 ^ var15.C < 0) && i.a(var6) < i.a(var22 << 1)) {
                           var36 += 71;
                        } else {
                           var36 += 142;
                        }

                        if (var36 > 355) {
                           var36 = 355;
                        }

                        if (aj > var36) {
                           var22 = (var36 << 8) / aj;
                           ag = ag * var22 >> 8;
                           ah = ah * var22 >> 8;
                           ai = ai * var22 >> 8;
                           aj = var36;
                        }

                        var52 = true;
                     } else {
                        var52 = false;
                     }
                  }
               } else {
                  var52 = false;
               }

               if (var52) {
                  var22 = 3;
                  var2 = 16;
               } else {
                  var6 = var4;
                  var22 = var3;
                  c var16 = this;
                  if (this.a.a(24) && var16.a.a(27)) {
                     if (var22 * e.h + var6 * e.i > 0) {
                        var52 = false;
                     } else {
                        e.a(3);
                        if (e.g >= 468 && e.g <= 530) {
                           int var38 = i.b(e.h, e.i, e.j);
                           if (!(var22 >= 0 ^ var16.C < 0) && i.a(var6) < i.a(var22 << 1)) {
                              var38 += 71;
                           } else {
                              var38 += 142;
                           }

                           if (var38 > 355) {
                              var38 = 355;
                           }

                           if (aj > var38) {
                              var22 = (var38 << 8) / aj;
                              ag = ag * var22 >> 8;
                              ah = ah * var22 >> 8;
                              ai = ai * var22 >> 8;
                              aj = var38;
                           }

                           var52 = true;
                        } else {
                           var52 = false;
                        }
                     }
                  } else {
                     var52 = false;
                  }

                  if (var52) {
                     var22 = 3;
                     var2 = 17;
                  } else {
                     var22 = var3;
                     c var17 = this;
                     if (aj <= 355 || var22 >= 0 ^ ag > 0) {
                        var52 = false;
                     } else if (!var17.a.a(35)) {
                        var52 = false;
                     } else {
                        e.a(3);
                        var52 = e.g >= 140 && e.g <= 312;
                     }

                     if (var52) {
                        var22 = 3;
                        var2 = 19;
                     } else {
                        if (ai > 42) {
                           var6 = ag * var3 + ah * var4;
                           int var40 = i.h(ag, ah);
                           if (var6 > var40 * T) {
                              if (aj < 355 && this.a.a(19)) {
                                 var22 = 4;
                                 var2 = 7;
                              } else {
                                 if (!this.a.a(11)) {
                                    return false;
                                 }

                                 var22 = 3;
                                 var2 = 5;
                              }
                           } else {
                              if (var6 < -var40 * T) {
                                 return false;
                              }

                              if (aj < 355 && i.a(var4) < i.a(var3 >> 1) && this.a.a(20) && this.a.a(21)) {
                                 var22 = 5;
                                 var2 = 8;
                              } else {
                                 if (!this.a.a(17) || !this.a.a(18)) {
                                    return false;
                                 }

                                 var22 = 4;
                                 var2 = 6;
                              }
                           }
                        } else if (this.q > 33 && this.a.a(10)) {
                           var22 = 1;
                           var2 = 9;
                        } else {
                           if (!this.a.a(9)) {
                              return false;
                           }

                           var22 = 1;
                           var2 = 15;
                        }

                        e.a(var22);
                        if (e.g > 140) {
                           return false;
                        }
                     }
                  }
               }
            }

            var6 = this.k;
            int var41 = this.l;
            if (var2 <= 13) {
               short var42 = 0;
               short var45 = 0;
               short[][] var48 = a[var2];

               for (int var11 = 0; var11 < var22; var11++) {
                  var42 += var48[var11][0];
                  var45 += var48[var11][1];
               }

               var6 += var3 * var42 - var4 * var45 >> 8;
               var41 += var4 * var42 + var3 * var45 >> 8;
            }

            int var43 = e.e - var6;
            int var46 = e.f - var41;
            short var49;
            if (var43 * var3 + var46 * var4 < 0) {
               var49 = 120;
            } else {
               var49 = 240;
            }

            int var50;
            if ((var50 = i.h(var43, var46)) > var49 - 20) {
               if (var50 > var49 + 150) {
                  return false;
               }

               var3 = (var50 - var49 + 20 << 8) / var50;
               this.k += var43 * var3 >> 8;
               this.l += var46 * var3 >> 8;
               this.l();
            }
         }
      } else if (aj <= 355 && ai <= 42) {
         var2 = 12;
      } else {
         var2 = 11;
      }

      this.C = ag;
      this.D = ah;
      this.E = ai;
      this.a(38, var2, var1);
      return true;
   }

   public final c a(int var1, int var2, boolean var3, boolean var4) {
      c var5 = null;
      int var6 = 8388607;
      boolean var7 = false;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      int var11 = 0;
      byte[] var12 = g.b[this.a];
      int var13 = 0;

      while (true) {
         label78: {
            if (var13 < 11) {
               c var14;
               if ((var14 = g.b[var12[var13]]) == this) {
                  if (!var3) {
                     break label78;
                  }
               } else if (!var14.a) {
                  if (var14.H != 29 && (!var3 || (var14.j & 1) == 0) && var14.m <= 13440 && var14.m >= -13440 && var14.n <= 8704 && var14.n >= -8704) {
                     int var15;
                     if ((var15 = this.a(var14.m, var14.n, 0, var1, var2, var4)) == 0) {
                        boolean var16;
                        if ((var16 = this.a(1024)) && (var3 || al > V)) {
                           return var14;
                        }

                        if (!var7 && (var16 || !var3 && ak < var6)) {
                           var5 = var14;
                           var6 = ak;
                           var7 = var16;
                           var8 = ag;
                           var9 = ah;
                           var10 = ai;
                           var11 = aj;
                        }
                     } else if (var15 == 3 && !var7 && !var3 && ak < var6) {
                        var5 = var14;
                        var6 = ak;
                        var15 = (var2 << 8) / aj;
                        var8 = ag * var15 >> 8;
                        var9 = ah * var15 >> 8;
                        var10 = ai * var15 >> 8;
                        var11 = var2;
                     }
                  }
                  break label78;
               }
            }

            if (var5 != null) {
               ag = var8;
               ah = var9;
               ai = var10;
               aj = var11;
            }

            return var5;
         }

         var13++;
      }
   }

   private final boolean a(int var1, int var2) {
      if (!this.b()) {
         return false;
      }

      ag = var1;
      ah = var2;
      ai = 0;
      aj = i.b(var1, var2, 0);
      return this.d(24);
   }

   private final boolean a(int var1, int var2, int var3) {
      if (!this.b()) {
         return false;
      }

      if (var1 <= e.c) {
         var1 = var2;
         ai = 0;
      } else {
         int var4 = var1 - e.c << 3 << 1;
         var1 = i.e(var2 * var2 - var4);
         ai = i.e(var4);
      }

      ag = var1 * i.c(this.r) >> 8;
      ah = var1 * i.b(this.r) >> 8;
      aj = var2;
      return this.d(var3);
   }

   private final boolean a(int var1, boolean var2) {
      if (!this.b()) {
         return false;
      }

      short var3;
      short var4;
      if ((this.j & 1) != 0) {
         var3 = 2000;
         var4 = 512;
      } else if (e.c > 405) {
         var3 = 950;
         var4 = 256;
      } else {
         var3 = 1100;
         var4 = 355;
      }

      int var5 = i.e(var3 - e.c << 8);
      int var6 = i.e(var3 - 467 << 8);
      var6 = (var5 + var6) * Q >> 8;
      var5 = var5 * P >> 8;
      int var7 = i.e(var4 * var4 - var5 * var5);
      var6 = var6 * var7 >> 8;
      short var8;
      short var9;
      short var10;
      short var11;
      short var12;
      if (this.a == 0) {
         var8 = -32767;
         var9 = -32767;
         var10 = -32767;
         var11 = 225;
         var12 = 257;
      } else {
         var8 = 32767;
         var9 = 32767;
         var10 = 32767;
         var11 = 254;
         var12 = 286;
      }

      int var13 = 0;
      int var14 = 0;
      int var15 = 0;
      int var16 = i.c(this.r);
      int var17 = i.b(this.r);

      for (int var18 = 32; var18 < 480; var18++) {
         short var19;
         if (var18 != var11 && var18 != var12 && (var19 = (short)(var18 & 31)) != 0 && var19 != 31) {
            short var20 = (short)(g.a[var18] + 512);
            if (this.a == 0 && (var19 >= var10 && var20 > var8 || var19 <= var10 && var20 > var9)
               || this.a == 1 && (var19 <= var10 && var20 < var9 || var19 >= var10 && var20 < var8)) {
               g.d(var18);
               int var21 = g.s - this.k;
               int var22 = g.t - this.l;
               int var23;
               if ((var23 = i.h(var21, var22)) < var6) {
                  int var24;
                  if (var2) {
                     var24 = S;
                  } else {
                     var24 = R;
                  }

                  if (var21 * var16 + var22 * var17 > var23 * var24) {
                     var8 = (short)(var20 * 3 / 4);
                     var9 = (short)((var20 << 2) / 3);
                     var10 = var19;
                     var13 = var21;
                     var14 = var22;
                     var15 = var23;
                  }
               }
            }
         }
      }

      if (var15 == 0) {
         return false;
      }

      if (var2 || this.a(this.k + var13, this.l + var14, 468, var3, var4, false) != 0) {
         int var28 = (var7 << 8) / var15;
         ag = var13 * var28 >> 8;
         ah = var14 * var28 >> 8;
         ai = var5;
         aj = var4;
      }

      return this.d(var1);
   }

   private final boolean e(int var1) {
      if ((this.B & 4) != 0 && i.h(e.h, e.i) <= 256) {
         this.ax = 0;
         this.C = 0;
         this.D = 0;
         this.E = 0;
         e.a(this, false);
         this.a(var1, true);
         return true;
      } else {
         return false;
      }
   }

   private final boolean a(c var1, int var2, int var3, boolean var4, int var5) {
      if (!this.b()) {
         return false;
      }

      if (var1 != null && var1 != this) {
         int var6;
         if ((var6 = this.a(var1.m, var1.n, 0, var2, var3, true)) == 0) {
            if ((!var4 || this.a(1024)) && this.d(var5)) {
               return true;
            }

            return false;
         }

         if (var4) {
            return false;
         }

         if (var6 == 3) {
            int var7 = (var3 << 8) / aj;
            ag = ag * var7 >> 8;
            ah = ah * var7 >> 8;
            ai = ai * var7 >> 8;
            aj = var3;
            return this.d(var5);
         }
      } else if (var4) {
         return false;
      }

      return this.a(0, 256, var5);
   }

   private final boolean a(c var1, boolean var2, int var3) {
      if (!this.b()) {
         return false;
      }

      int var4;
      int var5;
      if (var1 != null && var1 != this) {
         var4 = var1.k;
         var5 = var1.l;
      } else {
         if (var2) {
            return false;
         }

         var4 = this.k;
         var5 = this.l;
      }

      int var6;
      if (this.a == 0) {
         var6 = var4 + 1792;
      } else {
         var6 = var4 - 1792;
      }

      int var10000 = var5 + 1536;
      int var7 = 0;
      int var8 = var10000;
      int var9 = 0;
      int var10 = 0;
      int var11 = 0;
      int var12 = -8388607;

      for (int var13 = 0; var13 < 3; var13++) {
         var7 = var8;

         for (int var14 = 0; var14 < 5; var14++) {
            if (this.a == 0 && var6 > 11904) {
               var6 = 11904;
            } else if (this.a == 1 && var6 < -11904) {
               var6 = -11904;
            }

            if (var7 > 7168) {
               var7 = 7168;
            } else if (var7 < -7168) {
               var7 = -7168;
            }

            var9 = i.h(var6 - this.k, var7 - this.l);
            int var15 = var6 - var4;
            int var16 = var7 - var5;
            var15 = i.h(var15, var16);
            if (var9 > var15 && this.a(var6, var7, 0, 0, 256, true) == 0) {
               int var17 = var7;
               var16 = var6;
               c var27 = this;
               int var19 = 8388607;
               int var20 = aj * aj - 12321 >> 8;

               int var21;
               for (int var22 = (var21 = 11 - var27.b) + 11; var21 != var22; var21++) {
                  c var23;
                  if (!(var23 = g.b[var21]).a) {
                     int var18 = var16 - var23.k;
                     int var24 = var17 - var23.l;
                     if ((var18 = i.h(var18, var24) / 111) < var19) {
                        var19 = var18;
                     }

                     var18 = var23.k - var27.k;
                     int var40 = var23.l - var27.l;
                     if ((var24 = var18 * ag + var40 * ah + 26640 >> 8) >= 0 || var20 <= 0) {
                        var18 = var18 * var18 + var40 * var40 - 57600 >> 8;
                        if (var20 == 0) {
                           if (var24 == 0) {
                              continue;
                           }

                           var18 /= var24 << 1;
                        } else {
                           if ((var18 = var24 * var24 - var20 * var18) < 0) {
                              continue;
                           }

                           var18 = (var24 - i.e(var18)) / var20;
                        }

                        if (var18 > 0 && var18 < var19) {
                           var19 = var18;
                        }
                     }
                  }
               }

               var9 = var19;
               var15 = i.a(var15 / 83, ak / aj);
               if ((var9 = var9 - var15) >= var12) {
                  var12 = var9;
                  var10 = var6;
                  var11 = var7;
               }
            }

            var7 -= 768;
         }

         if (this.a == 0) {
            var6 += 768;
         } else {
            var6 -= 768;
         }
      }

      if (var2 && var12 <= 0) {
         return false;
      }

      if (var12 != -8388607) {
         if ((var9 = this.a(var10, var11, 0, 0, 256, true)) == 0) {
            if (!this.d(var3)) {
               return false;
            }

            if (var1 != null) {
               d[0] = var10;
               d[1] = var11;
               f = var1;
            }

            return true;
         }

         if (var2) {
            return false;
         }

         if (var9 == 3) {
            int var31 = 65536 / aj;
            ag = ag * var31 >> 8;
            ah = ah * var31 >> 8;
            ai = ai * var31 >> 8;
            aj = 256;
            return this.d(var3);
         }
      }

      return this.a(var1, 0, 256, var2, var3);
   }

   private final boolean a(int var1, int var2, int var3, int var4) {
      if (!this.b()) {
         return false;
      } else if (this.a(var1, var2, var3 == 2, true) != null) {
         return this.d(var4);
      } else {
         return var3 != 0 ? false : this.a(0, 256, var4);
      }
   }

   private final boolean f(int var1) {
      if (!this.b()) {
         return false;
      }

      int var3;
      if (g.g[this.a] != null && g.g[this.a] != this) {
         var3 = this.a(g.g[this.a].m, g.g[this.a].n, 467, 900, 398, false);
      } else {
         short var2;
         if (this.a == 0) {
            var2 = 10624;
         } else {
            var2 = -10624;
         }

         var3 = this.a(var2, 0, 467, 900, 398, false);
      }

      if (var3 == 3) {
         var3 = 101888 / aj;
         ag = ag * var3 >> 8;
         ah = ah * var3 >> 8;
         ai = ai * var3 >> 8;
         aj = 398;
      } else if (al < -T && g.c[this.a] == this) {
         return this.a(900, 398, var1);
      }

      return this.d(var1);
   }

   private final boolean b(int var1, int var2, int var3) {
      if (!this.b()) {
         return false;
      }

      int var4 = i.e(var1 - e.c << 8);
      var1 = i.e(var1 - 468 << 8);
      var1 = (var4 + var1) * Q >> 8;
      ai = var4 * P >> 8;
      aj = var2;
      var2 = i.e(var2 * var2 - ai * ai);
      var1 = var1 * var2 >> 8;
      var4 = i.c(this.r);
      int var5 = i.b(this.r);
      byte[] var6 = g.b[this.a];

      c var8;
      for (int var7 = 0; var7 < 11 && !(var8 = g.b[var6[var7]]).a; var7++) {
         ag = var8.k - this.k;
         ah = var8.l - this.l;
         if ((ak = i.h(ag, ah)) != 0 && i.a(ak - var1) <= 512 && ag * var4 + ah * var5 >= ak * T) {
            ag = (var1 = (var2 << 8) / ak) * ag >> 8;
            ah = var1 * ah >> 8;
            return this.d(var3);
         }
      }

      ag = var2 * var4 >> 8;
      ah = var2 * var5 >> 8;
      return this.d(var3);
   }

   private final boolean b(c var1, boolean var2, int var3) {
      if (this.a != b.j && !b.b && !this.l(0)) {
         return false;
      }

      if (!this.b()) {
         return false;
      }

      if (var1 != null && var1 != this) {
         int var4;
         if ((var4 = this.a(var1.m, var1.n, 0, 0, 355, true)) == 0) {
            if ((!var2 || this.a(1024)) && this.d(var3)) {
               this.a(var1);
               return true;
            }

            return false;
         }

         if (var2) {
            return false;
         }

         if (var4 == 3) {
            int var5 = 90880 / aj;
            ag = ag * var5 >> 8;
            ah = ah * var5 >> 8;
            ai = ai * var5 >> 8;
            aj = 355;
            return this.d(var3);
         }
      }

      return var2 ? false : this.a(0, 256, var3);
   }

   private final boolean a(c var1) {
      if (var1 != null && var1 != this) {
         e = this;
         if (this.a == 0) {
            d[0] = this.k + 3840;
            if (d[0] > g.e[this.a]) {
               d[0] = g.e[this.a];
            }
         } else if (this.a == 1) {
            d[0] = this.k - 3840;
            if (d[0] < g.e[this.a]) {
               d[0] = g.e[this.a];
            }
         }

         if (var1.l - this.l >= 0) {
            d[1] = var1.l - 2560;
         } else {
            d[1] = var1.l + 2560;
         }

         if (d[1] > 8704) {
            d[1] = 8704;
         } else if (d[1] < -8704) {
            d[1] = -8704;
         }

         f = this;
         return true;
      } else {
         return false;
      }
   }

   private final boolean c() {
      if (e != null && e.a == this.a && e != this) {
         if (this.a(e, false, 16)) {
            e = null;
            return true;
         }

         this.ax = 111;
         if (g.d[this.a] == this) {
            this.a(g.g[this.a][0], g.g[this.a][1], true, true);
         } else {
            this.a(e.a, e.b, true, true);
         }
      }

      return false;
   }

   private final boolean d() {
      if (f == this) {
         if (i.h(d[0] - this.k, d[1] - this.l) >= 1024) {
            int var1 = d[0] - e.a;
            int var2 = d[1] - e.b;
            if (var1 * e.h + var2 * e.i >= 0 || e != null) {
               this.a(d[0], d[1], true, false);
               this.ax = 111;
               this.as = 1;
               return true;
            }
         }

         f = null;
      }

      return false;
   }

   private final boolean c(c var1, boolean var2, int var3) {
      if (!this.b()) {
         return false;
      }

      if (var1 != null) {
         if (this.a(var1.k, var1.l, 202, 528, 199, true) == 0) {
            if ((!var2 || this.a(1024)) && this.d(29)) {
               return true;
            }

            return false;
         }
      } else {
         byte[] var5 = g.b[this.a];

         c var4;
         for (int var6 = 0; var6 < 11 && !(var4 = g.b[var5[var6]]).a; var6++) {
            if (var4.m <= 13440 && var4.m >= -13440 && var4 != this && this.a(var4.k, var4.l, 202, 528, 199, true) == 0 && (!var2 || this.a(1024))) {
               return this.d(29);
            }
         }
      }

      return var2 ? false : this.a(528, 199, 29);
   }

   private final boolean g(int var1) {
      if (!this.b()) {
         return false;
      }

      int var2 = 13440;
      if (this.a == 1) {
         var2 = -13440;
      }

      if (g.l == 0 && b[8 + this.a] == 0) {
         b[8 + this.a] = i.c(0, 3) - 1;
      }

      int var3 = 0;
      if (b[8 + this.a] > 0) {
         var3 += 837;
      } else if (b[8 + this.a] < 0) {
         var3 -= 837;
      }

      int var4;
      if (b[6 + this.a] < 153) {
         var4 = 355 + (b[6 + this.a] * 118 >> 8);
      } else {
         var4 = 426;
      }

      ag = var2 - this.k;
      ah = var3 - this.l;
      if ((ak = i.h(ag, ah)) == 0) {
         return false;
      }

      if (ag * i.c(this.r) + ah * i.b(this.r) < -ak * T && this.t > this.ax) {
         return false;
      }

      if (b[6 + this.a] <= 153) {
         var2 = 28 + (b[6 + this.a] * 47 >> 8);
      } else {
         var2 = 66 + ((b[6 + this.a] - 153) * 69 >> 8);
      }

      if (e.c > 405) {
         var2 -= 28;
      }

      var3 = (var4 << 8) / ak;
      ag = ag * var3 >> 8;
      ah = ah * var3 >> 8;
      ai = var2 * var4 >> 8;
      if ((var3 = i.b(ag, ah, ai)) == 0) {
         return false;
      } else {
         var3 = (var4 << 8) / var3;
         ag = ag * var3 >> 8;
         ah = ah * var3 >> 8;
         ai = ai * var3 >> 8;
         aj = var4;
         if (this.d(var1)) {
            b[8 + this.a] = 0;
            b[10 + this.a] = 0;
            return true;
         } else {
            return false;
         }
      }
   }

   private final boolean a(boolean var1, int var2, int var3) {
      if (var2 >= 0 && !this.l(0)) {
         return false;
      }

      if (!this.b()) {
         return false;
      }

      short var4;
      if (this.a == 0) {
         var4 = 13440;
      } else {
         var4 = -13440;
      }

      if (var4 > this.k ^ this.a == 0) {
         return false;
      }

      if (var1) {
         if (i.c(0, 2) == 0) {
            var1 = 546 + i.c(0, 546);
         } else {
            var1 = -546 - i.c(0, 546);
         }
      } else {
         var1 = i.c(0, 2186) - 1093;
      }

      ag = var4 - this.k;
      ah = var1 - this.l;
      if ((ak = i.h(ag, ah)) > 1408) {
         var1 = i.c(0, 468) + 156 + 36;
      } else {
         var1 = i.c(0, 156) + 36;
      }

      ai = var1 - e.c;
      var1 = ak << 3 >> 8;
      var4 = ai << 3 >> 7;
      if ((var1 = 708 * (708 - var4) - var1 * var1) < 0) {
         return false;
      }

      int var9;
      var4 = i.e(var9 = 708 - (var4 >> 1) + i.e(var1) << 7);
      ag = ag * var4 / ak;
      ah = ah * var4 / ak;
      ai = i.e(181476 - var9);
      aj = 426;
      return var2 >= 0 && !this.a(var2) ? false : this.d(var3);
   }

   private final boolean h(int var1) {
      if (!this.b()) {
         return false;
      }

      if ((this = this).a.a(37) && this.a.a(38)) {
         e.a(4);
         if (e.g <= 72 && i.h(e.e - this.k - (this.o << 1), e.f - this.l - (this.p << 1)) < 240) {
            this.a(38, 21, var1);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private final boolean e() {
      if (this.b() && (this.B & 4) != 0) {
         int var1 = 0;
         int var2 = 0;
         short var3;
         if (this.a == 0) {
            var3 = 13440;
         } else {
            var3 = -13440;
         }

         int var4;
         if ((var4 = i.h(var3 = var3 - e.a, e.b)) != 0) {
            var4 = 28928 / var4;
            var1 = 0 + (var3 * var4 >> 8);
            var2 = 0 - (e.b * var4 >> 8);
         }

         for (int var5 = (var3 = 11 - this.b) + 11; var3 != var5; var3++) {
            c var11;
            int var6 = (var11 = g.b[var3]).k - this.k;
            int var7 = var11.l - this.l;
            if ((var4 = var6 * var6 + var7 * var7 >> 8) != 0) {
               var4 = 115712 / var4;
               var1 -= var6 * var4 >> 8;
               var2 -= var7 * var4 >> 8;
            }
         }

         if (e.a <= -12416) {
            var1 = i.a(var1, 0);
         } else if (e.a >= 12416) {
            var1 = i.b(var1, 0);
         }

         if (e.b <= -7680) {
            var2 = i.a(var2, 0);
         } else if (e.b >= 7680) {
            var2 = i.b(var2, 0);
         }

         if ((var4 = i.h(var1, var2)) < 33) {
            return false;
         }

         short var16;
         if (var1 * i.c(this.r) + var2 * i.b(this.r) < 0) {
            var16 = 56;
         } else if (this.q < 97) {
            var16 = 113;
         } else {
            var16 = 155;
         }

         var4 = (var16 << 8) / var4;
         this.C = var1 * var4 >> 8;
         this.D = var2 * var4 >> 8;
         this.E = 0;
         this.j(17);
         e.a(this, false);
         return true;
      } else {
         return false;
      }
   }

   private final boolean i(int var1) {
      if (g.b != null && g.b.a != this.a && g.g[this.a][5] != 1 && (this.B & 4) == 0 && (this.j & 1) == 0 && (this.B & 1) != 0) {
         if (i.c(this.r) * this.Z + i.b(this.r) * this.aa > 32 * this.t) {
            this.r = i.e(this.Z, this.aa);
            this.o = i.c(this.r) * this.q >> 8;
            this.p = i.b(this.r) * this.q >> 8;
         }

         if (this.t > 240 && this.t < 540) {
            int var2 = g.b.k - this.k;
            int var3 = g.b.l - this.l;
            int var4;
            if ((var4 = i.h(var2, var3)) > 200 && var4 < 480) {
               var4 = i.c(this.r);
               int var5 = i.b(this.r);
               if (var4 * var2 + var5 * var3 > 0 && var4 * i.c(g.b.r) + var5 * i.b(g.b.r) >> 8 > i.c(32)) {
                  if (i.c(this.r) * var3 < i.b(this.r) * var2) {
                     this.a(38, 26, var1);
                     return true;
                  }

                  this.a(38, 25, var1);
                  return true;
               }
            }
         }

         this.a(38, 24, var1);
         return true;
      } else {
         return false;
      }
   }

   private final boolean b(int var1, int var2) {
      if (32 == b.a) {
         return false;
      }

      boolean var3 = false;
      int var4 = i.h(var1 - e.a, var2 - e.b);
      int var5 = g.b.length;

      while (var5-- > 0) {
         c var6;
         if ((var6 = g.b[var5]) != this && (var6.j & 1) == 0 && (var6.H != 38 || var6.O != 14 && var6.O != 10)) {
            int var10 = i.h(var1 - var6.k, var2 - var6.l);
            int var7 = 0;
            if (var10 < 160) {
               var7 = i.c(this.r) * i.c(var6.r) + i.b(this.r) * i.b(var6.r) >> 8;
               if (var6.a != this.a && (g.b != this || var7 > i.c(16))) {
                  var3 = true;
                  byte var9;
                  if (var7 <= i.c(21) && (g.b == this || var4 <= 240)) {
                     if (var7 > i.c(42)) {
                        var9 = 1;
                     } else {
                        var9 = 0;
                     }
                  } else {
                     var9 = 2;
                  }

                  g.a(this, var1, var2, var9);
                  var6.a(38, 14, 18);
               } else {
                  var6.a(38, 10, 18);
               }
            }
         }
      }

      return var3;
   }

   private final boolean j(int var1) {
      boolean var6 = false;

      int var2;
      for (int var3 = (var2 = 11 - this.b) + 11; var2 != var3; var2++) {
         c var4;
         if (!(var4 = g.b[var2]).a) {
            c var5 = var4;
            var4 = this;
            boolean var10000;
            if (var5 == null || var5.a == var4.a || (var5.B & 4) == 0 || var5.a) {
               var10000 = false;
            } else if ((var5.j & 1) == 0 && (var5.H != 38 || var5.O != 10 && var5.O != 14 && var5.O != 24 && var5.O != 25 && var5.O != 26)) {
               if (i.h(var5.k - var4.k, var5.l - var4.l) <= 480 && var4.a[3] >> 2 >= var5.a[3] >> 2) {
                  var5.a(38, 10, 17);
                  var10000 = true;
               } else {
                  var10000 = false;
               }
            } else {
               var10000 = false;
            }

            if (var10000) {
               var6 = true;
            }
         }
      }

      return var6;
   }

   private final boolean k(int var1) {
      if (g.b != null && g.b.a != this.a && (g.b.B & 2) != 0 && e.c <= 72 && (this.B & 1) != 0) {
         if (this.t < 420 && i.c(this.r) * this.Z + i.b(this.r) * this.aa > i.c(42) * this.t) {
            this.r = i.e(this.Z, this.aa);
            this.o = i.c(this.r) * this.q >> 8;
            this.p = i.b(this.r) * this.q >> 8;
            this.a(38, 23, var1);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private final boolean f() {
      if (g.a != null && g.a.a == this.a) {
         return false;
      } else {
         e.a(2);
         if (e.g <= 405 && e.g >= 140 && i.h(this.k - e.e, this.l - e.f) < 240) {
            this.a(38, 29, 35);
            return true;
         } else {
            e.a(4);
            if (e.g <= 140 && i.h(this.k - e.e, this.l - e.f) < 240) {
               this.a(38, 28, 35);
               return true;
            } else {
               e.a(2);
               if (e.g > 405 && e.g <= 546 && i.h(this.k - e.e, this.l - e.f) < 240) {
                  this.a(38, 31, 35);
                  return true;
               } else {
                  e.a(6);
                  if (e.g > 546 && e.g <= 687 && i.h(this.k - e.e, this.l - e.f) < 240) {
                     this.a(38, 32, 35);
                     return true;
                  } else {
                     return false;
                  }
               }
            }
         }
      }
   }

   private final boolean g() {
      if (e.a < 0 ^ this.a == 0) {
         return false;
      }

      if (this.l < 3753 && this.l > -3753 && (this.k > 10624 || this.k < -10624) && (g.a == null || g.a.a != this.a)) {
         if (this.f()) {
            return true;
         }

         if (!this.e) {
            c var1 = this;
            if ((e.b(36) & 12) != 0 && (var1.a != 0 || i.c(var1.r) > 0) && (var1.a != 1 || i.c(var1.r) < 0)) {
               int var2;
               int var3;
               if ((var1.a == 0 && var1.k < -12032 && var1.k > -13440 || var1.a == 1 && var1.k > 12032 && var1.k < 13440) && var1.l < 2345 && var1.l > -2345) {
                  var2 = i.c(64);
                  var3 = i.b(64);
               } else {
                  var2 = i.c(var1.r + 64);
                  var3 = i.b(var1.r + 64);
               }

               int[] var5 = new int[3];
               int var6 = -1;
               e.a(0);
               int var7 = e.e;
               int var8 = e.f;
               int var9 = e.g;

               for (int var4 = 0; var4 < 15; var4++) {
                  e.a(var4 + 1);
                  int var10 = e.e;
                  int var11 = e.f;
                  int var12 = e.g;
                  if (i.b(var7, var8, var10, var11, var1.k, var1.l, var2, var3)) {
                     var5[0] = var7 + var10 >> 1;
                     var5[1] = var8 + var11 >> 1;
                     var5[2] = var9 + var12 >> 1;
                     var6 = var4;
                     break;
                  }

                  var7 = var10;
                  var8 = var11;
                  var9 = var12;
               }

               if (var6 != -1) {
                  int var25 = var5[0] - var1.k;
                  int var38 = var5[1] - var1.l;
                  int var41 = i.h(var25, var38);
                  int var43 = var1.k;
                  var2 = var1.l;
                  if (var41 != 0) {
                     var3 = (g.d[var1.a][13] << 8) * var6 / var41;
                     var43 += var25 * var3 >> 8;
                     var2 += var38 * var3 >> 8;
                  }

                  if (var5[0] <= 13440 && var5[0] >= -13440 && var41 >= 240 && var41 >= i.h(var1.k - var43, var1.l - var2)) {
                     var3 = i.e(var25, var38);
                     boolean var20 = var1.a == 0 ^ i.b(var3 - var1.r) < 0;
                     var7 = i.c(var3);
                     var8 = i.b(var3);
                     if (var7 >= 0) {
                        var25 = var7;
                     } else {
                        var25 = -var7;
                     }

                     if (var8 >= 0) {
                        if (var8 < var25 >> 1) {
                           var25 = 2;
                        } else {
                           var25 = 3;
                        }
                     } else if (var8 > -(var25 >> 1)) {
                        var25 = 2;
                     } else {
                        var25 = 1;
                     }

                     if (var25 != 0) {
                        if (var25 < 4) {
                           var25--;
                        } else {
                           var25 -= 2;
                        }
                     }

                     var9 = var1.k;
                     var38 = var1.l;
                     var41 = 8388607;
                     var43 = -1;
                     int var13 = -1;
                     int var14 = -1;
                     boolean var15 = false;

                     for (int var16 = 0; var16 < 10; var16++) {
                        int var17 = 60 + (var25 << 4) + var16;
                        var9 += g.b[var17] * var7 >> 8;
                        var38 += g.b[var17] * var8 >> 8;
                        int[] var46 = var1.a(var16 >> 1, var9, var38, var20, false);
                        if (i.h(var1.k - var46[0], var1.l - var46[1]) > i.h(var1.k - var5[0], var1.l - var5[1]) && i.a(var46[2] - var5[2]) < var41) {
                           var13 = i.h(var46[0] - var1.k, var46[1] - var1.l);
                           var14 = i.h(var5[0] - var1.k, var5[1] - var1.l);
                           var15 = false;
                           var43 = var16;
                           var41 = i.a(var46[2] - var5[2]);
                        }
                     }

                     var9 = var1.k;
                     var38 = var1.l;

                     for (int var45 = 4; var45 < 10; var45++) {
                        int var47 = 0 + var25 * 20 + var45;
                        var9 += g.b[var47] * var7 >> 8;
                        var38 += g.b[var47] * var8 >> 8;
                        int[] var48 = var1.a(var45 >> 1, var9, var38, var20, true);
                        if (i.h(var1.k - var48[0], var1.l - var48[1]) > i.h(var1.k - var5[0], var1.l - var5[1])
                           && var5[2] > var48[2]
                           && i.a(var48[2] - var5[2]) < var41) {
                           var13 = i.h(var48[0] - var1.k, var48[1] - var1.l);
                           var14 = i.h(var5[0] - var1.k, var5[1] - var1.l);
                           var43 = var45;
                           var15 = true;
                           var41 = i.a(var48[2] - var5[2]);
                        }
                     }

                     if (var6 < var43) {
                        var1.ac = var3;
                        if (var13 != -1) {
                           var1.ad = (var14 << 8) / var13;
                        }

                        var1.c = var15;
                        var1.d = var20;
                        var1.e = true;
                     }
                  }
               }
            }
         }

         if (this.e && b.q >= ab + (2 * (15 - this.a[5]) >> 2)) {
            if (this.c) {
               if (this.d) {
                  this.a(38, 34, 38);
               } else {
                  this.a(38, 33, 38);
               }
            } else if (this.d) {
               this.a(38, 35, 38);
            } else {
               this.a(38, 36, 38);
            }

            this.e = false;
            return true;
         }

         c var18 = this;
         c var21 = g.a;
         boolean var10000;
         if (g.a != null && var21.a != var18.a && (var21.B & 2) != 0 && e.c <= 140 && e.b <= 5161 && e.b >= -5161 && (e.a <= -9216 || e.a >= 9216)) {
            if (var18.l <= 3753 && var18.l >= -3753 && (var18.a != 0 || var18.k <= -10624) && (var18.a != 1 || var18.k >= 10624)) {
               int var24 = e.a + 6 * var21.o - var18.k;
               int var28 = e.b + 6 * var21.p - var18.l;
               if (var24 * i.c(var18.r) + var28 * i.b(var18.r) < 0) {
                  var10000 = false;
               } else {
                  int var29 = 8388607;

                  for (int var30 = 0; var30 <= 6; var30++) {
                     int var32;
                     int var34;
                     if (var30 == 6) {
                        var32 = var24;
                        var34 = var28;
                     } else {
                        var32 = e.a + var30 * var21.o - var18.k;
                        var34 = e.b + var30 * var21.p - var18.l;
                     }

                     int var37;
                     if ((var37 = i.h(var32, var34)) < var29) {
                        var29 = var37;
                     }
                  }

                  if (var29 > 498) {
                     var10000 = false;
                  } else {
                     var18.a(38, 13, 38);
                     var10000 = true;
                  }
               }
            } else {
               var10000 = false;
            }
         } else {
            var10000 = false;
         }

         if (var10000) {
            return true;
         }
      }

      if (g.y != 0) {
         return false;
      } else if (this.a(1100, 355, 2, 32)) {
         return true;
      } else if (g.d[1 - this.a] != null
         && g.d[this.a] != null
         && g.b != null
         && g.b.a == this.a
         && g.g[1 - this.a][3] - g.g[this.a][3] < 15
         && this.a(32, true)) {
         return true;
      } else {
         return (this.a == 0 && this.k > -10624 || this.a == 1 && this.k < 10624 || this.l > 4649 || this.l < -4649) && this.a(32, false) ? true : this.e();
      }
   }

   private final boolean l(int var1) {
      return i.c(0, 4 - (this.a[var1] >> 2)) == 0;
   }

   private final void j(int var1) {
      var1 *= g.b;
      this.F += var1;
      this.F = this.F + (i.a(var1) * g.e[this.a][this.d] >> 8);
      if (this.F < 0) {
         this.F = 0;
      } else {
         if (this.F > 65536) {
            this.F = 65536;
         }
      }
   }

   public static final void d(int var0) {
      int var1 = g.b.length;

      while (var1-- > 0) {
         c var2 = g.b[var1];
         int var3 = (var0 << 2) * (256 + g.e[var2.a][var2.d]);
         var2.F = i.b(65536, var2.F + var3);
      }
   }

   public final void a(int var1, int var2) {
      boolean var3 = false;
      int var5 = var2;
      int var4 = var1;
      d var7 = this.a;

      for (int var6 = 1; var6 < 6; var6++) {
         var7.a(var4, var5, var6, true);
      }

      if (this.a(true)) {
         this.a.a(var1, var2, 6, true);
      }

      this.a.a(var1, var2, 7, true);
      if ((this.j & 1) != 0) {
         this.a.a(var1, var2, this.a.i - 1, true);
      }

      zMatchHud.offer(this, var1, var2);
      if (!g.a) {
         this.a.a();
      }
   }

   public final void d() {
      this.a(false);
      if (!g.a) {
         this.a.a();
      }
   }

   private final boolean a(boolean var1) {
      if (e.a != this) {
         return false;
      }

      if (this.a.a(6) == 0) {
         e.a = null;
         if (var1) {
            g.a(e.a, e.b, e.c, g.b);
            e.a(g.e, g.f);
         }

         return false;
      } else {
         var1 = (this.a.a(6) << 1) + this.a.a(6);
         int var2 = (this.a.b(6) << 1) + this.a.b(6);
         int var5;
         var2 = (var5 = (e.c * 4197 >> 8) + (var2 << 7)) * -37744 / (var5 * 208 + 77482682 >> 8);
         var1 = var1 * (var2 * 208 - -9662464) / 1040036;
         if (g.b) {
            e.a = this.k - var1;
         } else {
            e.a = this.k + var1;
         }

         e.b = this.l + var2;
         return true;
      }
   }

   public final void b(int var1, int var2) {
      this.a.a(this.am);
      this.a.a(var1, var2, 0, true);
   }

   public final void e() {
      int var1 = i.c(this.r);
      int var2 = i.b(this.r);
      Object var3 = null;
      var3 = 1L << (this.a.c >> 1);
      boolean var5 = (4599021225291808768L & var3) != 0L;
      boolean var6 = (79965384744108032L & var3) != 0L;
      boolean var7 = (26422651387904L & var3) != 0L;
      int var8 = i.a(var1);
      if (var2 >= 0) {
         if ((var2 < var8 >> 1 || var6) && !var7) {
            this.am = 2;
         } else if ((var2 < var8 << 1 || var5) && !var6) {
            this.am = 3;
         } else {
            this.am = 4;
            if ((517530419200L & var3) == 0L) {
               this.a.f = 0;
               return;
            }
         }
      } else if ((var2 > -(var8 >> 1) || var6) && !var7) {
         this.am = 2;
      } else if ((var2 > -(var8 << 1) || var5) && !var6) {
         this.am = 1;
      } else {
         this.am = 0;
         if ((517530419200L & var3) == 0L) {
            this.a.f = 0;
            return;
         }
      }

      if (var1 >= 0 ^ g.b) {
         this.a.f = 0;
      } else {
         this.a.f = 2;
      }
   }

   public final void f() {
      int var1;
      if ((this.j & 1) != 0) {
         var1 = 2;
         if (d == null && b == null) {
            d = g.a(57188, (int)19980);
            b = g.a(77168, (int)248);
         }

         this.a = new d(9, d, b);
         int var10001 = this.a.i - 1;
         Image var4 = g.c;
         int var2 = var10001;
         this.a.a[var2] = var4;
         var10001 = this.a.i - 1;
         byte[] var9 = g.f;
         var2 = var10001;
         this.a.a[var2] = var9;
      } else {
         var1 = this.a;
         if (c == null) {
            c = g.a(19848, (int)37152);
            a = g.a(57000, (int)188);
         }

         this.a = new d(8, c, a);
      }

      int var6 = 0;
      var6 = null;
      this.a.e = 33;
      var6 = (this.f & 12) >> 2;
      int var3;
      if ((var3 = this.f & 3) >= 3) {
         var3 = 2;
      }

      Image var10 = g.b;
      this.a.a[0] = var10;
      var10 = g.c[var1];
      this.a.a[1] = var10;
      var10 = g.a[var3];
      this.a.a[2] = var10;
      var10 = g.c[var1];
      this.a.a[3] = var10;
      var10 = g.b[var6];
      this.a.a[4] = var10;
      var10 = g.a[var3];
      this.a.a[5] = var10;
      var10 = e.a;
      this.a.a[6] = var10;
      var10 = g.a[var3];
      this.a.a[7] = var10;
      byte[] var18 = g.e;
      this.a.a[0] = var18;
      byte[] var19 = g.a[var1];
      this.a.a[1] = var19;
      byte[] var20 = g.c;
      this.a.a[2] = var20;
      byte[] var21 = g.a[var1];
      this.a.a[3] = var21;
      byte[] var22 = g.d;
      this.a.a[4] = var22;
      byte[] var23 = g.c;
      this.a.a[5] = var23;
      byte[] var24 = e.a;
      this.a.a[6] = var24;
      byte[] var25 = g.c;
      this.a.a[7] = var25;
   }

   private final void p() {
      this.at = 96;
      this.o = 0;
      this.p = 0;
      if ((g.y & 16) != 0) {
         aq = 80;
      } else {
         aq = 48;
      }

      if ((g.y & 64) != 0) {
         aq = -aq;
      }

      aq &= 255;
      this.k = e.a - (512 * i.c(aq) >> 8);
      this.l = e.b - (512 * i.b(aq) >> 8);
      this.l();
   }

   private final void q() {
      this.o = 0;
      this.p = 0;
      if ((g.y & 16) != 0) {
         this.k = e.a - 960;
         aq = 0;
      } else {
         this.k = e.a + 960;
         aq = 128;
      }

      this.l = e.b;
      this.l();
   }

   private final void r() {
      this.at = -1;
      this.o = 0;
      this.p = 0;
      if (this.a == 0) {
         this.k = -160;
         this.r = 0;
      } else {
         this.k = 160;
         this.r = 128;
      }

      this.l = 0;
      this.l();
   }

   private final void s() {
      this.at = -1;
      this.o = 0;
      this.p = 0;
      this.k = e.a;
      this.l = e.b;
      this.l();
      e.a = this;
      e.c = 512;
      if ((g.y & 2) != 0) {
         this.r = 64;
      } else {
         this.r = -64;
      }

      if ((g.y & 2) != 0) {
         this.f(this.k, this.l + 256);
      } else {
         this.f(this.k, this.l - 256);
      }
   }

   public final void c(int var1, int var2) {
      this.k = e.a + var1;
      this.l = e.b;
      if (this.l < 0) {
         this.l += var2;
      } else {
         this.l -= var2;
      }

      this.l();
   }

   private final void t() {
      if (g.c[this.a] == this) {
         this.a(0, true);
      } else if (g.b != this) {
         if (g.i == this.a) {
            this.a(16, true);
         } else {
            this.a(17, true);
         }
      } else if (g.v == 3) {
         boolean var11 = false;
         Object var9 = null;
         this.ax = 0;
      } else if (g.v != 9) {
         this.ao++;
         int var1 = this.c();
         boolean var2 = g.e[this.a] != null && g.e[this.a] != this;
         if ((this.ao >= 0 || (var1 & 256) != 0) && this.a != b.j && !b.b) {
            boolean var3;
            byte var4;
            if (var3 = this.ao < 8388607) {
               var4 = 2;
            } else {
               var4 = 1;
            }

            int var5 = !var3 || (var1 & 256) != 0;
            boolean var6 = !var3 || (var1 & 32) == 0;
            boolean var7 = !var3 || (var1 & 64) != 0;
            if ((var1 & 1) != 0) {
               if (var5 && this.a(16, false)) {
                  return;
               }

               if (var2 && (this.a(g.e[this.a], 0, 398, var3, 16) || this.a(g.e[this.a], true, 16))) {
                  return;
               }

               c var12;
               if ((var12 = this.a(0, 398, true, true)) != null && (this.a(var12, 0, 398, var3, 16) || this.a(var12, true, 16))) {
                  return;
               }
            } else if ((var1 & 2) != 0) {
               if (var2 && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 0, 398, true, 16))) {
                  return;
               }

               c var13;
               if ((var13 = this.a(0, 398, true, true)) != null) {
                  if (this.a(var13, true, 16)) {
                     return;
                  }

                  if (var7 && this.b(var13, true, 16)) {
                     return;
                  }
               }

               if (this.a(0, 398, 2, 16)) {
                  return;
               }

               if (var7 && this.a(1100, 398, var4, 16)) {
                  return;
               }

               if (var6 && this.q >= 55 && this.a == 1 ^ this.o < 0 && this.a(1100, 398, 1, 16)) {
                  return;
               }
            } else if ((var1 & 4) != 0) {
               if (g.g[this.a] != null && g.g[this.a] != this && this.f(16)) {
                  return;
               }

               if (var2 && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 0, 398, true, 16))) {
                  return;
               }

               c var14;
               if ((var14 = this.a(0, 398, true, true)) != null) {
                  if (this.a(var14, true, 16)) {
                     return;
                  }

                  if (var7 && this.b(var14, true, 16)) {
                     return;
                  }
               }

               if (this.a(0, 398, 2, 16)) {
                  return;
               }

               if (var7 && this.a(1100, 398, var4, 16)) {
                  return;
               }
            } else if ((var1 & 8) != 0) {
               if (var2 && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 0, 398, true, 16))) {
                  return;
               }

               c var15;
               if ((var15 = this.a(0, 398, true, true)) != null && (this.a(var15, true, 16) || this.b(var15, true, 16))) {
                  return;
               }

               if (this.a(0, 398, 2, 16)) {
                  return;
               }

               if (var6 && this.a(1100, 398, var4, 16)) {
                  return;
               }

               if (var7 && this.a[3] >= 12 && this.a(true, 1024, 16)) {
                  return;
               }
            } else if ((var1 & 16) != 0) {
               if (this.a(true, 0, 16)) {
                  return;
               }

               if (var7) {
                  c var8 = this;
                  boolean var10000;
                  if (this.a[0] < 10) {
                     var10000 = false;
                  } else if ((var8.a != 0 || var8.k <= 12032) && (var8.a != 1 || var8.k >= -12032)) {
                     var4 = i.c(var8.r);
                     var5 = i.b(var8.r);
                     var10000 = !(var8.a == 1 ^ var4 < 0) && i.a(var5) < i.a(var4 << 1) ? var8.h(15) : false;
                  } else {
                     var10000 = false;
                  }

                  if (var10000) {
                     return;
                  }
               }

               if (var2 && (this.a(g.e[this.a], true, 16) || this.a(g.e[this.a], 1100, 398, true, 16))) {
                  return;
               }

               c var17;
               if ((var17 = this.a(0, 398, true, true)) != null && this.a(var17, true, 16)) {
                  return;
               }

               if ((var6 || i.a(this.k) > 10624 && i.a(this.l) < 2345) && this.a(true, -1, 16)) {
                  return;
               }
            }
         }

         if (i.a(this.k + 9 * i.c(this.r)) <= 13440 && i.a(this.l + 9 * i.b(this.r)) <= 8704 && (var1 & 64) == 0) {
            this.ax = 111;
         } else {
            this.ax = 83;
         }

         if (!this.e()) {
            if ((this.B & 4) != 0) {
               this.ax = 0;
               if ((var1 & 16) != 0) {
                  if (this.a == 0) {
                     this.f(13440, 0);
                  } else {
                     this.f(-13440, 0);
                  }
               } else if (var2) {
                  this.a(g.e[this.a]);
               } else {
                  this.a(this.a(1100, 398, false, false));
               }

               this.ao = 8388607;
            } else {
               this.aw = 2;
               if (g.d[this.a] == this) {
                  this.a(g.g[this.a][0] - this.k, g.g[this.a][1] - this.l, false, false);
               } else {
                  this.a(this.Z, this.aa, false, false);
               }
            }
         }
      }
   }

   private final void u() {
      if (g.c[this.a] == this) {
         this.a(0, true);
      } else if (g.b == this) {
         this.a(13, true);
      } else if (g.d[this.a] != this) {
         if (g.i == this.a) {
            this.a(16, true);
         } else {
            this.a(17, true);
         }
      } else if (e.a != null && (e.a.j & 1) != 0) {
         this.ao = g.d[this.a][8];
      } else if (g.a == null || g.a.a == this.a || ab + g.d[this.a][9] <= b.q) {
         if ((this.B & 1) == 0) {
            boolean var17 = false;
            Object var14 = null;
            this.ax = 0;
            this.aw = 2;
         } else if (g.b != null && g.b.a != this.a && !g.b.a && (g.b.B & 2) != 0) {
            if (this.ao != 0) {
               this.ao--;
               short var1;
               if (this.a == 0) {
                  var1 = -13440;
               } else {
                  var1 = 13440;
               }

               int var2 = g.b.k - this.k;
               int var3 = g.b.l - this.l;
               if ((g.b.k - var1) * var2 + g.b.l * var3 > 0) {
                  int var19;
                  if ((var19 = g.b.Z * var2 + g.b.aa * var3) > 0) {
                     if (this.t > 1024) {
                        this.a(g.g[this.a][0], g.g[this.a][1], true, true);
                        var1 = null;
                        this.ax = 83;
                        this.ao = g.d[this.a][8];
                        return;
                     }

                     var1 = null;
                     this.ax = 0;
                     return;
                  }

                  int var20 = i.h(var2, var3) * g.b.t >> 8;
                  if (var19 < -i.c(32) * var20) {
                     var1 = null;
                     this.ax = 0;
                     return;
                  }

                  var1 = i.c(g.b.r) * g.d[this.a][7] >> 8;
                  var2 = i.b(g.b.r) * g.d[this.a][7] >> 8;
                  this.a(g.b.k + var1, g.b.l + var2, true, true);
                  var1 = null;
                  this.ax = 83;
                  this.ao = g.d[this.a][8];
                  return;
               }
            }

            c var6 = this;
            if (this.l(2) && ((var6.B & 4) != 0 || g.b == null || g.b.q <= 0) ? !var6.k(15) : true) {
               var6 = this;
               if ((
                     this.a != b.j
                           && !b.b
                           && g.g[1 - var6.a][5] != 0
                           && var6.t <= 540
                           && e.c <= 72
                           && ab + g.d[var6.a][11] <= b.q
                           && var6.l(2)
                           && i.c(var6.r) * var6.Z + i.b(var6.r) * var6.aa >= 32 * var6.t
                        ? !var6.i(15)
                        : true
                  )
                  && !this.e(13)) {
                  int var8 = this.Z;
                  int var15 = this.aa;
                  int var18 = g.b.k - this.k;
                  int var4 = g.b.l - this.l;
                  if (g.b.Z * var18 + g.b.aa * var4 > 0 && g.b.t != 0) {
                     int var5 = 51200 / g.b.t;
                     if (g.b.Z * var4 < g.b.aa * var18) {
                        var8 -= g.b.aa * var5 >> 8;
                        var15 += g.b.Z * var5 >> 8;
                     } else {
                        var8 += g.b.aa * var5 >> 8;
                        var15 -= g.b.Z * var5 >> 8;
                     }
                  }

                  this.a(var8, var15, false, false);
                  this.ax = g.d[this.a][6];
                  this.j(-8);
                  return;
               }
            }
         } else {
            this.a(15, true);
         }
      }
   }

   private final void v() {
      if (g.c[this.a] == this) {
         this.a(2, true);
      } else if (g.d[this.a] == this) {
         this.a(15, true);
      } else if (g.i != this.a) {
         this.a(17, true);
      } else if (!this.d()) {
         int var1 = g.f[this.a];
         int var3 = this.s & 31;
         int var4 = this.s & -32;
         byte var2;
         if (this.b == 0) {
            var2 = -1;
         } else {
            var2 = 1;
         }

         if ((this.a != 0 || this.k <= g.e[this.a]) && (this.a != 1 || this.k >= g.e[this.a])) {
            if (g.f[0] != this && g.f[1] != this) {
               if ((this.j & 192) != 0 && g.b != null) {
                  if (this.s != -1) {
                     int var18 = this.s;
                     boolean var6 = false;
                     byte var7;
                     if (this.b == 0) {
                        var7 = 1;
                     } else {
                        var7 = -1;
                     }

                     if (var3 != var1 + var2) {
                        if (this.a == 0) {
                           var2 = var4 + 32 - 1;
                        } else {
                           var2 = var4;
                        }

                        short var15;
                        if (g.g[this.a] != null) {
                           var15 = 12032;
                        } else {
                           var15 = 10624;
                        }

                        for (int var8 = this.s; var2 != var8; var8 += var7) {
                           int var9 = (var8 & 31) * 896 - 14336;
                           if (var8 != this.s && g.g[var8] <= 0 && (var9 <= var15 || this.a != 0) && (var9 >= -var15 || this.a != 1)) {
                              short var10;
                              int var11;
                              int var12;
                              short var20;
                              if (this.a == 0) {
                                 var20 = g.a[var8];
                                 var10 = g.a[this.s];
                                 var11 = var8 & 31;
                                 var12 = var1 - 4;
                              } else {
                                 var20 = g.a[this.s];
                                 var10 = g.a[var8];
                                 var11 = var1 + 4;
                                 var12 = var8 & 31;
                              }

                              if (var20 > var10 && var11 > var12) {
                                 var18 = var8;
                                 var6 = false;
                                 break;
                              }
                           }
                        }
                     }

                     if (b[(this.b + this.c << 1) + 1] > 0) {
                        var2 = var3 + 32;
                        var4 = var3 + 256;
                     } else {
                        var2 = var3 + 256;
                        var4 = var3 + 512 - 32;
                     }

                     for (int var19 = var2; var4 != var19; var19 += 32) {
                        if (var19 != this.s && g.g[var19] <= 0 && g.a[var19] != g.a[var18] && g.a[var19] > g.a[var18] ^ this.a != 0) {
                           var18 = var19;
                           var6 = true;
                           break;
                        }
                     }

                     if (var18 != this.s) {
                        this.b(var18, var6);
                        this.as = 1;
                     } else {
                        this.as = 4;
                     }

                     if (g.g[this.a] == null && (this.a != 0 || this.k >= g.e[this.a] - 1280) && (this.a != 1 || this.k <= g.e[this.a] + 1280)) {
                        this.ax = 83;
                     } else {
                        this.ax = 111;
                     }
                  }
               } else {
                  int var17;
                  if ((this.j & 4) != 0) {
                     var17 = g.h[this.a][1];
                  } else if ((this.j & 16) != 0) {
                     var17 = g.h[this.a][2];
                  } else {
                     var17 = this.v;
                  }

                  this.a(var17, this.w, true, true);
                  if (i.g(var17 - this.k, this.w - this.l) < 1280) {
                     this.as = 9;
                     this.ax = 33;
                  } else {
                     this.as = 1;
                     this.ax = 83;
                  }
               }
            } else {
               int var5;
               if (g.f[0] == this) {
                  var5 = g.i[0];
               } else {
                  var5 = g.i[1];
               }

               if (this.s == var5) {
                  this.ax = 33;
                  this.as = 4;
               } else {
                  this.b(var5, true);
                  if (i.g(g.s - this.k, g.t - this.l) < 1280 && g.g[this.a] == null && g.d.ax != 111) {
                     this.ax = 83;
                  } else {
                     this.ax = 111;
                  }

                  this.as = 1;
               }
            }
         } else {
            this.b(var4 + var1 + var2, false);
            this.ax = 111;
            this.as = 1;
         }
      }
   }

   private final void w() {
      if (g.c[this.a] == this) {
         this.a(1, true);
      } else if (g.d[this.a] == this) {
         this.a(14, true);
      } else if (g.i == this.a) {
         this.a(16, true);
      } else {
         if (this.b != null) {
            if ((b.q & 3) == 0) {
               int var1;
               int var2;
               if (this.b == g.d[1 - this.a]) {
                  var1 = g.g[1 - this.a][0];
                  var2 = g.g[1 - this.a][1];
                  int var17 = g.d[this.a][4];
                  Object var12 = null;
                  this.ax = var17;
               } else {
                  var1 = this.b.k;
                  var2 = this.b.l;
                  if (g.g[1 - this.a] == null && !(this.a == 1 ^ this.k >= this.b.k)) {
                     int var16 = i.b(i.a(this.b.q, 33), g.d[this.a][4]);
                     Object var11 = null;
                     this.ax = var16;
                  } else {
                     int var4 = g.d[this.a][4];
                     Object var3 = null;
                     this.ax = var4;
                  }
               }

               short var13;
               if (this.a == 0) {
                  var13 = -13440;
               } else {
                  var13 = 13440;
               }

               int var5;
               int var18;
               int var10000;
               var13 -= var1;
               var18 = 0 - var2;
               var5 = i.h(var13, var18);
               c var6 = this;
               label91:
               if (g.v != 10 && g.v != 6 && g.v != 9) {
                  int var7 = 0;
                  if ((var6.j & 6) != 0) {
                     var7 = g.d[var6.a][1];
                  } else if ((var6.j & 56) != 0) {
                     var7 = g.d[var6.a][2];
                  } else {
                     if ((var6.j & 192) == 0) {
                        var10000 = 0;
                        break label91;
                     }

                     var7 = g.d[var6.a][3];
                  }

                  var10000 = var7 + (512 - (var6.a[2] << 5));
               } else {
                  var10000 = (var6.j & 6) != 0 ? 768 : ((var6.j & 56) != 0 ? 768 : ((var6.j & 192) != 0 ? 768 : 0));
               }

               int var20 = var10000;
               var13 = var13 * var20 / var5;
               var18 = var18 * var20 / var5;
               var1 += var13;
               var2 += var18;
               this.a(var1, var2, true, true);
               this.as = 1;
            }
         } else {
            if (g.v == 6) {
               this.a(30, true);
               return;
            }

            this.a(this.v, this.w, true, true);
            if (g.g[1 - this.a] == null && i.h(this.v - this.k, this.w - this.l) <= 2560 && e.a != g.e[1 - this.a]) {
               this.ax = 33;
               this.as = 9;
            } else {
               this.ax = g.d[this.a][4];
               this.as = 1;
            }
         }

         int var9 = this.az;
         if (this.a == 0 && var9 < -12032) {
            var9 = -12032;
            this.as = 1;
         } else if (this.a == 1 && var9 > 12032) {
            var9 = 12032;
            this.as = 1;
         }

         this.a(var9, this.aA, true, true);
      }
   }

   private final void x() {
      if (g.v == 2) {
         this.a(16, true);
      } else if (g.c == null) {
         this.a(0, 0, false, false);
      } else {
         int var1 = this.k;
         int var2 = this.l;
         boolean var3 = false;
         if (g.c.k > e.a ^ this.k < e.a) {
            if (this.k < e.a) {
               var3 = true;
               var1 = e.a + 768;
            } else if (this.k > e.a) {
               var3 = true;
               var1 = e.a - 768;
            }
         }

         if (e.b > 0) {
            if (g.c.l > e.b - 2560 ^ this.l < e.b - 2560) {
               if (this.l > e.b - 2560) {
                  var3 = true;
                  var2 = e.b - 3840;
               } else if (this.l < e.b - 2560) {
                  var3 = true;
                  var2 = e.b - 1280;
               }
            }
         } else if (g.c.l > e.b + 2560 ^ this.l < e.b + 2560) {
            if (this.l < e.b + 2560) {
               var3 = true;
               var2 = e.b + 3840;
            } else if (this.l > e.b + 2560) {
               var3 = true;
               var2 = e.b + 1280;
            }
         }

         if (var3) {
            this.a(var1, var2, true, true);
         }

         if (this.a == b.j || b.b) {
            if (this.ao != 0) {
               this.ao--;
               return;
            }

            if ((b.c[8 + this.a] & 393216) != 0) {
               g.c[this.a].a(26, false);
               g.c[this.a] = this;
               this.a(6, true);
            }
         }
      }
   }

   private final void y() {
      if (e.i != 0) {
         this.a(16, true);
      } else {
         if (g.b != null) {
            g.b.a(this.k, this.l, 0, 528, 199, false);
            if (g.b.a(0)) {
               boolean var8 = false;
               Object var7 = null;
               this.ax = 0;
               this.a(0, 0, false, false);
               return;
            }

            int var1 = g.a(g.b.k, (int)g.b.l);
            byte var2;
            if (e.b > 0) {
               var2 = 1;
            } else {
               var2 = -1;
            }

            byte var3;
            if (this.a == 0) {
               var3 = 1;
            } else {
               var3 = -1;
            }

            for (byte var4 = 0; var4 < g.a.length; var4 += 2) {
               int var5 = var3 * g.a[var4];
               int var6 = var2 * g.a[var4 + 1];
               g.d(var1 + var5 + (var6 << 5));
               if (i.a(g.s) < 13440) {
                  g.b.a(g.s, g.t, 0, 528, 199, false);
                  if (g.b.a(0)) {
                     this.ax = 83;
                     this.a(g.s, g.t, true, true);
                     return;
                  }
               }
            }
         }
      }
   }

   private final void z() {
      boolean var1;
      switch (g.v) {
         case 6:
            var1 = e.a > -10624 && e.a < 10624 || g.d[this.a] == this;
            break;
         case 10:
            var1 = g.a != null;
            break;
         default:
            var1 = true;
      }

      if (var1) {
         this.a(16, false);
      } else if ((this.J & 1) == 0) {
         this.a(this.k + e[this.J], this.l + e[this.J + 1], true, true);
         this.J++;
      } else {
         if (this.aB < 256) {
            if (this.ao != 0) {
               this.ao--;
               return;
            }

            this.ao = i.c(0, 18);
            this.J = ++this.J % e.length;
         }
      }
   }

   private final void A() {
      if (this.ao != 0) {
         this.ao--;
      } else if (g.x >= 3) {
         this.k(10);
      }
   }

   private final void B() {
      if (e.k != 0) {
         this.ax = 0;
      } else if (!this.g()) {
         if ((this.B & 4) != 0) {
            if (this.ao < 4) {
               this.ao++;
            } else {
               this.ao = 0;
               this.a(this.a(1100, 355, false, false));
            }
         } else {
            int var1;
            int var2;
            if (g.d[this.a] == this) {
               var1 = g.g[this.a][0];
               var2 = g.g[this.a][1];
               if ((var1 - this.k) * i.c(this.r) + (var2 - this.l) * i.b(this.r) > i.h(var1 - this.k, var2 - this.l) * X) {
                  this.ax = g.d[this.a][14];
               } else {
                  this.ax = g.d[this.a][13];
               }
            } else if (g.d[1 - this.a] != null) {
               var1 = g.g[1 - this.a][0];
               var2 = g.g[1 - this.a][1];
               this.ax = g.d[this.a][14];
            } else {
               var1 = e.a;
               var2 = e.b;
               this.ax = g.d[this.a][14];
            }

            this.a(var1, var2, true, false);
            if (!this.a()) {
               this.a(32, true);
            }
         }
      }
   }

   private final void C() {
      if (e.k != 0) {
         boolean var19 = false;
         Object var15 = null;
         this.ax = 0;
         this.aw = 2;
      } else if (!this.g()) {
         short var1;
         if (this.a == 0) {
            var1 = -13440;
         } else {
            var1 = 13440;
         }

         int var2;
         int var3;
         if (g.d[this.a] == null
            || g.d[1 - this.a] != null && g.g[this.a][3] >= g.g[1 - this.a][3] && (g.g[this.a][3] != 40 || g.g[this.a][4] >= g.g[1 - this.a][4])) {
            if (g.d[1 - this.a] != null) {
               var2 = g.d[1 - this.a].k;
               var3 = g.d[1 - this.a].l;
            } else {
               var2 = e.a;
               var3 = e.b;
            }
         } else {
            var2 = g.d[this.a].k;
            var3 = g.d[this.a].l;
         }

         var2 -= var1;
         this.f(this.k + var2, this.l + var3);
         if (this.o * var1 > 0) {
            boolean var5 = false;
            Object var4 = null;
            this.ax = 83;
         } else {
            int var16 = g.d[this.a][13];
            Object var12 = null;
            this.ax = var16;
         }

         if (i.a(var2) < 256 && i.a(var3) < 256) {
            this.a(this.Z, this.aa, false, false);
         } else {
            int var13;
            if ((this.a == 0 && e.a < g.e[1] + 256 || this.a == 1 && e.a > g.e[0] - 256) && g.d[1 - this.a] != null && (g.d[1 - this.a].B & 2) != 0) {
               var13 = g.d[this.a][15];
            } else if ((this.a != 0 || g.e[1] <= -2560) && (this.a != 1 || g.e[0] >= 2560)) {
               if (this.a == 0 && g.e[1] < -7680 || this.a == 1 && g.e[0] > 7680) {
                  if (b.a == 64) {
                     var13 = 384;
                  } else {
                     var13 = 768;
                  }
               } else {
                  int var17;
                  if (this.a == 0) {
                     var17 = (2560 + g.e[1] << 8) / -5120;
                  } else {
                     var17 = (2560 - g.e[0] << 8) / -5120;
                  }

                  var13 = 3072 + (var17 * -2304 >> 8);
               }
            } else {
               var13 = 3072;
            }

            var2 >>= 4;
            var3 >>= 4;
            int var18 = var2 << 10 >> 8;
            int var6 = var3 * var13 >> 8;
            int var14;
            var1 = ((var14 = (var13 << 10) / i.e(var18 * var18 + var6 * var6)) * var2 >> 8) + var1;
            var2 = var14 * var3 >> 8;
            this.a(var1, var2, true, true);
            if (b.q >= ab + (2 * (15 - this.a[5]) >> 2) && this.a()) {
               this.a(33, true);
            }
         }
      }
   }

   private final void D() {
      if (this.ao != 0) {
         this.ao--;
      } else {
         if (aJ == 0) {
            this.k(2);
         }
      }
   }

   private final void E() {
      this.at = -1;
      this.o = 0;
      this.p = 0;
      this.f(0, this.l);
      this.as = 1;
      this.ax = 55;
      if (this.a == 0) {
         this.a(-12288, this.l, true, true);
      } else {
         this.a(12288, this.l, true, true);
      }

      e.a = this;
      e.c = 31;
      if (this.G != 10) {
         this.ao = 0;
      }

      if (g.v == 2 || g.v == 6) {
         g.a(this.a, false);
         g.e(8);
      }
   }

   private final void F() {
      this.ao++;
      int var1 = i.c(this.r);
      if ((this.a != 0 || var1 > i.c(32)) && (this.a != 1 || var1 < -i.c(32))) {
         if ((this.a != 0 || this.k <= -11776) && (this.a != 1 || this.k >= 11776)) {
            if (this.ao > 54) {
               if (g.v == 2) {
                  this.a(32, true);
                  return;
               }

               if (g.v == 8 && (i.c(0, 4) != 0 || !this.a(e.c, 199, 2, 32))) {
                  this.a(32, false);
                  return;
               }
            } else if (g.c[this.a] == this) {
               this.a(10, true);
            }
         } else {
            this.at = -2;
         }
      }
   }

   private final void G() {
      if (this.I != 10 && this.I != 35) {
         this.aw = 2;
         this.at = 0;
         if (g.v == 8) {
            g.e(2);
         }
      }
   }

   private final void H() {
      if (f) {
         this.at = -2;
         if (this.a == 0) {
            this.a(-13184, 0, true, true);
         } else {
            this.a(13184, 0, true, true);
         }
      }

      if (g.b != null) {
         if (ae == 0) {
            if (this.ao != 0) {
               this.ao--;
               this.f();
            } else {
               this.a(32, true);
            }
         } else {
            if ((ae == 1 || ae == 2) ^ this.a == 0) {
               this.ac = this.r - 64 & 0xFF;
            } else {
               this.ac = this.r + 64 & 0xFF;
            }

            this.ad = 256;
            switch (ae) {
               case 1:
                  this.a(38, 35, 38);
                  return;
               case 2:
                  this.a(38, 34, 38);
                  return;
               case 3:
                  this.a(38, 36, 38);
                  return;
               case 4:
                  this.a(38, 33, 38);
            }
         }
      }
   }

   public final void a(int var1, boolean var2) {
      if (var1 != 38 && var1 != 19) {
         if (this.I == 38 && !var2) {
            this.an = var1;
         } else {
            this.I = var1;
            if (b.a == 32 && 7 <= g.m && this.a == b.k && b.k == g.i && (17 == var1 || 13 == var1)) {
               this.I = 30;
               return;
            }
         }
      }
   }

   public final void a(boolean var1) {
      if (var1) {
         if ((var1 = i.c(0, 6)) < 2) {
            if (var1 == 0) {
               this.K = 0;
               return;
            }

            this.K = 1;
            return;
         }

         if (var1 >= 4) {
            this.K = 5;
            return;
         }
      } else if (i.c(0, 5) == 0) {
         this.K = 1;
         return;
      }

      this.K = 3;
   }

   private final void I() {
      if (this.at != -1) {
         if (g.v != 16 && c != null && c != this) {
            if (this.aB > this.ax || c.at != -1) {
               int var1 = (this.e & 3) << 6;
               if (M > 0) {
                  var1 = -var1;
               }

               this.a(this.az, c.l + var1, true, true);
               return;
            }
         } else if (this.aB > this.ax) {
            return;
         }

         this.at = -1;
         this.o = 0;
         this.p = 0;
      }
   }

   private final void k(int var1) {
      this.I = 19;
      ap = var1;
   }

   private final void J() {
      if ((this.at & 1) != 0) {
         if (b.f != 0 || g.a != null) {
            return;
         }

         boolean var2 = false;
         Object var1 = null;
         this.at = -2;
      }

      byte var5;
      if (g.c == 4 || g.c == 5) {
         var5 = 29;
      } else if ((this.j & 1) != 0) {
         var5 = 32;
      } else {
         var5 = 16;
      }

      this.c();
      switch (ap) {
         case 0:
            this.a(0, 355, 0, var5);
            return;
         case 1:
            int var9;
            short var12;
            if ((var9 = 256 + (b[6 + this.a] << 8 >> 8)) > 355) {
               var12 = 2000;
            } else {
               var12 = 1100;
            }

            this.b(var12, var9, var5);
            return;
         case 2:
            if (i.c(0, 4) != 0 || !this.a(0, 355, 2, var5)) {
               this.a(var5, false);
               return;
            }
            break;
         case 3:
            int var8 = this.r;
            this.r = aq;
            if (this.k < 0 ^ this.l > 0) {
               this.r -= 25;
            } else {
               this.r += 25;
            }

            this.a(1400, 256 + (b[6 + this.a] << 8 >> 8), var5);
            this.r = var8;
            return;
         case 4:
            int var7 = this.r;
            if (this.k < 0 ^ this.l > 0) {
               this.r -= 25;
            } else {
               this.r += 25;
            }

            this.a(1400, 512, 0, var5);
            this.r = var7;
            return;
         case 5:
            this.g(var5);
            return;
         case 6:
            this.a(false, -1, var5);
            return;
         case 7:
            if ((this = this).b()) {
               int var6;
               if (b[6 + this.a] < 153) {
                  var6 = 355 + (b[6 + this.a] * 118 >> 8);
               } else {
                  var6 = 426;
               }

               int var3;
               if (b[6 + this.a] <= 153) {
                  var3 = 28 + (b[6 + this.a] * 47 >> 8);
               } else {
                  var3 = 66 + ((b[6 + this.a] - 153) * 69 >> 8);
               }

               ag = i.c(this.r);
               ah = i.b(this.r);
               ai = var3;
               if ((var3 = i.b(ag, ah, ai)) != 0) {
                  var3 = (var6 << 8) / var3;
                  ag = ag * var3 >> 8;
                  ah = ah * var3 >> 8;
                  ai = ai * var3 >> 8;
                  aj = var6;
                  this.d(var5);
               }
            }

            return;
         case 8:
            this.a(0, 355, 0, var5);
            return;
         case 9:
            this.b(1100, 256 + (b[6 + this.a] * 142 >> 8), var5);
            return;
         case 10:
            if (this.a == 0 && this.k < 4480 || this.a == 1 && this.k > -4480 || !this.a(true, 0, var5)) {
               this.a(1100, 355, 0, var5);
               return;
            }
            break;
         default:
            this.a(var5, true);
      }
   }

   public static final void g() {
      b.a(0, 866);
      int var3 = 0;
      var3++;
      int var10000 = (b.a[0] & 255) << 8;
      var3++;
      short var0;
      a = new short[var0 = (short)(var10000 | b.a[1] & 0xFF)][][];

      for (int var4 = 0; var4 < var0; var4++) {
         short var1 = (short)((b.a[var3++] & 255) << 8 | b.a[var3++] & 0xFF);
         a[var4] = new short[var1][];
         short var2 = (short)((b.a[var3++] & 255) << 8 | b.a[var3++] & 0xFF);

         for (int var5 = 0; var5 != var1; var5++) {
            a[var4][var5] = new short[var2];

            for (int var6 = 0; var6 < var2; var6++) {
               a[var4][var5][var6] = (short)((b.a[var3++] & 255) << 8 | b.a[var3++] & 0xFF);
            }
         }
      }
   }

   private final void K() {
      boolean var1 = this.a.a();
      int var4 = null;
      int var2 = this.a.h;
      boolean var3 = false;
      switch (this.O) {
         case 0:
         case 1:
         case 2:
         case 3:
            if (var1 && e.a == this) {
               this.C = this.o >> 1;
               this.D = this.p >> 1;
               this.E = 0;
               e.a(this, false);
            }

            this.i(-1);
            break;
         case 4:
         case 5:
            if (var2 == 3) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.q;
               }

               var3 = true;
            } else if (var2 == 12) {
               this.a.a(2, true);
            }
            break;
         case 6:
            if (var2 == 4) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.q;
               }

               var3 = true;
            }
            break;
         case 7:
            if (var2 == 4) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.q;
               }

               var3 = true;
            }
            break;
         case 8:
            if (var2 == 5) {
               if ((this.B & 4) != 0) {
                  e.a(this, true);
                  ab = b.q;
               }

               var3 = true;
            }
            break;
         case 9:
            if (var2 <= 1) {
               this.o();
               if (var2 == 1) {
                  if ((this.B & 4) != 0) {
                     e.a(this, true);
                     ab = b.q;
                  }

                  var3 = true;
               }
            }
            break;
         case 10:
            if (var2 == 12) {
               this.a.a(1, true);
            }
            break;
         case 11:
            if (var2 == 14 && e.a == this) {
               e.a(this, true);
            }
            break;
         case 12:
            if (var2 == 13 && e.a == this) {
               e.a(this, false);
            }
            break;
         case 13:
            var4 = g.b.length;

            while (var4-- > 0) {
               c var33;
               if ((var33 = g.b[var4]) != this && (var33.j & 1) == 0 && (var33.H != 38 || var33.O != 14 && var33.O != 10)) {
                  int var55 = this.k - var33.k;
                  int var64 = this.l - var33.l;
                  if (i.h(var55, var64) < 480) {
                     if (var33.a != this.a) {
                        if (e.a != this && var33.H == 38 && var33.O == 21 && 32 != b.a) {
                           g.a(this, this.k, this.l, 1);
                           var33.a(38, 14, 18);
                        } else {
                           var33.a(38, 10, 18);
                        }
                     } else {
                        var33.a(38, 10, 18);
                     }
                  }
               }
            }

            this.B |= 8;
            if (this.t < 480 && e.c < 140) {
               e.a = this;
               e.h = 0;
               e.i = 0;
               e.j = 0;
            }

            if (var1) {
               if (e.a != this) {
                  this.a(38, 30, 32);
                  return;
               }

               this.a(38, 30, 35);
               return;
            }
            break;
         case 14:
            if (var1) {
               this.a(38, 30, this.an);
               return;
            }

            if (var2 >= 12) {
               if (var2 == 15) {
                  this.a.a(18, true);
               }
            } else {
               this.k = this.k + this.o;
               this.l = this.l + this.p;
            }
            break;
         case 15:
            if (var2 <= 1) {
               this.o();
               if (var2 == 1) {
                  if ((this.B & 4) != 0) {
                     e.a(this, true);
                     ab = b.q;
                  }

                  var3 = true;
               }
            }
            break;
         case 16:
            if (var2 <= 3) {
               this.o();
               this.B |= 8;
               if (var2 == 3) {
                  if (e.c >= 405 && e.c <= 468 && this.t <= 240) {
                     e.a(this, true);
                     ab = b.q;
                  }

                  var3 = true;
               }
            }
            break;
         case 17:
            if (var2 <= 3) {
               this.o();
               this.B |= 8;
               if (var2 == 3) {
                  if (e.c > 405 && e.c <= 530 && this.t <= 240) {
                     e.a(this, true);
                     ab = b.q;
                  }

                  var3 = true;
               }
            }
            break;
         case 18:
            if (var1) {
               this.a(38, 30, this.an);
               return;
            }

            this.k = this.k + this.o;
            this.l = this.l + this.p;
            if (var2 <= 9) {
               this.B |= 8;
               if (var2 >= 4) {
                  boolean var22 = false;
                  int var32 = 61440 / this.q;
                  int var54 = this.k + (this.o * var32 >> 8);
                  int var63 = this.l + (this.p * var32 >> 8);
                  if (i.h(e.a - var54, e.b - var63) <= 200) {
                     if (var2 < 6) {
                        if (e.c >= 312 && e.c <= 405) {
                           var22 = true;
                        }
                     } else if (var2 < 8) {
                        if (e.c >= 140 && e.c <= 312) {
                           var22 = true;
                        }
                     } else if (e.c >= 72 && e.c <= 202) {
                        var22 = true;
                     }
                  }

                  if (var22) {
                     e.a(this, true);
                     ab = b.q;
                     var3 = true;
                  }

                  if (var2 <= 9 && g.a != this) {
                     var3 = true;
                  }
               }
            } else if (this.q >= 33) {
               this.o >>= 1;
               this.p >>= 1;
               this.q >>= 1;
            } else {
               this.q = 0;
               this.o = 0;
               this.p = 0;
            }
            break;
         case 19:
            if (var2 <= 3) {
               this.B |= 8;
               if (var2 == 3) {
                  if (e.c > 0 && e.c <= 405 && this.t <= 240) {
                     e.a(this, true);
                     ab = b.q;
                  }

                  var3 = true;
               }
            }
            break;
         case 20:
            this.B |= 8;
            if (var1) {
               this.a(38, 30, this.an);
               return;
            }

            if (var2 == 6) {
               if (e.c > 405 && e.c < 468 && this.t <= 240 && i.c(0, 4) != 0) {
                  e.a(this, true);
                  ab = b.q;
               }

               var3 = true;
            }
            break;
         case 21:
            if (var2 == 4) {
               var4 = i.c(this.r);
               int var31 = i.b(this.r);
               Object var72 = null;
               int var53;
               int var62;
               if (this.a.c >> 1 == 37 ^ i.c(this.r) < 0) {
                  var53 = var4 - var31 >> 1;
                  var62 = var31 + var4 >> 1;
               } else {
                  var53 = var4 + var31 >> 1;
                  var62 = var31 - var4 >> 1;
               }

               this.o = var53 * 111 >> 8;
               this.p = var62 * 111 >> 8;
               ab = b.q;
               if ((this.B & 4) != 0) {
                  this.j(17);
                  e.a = this;
                  e.c = 36;
               }

               var3 = true;
            }

            if (var2 < 2 || var2 >= 6) {
               this.k = this.k + this.o;
               this.l = this.l + this.p;
            }

            if (var2 > 4) {
               this.i(-1);
            }

            if (var1 && e.a == this) {
               if ((var4 = (this.a[1] >> 2) - 1) < 0) {
                  var4 = 0;
               }

               this.C = this.o + (this.o >> var4);
               this.D = this.p + (this.p >> var4);
               this.E = 0;
               e.a(this, true);
            }
         case 22:
         case 30:
         default:
            break;
         case 23:
            if (var2 >= 1 && this.t <= 276 && e.c <= 72 && this.l(2)) {
               if (g.b != null && g.b != this) {
                  var4 = this.k - g.b.k;
                  int var30 = this.l - g.b.l;
                  int var10000 = i.h(var4, var30);
                  boolean var52 = false;
                  if (var10000 <= 640) {
                     if (32 != b.a && i.c(this.r) * i.c(g.b.r) + i.b(this.r) * i.b(g.b.r) > 0 && g.a[g.l][12] > 0 && i.c(0, g.a[g.l][12]) == 0) {
                        g.a(this, this.k, this.l, 0);
                     }

                     g.b.a(38, 10, 18);
                  }
               }

               this.C = i.c(this.r) * 113 >> 8;
               this.D = i.b(this.r) * 113 >> 8;
               if (this.a == 0 && i.c(this.r) < 0 || this.a == 1 && i.c(this.r) > 0) {
                  this.C = -this.C;
                  this.D = -this.D;
               }

               this.E = 0;
               e.a(this, true);
               ab = b.q;
            }
            break;
         case 24:
            this.k = this.k + this.o;
            this.l = this.l + this.p;
            var4 = this.k + (i.c(this.r) * 160 >> 8);
            int var29 = this.l + (i.b(this.r) * 160 >> 8);
            if (var2 >= 1 && var2 <= 6) {
               int var48 = var4 - e.a;
               int var61 = var29 - e.b;
               var48 = i.h(var48, var61);
               if (e.a == null && var48 <= 196 && e.c <= 72) {
                  this.C = 0;
                  this.D = 0;
                  if (this.q > 0) {
                     int var69 = 28 + (this.q * 215 >> 8);
                     this.C = this.o * var69 / this.q;
                     this.D = this.p * var69 / this.q;
                  }

                  this.E = 0;
                  e.a(this, true);
               }
            }

            if (var2 <= 6) {
               this.b(var4, var29);
            }

            if (this.q > 0) {
               int var50 = this.q;
               this.q = this.q - this.ar / 6;
               if (this.q < 0) {
                  this.q = 0;
                  this.o = 0;
                  this.p = 0;
               } else {
                  var50 = (this.q << 8) / var50;
                  this.o = this.o * var50 >> 8;
                  this.p = this.p * var50 >> 8;
               }
            }
            break;
         case 25:
         case 26:
            this.k = this.k + this.o;
            this.l = this.l + this.p;
            int var45;
            if (var2 < 5) {
               var45 = var2 * 12;
            } else {
               var45 = 60;
            }

            if (this.O == 25) {
               var45 = this.r + var45;
            } else {
               var45 = this.r - var45;
            }

            int var60 = this.k + (i.c(var45) * 160 >> 8);
            var45 = this.l + (i.b(var45) * 160 >> 8);
            int var68 = var60 - e.a;
            var4 = var45 - e.b;
            var4 = i.h(var68, var4);
            if (var2 >= 2 && var2 <= 5) {
               if (e.a == null && var4 <= 196 && e.c <= 72) {
                  e.a(var60, var45, 36, false);
                  this.C = 0;
                  this.D = 0;
                  this.E = 0;
                  e.a(this, true);
               }

               this.b(var60, var45);
            }

            if (var2 <= 5) {
               var4 = this.q;
               this.q = this.q - this.ar / 5;
               if (this.q <= 0) {
                  this.q = 0;
                  this.o = 0;
                  this.p = 0;
               } else {
                  var4 = (this.q << 8) / var4;
                  this.o = this.o * var4 >> 8;
                  this.p = this.p * var4 >> 8;
               }
            }
            break;
         case 27:
            if (var2 == 3) {
               this.B |= 8;
               e.a(this, false);
            }
            break;
         case 28:
            if (e.c < 268 && this.t < 240) {
               e.a = this;
               e.h = 0;
               e.i = 0;
               e.j = 0;
            }

            if (var1) {
               if (e.a != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 29:
            if (e.a != this && var2 >= 2 && e.c > 12 && e.c < 533 && this.t < 240) {
               e.a = this;
               e.h = 0;
               e.i = 0;
               e.j = 0;
            }

            if (var1) {
               if (e.a != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 31:
            if (var2 == 2) {
               if (e.c > 277 && e.c < 674 && this.t < 240) {
                  e.a(this);
               }
            } else if (var1) {
               if (e.a != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 32:
            if (var2 == 6) {
               if (e.c > 418 && e.c < 687 && this.t < 240) {
                  e.a(this);
               }
            } else if (var1) {
               if (e.a != this) {
                  this.an = 32;
               } else {
                  this.an = 35;
               }
            }
            break;
         case 33:
         case 34:
         case 35:
         case 36:
            this.B |= 8;
            var4 = i.c(this.ac);
            int var5 = i.b(this.ac);
            int var6;
            if (var4 >= 0) {
               var6 = var4;
            } else {
               var6 = -var4;
            }

            if (var5 >= 0) {
               if (var5 < var6 >> 1) {
                  var6 = 2;
               } else {
                  var6 = 3;
               }
            } else if (var5 > -(var6 >> 1)) {
               var6 = 2;
            } else {
               var6 = 1;
            }

            var6--;
            if (this.O != 34 && this.O != 33) {
               var6 = 60 + (var6 << 4) + var2;
            } else {
               var6 = 0 + var6 * 20 + var2;
            }

            var6 = (g.b[var6] * this.ad >> 8) * g.d[this.a][17] >> 8;
            this.k += var6 * var4 >> 8;
            this.l += var6 * var5 >> 8;
            if (i.c(this.r) * e.h + i.b(this.r) * e.i < 0 && g.a != this) {
               var5 = var2;
               c var13 = this;
               var6 = null;
               var6 = this.a.a;
               int var7 = 0;
               int var8;
               if (var13.am == 0) {
                  var8 = var13.am;
               } else if (var13.am < 4) {
                  var8 = var13.am - 1;
               } else {
                  var8 = var13.am - 2;
               }

               int var9 = null;
               if (var13.a.c >> 1 == 59) {
                  var7 = 288 + var8 * 60 + var6 * 6;
               } else if (var13.a.c >> 1 == 58) {
                  var7 = 108 + var8 * 60 + var6 * 6;
               } else if (var13.a.c >> 1 == 60) {
                  var7 = 612 + var8 * 48 + var6 * 6;
               } else if (var13.a.c >> 1 == 57) {
                  var7 = 468 + var8 * 48 + var6 * 6;
               }

               var6 = var7 + 3;
               var8 = g.b[var6];
               var9 = g.b[var6 + 1];
               int var42 = g.b[var6 + 2];
               int var10 = g.b[var7];
               int var11 = g.b[var7 + 1];
               int var57 = g.b[var7 + 2];
               if (var13.a == 1) {
                  var8 = -var8;
                  var10 = -var10;
               }

               var42 = (var42 << 16) / 4197;
               var9 = var13.l + (var9 * -37744 << 8) / (var9 * 208 + 77482682 >> 8);
               var8 = var13.k + var8 * (var9 * 208 - -9662464) / 520018;
               var57 = (var57 << 16) / 4197;
               var11 = var13.l + (var11 * -37744 << 8) / (var11 * 208 + 77482682 >> 8);
               var10 = var13.k + var10 * (var11 * 208 - -9662464) / 520018;
               e = var8 + var10 >> 1;
               e.f = var9 + var11 >> 1;
               e.g = var42 + var57 >> 1;
               if ((e.a - var10) * (var8 - var10) + (e.b - var11) * (var9 - var11) + (e.c - var57) * (var42 - var57) > 0
                  && (e.a - var8) * (var10 - var8) + (e.b - var9) * (var11 - var9) + (e.c - var42) * (var57 - var42) > 0
                  && i.a(var10, var11, var57, var8, var9, var42, e.a, e.b, e.c, g.d[var13.a][16])) {
                  if ((var13.O != 34 && var13.O != 33 || var5 >= 11) && i.b(e.h, e.i, e.j) <= 256) {
                     e.a = var13;
                     e.h = 0;
                     e.i = 0;
                     e.j = 0;
                     e.a = e.e;
                     e.b = e.f;
                     e.c = e.g;
                  } else {
                     var5 = var8 - var10;
                     var42 = var9 - var11;
                     var57 = i.h(e.h, e.i);
                     var5 = i.e(var5, var42);
                     if ((var13.a.c >> 1 == 59 || var13.a.c >> 1 == 60) ^ var13.a == 1) {
                        var5 -= 32;
                     } else {
                        var5 += 32;
                     }

                     e.h = i.c(var5) * (var57 >> 1) >> 8;
                     e.i = i.b(var5) * (var57 >> 1) >> 8;
                     g.a(var13);
                     g.a[var13.a] = false;
                  }
               }
            }

            if (var1) {
               if (e.a == this && g.y == 0) {
                  this.a(38, 30, 35);
                  return;
               }

               this.a(38, 30, 33);
               return;
            }
      }

      if (this.O <= 13) {
         short var24 = a[this.O][var2][0];
         short var34 = a[this.O][var2][1];
         int var56 = i.c(this.r);
         int var65 = i.b(this.r);
         this.k += var56 * var24 - var65 * var34 >> 8;
         this.l += var65 * var24 + var56 * var34 >> 8;
         var1 = var2 == a[this.O].length - 1;
      }

      if (var3 && g.c[this.a] == this) {
         c(this.a);
      }

      if (var1) {
         this.a(this.an, true);
      }
   }

   private final void L() {
      switch (this.O) {
         case 0:
         case 1:
         case 2:
         case 3:
            this.r = i.e(this.o, this.p);
         case 4:
         case 5:
         case 7:
         case 9:
         case 11:
         case 12:
         case 13:
         case 15:
         case 16:
         case 17:
         case 19:
         case 22:
         case 24:
         case 27:
         default:
            break;
         case 6:
         case 8:
            this.r = i.e(this.C, this.D);
            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 10:
         case 14:
         case 23:
         case 28:
         case 29:
         case 30:
            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 18:
            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 20:
            if (i.c(this.r) >= 0) {
               this.r = 128;
            } else {
               this.r = 0;
            }

            this.o = 0;
            this.p = 0;
            this.q = 0;
            break;
         case 21:
            this.r = i.e(this.o, this.p);
            if (g.b == this) {
               if (g.c[this.a] == this) {
                  this.a(2, true);
               } else {
                  this.a(15, true);
               }
            }
            break;
         case 25:
            this.r = i.e(-i.b(this.r), i.c(this.r));
            break;
         case 26:
            this.r = i.e(i.b(this.r), -i.c(this.r));
      }

      this.O = -1;
   }

   public final void a(int var1, int var2, int var3) {
      if (this.H != 38 || var2 != this.O) {
         switch (var2) {
            case 0:
               if (!this.a.a(6, 0)) {
                  this.r = i.e(this.o, this.p);
                  return;
               }

               this.a.a(1, true);
               if ((this.B & 4) != 0) {
                  this.j(17);
                  e.a = this;
                  e.c = 36;
                  ab = b.q;
               }
               break;
            case 1:
               if (!this.a.a(8, 0)) {
                  this.r = i.e(this.o, this.p);
                  return;
               }

               this.a.a(1, true);
               if ((this.B & 4) != 0) {
                  e.a = this;
                  e.c = 36;
                  ab = b.q;
               }
               break;
            case 2:
            case 3:
               byte var14;
               if (i.c(this.r) < 0 ^ var2 == 2) {
                  var14 = 29;
               } else {
                  var14 = 30;
               }

               if (!this.a.a(var14, 0)) {
                  this.r = i.e(this.o, this.p);
                  return;
               }

               this.a.a(1, true);
               if ((this.B & 4) != 0) {
                  this.j(17);
                  e.a = this;
                  e.c = 36;
                  ab = b.q;
               }
               break;
            case 4:
            case 5:
               this.a.a(11, 0);
               this.a.a(1, true);
               break;
            case 6:
               if (i.c(this.r) * ah > i.b(this.r) * ag ^ i.c(this.r) < 0) {
                  this.a.a(17, 0);
               } else {
                  this.a.a(18, 0);
               }

               this.a.a(1, true);
               break;
            case 7:
               this.a.a(19, 0);
               this.a.a(1, true);
               break;
            case 8:
               if (i.c(this.r) * ah > i.b(this.r) * ag ^ i.c(this.r) < 0) {
                  this.a.a(20, 0);
               } else {
                  this.a.a(21, 0);
               }

               this.a.a(1, true);
               break;
            case 9:
               this.a.a(10, 0);
               this.a.a(1, true);
               break;
            case 10:
               if (!this.a.a(13, 0)) {
                  return;
               }

               this.a.a(2, true);
               break;
            case 11:
               this.a.a(50, 0);
               this.a.a(1, true);
               break;
            case 12:
               this.a.a(51, 0);
               this.a.a(1, true);
               break;
            case 13:
               this.a.a(61, 0);
               this.a.a(1, true);
               break;
            case 14:
               if (!this.a.a(14, 0)) {
                  return;
               }

               this.a.a(2, true);
               if (this.q < 33) {
                  this.q = 33;
               } else if (this.q > 83) {
                  this.q = 83;
               }

               this.q = this.q * 18 / 18;
               this.o = i.c(this.r) * this.q >> 8;
               this.p = i.b(this.r) * this.q >> 8;
               break;
            case 15:
               this.a.a(9, 0);
               this.a.a(1, true);
               break;
            case 16:
               if (i.c(this.r) >= 0 ^ this.C < 0) {
                  this.a.a(25, 0);
               } else {
                  this.a.a(26, 0);
               }

               this.a.a(1, true);
               break;
            case 17:
               if (i.c(this.r) >= 0 ^ this.C < 0) {
                  this.a.a(24, 0);
               } else {
                  this.a.a(27, 0);
               }

               this.a.a(1, true);
               break;
            case 18:
               e.a(4);
               var1 = e.e - this.k;
               int var15 = e.f - this.l;
               int var17;
               if ((var17 = i.h(var1, var15)) == 0) {
                  this.o = 83 * i.c(this.r) >> 8;
                  this.p = 83 * i.b(this.r) >> 8;
               } else {
                  var17 = 21248 / var17;
                  this.o = var1 * var17 >> 8;
                  this.p = var15 * var17 >> 8;
               }

               this.q = 83;
               this.a.a(28, 0);
               this.a.a(1, true);
               break;
            case 19:
               this.a.a(35, 0);
               this.a.a(1, true);
               break;
            case 20:
               this.a.a(36, 0);
               this.a.a(1, true);
               break;
            case 21:
               this.a.a(37, 0);
               var1 = i.c(this.r);
               int var4 = i.b(this.r);
               c var5 = null;
               int var6 = 8388607;

               int var7;
               for (int var19 = (var7 = 11 - this.b) + 11; var7 != var19; var7++) {
                  c var9;
                  int var10 = (var9 = g.b[var7]).k - this.k;
                  int var11 = var9.l - this.l;
                  if (var1 * var10 + var4 * var11 > 0) {
                     var10 = i.h(var10, var11);
                     if (var5 == null || var10 < var6) {
                        var5 = var9;
                        var6 = var10;
                     }
                  }
               }

               boolean var16;
               if (var5 == null) {
                  if (this.l < 0) {
                     var16 = true;
                  } else {
                     var16 = false;
                  }
               } else if ((var5.k - this.k) * -var4 + (var5.l - this.l) * var1 < 0) {
                  var16 = true;
               } else {
                  var16 = false;
               }

               if (var16 ^ i.c(this.r) < 0) {
                  this.a.a(37, 0);
               } else {
                  this.a.a(38, 0);
               }

               this.a.a(1, true);
               break;
            case 22:
               if (!this.a.a(34, 0)) {
                  return;
               }

               this.a.a(0, true);
               break;
            case 23:
               this.a.a(33, 0);
               this.a.a(1, true);
               if (this.q != 0 && this.t >= 240) {
                  int var8 = 46080 / this.q;
                  this.k = this.k + (this.o * var8 >> 8);
                  this.l = this.l + (this.p * var8 >> 8);
                  this.l();
               }
               break;
            case 24:
               this.a.a(12, 0);
               this.a.a(1, true);
               if (this.q > 83) {
                  this.q = 83;
               }

               this.ar = 111 + (this.q * 385 >> 8);
               this.q = this.ar;
               this.o = i.c(this.r) * this.q >> 8;
               this.p = i.b(this.r) * this.q >> 8;
               ab = b.q;
               break;
            case 25:
            case 26:
               if (this.q > 83) {
                  this.q = 83;
               }

               this.ar = 111 + (this.q * 385 >> 8);
               this.q = this.ar;
               this.o = i.c(this.r) * this.q >> 8;
               this.p = i.b(this.r) * this.q >> 8;
               if (var2 == 25 ^ i.c(this.r) < 0) {
                  this.a.a(15, 0);
               } else {
                  this.a.a(16, 0);
               }

               this.a.a(1, true);
               ab = b.q;
               break;
            case 27:
               this.a.a(23, 0);
               this.a.a(1, true);
               break;
            case 28:
               this.a.a(48, 0);
               this.a.a(1, true);
               break;
            case 29:
               this.a.a(49, 0);
               this.a.a(1, true);
               break;
            case 30:
               if ((this.j & 1) == 0) {
                  this.a.a(32, 0);
                  this.a.a(2, true);
               } else {
                  this.a.a(56, 0);
                  this.a.a(1, true);
                  if (e.a == this) {
                     e.c = 218;
                  }
               }
               break;
            case 31:
               this.a.a(54, 0);
               this.a.a(1, true);
               break;
            case 32:
               this.a.a(55, 0);
               this.a.a(1, true);
               break;
            case 33:
               this.a.a(58, 0);
               this.a.a(1, true);
               break;
            case 34:
               this.a.a(59, 0);
               this.a.a(1, true);
               break;
            case 35:
               this.a.a(60, 0);
               this.a.a(1, true);
               break;
            case 36:
               this.a.a(57, 0);
               this.a.a(1, true);
               break;
            default:
               return;
         }

         if (this.H == 38) {
            this.L();
         }

         this.I = 38;
         this.O = var2;
         if (var3 != 38) {
            this.an = var3;
         } else if (this.H != 38) {
            this.an = this.H;
         }

         this.K();
      }
   }

   private final void l(int var1) {
      this.as = var1;
   }

   public final void e(int var1) {
      this.at = var1;
   }

   public static final void d(int var0, int var1) {
      f[var1] = var0;
   }

   public final void h() {
      this.aw = 2;
   }

   private final void a(c var1) {
      if (var1 != null && var1 != this) {
         this.g = var1;
         this.aw = 1;
      }
   }

   private final void f(int var1, int var2) {
      this.au = var1;
      this.av = var2;
      this.aw = 4;
   }

   private final void g(int var1, int var2) {
      int var3 = i.c(this.r) * var2 - i.b(this.r) * var1;
      int var4 = this.r;
      if (var3 > 0) {
         var4 += 16;
      } else {
         var4 -= 16;
      }

      var1 = i.c(var4) * var2 - i.b(var4) * var1;
      if (var3 > 0 && (var1 > 0 || -var1 < var3) || var3 <= 0 && (var1 < 0 || var1 < -var3)) {
         this.r = var4;
      }
   }

   private final void M() {
      if (this.aw == 1) {
         this.g(this.g.k - this.k, this.g.l - this.l);
      } else if (this.aw == 4) {
         this.g(this.au - this.k, this.av - this.l);
      } else {
         this.g(this.Z, this.aa);
      }
   }

   private final void m(int var1) {
      this.ax = var1;
   }

   public static final void f(int var0) {
      ay = var0;
   }

   private final void a(int var1, int var2, boolean var3, boolean var4) {
      this.az = var1;
      this.aA = var2;
      this.h = var3;
      this.i = var4;
      this.aB = 8388607;
   }

   private final void b(int var1, boolean var2) {
      g.d(var1);
      this.az = g.s;
      if (var2) {
         this.aA = g.t;
      } else {
         this.aA = this.w;
      }

      this.h = true;
      this.i = true;
      this.aB = 8388607;
   }

   public static final void i() {
      int var0 = 22;

      while (var0-- > 0) {
         c var1;
         (var1 = g.b[var0]).aD = 0;
         var1.aE = 0;
         var1.aF = 0;
         var1.aG = 0;
         if (var1.aC < 0) {
            var1.aC = 0;
         } else if (var1.aC > 0) {
            var1.aC--;
         } else {
            var1.aC = 2;
         }
      }

      boolean var11 = ((f[0] | f[1]) & 4) != 0;
      int var12 = 22;

      while (var12-- > 1) {
         c var2;
         if (!(var2 = g.b[var12]).a) {
            boolean var3 = var2.H == 0 || var2.H == 13;

            for (int var4 = 0; var4 < var12; var4++) {
               c var5;
               if (!(var5 = g.b[var4]).a && (var2.aC <= 0 || var5.aC <= 0)) {
                  int var6 = var5.k - var2.k;
                  int var7 = var5.l - var2.l;
                  int var8;
                  if ((var8 = i.h(var6, var7)) != 0) {
                     if (var8 <= 1600) {
                        var2.aC = -1;
                        var5.aC = -1;
                        if (var8 <= 400) {
                           int var9 = 14208 / var8;
                           int var10 = var6 * var9 >> 8;
                           var9 = var7 * var9 >> 8;
                           var2.aD -= var10;
                           var2.aE -= var9;
                           var5.aD += var10;
                           var5.aE += var9;
                        }
                     }

                     if (var2.a != var5.a) {
                        if (var11 || ((var2.as | var5.as) & 4) != 0) {
                           int var15;
                           if (var8 <= 1024) {
                              var15 = 21248 / var8;
                           } else {
                              var15 = 84992 / (var8 * var8 >> 8);
                           }

                           if (var15 != 0) {
                              int var19 = var6 * var15 >> 8;
                              var15 = var7 * var15 >> 8;
                              var2.aF -= var19;
                              var2.aG -= var15;
                              var5.aF += var19;
                              var5.aG += var15;
                              var2.aC = -1;
                              var5.aC = -1;
                           }
                        }
                     } else if (var8 <= 2048 && ((var2.j | var5.j) & 1) == 0) {
                        int var17 = var5.H == 0 || var5.H == 13;
                        if (var3 ^ var17) {
                           int var20 = 28416 / var8;
                           var17 = var6 * var20 >> 8;
                           var6 = var7 * var20 >> 8;
                           if (var3) {
                              var5.aD += var17;
                              var5.aE += var6;
                           } else {
                              var2.aD -= var17;
                              var2.aE -= var6;
                           }

                           var2.aC = -1;
                           var5.aC = -1;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static final void g(int var0) {
      byte var1;
      if (var0 == 0) {
         var1 = 0;
         g.b[0].v = -12032;
      } else {
         var1 = 11;
         g.b[11].v = 12032;
      }

      g.b[var1].w = 0;
      g.b[var1].j = 1;
      int var2 = var1 << 1;
      b[var2++] = -47;
      b[var2++] = 0;
      int var3;
      int var10000 = b.a(var3 = b.a[var0][2]);
      int var4 = 0;
      var4 = var10000 << 5;
      int var5 = b.h[var4 + 27] - b.h[var4];
      int var6 = 8388607;
      int var7 = -8388607;
      int var8 = 8388607;
      int var9 = -8388607;

      for (int var10 = 1; var10 < 11; var10++) {
         int var11 = b.h[var4++] * 40 / var5;
         int var12 = b.h[var4++] * 68 / 254;
         g.b[var10 + var1].j = 1 << b.h[var4++];
         if (var0 == 1 ^ g.b) {
            var12 = -var12;
         }

         if (var7 < var11) {
            var7 = var11;
         } else if (var6 > var11) {
            var6 = var11;
         }

         if (var9 < var12) {
            var9 = var12;
         } else if (var8 > var12) {
            var8 = var12;
         }

         b[var2++] = (byte)var11;
         b[var2++] = (byte)var12;
      }

      a[var0][0] = var7 - var6;
      a[var0][1] = var6;
      a[var0][2] = var9 - var8;
      a[var0][3] = var8;
      int var26 = (b.h[var4] & 255) << 8 | b.h[var4 + 1] & 255;
      byte var27;
      byte[] var28 = new byte[var27 = b.a[var26]];
      int[] var16 = new int[var27];

      for (int var20 = 0; var20 < var27; var20++) {
         byte var21 = b.a[++var26];
         var6 = var1 + (var21 & 15);
         var7 = var1 + ((var21 & 240) >> 4);
         var8 = b[var7 << 1] - b[var6 << 1] << 8;
         var6 = b[(var7 << 1) + 1] - b[(var6 << 1) + 1] << 8;
         var28[var20] = var21;
         var16[var20] = i.h(var8, var6);
      }

      a[var0] = var28;
      b[var0] = var16;
      a[var0] = var3;
   }

   public static final void j() {
      byte var0 = 1;

      for (int var1 = g.b.length; var1-- > 0; var0 += 2) {
         b[var0] = (byte)(-b[var0]);
         c var2;
         if (((var2 = g.b[var1]).j & 1) != 0) {
            var2.w = -var2.w;
         }
      }

      a[0][3] = -(a[0][2] + a[0][3]);
      a[1][3] = -(a[1][2] + a[1][3]);
   }

   public static final void a(int var0, int var1, int var2, int var3, int var4) {
      int[] var5 = a[var0];
      int var6;
      if (var0 == 0) {
         var6 = (var2 - var1) / var5[0];
         var1 -= var6 * var5[1];
      } else {
         var6 = (var1 - var2) / var5[0];
         var1 = var2 - var6 * var5[1];
      }

      var2 = (var4 - var3) / var5[2];
      var3 -= var2 * var5[3];
      byte var8;
      if (var0 == 0) {
         var8 = 0;
      } else {
         var8 = 11;
      }

      var4 = var8 + 11;

      while (var4-- > var8) {
         c var13;
         if (((var13 = g.b[var4]).j & 1) == 0) {
            int var7 = var8 + var13.c << 1;
            var13.v = var1 + b[var7] * var6;
            var13.w = var3 + b[var7 + 1] * var2;
         }
      }
   }

   public static final void k() {
      int var0 = g.b.length;

      while (var0-- > 0) {
         c var1;
         if (!(var1 = g.b[var0]).a) {
            var1.k = var1.v;
            var1.l = var1.w;
            var1.k = var1.k + (i.c(0, 128) - 64);
            var1.l = var1.l + (i.c(0, 128) - 64);
            var1.o = 0;
            var1.p = 0;
            var1.r = i.e(e.a - var1.k, e.b - var1.l);
         }
      }
   }

   public static final void h(int var0) {
      byte var1;
      if (var0 == 0) {
         var1 = 0;
      } else {
         var1 = 11;
      }

      int var2 = var1 + 11;

      while (var2-- > var1) {
         c var3;
         (var3 = g.b[var2]).aH = 0;
         var3.aI = 0;
      }

      byte[] var12 = a[var0];
      int[] var13 = b[var0];
      var0 = var12.length;

      while (var0-- > 0) {
         c var4 = g.b[var1 + (var12[var0] & 15)];
         c var5 = g.b[var1 + ((var12[var0] & 240) >> 4)];
         if (!var4.a && !var5.a) {
            int var6 = var5.k - var4.k;
            int var7 = var5.l - var4.l;
            int var8;
            if ((var8 = i.h(var6, var7)) != 0) {
               int var9 = var5.o - var4.o;
               int var10 = var5.p - var4.p;
               int var16;
               var6 = (var16 = (32 * ((var9 * var6 + var10 * var7) / var8) + 192 * (var8 - var13[var0])) / var8) * var6;
               var7 = var16 * var7;
               var4.aH += var6;
               var4.aI += var7;
               var5.aH -= var6;
               var5.aI -= var7;
            }
         }
      }
   }

   public static final void b(int var0, int var1, int var2, int var3, int var4) {
      if (var4 == 0) {
         aJ |= 2047;
      } else {
         aJ |= 4192256;
      }

      d[var4][0] = var0;
      d[var4][1] = var1;
      var0 = var2 - var0;
      var1 = var3 - var1;
      var2 = i.h(var0, var1);
      d[var4][2] = (var0 << 8) / var2;
      d[var4][3] = (var1 << 8) / var2;
   }

   public static final void e(int var0, int var1) {
      if (var1 == 0) {
         aK |= 2047;
      } else {
         aK |= 4192256;
      }

      g[var1] = var0;
   }

   private final void N() {
      byte var1 = (this.B & 4) != 0;
      int var2 = this.o;
      int var3 = this.p;
      this.o = 0;
      this.p = 0;
      int var4;
      if (((var4 = (this.as | f[this.a]) & ~this.at) & 1) != 0) {
         c var5 = this;
         label478:
         if (this.ax != 0) {
            int var6;
            int var7;
            if (var5.h) {
               var6 = var5.az - var5.k;
               var7 = var5.aA - var5.l;
            } else {
               var6 = var5.az;
               var7 = var5.aA;
            }

            var5.aB = i.h(var6, var7);
            int var8;
            if (!var5.h) {
               if (var5.aB == 0) {
                  break label478;
               }

               var8 = (var5.ax << 8) / var5.aB;
            } else if (!var5.i) {
               if (var5.aB < var5.ax) {
                  break label478;
               }

               var8 = (var5.ax << 8) / var5.aB;
            } else {
               if (var5.aB < 33) {
                  break label478;
               }

               if ((var8 = var5.aB * 28) > var5.ax * var5.ax) {
                  var8 = (var5.ax << 8) / var5.aB;
               } else {
                  var8 = (i.e(var8) << 8) / var5.aB;
               }
            }

            var5.o += var8 * var6 >> 8;
            var5.p += var8 * var7 >> 8;
         }
      }

      if ((var4 & 2) != 0) {
         c var23 = this;
         this.o = this.o + var23.aD;
         var23.p = var23.p + var23.aE;
      }

      if ((var4 & 4) != 0) {
         c var24 = this;
         this.o = this.o + var24.aF;
         var24.p = var24.p + var24.aG;
      }

      if ((var4 & 8) != 0) {
         c var25 = this;
         int var31;
         if ((var31 = i.h(this.aH, var25.aI)) > 21248) {
            var31 = 5439488 / var31;
            var25.o = var25.o + (var25.aH * var31 >> 16);
            var25.p = var25.p + (var25.aI * var31 >> 16);
         } else {
            var25.o = var25.o + (var25.aH >> 8);
            var25.p = var25.p + (var25.aI >> 8);
         }
      }

      label461: {
         if ((var4 & 16) != 0) {
            boolean var10000;
            label458: {
               c var26 = this;
               int var33 = this.k - d[var26.a][0];
               int var36 = var26.l - d[var26.a][1];
               int var38;
               if ((var38 = var33 * d[var26.a][3] - var36 * d[var26.a][2]) > 0) {
                  var26.o = var26.o - (var38 * d[var26.a][3] >> 8);
                  var26.p = var26.p + (var38 * d[var26.a][2] >> 8);
                  if (var38 > 128) {
                     var10000 = true;
                     break label458;
                  }
               }

               var10000 = false;
            }

            if (var10000) {
               aJ = aJ | 1 << this.c + this.b;
               break label461;
            }
         }

         aJ = aJ & ~(1 << this.c + this.b);
      }

      label451: {
         if ((var4 & 32) != 0) {
            c var27 = this;
            boolean var39;
            if (this.t < g[var27.a] && var27.t != 0) {
               int var34 = (g[var27.a] - var27.t << 8) / var27.t;
               var27.o = var27.o - (var34 * var27.Z >> 8);
               var27.p = var27.p - (var34 * var27.aa >> 8);
               var39 = var27.t < g[var27.a] - 128;
            } else {
               var39 = false;
            }

            if (var39) {
               aK = aK | 1 << this.c + this.b;
               break label451;
            }
         }

         aK = aK & ~(1 << this.c + this.b);
      }

      label441: {
         if ((var4 & 64) != 0) {
            c var28 = this;
            boolean var35 = false;
            if (var28.k < -13440) {
               var28.o = i.a(-13440 - var28.k, var28.o);
               var35 = var28.k < -13568;
            } else if (var28.k > 13440) {
               var28.o = i.b(13440 - var28.k, var28.o);
               var35 = var28.k > 13568;
            }

            if (var28.l < -8704) {
               var28.p = i.a(-8704 - var28.l, var28.p);
               var35 |= var28.l < -8832;
            } else if (var28.l > 8704) {
               var28.p = i.b(8704 - var28.l, var28.p);
               var35 |= var28.l > 8832;
            }

            if (var35) {
               aL = aL | 1 << this.c + this.b;
               break label441;
            }
         }

         aL = aL & ~(1 << this.c + this.b);
      }

      if (!var1) {
         var2 = this.o - var2;
         var3 = this.p - var3;
         if ((var4 = i.h(var2, var3)) > 14) {
            int var29 = (var4 - 14 << 8) / var4;
            this.o -= var2 * var29 >> 8;
            this.p -= var3 * var29 >> 8;
         }
      } else {
         this.o = this.o - (this.o >> 2);
         this.p = this.p - (this.p >> 2);
      }

      this.q = i.h(this.o, this.p);
      if (this.q != 0) {
         if ((var2 = 138 * (48 + 1 + this.a[4]) >> 6) > this.q) {
            var2 = this.q;
         }

         if (var2 > ay) {
            var2 = ay;
         }

         int var12;
         var3 = ((var12 = var2 * (768 + (this.F >> 8)) >> 10) << 8) / this.q;
         this.o = this.o * var3 >> 8;
         this.p = this.p * var3 >> 8;
         this.q = var12;
      }

      if (this.q > 83) {
         this.j(-20);
      } else if (this.q < 33) {
         this.j(4);
      }

      if (this.q == 0) {
         if (this.H == 5 || this.H == 25) {
            this.a.a(22, 0);
            this.a.a(0, true);
         } else if (this.H == 35 || this.H == 10) {
            this.a.a(47, 0);
            this.a.a(0, true);
         } else if (this.H == 37) {
            boolean var14;
            if (g.v == 16) {
               var14 = this.a == (g.d & 3);
            } else {
               var14 = g.c != 4 && g.c != 5 ? this.a == 0 ^ (g.y & 4) != 0 : this.a == g.i && (g.y & 12) != 0;
            }

            boolean var20;
            if (var14) {
               var14 = null;
               if (this.a.c >> 1 == 40) {
                  return;
               }

               if (this.a.c >> 1 != 39) {
                  var20 = this.a.a(39, 0);
                  this.a.a(1, true);
               } else {
                  var20 = true;
               }
            } else {
               var14 = null;
               if (this.a.c >> 1 != 45 && this.a.c >> 1 != 46) {
                  if (g.v == 16 && i.c(0, 2) == 0) {
                     var20 = this.a.a(46, 0);
                  } else {
                     var20 = this.a.a(45, 0);
                  }

                  this.a.a(1, true);
               } else {
                  var20 = true;
               }
            }

            if (!var20) {
               this.a.a(0, 0);
            }
         } else if (var1 && i.h(e.h, e.i) < 28 && this.a.a(31, 1)) {
            this.a.a(0, false);
            e.a = this;
            e.h = 0;
            e.i = 0;
            e.j = 0;
            e.c = 36;
         } else if (this.t < 2560) {
            this.a.a(1, 1);
            this.a.a(0, false);
         } else {
            this.a.a(0, 1);
            this.a.a(0, false);
         }

         this.M();
      } else {
         var2 = i.c(this.r) * this.o + i.b(this.r) * this.p;
         var3 = X * this.q;
         byte var30;
         if (var2 >= var3) {
            if ((this.j & 1) != 0) {
               if (g.v == 15 || g.v == 14) {
                  var1 = 1;
                  var4 = 5;
                  var30 = 1;
               } else if (this.H != 10 && this.H != 35) {
                  if ((this.a.c >> 1 == 3 || this.q < 37) && (this.a.c >> 1 != 3 || this.q < 28)) {
                     if ((this.a.c >> 1 == 2 || this.q < 15) && this.a.c >> 1 != 2) {
                        var1 = 0;
                        var4 = 1;
                        var30 = 1;
                     } else {
                        var1 = 1;
                        var4 = 2;
                        var30 = 1;
                     }
                  } else {
                     var1 = 1;
                     var4 = 3;
                     var30 = 1;
                  }
               } else {
                  var1 = 1;
                  var4 = 53;
                  var30 = 1;
               }

               if (this.H == 12) {
                  this.g(this.o, this.p);
               } else {
                  this.M();
               }
            } else if (this.H == 37 && (this.a == (g.d & 3) || this.a == 0 ^ (g.y & 4) != 0)) {
               if (this.K != 1 || this.aB >= 1280 || c != null && c != this && c.at != -1) {
                  if (this.a.c >> 1 >= 41 && this.a.c >> 1 <= 44) {
                     if (this.a.a()) {
                        var1 = 1;
                        var4 = (this.a.c >> 1) + 1;
                        var30 = 1;
                     } else {
                        var1 = 1;
                        var4 = this.a.c >> 1;
                        var30 = 1;
                     }
                  } else {
                     if (this.K != 5) {
                        var4 = 41;
                     } else {
                        var4 = 43;
                     }

                     var1 = 1;
                     var30 = 0;
                  }

                  this.g(this.o, this.p);
               } else {
                  var1 = 1;
                  var4 = 40;
                  var30 = 0;
               }
            } else if ((this.a.c >> 1 == 4 || this.q < 93) && (this.a.c >> 1 != 4 || this.q < 77)) {
               if ((this.a.c >> 1 == 3 || this.q < 37) && (this.a.c >> 1 != 3 || this.q < 28)) {
                  if ((this.a.c >> 1 == 2 || this.q < 15) && this.a.c >> 1 != 2) {
                     var1 = 0;
                     var4 = 1;
                     var30 = 1;
                     this.M();
                  } else {
                     var1 = 1;
                     var4 = 2;
                     var30 = 1;
                     this.M();
                  }
               } else {
                  var1 = 1;
                  var4 = 3;
                  var30 = 1;
                  this.g(this.o, this.p);
               }
            } else {
               var1 = 1;
               var4 = 4;
               var30 = 1;
               this.g(this.o, this.p);
            }
         } else if (var2 > -var3) {
            if ((this.j & 1) == 0) {
               if (this.q >= 97 || var1 && this.q >= 72) {
                  if (i.c(this.r) * this.p > i.b(this.r) * this.o) {
                     this.a(38, 2, this.H);
                     return;
                  } else {
                     this.a(38, 3, this.H);
                     return;
                  }
               }

               if (this.q < 72 && !var1) {
                  var1 = 1;
                  var4 = 5;
                  var30 = 1;
                  this.M();
               } else {
                  var1 = 1;
                  var4 = 3;
                  var30 = 1;
                  this.g(this.o, this.p);
               }
            } else if (this.H == 12) {
               var1 = 1;
               var4 = 3;
               var30 = 1;
               this.g(this.o, this.p);
            } else {
               var1 = 1;
               var4 = 5;
               var30 = 1;
               this.M();
            }
         } else if ((this.j & 1) == 0) {
            if (this.q >= 97) {
               this.a(38, 0, this.H);
               return;
            }

            if (var1) {
               this.a(38, 1, this.H);
               return;
            }

            if (this.q >= 72) {
               var1 = 1;
               var4 = 3;
               var30 = 1;
               this.g(this.o, this.p);
            } else {
               var1 = 1;
               var4 = 7;
               var30 = 1;
               this.M();
            }
         } else if (this.H != 35 && this.H != 10) {
            var1 = 1;
            var4 = 7;
            var30 = 1;
            this.M();
         } else {
            var1 = 1;
            var4 = 52;
            var30 = 1;
            this.M();
         }

         this.k = this.k + this.o;
         this.l = this.l + this.p;
         if (var4 != this.a.c >> 1) {
            if (this.a.a(var4, var30)) {
               this.a.a(var1, false);
               return;
            }

            if (var4 == 2) {
               this.a.a(3, 1);
               this.a.a(1, false);
               return;
            }
         } else if (var1 != this.a.g) {
            this.a.a(var1, false);
         }
      }
   }

   public final void zzPassTarget(int var1, int var2) {
      PlayerMenuOrder.receiverName(this, g.e[b.j], g.c[b.j], g.d[b.k], g.c, g.d, this.a, var1, var2);
      if (g.d && zPlayer.visible()) {
         zPassTarget.draw(this, g.e[b.j], g.c[b.j], g.d[b.k], g.c, g.d, b.zzCameraGraphics(), g.d, var1, var2);
      }
   }

   final d zzHudSprite() {
      return this.a;
   }

   final String zzHudName() {
      return this.a;
   }

   final int zzHudStatus() {
      return this.u;
   }
}
