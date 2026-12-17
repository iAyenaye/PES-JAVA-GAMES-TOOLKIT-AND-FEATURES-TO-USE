import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Display;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.midlet.MIDlet;

public final class a extends MIDlet implements Runnable {
   public static Display a;
   public static b a;
   private static Thread a;
   private static final int[] a = new int[]{
      29404,
      455,
      29859,
      429,
      30288,
      476,
      30764,
      280,
      31044,
      175,
      31219,
      193,
      31412,
      416,
      31828,
      128,
      31956,
      102,
      32058,
      5173,
      37231,
      4437,
      41668,
      3148,
      44816,
      1427,
      46243,
      916,
      47159,
      3023
   };
   private static int a;
   private static int b = -1;
   private static final Player[] a = new Player[15];

   public a() {
      a = Display.getDisplay(this);
      a = new b(this);
      new Thread(this).start();
      i.a(2);
   }

   public final void startApp() {
      if (a == null) {
         a.setCurrent(a);
         (a = new Thread(a)).start();
      }
   }

   public final void pauseApp() {
   }

   public final void destroyApp(boolean var1) {
      a = null;
   }

   public static final int a() {
      return b;
   }

   private static final Player a(int var0, byte[] var1) {
      String var2;
      if (var1[0] == 0) {
         var2 = "audio/midi";
      } else {
         var2 = "audio/amr";
      }

      try {
         return Manager.createPlayer(new ByteArrayInputStream(var1, 1, a[var0 + 1]), var2);
      } catch (Throwable var3) {
         return null;
      }
   }

   public static final void a() {
      try {
         for (int var0 = 0; var0 != 10; var0++) {
            int var1 = var0 << 1;
            b.a(a[var1], a[var1 + 1]);
            a[var0] = a(var1, b.a);
            a[var0].prefetch();
         }
      } catch (Throwable var2) {
      }
   }

   public static final void a(int var0, boolean var1) {
      if (b.b[6] == 1 && (g.v == -1 || !g.a)) {
         if (b != 10 && b != 11 || a[10] == null || a[10].getState() != 400) {
            if (b != 9 || a[9].getState() != 400) {
               a = 1536 | var0;
               if (var1) {
                  a |= 256;
               }
            }
         }
      }
   }

   public static final void a(int var0) {
      if (b.b[6] == 1) {
         try {
            boolean var1;
            if (null == a[10]) {
               var1 = 1;
            } else if (var0 == b) {
               var1 = 0;
            } else {
               var1 = 1;
               a[10].close();
            }

            if (var1) {
               b.a("/0");
               var1 = var0 << 1;
               b.a(a[var1], a[var1 + 1]);
               a[10] = a(var1, b.a);
               a[10].prefetch();
               b.b();
            }

            if (400 != a[10].getState()) {
               d();
               b = var0;
               a[10].start();
            }
         } catch (Throwable var2) {
         }
      }
   }

   public static final void b() {
      if (b.b[6] == 1 && b >= 10) {
         if (null == a[10]) {
            a(b);
         } else {
            try {
               if (400 != a[10].getState()) {
                  a[10].start();
               }
            } catch (Throwable var0) {
            }
         }
      }
   }

   public static final void c() {
      a |= 1024;
   }

   private static final void d() {
      if (b >= 0) {
         try {
            if (b < 10) {
               a[b].stop();
               a[b].setMediaTime(0L);
            } else {
               if (a[10] != null) {
                  if (400 != a[10].getState()) {
                     b = -1;
                  }

                  a[10].stop();
                  a[10].setMediaTime(0L);
               }
            }
         } catch (Throwable var0) {
         }
      }
   }

   public final void run() {
      while (true) {
         try {
            if ((a & 1024) != 0) {
               d();
               a &= -1025;
            }

            if ((a & 512) != 0) {
               try {
                  int var3 = a & 0xFF;
                  if ((a & 256) == 0) {
                     a[var3].setLoopCount(1);
                  } else {
                     a[var3].setLoopCount(-1);
                  }

                  b = var3;
                  a[var3].start();
               } catch (Throwable var1) {
               }

               a &= -513;
            }

            Thread.sleep(111L);
         } catch (Throwable var2) {
         }
      }
   }
}
