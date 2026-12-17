import javax.microedition.lcdui.Image;

public final class e {
   private static int l = 4;
   private static int m = 36 / l;
   public static int a;
   public static int b;
   public static int c;
   public static int d;
   public static int e;
   public static int f;
   public static int g;
   private static int[] a;
   public static int h;
   public static int i;
   public static int j;
   public static c a;
   public static int k;
   private static int n;
   private static int o;
   private static int p;
   private static int q;
   private static int r;
   private static int s;
   private static int t;
   private static boolean a;
   private static byte[] b;
   private static short[] a;
   public static Image a;
   public static byte[] a;
   private static Image b;
   public static d a;

   public static final void a() {
      a = 0;
      b = 0;
      c = 36;
      k = 0;
      h = 0;
      i = 0;
      j = 0;
      a = null;
      a = new int[60];
      g.a(d = g.a(a, (int)b), (short)32);
      b.a("/u");
      if (b.b[12] == 2) {
         b.a(3054, 164);
         b.b(3218, 15);
         a = Image.createImage("/Latifanz/E/bola hujan.png");
      } else {
         a = Image.createImage("/Latifanz/E/bola cerah.png");
      }

      a = g.a(3233, (int)32);
      if (b == null) {
         b = g.a(3265, (int)20);
         a = g.a(3285, (int)4);
      }

      b = b.a(3289, 112);
      b.b();
      d var10000 = a = new d(1, b, a);
      Image var0 = a;
      var10000.a[0] = var0;
      byte[] var1 = a;
      a.a[0] = var1;
      a.a(0, true);
      a.a(0, 1);
   }

   public static final void b() {
      a = null;
      a = null;
      b = null;
      a = null;
      b = null;
      a = null;
      a = null;
      a = null;
   }

   public static final void a(int var0, int var1, int var2, boolean var3) {
      a = null;
      a = var0;
      b = var1;
      c = var2;
      h = 0;
      i = 0;
      j = 0;
      k = a(a, b, c, false);
      if (var3) {
         g.b = null;
         g.a = null;
         g.a[0] = false;
         g.a[1] = false;
      }
   }

   public static final void a(c var0, boolean var1) {
      if (a == null || a == var0 || (a.j & 1) == 0) {
         h = var0.C;
         i = var0.D;
         j = var0.E;
         n = 0;
         o = 0;
         if (var0 == g.c[var0.a] && c <= 312) {
            if (h >= 0) {
               if (i >= 0) {
                  q = 1;
               } else {
                  q = 8;
               }
            } else if (i >= 0) {
               q = 2;
            } else {
               q = 4;
            }

            int var2 = i.b(8, i.a(0, var0.a[1] - 4));
            if (var0.a.f == 0 ^ g.b) {
               r = -var2 >> 3;
               s = var2 << 2 >> 3;
            } else {
               r = -(var2 << 2) >> 3;
               s = var2 >> 3;
            }

            t = var2 * 7 >> 3;
            p = 7;
         } else {
            p = 0;
         }

         int var4;
         if ((var4 = i.b(h, i, j)) != 0) {
            a = null;
            int var3 = 512 * (49 + var0.a[3]) >> 6;
            if (var4 > var3) {
               var3 = (var3 << 8) / var4;
               h = h * var3 >> 8;
               i = i * var3 >> 8;
               j = j * var3 >> 8;
            }

            var3 = 16 - var0.a[1];
            var3 = i.c(0, (var3 << 1) + 1) - var3;
            if (var4 > 355) {
               var3 *= 3;
            } else if (var4 > 256 || c > 140) {
               var3 <<= 1;
            }

            h = h + (var0.D * var3 >> 7);
            i = i - (var0.C * var3 >> 7);
         }

         g.a(var0);
         g.a = var0;
         if (32 == b.a && 38 == var0.H && b.j == var0.a && (8 == g.m && 23 == var0.O || 10 == g.m && 24 <= var0.O && var0.O <= 26) && 0 == g.p) {
            g.p = 1;
            a.a(0, false);
         }

         g.a[var0.a] = false;
         g.f(var0);
         a[0] = 0;
         if (var1 && var4 >= 355) {
            a.a(7, false);
         }

         if (g.v != 14 && g.v != 15) {
            if (var4 >= 256) {
               short var8;
               if (var0.a == 0) {
                  if (var0.k < 4480) {
                     return;
                  }

                  var8 = 13440;
               } else {
                  if (var0.k > -4480) {
                     return;
                  }

                  var8 = -13440;
               }

               if (i.b(var8, -5161, var8, 5161, a, b, h, i)) {
                  g.b[3 + var0.a]++;
                  if ((b(36) & 12) != 0) {
                     g.b[6 + var0.a]++;
                  }
               }
            }
         }
      }
   }

