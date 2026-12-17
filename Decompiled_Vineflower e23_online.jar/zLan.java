import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.Connector;
import javax.microedition.io.ServerSocketConnection;
import javax.microedition.io.SocketConnection;
import javax.microedition.io.StreamConnection;

public final class zLan extends Thread {
   static zLan self;
   String[] names;
   private static final int DEFAULT_PORT = 5555;
   private static final long RECV_TIMEOUT = 10000L;
   private static final int HELLO_MAGIC_0 = 80;
   private static final int HELLO_MAGIC_1 = 49;
   private static final int HELLO_MAGIC_2 = 54;
   private static final int HELLO_MAGIC_3 = 83;
   private static final int PROTOCOL = 2;
   private final String uuid;
   private final int role;
   private volatile int state;
   private volatile int sel;
   private volatile int sessionSprintMode;
   private Vector hostList;
   private int port;
   private ServerSocketConnection server;
   private StreamConnection conn;
   private InputStream in;
   private OutputStream out;
   private final byte[] rbuf;
   private int rlen;

   private zLan(String var1, int var2) {
      this.uuid = var1;
      this.role = var2;
      this.state = 1;
      this.sel = 0;
      this.sessionSprintMode = -1;
      this.rbuf = new byte[255];
      this.rlen = 0;
      this.port = 5555;
   }

   static boolean start(String var0, int var1) {
      if (self == null && var0 != null && var1 >= 0 && var1 <= 2) {
         zLan var2 = new zLan(var0, var1);
         self = var2;
         var2.start();
         return false;
      } else {
         return true;
      }
   }

   static int status() {
      zLan var0 = self;
      return var0 == null ? 0 : var0.state;
   }

   static int sprintMode() {
      return zInput.localMode();
   }

   static boolean select(int var0) {
      zLan var1 = self;
      if (var1 != null && var1.state == 7) {
         synchronized (var1) {
            if (var1.hostList != null && var0 >= 0 && var0 < var1.hostList.size()) {
               var1.sel = var0;
            } else {
               var1.sel = 0;
            }

            var1.state = 1;
            var1.notifyAll();
            return false;
         }
      } else {
         return true;
      }
   }

