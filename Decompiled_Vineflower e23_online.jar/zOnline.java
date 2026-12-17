import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;
import javax.microedition.io.StreamConnection;

public final class zOnline extends Thread {
   static volatile zOnline self;
   private static final String ADDRESS = "88988m63.free.tryportwarp.cc:17019";
   private final String uuid;
   private final int localSprint;
   private volatile int state = 1;
   private volatile int sprint;
   private volatile boolean stopped;
   private StreamConnection connection;
   private InputStream input;
   private OutputStream output;
   private final Vector packets = new Vector();
   private static final int MAX_QUEUED = 32;

   private zOnline(String var1) {
      this.uuid = var1;
      this.localSprint = b.zzSprintLocal() == 0 ? 0 : 1;
      this.sprint = this.localSprint;
   }

   static synchronized boolean start(String var0) {
      if (self == null && var0 != null && var0.length() <= 128) {
         zOnline var1 = new zOnline(var0);
         self = var1;
         var1.start();
         return false;
      } else {
         return true;
      }
   }

   static int status() {
      zOnline var0 = self;
      return var0 == null ? 0 : var0.state;
   }

   static int sprintMode() {
      return zInput.localMode();
   }

   static boolean ready() {
      zOnline var0 = self;
      if (var0 == null) {
         return false;
      }

      synchronized (var0) {
         return var0.stopped || var0.packets.size() != 0;
      }
   }

   static boolean send(byte[] var0) {
      zOnline var1 = self;
      if (var1 != null && var0 != null && var0.length <= 255) {
         OutputStream var2;
         synchronized (var1) {
            if (var1.stopped || var1.state != 6 && var1.state != 8) {
               return true;
            }

            var2 = var1.output;
         }

         if (var2 == null) {
            return true;
         }

         try {
            synchronized (var2) {
               writeFrame(var2, var0);
               return false;
            }
         } catch (IOException var5) {
            var1.shutdown();
            return true;
         }
      } else {
         return true;
      }
   }

   static boolean recv(byte[] var0) {
      zOnline var1 = self;
      if (var1 != null && var0 != null) {
         synchronized (var1) {
            long var3 = System.currentTimeMillis() + 30000L;

            while (var1.packets.size() == 0 && !var1.stopped) {
               long var5 = var3 - System.currentTimeMillis();
               if (var5 <= 0L) {
                  return true;
               }

               try {
                  var1.wait(var5);
               } catch (InterruptedException var7) {
                  return true;
               }
            }

            if (var1.packets.size() == 0) {
               return true;
            }

            byte[] var9 = (byte[])var1.packets.elementAt(0);
            var1.packets.removeElementAt(0);
            var1.notifyAll();
            if (var9.length != var0.length) {
               return true;
            }

            System.arraycopy(var9, 0, var0, 0, var9.length);
            return false;
         }
      } else {
         return true;
      }
   }

   static synchronized void close() {
      zOnline var0 = self;
      self = null;
      if (var0 != null) {
         var0.shutdown();
      }
   }

   public void run() {
      try {
         String var1 = "88988m63.free.tryportwarp.cc:17019";

         try {
            String var2 = zOnlineEditor.effectiveAddress("pes.online.address");
            if (var2 != null && var2.length() != 0) {
               var1 = var2;
            }
         } catch (SecurityException var25) {
         }

         StreamConnection var33 = (StreamConnection)Connector.open("socket://" + var1);
         synchronized (this) {
            if (this.stopped) {
               var33.close();
               return;
            }

            this.connection = var33;
         }

         try {
            ((SocketConnection)var33).setSocketOption((byte)0, 0);
            ((SocketConnection)var33).setSocketOption((byte)2, 1);
         } catch (Exception var24) {
         }

         InputStream var3 = var33.openInputStream();
         synchronized (this) {
            if (this.stopped) {
               var3.close();
               return;
            }

            this.input = var3;
         }

         OutputStream var4 = var33.openOutputStream();
         synchronized (this) {
            if (this.stopped) {
               var4.close();
               return;
            }

            this.output = var4;
         }

         byte[] var5 = this.uuid.getBytes();
         byte[] var6 = new byte[var5.length + 6];
         var6[0] = 80;
         var6[1] = 49;
         var6[2] = 54;
         var6[3] = 79;
         var6[4] = 1;
         var6[5] = (byte)this.localSprint;
         System.arraycopy(var5, 0, var6, 6, var5.length);
         synchronized (var4) {
            writeFrame(var4, var6);
         }

         this.state = 2;

         while (!this.stopped) {
            byte[] var7 = readFrame(var3);
            if (var7.length != 1 || var7[0] != 0) {
               if (var7.length != 3 || var7[0] != 1 || var7[1] != 6 && var7[1] != 8 || var7[2] != 0 && var7[2] != 1) {
                  throw new IOException("Matchmaking rejected");
               }

               this.sprint = var7[2];
               synchronized (this) {
                  if (this.stopped) {
                     return;
                  }

                  this.state = var7[1];
                  break;
               }
            }
         }

         while (!this.stopped) {
            byte[] var34 = readFrame(var3);
            synchronized (this) {
               while (!this.stopped && this.packets.size() >= 32) {
                  try {
                     this.wait(1000L);
                  } catch (InterruptedException var22) {
                  }
               }

               if (this.stopped) {
                  return;
               }

               this.packets.addElement(var34);
               this.notifyAll();
            }
         }
      } catch (Exception var31) {
      } finally {
         this.shutdown();
      }
   }

   private void shutdown() {
      StreamConnection var1;
      InputStream var2;
      OutputStream var3;
      synchronized (this) {
         this.stopped = true;
         this.state = 0;
         var1 = this.connection;
         this.connection = null;
         var2 = this.input;
         this.input = null;
         var3 = this.output;
         this.output = null;
         this.notifyAll();
      }

      closeConnection(var1);

      try {
         if (var2 != null) {
            var2.close();
         }
      } catch (IOException var6) {
      }

      try {
         if (var3 != null) {
            var3.close();
         }
      } catch (IOException var5) {
      }
   }

   private static void closeConnection(Connection var0) {
      try {
         if (var0 != null) {
            var0.close();
         }
      } catch (IOException var1) {
      }
   }

   private static void writeFrame(OutputStream var0, byte[] var1) throws IOException {
      byte[] var2 = new byte[var1.length + 1];
      var2[0] = (byte)var1.length;
      System.arraycopy(var1, 0, var2, 1, var1.length);
      var0.write(var2);
      var0.flush();
   }

   private static byte[] readFrame(InputStream var0) throws IOException {
      int var1 = var0.read();
      if (var1 < 0) {
         throw new IOException("Disconnected");
      }

      byte[] var2 = new byte[var1];
      int var3 = 0;

      while (var3 < var1) {
         int var4 = var0.read(var2, var3, var1 - var3);
         if (var4 < 0) {
            throw new IOException("Truncated frame");
         }

         if (var4 != 0) {
            var3 += var4;
         }
      }

      return var2;
   }
}