   public static final void a(c var0) {
      if ((var0.j & 1) != 0 && (g.y & 48) == 0) {
         int var1;
         if ((var1 = i.b(h, i, j)) < 327) {
            a = var0;
            h = 0;
            i = 0;
            j = 0;
         } else {
            int var2 = 16;
            int var3 = 192;
            if (var1 < 355) {
               var2 = 16 - ((355 - var1) * -37449 >> 16);
               var3 = 192 - ((355 - var1) * 585 >> 8);
            }

            var2 += i.d((j << 8) / var1);
            int var6;
            j = (var6 = var1 * var3 >> 8) * i.b(var2) >> 8;
            int var4;
            h = (var4 = (i.e(var6 * var6 - j * j) << 8) / var1) * h >> 8;
            i = var4 * i >> 8;
         }

         g.a(var0);
         g.a[var0.a] = false;
         g.f(var0);
      }
   }

   private static final int a(int var0, int var1, int var2, boolean var3) {
      if (var1 > 8704) {
         return 1;
      }

      if (var1 < -8704) {
         return 2;
      }

      boolean var4;
      if (var0 >= 13466) {
         var4 = false;
      } else {
         if (var0 > -13466) {
            return 0;
         }

         var0 = -var0;
         var4 = true;
      }

      short var5;
      if (var3) {
         var3 = 881;
         var5 = 1349;
      } else {
         var3 = 625;
         var5 = 1093;
      }

      if (var2 < var3 && var0 < 14040 && var1 > -var5 && var1 < var5) {
         return var4 ? 4 : 8;
      } else if (var1 > 0) {
         return var4 ? 80 : 96;
      } else {
         return var4 ? 144 : 160;
      }
   }