   static boolean send(byte[] var0) {
      zLan var1 = self;
      if (var0 != null && var1 != null) {
         OutputStream var2 = var1.out;
         if (var2 != null && var0.length <= 255) {
            try {
               byte[] var3 = new byte[var0.length + 1];
               var3[0] = (byte)var0.length;
               System.arraycopy(var0, 0, var3, 1, var0.length);
               synchronized (var2) {
                  var2.write(var3, 0, var3.length);
                  var2.flush();
               }

               return false;
            } catch (Throwable var7) {
               return true;
            }
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   static boolean recv(byte[] var0) {
      zLan var1 = self;
      if (var0 != null && var1 != null && var1.in != null) {
         synchronized (var1) {
            long var3 = System.currentTimeMillis() + 10000L;

            while (var1.rlen == 0) {
               long var5 = var3 - System.currentTimeMillis();
               if (var5 <= 0L || self != var1) {
                  return true;
               }

               try {
                  var1.wait(var5);
               } catch (InterruptedException var9) {
               }
            }

            if (var1.rlen < 0) {
               return true;
            }

            int var11 = var1.rlen;
            if (var11 > var0.length) {
               var11 = var0.length;
            }

            System.arraycopy(var1.rbuf, 0, var0, 0, var11);
            var1.rlen = 0;
            var1.notifyAll();
            return false;
         }
      } else {
         return true;
      }
   }

   static boolean ready() {
      zLan var0 = self;
      return var0 != null && var0.rlen != 0;
   }

   static void close() {
      zLan var0 = self;
      if (var0 != null) {
         self = null;
         var0.closeAll();
         synchronized (var0) {
            var0.notifyAll();
         }
      }
   }

   static String[] names() {
      zLan var0 = self;
      return var0 == null ? null : var0.names;
   }

   public void run() {
      boolean var1 = this.role == 0 ? this.hostGame() : this.joinGame();
      if (!var1) {
         while (self == this && !this.receiveOne()) {
         }
      }

      if (self == this) {
         this.state = 0;
      }

      synchronized (this) {
         if (this.rlen == 0) {
            this.rlen = -1;
         }

         this.notifyAll();
      }
   }

   private boolean hostGame() {
      this.state = 2;

      try {
         this.loadConfig();
         this.server = (ServerSocketConnection)Connector.open(this.url("", null));

         while (self == this) {
            StreamConnection var1 = this.server.acceptAndOpen();
            InputStream var2 = null;
            OutputStream var3 = null;

            try {
               nodelay(var1);
               var2 = var1.openInputStream();
               var3 = var1.openOutputStream();
               byte[] var4 = readFrame(var2);
               if (this.validHello(var4)) {
                  this.sessionSprintMode = b.zzSprintLocal() == 0 ? 0 : 1;
                  byte[] var5 = new byte[]{1, (byte)this.sessionSprintMode};
                  writeFrame(var3, var5);
                  this.conn = var1;
                  this.in = var2;
                  this.out = var3;
                  close(this.server);
                  this.server = null;
                  this.state = 6;
                  return false;
               }
            } catch (Throwable var6) {
            }

            close(var2);
            close(var3);
            close(var1);
         }
      } catch (Throwable var7) {
      }

      return true;
   }

   private boolean joinGame() {
      this.loadConfig();
      int var1 = 0;
      int var2 = this.hostList.size() - 1;
      if (this.role == 2) {
         String[] var3 = new String[this.hostList.size()];

         for (int var4 = 0; var4 < var3.length; var4++) {
            var3[var4] = (String)this.hostList.elementAt(var4);
         }

         this.names = var3;
         synchronized (this) {
            this.state = 7;

            while (this.state == 7 && self == this) {
               try {
                  this.wait(1000L);
               } catch (InterruptedException var7) {
               }
            }
         }

         if (self != this) {
            return true;
         }

         var1 = this.sel;
         var2 = this.sel;
      }

      this.state = 5;

      for (int var9 = var1; var9 <= var2 && self == this; var9++) {
         if (this.connect((String)this.hostList.elementAt(var9))) {
            return false;
         }
      }

      return true;
   }

   private boolean connect(String var1) {
      StreamConnection var2 = null;
      InputStream var3 = null;
      OutputStream var4 = null;

      try {
         var2 = (StreamConnection)Connector.open(this.url(var1, var1));
         nodelay(var2);
         var3 = var2.openInputStream();
         var4 = var2.openOutputStream();
         writeFrame(var4, this.helloPacket());
         byte[] var5 = readFrame(var3);
         if (var5 != null && var5.length == 2 && var5[0] == 1 && (var5[1] == 0 || var5[1] == 1) && self == this) {
            this.sessionSprintMode = var5[1];
            this.conn = var2;
            this.in = var3;
            this.out = var4;
            this.state = 8;
            return true;
         }
      } catch (Throwable var6) {
      }

      close(var3);
      close(var4);
      close(var2);
      return false;
   }

   private byte[] helloPacket() {
      byte[] var1 = this.uuid.getBytes();
      byte[] var2 = new byte[var1.length + 6];
      var2[0] = 80;
      var2[1] = 49;
      var2[2] = 54;
      var2[3] = 83;
      var2[4] = 2;
      var2[5] = (byte)(b.zzSprintLocal() == 0 ? 0 : 1);
      System.arraycopy(var1, 0, var2, 6, var1.length);
      return var2;
   }

   private boolean validHello(byte[] var1) {
      if (var1 != null && var1.length >= 6) {
         if ((var1[0] & 255) == 80
            && (var1[1] & 255) == 49
            && (var1[2] & 255) == 54
            && (var1[3] & 255) == 83
            && (var1[4] & 255) == 2
            && (var1[5] == 0 || var1[5] == 1)) {
            byte[] var2 = this.uuid.getBytes();
            if (var1.length != var2.length + 6) {
               return false;
            }

            for (int var3 = 0; var3 < var2.length; var3++) {
               if (var1[var3 + 6] != var2[var3]) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean receiveOne() {
      try {
         int var1 = this.in.read();
         if (var1 < 0) {
            return true;
         }

         synchronized (this) {
            while (this.rlen != 0) {
               if (self != this) {
                  return true;
               }

               try {
                  this.wait(2000L);
               } catch (InterruptedException var7) {
               }
            }
         }

         int var2 = 0;

         while (var2 < var1) {
            int var3 = this.in.read(this.rbuf, var2, var1 - var2);
            if (var3 < 0) {
               return true;
            }

            var2 += var3;
         }

         if (var1 > 0) {
            synchronized (this) {
               this.rlen = var1;
               this.notifyAll();
            }
         }

         return false;
      } catch (Throwable var9) {
         return true;
      }
   }

   private String url(String var1, String var2) {
      StringBuffer var3 = new StringBuffer();
      var3.append("socket://");
      var3.append(var1);
      if (var2 == null || var1.indexOf(58) < 0) {
         var3.append(':');
         var3.append(this.port);
      }

      return var3.toString();
   }

   private void loadConfig() {
      if (this.hostList != null) {
         this.hostList = zLanEditor.configureHosts(this.hostList);
         this.port = zLanEditor.configurePort(this.port);
      } else {
         this.hostList = new Vector();
         InputStream var1 = null;

         try {
            var1 = this.getClass().getResourceAsStream("/lan.txt");
            if (var1 != null) {
               StringBuffer var2 = new StringBuffer();

               int var3;
               while ((var3 = var1.read()) != -1) {
                  var2.append((char)var3);
               }

               String var4 = var2.toString();
               int var5 = 0;

               for (int var6 = 0; var6 <= var4.length(); var6++) {
                  if (var6 == var4.length() || var4.charAt(var6) == '\n' || var4.charAt(var6) == '\r') {
                     String var7 = var4.substring(var5, var6).trim();
                     var5 = var6 + 1;
                     if (var7.length() != 0 && var7.charAt(0) != '#') {
                        if (var7.startsWith("port=")) {
                           try {
                              this.port = Integer.parseInt(var7.substring(5).trim());
                           } catch (NumberFormatException var9) {
                           }
                        } else if (var7.startsWith("host=")) {
                           this.addHost(var7.substring(5).trim());
                        } else if (var7.indexOf(61) < 0) {
                           this.addHost(var7);
                        }
                     }
                  }
               }
            }
         } catch (Throwable var10) {
         }

         close(var1);
         if (this.hostList.size() == 0) {
            this.hostList.addElement("127.0.0.1");
         }

         this.hostList = zLanEditor.configureHosts(this.hostList);
         this.port = zLanEditor.configurePort(this.port);
      }
   }

   private void addHost(String var1) {
      if (var1 != null && var1.length() > 0) {
         this.hostList.addElement(var1);
      }
   }

   private static void nodelay(StreamConnection var0) {
      try {
         ((SocketConnection)var0).setSocketOption((byte)0, 0);
      } catch (Throwable var2) {
      }
   }

   private static void writeFrame(OutputStream var0, byte[] var1) throws IOException {
      byte[] var2 = new byte[var1.length + 1];
      var2[0] = (byte)var1.length;
      System.arraycopy(var1, 0, var2, 1, var1.length);
      var0.write(var2, 0, var2.length);
      var0.flush();
   }

   private static byte[] readFrame(InputStream var0) throws IOException {
      int var1 = var0.read();
      if (var1 < 0) {
         return null;
      }

      byte[] var2 = new byte[var1];
      int var3 = 0;

      while (var3 < var1) {
         int var4 = var0.read(var2, var3, var1 - var3);
         if (var4 < 0) {
            return null;
         }

         var3 += var4;
      }

      return var2;
   }

   private static void close(Connection var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Throwable var2) {
         }
      }
   }

   private static void close(InputStream var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Throwable var2) {
         }
      }
   }

   private static void close(OutputStream var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Throwable var2) {
         }
      }
   }

   private void closeAll() {
      close(this.in);
      close(this.out);
      close(this.conn);
      close(this.server);
      this.in = null;
      this.out = null;
      this.conn = null;
      this.server = null;
   }
}