   public static final int a(int var0) {
      if (var0 >= 1 && a == null) {
         if (a[0] != b.q) {
            a[0] = b.q;
            int var1 = 1;
            int var2 = h;
            int var3 = i;
            int var4 = j;
            int var5 = a + var2;
            int var6 = b + var3;
            int var7;
            if ((var7 = c + var4) <= 36) {
               var7 = 36;
               var4 = var4 * g.k >> 8;
            }

            if (var7 > 36 || var4 >= 8) {
               int var8;
               int var9;
               int var10;
               if ((var8 = i.a(var2, var3, var4)) != 0) {
                  var9 = var2 * 5 / var8;
                  var10 = var3 * 5 / var8;
                  var8 = var4 * 5 / var8 + 8;
               } else {
                  var9 = 0;
                  var10 = 0;
                  var8 = 8;
               }

               int var11 = i.e(var4 * var4 + (var8 * (var7 - 36) << 1));
               int var12 = (var4 + var11 << 8) / var8;
               int var13 = a.length - 16;

               while (var1 < var13) {
                  a[var1++] = var12;
                  a[var1++] = var5;
                  a[var1++] = var6;
                  a[var1++] = var7;
                  a[var1++] = var2;
                  a[var1++] = var3;
                  a[var1++] = var4;
                  a[var1++] = var9;
                  a[var1++] = var10;
                  a[var1++] = var8;
                  int var14 = var12 * var12 >> 8;
                  var5 += (var2 * var12 >> 8) - (var9 * var14 >> 9);
                  var6 += (var3 * var12 >> 8) - (var10 * var14 >> 9);
                  var2 -= var9 * var12 >> 8;
                  var3 -= var10 * var12 >> 8;
                  if (var7 > 36) {
                     var7 = 36;
                     var12 = ((var4 = var11 * g.k >> 8) << 9) / var8;
                  } else {
                     var4 = var4 * g.k >> 8;
                     var12 = var12 * g.k >> 8;
                  }

                  if (var4 < 8) {
                     break;
                  }

                  var8 = i.a(var2, var3, var4);
                  var9 = var2 * 5 / var8;
                  var10 = var3 * 5 / var8;
                  var8 = var4 * 5 / var8 + 8;
               }
            }

            a[var1++] = -1;
            a[var1++] = var5;
            a[var1++] = var6;
            a[var1++] = var2;
            a[var1++] = var3;
            a[var1] = i.f(var2, var3);
         }

         var0 = var0 - 1 << 8;

         int var30;
         int var46;
         for (var30 = 1; (var46 = a[var30]) != -1; var30 += 10) {
            if (var0 <= var46) {
               e = a[++var30];
               f = a[++var30];
               g = a[++var30];
               var46 = a[++var30];
               int var50 = a[++var30];
               int var53 = a[++var30];
               int var55 = a[++var30];
               int var58 = a[++var30];
               var30 = a[++var30];
               int var59 = var0 * var0 >> 8;
               e += (var46 * var0 >> 8) - (var55 * var59 >> 9);
               f += (var50 * var0 >> 8) - (var58 * var59 >> 9);
               g += (var53 * var0 >> 8) - (var30 * var59 >> 9);
               return a(e, f, g, true);
            }

            var0 -= var46;
         }

         e = a[++var30];
         f = a[++var30];
         var46 = a[++var30];
         int var51 = a[++var30];
         int var54;
         if ((var54 = a[++var30]) != 0) {
            int var56;
            if ((var56 = var0 * g.j >> 8) < var54) {
               var46 = var46 * var0 >> 8;
               var51 = var51 * var0 >> 8;
               var56 >>= 1;
               e += var46 - var46 * var56 / var54;
               f += var51 - var51 * var56 / var54;
            } else {
               e = e + var46 * var54 / (g.j << 1);
               f = f + var51 * var54 / (g.j << 1);
            }
         }

         g = 36;
         return a(e, f, g, true);
      } else {
         e = a;
         f = b;
         g = c;
         return k;
      }
   }

   public static final int b(int var0) {
      if (((var0 = a(36)) & 195) == 0) {
         return var0;
      }

      int var1 = 0;
      int var2 = 36;

      int var3;
      int var4;
      while (((var4 = a(var3 = var1 + var2 >> 1)) & 12) == 0) {
         if (var1 == var3) {
            return var0;
         }

         if (var4 != 0) {
            var2 = var3;
         } else {
            var1 = var3;
         }
      }

      return var4;
   }

   public static final void c() {
      if (a != null) {
         if (!a.a) {
            g.b = a;
            g.a[a.a] = false;
            k = a(a, b, c, false);
            return;
         }

         a = null;
      }

      e = a + h;
      f = b + i;
      g = c + j;
      byte var10000;
      if (f <= 8704 && b <= 8704) {
         if (f >= -8704 && b >= -8704) {
            var10000 = 0;
         } else {
            if (i.a(-9870, -256, -9870, 304, b, c, f, g)
               && (
                  b.a != 4096 && i.a(-13340, -9870, 13590, -9870, a, b, e, f)
                     || b.a == 4 && i.a(-11870, -9870, 12715, -9870, a, b, e, f)
                     || b.a == 5 && i.a(-12450, -9870, 11845, -9870, a, b, e, f)
               )) {
               f = -19740 - f;
               i = -(i << 7) >> 8;
            }

            var10000 = 2;
         }
      } else {
         if (i.a(9510, -256, 9510, 304, b, c, f, g)
            && (
               i.a(13800, 9510, 8330, 9510, a, b, e, f)
                  || i.a(-13800, 9510, -8330, 9510, a, b, e, f)
                  || b.a == 4 && (i.a(4200, 9510, 2010, 9510, a, b, e, f) || i.a(-4200, 9510, -2010, 9510, a, b, e, f))
                  || b.a != 4096 && (i.a(4200, 9510, 2450, 9510, a, b, e, f) || i.a(-4200, 9510, -2450, 9510, a, b, e, f))
            )) {
            f = 19020 - f;
            i = -(i << 7) >> 8;
         }

         if (i.a(9741, -256, 9741, 530, b, c, f, g) && (i.a(7375, 9741, 4720, 9741, a, b, e, f) || i.a(-7375, 9741, -4720, 9741, a, b, e, f))) {
            f = 19482 - f;
            i = -(i << 7) >> 8;
         }

         if (f > 11450) {
            if (f > 13950 || i.a(e) > 2100) {
               h = 0;
               i = 0;
               j = 8;
            } else if (e > 0) {
               g();
            } else {
               a = -a;
               e = -e;
               h = -h;
               g();
               a = -a;
               e = -e;
               h = -h;
            }
         }

         var10000 = 1;
      }

      k = var10000;
      if (e > 13404 || a > 13404) {
         k = k | a(false);
      } else if (e < -13404 || a < -13404) {
         a = -a;
         e = -e;
         h = -h;
         k = k | a(true);
         a = -a;
         e = -e;
         h = -h;
      }

      if (c <= 468 || g <= 468) {
         int var0 = g.b.length;

         while (var0-- > 0) {
            c var1 = g.b[var0];
            if ((g.a != var1 || g.b != var1) && !var1.a) {
               int var2 = a - (var1.k - var1.o);
               int var3 = b - (var1.l - var1.p);
               int var4 = h - var1.o;
               int var5 = i - var1.p;
               long var8;
               if ((var8 = var2 * var4 + var3 * var5 >> 8) <= 0L) {
                  int var6;
                  int var7;
                  long var10;
                  if ((var10 = var2 * var2 + var3 * var3 - 25600 >> 8) <= 0L) {
                     var6 = 0;
                     var7 = g;
                  } else {
                     long var12;
                     long var14;
                     long var16;
                     if ((var12 = var4 * var4 + var5 * var5 >> 8) == 0L || (var14 = var8 * var8 - var12 * var10) < 0L || (var16 = -var8 - i.a(var14)) > var12) {
                        continue;
                     }

                     var6 = (int)((var16 << 8) / var12);
                     var7 = c + (var6 * j >> 8);
                  }

                  if (var7 <= 468) {
                     g.g(var1);
                     if (var7 > 140 && (var1.B & 8) == 0) {
                        byte var23;
                        if (var2 * i.c(var1.r) + var3 * i.b(var1.r) >= 0) {
                           if (var7 > 405
                              || (var1.j & 1) != 0
                                 && (g.a == null || g.a.a != var1.a)
                                 && var1.l < 3753
                                 && var1.l > -3753
                                 && (var1.k > 10624 || var1.k < -10624)) {
                              continue;
                           }

                           var23 = 20;
                           if (i.h(var4, var5) >= 113) {
                              var1.a(38, 22, var1.H);
                           }
                        } else {
                           var23 = 80;
                        }

                        if (var10 <= 0L) {
                           int var24;
                           if ((var24 = i.h(var2, var3)) != 0) {
                              var24 = 40960 / var24;
                              e = var1.k + (var2 * var24 >> 8);
                              f = var1.l + (var3 * var24 >> 8);
                           } else {
                              e = var1.k + (160 * i.c(var1.r) >> 8);
                              f = var1.l + (160 * i.b(var1.r) >> 8);
                           }
                        } else {
                           e = a + (var6 * h >> 8);
                           f = b + (var6 * i >> 8);
                           g = var7;
                        }

                        h = -(h * var23) >> 8;
                        i = -(i * var23) >> 8;
                        if (j > 0) {
                           j = j * var23 >> 8;
                        }

                        g.a(var1);
                        g.a[var1.a] = false;
                        if ((var1.j & 1) == 0) {
                           g.a = null;
                        }
                     }
                  }
               }
            }
         }
      }

      if (g > 36) {
         j -= 8;
         int var18;
         if ((var18 = i.a(h, i, j)) > 5) {
            h = h - h * 5 / var18;
            i = i - i * 5 / var18;
            j = j - j * 5 / var18;
            var18 -= 5;
            int var21 = h;
            h = h - (n * i * var18 >> 15);
            i = i + (n * var21 * var18 >> 15);
            j = j - (o * j * var18 >> 15);
            if ((var21 = i.a(h, i, j)) != 0) {
               h = var18 * h / var21;
               i = var18 * i / var21;
               j = var18 * j / var21;
            }
         } else {
            h = 0;
            i = 0;
            j = 0;
         }
      } else {
         p = -10;
         g = 36;
         if ((j = -(j * g.k) >> 8) < 8) {
            j = 0;
         }

         int var20;
         if ((var20 = i.f(h, i)) > g.j) {
            h = h - h * g.j / var20;
            i = i - i * g.j / var20;
         } else {
            h = 0;
            i = 0;
         }
      }

      a = e;
      b = f;
      c = g;
   }

   public static final void d() {
      if (p <= -10) {
         n = 0;
         o = 0;
      } else if (--p >= 0) {
         if (g.a == null) {
            p = 0;
         } else {
            g.a.c();
            int var0 = g.a.a;
            short var1 = 4112;
            if (!g.b[var0]) {
               var1 = 4240;
            }

            if ((b.c[var0] & var1) != 0) {
               o++;
            }

            switch (q) {
               case 1:
                  if (i.a(c.b[var0 + 8]) > i.a(c.b[var0 + 10])) {
                     n = c.b[var0 + 8];
                  } else {
                     n = -c.b[var0 + 10];
                  }
                  break;
               case 2:
                  if (i.a(c.b[var0 + 8]) > i.a(c.b[var0 + 10])) {
                     n = -c.b[var0 + 8];
                  } else {
                     n = -c.b[var0 + 10];
                  }
                  break;
               case 8:
                  if (i.a(c.b[var0 + 8]) > i.a(c.b[var0 + 10])) {
                     n = c.b[var0 + 8];
                  } else {
                     n = c.b[var0 + 10];
                  }
                  break;
               default:
                  if (i.a(c.b[var0 + 8]) > i.a(c.b[var0 + 10])) {
                     n = -c.b[var0 + 8];
                  } else {
                     n = c.b[var0 + 10];
                  }
            }

            if (n < r) {
               n = r;
            } else if (n > s) {
               n = s;
            }

            if (o > t) {
               o = t;
            }
         }
      }
   }

   private static final void f() {
      if (i.a(1093, -256, 1093, 625, b, c, f, g)) {
         if (i.a(13440, 1093, a, b, e, f, 62)) {
            a = true;
            if (i.a(a - 13440) > i.a(b - 1093)) {
               e = 26880 - e;
               h = -(h * 100) >> 8;
            } else {
               f = 2186 - f;
               i = -(i * 100) >> 8;
            }

            g.a = null;
            a.a(8, false);
         }

         if (i.a(13440, 1093, 14040, 1093, a, b, e, f)) {
            a = true;
            f = 2186 - f;
            if (i < 0) {
               if (f < 1129) {
                  f = 1129;
               }
            } else if (i > 0 && f > 1057) {
               f = 1057;
            }

            i = -(i * 26) >> 8;
         }
      }
   }

   private static final int a(boolean var0) {
      boolean var1 = false;
      boolean var2 = false;
      int var3 = 3;

      do {
         a = false;
         if (i.a(-1093, 625, 1093, 625, b, c, f, g)) {
            if (i.a(13440, 625, a, c, e, g, 62)) {
               a = true;
               if (i.a(a - 13440) > i.a(c - 625)) {
                  e = 26880 - e;
                  h = -(h * 100) >> 8;
               } else {
                  g = 1250 - g;
                  j = -(j * 100) >> 8;
               }

               g.a = null;
               a.a(8, false);
            }

            if (i.a(13440, 625, 14040, 625, a, c, e, g)) {
               a = true;
               g = 1250 - g;
               if (j < 0) {
                  if (g < 661) {
                     g = 661;
                  }
               } else if (j > 0 && g > 589) {
                  g = 589;
               }

               j = -(j * 26) >> 8;
            }
         }

         f();
         b = -b;
         f = -f;
         i = -i;
         f();
         b = -b;
         f = -f;
         i = -i;
         if (i.a(14040, -256, 14040, 625, a, c, e, g) && i.a(14040, -1093, 14040, 1093, a, b, e, f)) {
            var1 = true;
            var2 = h > 142;
            a = true;
            e = 28080 - e;
            if (h < 0) {
               if (e < 14076) {
                  e = 14076;
               }
            } else if (h > 0 && e > 14004) {
               e = 14004;
            }

            h = -(h * 26) >> 8;
         }
      } while (a && var3-- > 0);

      int[] var4;
      if (i.a(14950, 7130, 14560, -7730, a, b, e, f) && i.a((var4 = i.a(14950, 7130, 14560, -7730, a, b, e, f))[0], 0, var4[0], 304, a, c, e, g)) {
         e = (var4[0] << 1) - e;
         h = -(h << 7) >> 8;
      }

      if (e < 13466) {
         return 0;
      }

      if (g < 625 && e < 14040 && f > -1093 && f < 1093) {
         if (var1) {
            g.b(var2);
         }

         return var0 ? 4 : 8;
      } else if (f > 0) {
         return var0 ? 80 : 96;
      } else {
         return var0 ? 144 : 160;
      }
   }

   private static final void g() {
      int[] var0;
      if (i.a(2100, 11450, 1560, 13950, a, b, e, f) && i.a((var0 = i.a(2100, 11450, 1560, 13950, a, b, e, f))[0], 0, var0[0], 550, a, c, e, g)) {
         e = (var0[0] << 1) - e;
         h = -(h << 8) >> 8;
      }
   }

   public static final boolean a() {
      return b > 13950 && c < 640 && i.a(a) < 1560
         ? false
         : b >= -9470
            || b <= -9870
            || c * 400 >= 304 * (-9470 - b)
            || (b.a != 4 || a <= -11870 || a >= 12715) && (b.a != 5 || a <= -12450 || a >= 11845) && b.a == 4096;
   }

   public static final void a(int var0, int var1) {
      int var2;
      if (!g.a && (var2 = i.g(h, i)) != 0) {
         var2 = i.a(0, 355 / var2 - 1);
         a.a(var2, false);
         a.a();
      }

      a.a(var0, var1, 0, true);
   }

   public static final void e() {
      if (b <= -9870 || b >= -9470) {
         if (b <= 13950 && (b <= 11450 || i.a(a) <= 2100)) {
            g.a(a, b, 0, g.b);
            int var0 = g.e - (m >> 1);
            int var1 = g.f - 3;
            int var2 = i.b(l * c / 1280, l - 1);
            b.a.drawRegion(b, var2 * m, 0, m, 6, 0, var0, var1, 20);
         }
      }
   }
}
