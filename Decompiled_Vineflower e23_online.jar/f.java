import java.io.IOException;
import java.util.Vector;
import javax.bluetooth.BluetoothStateException;
import javax.bluetooth.DeviceClass;
import javax.bluetooth.DiscoveryAgent;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.L2CAPConnection;
import javax.bluetooth.L2CAPConnectionNotifier;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;
import javax.bluetooth.UUID;
import javax.microedition.io.Connector;

public final class f extends Thread implements DiscoveryListener {
   static f a;
   private final String a;
   private final int a;
   private volatile int b;
   private final boolean a;
   private final int c;
   private DiscoveryAgent a;
   private int d;
   private Vector a;
   String[] a;
   private volatile boolean b;
   private volatile boolean c;
   private Vector b;
   private int e;
   private volatile boolean d;
   private volatile boolean e;
   private L2CAPConnectionNotifier a;
   private L2CAPConnection a;
   private final byte[] a;
   private volatile int f;

   private f(String var1, int var2, int var3) {
      this.a = var1;
      this.a = var2;
      this.b = 1;
      this.a = true;
      this.c = var3;
      this.e = -1;
      if (this.a) {
         this.a = new byte[48];
      } else {
         this.a = null;
      }
   }

   private final boolean b() {
      try {
         LocalDevice var1;
         (var1 = LocalDevice.getLocalDevice()).setDiscoverable(10390323);
         this.b = 2;
         this.a = (L2CAPConnectionNotifier)Connector.open(
            "btl2cap://localhost:"
               + this.a
               + ";name=KONAMI;master=false;authenticate=false;authorize=false;encrypt=false;ReceiveMTU="
               + 48
               + ";TransmitMTU="
               + 48
         );
         this.a = this.a.acceptAndOpen();
         this.a.close();
         this.a = null;
         var1.setDiscoverable(0);
         this.b = 6;
         return false;
      } catch (BluetoothStateException var2) {
         return true;
      } catch (SecurityException var3) {
         return true;
      } catch (IOException var4) {
         return true;
      }
   }

   private final boolean c() {
      try {
         LocalDevice var1;
         (var1 = LocalDevice.getLocalDevice()).setDiscoverable(0);
         this.a = var1.getDiscoveryAgent();
         this.d = var1.getDeviceClass().getMajorDeviceClass();
         this.a = new Vector();
         this.b = false;
         this.a.startInquiry(10390323, this);
      } catch (BluetoothStateException var4) {
         return true;
      }

      while (!this.b) {
         synchronized (this) {
            try {
               this.wait();
            } catch (InterruptedException var2) {
            }
         }
      }

      return this.c;
   }

   private final boolean a(UUID[] var1, RemoteDevice var2) {
      this.b = new Vector();
      this.d = false;

      try {
         this.e = this.a.searchServices(null, var1, var2, this);
      } catch (BluetoothStateException var5) {
         return true;
      }

      while (!this.d) {
         synchronized (this) {
            try {
               this.wait();
            } catch (InterruptedException var3) {
            }
         }
      }

      return this.e;
   }

   private final boolean a(ServiceRecord var1) {
      try {
         this.a = (L2CAPConnection)Connector.open(var1.getConnectionURL(0, false));
         return false;
      } catch (SecurityException var2) {
         return true;
      } catch (IOException var3) {
         return true;
      }
   }

   private final boolean d() {
      this.b = 3;
      if (this.c()) {
         return true;
      }

      if (this.a == 2) {
         this.a = new String[this.a.size()];
         int var1 = this.a.length;

         while (var1-- > 0) {
            RemoteDevice var2 = (RemoteDevice)this.a.elementAt(var1);

            try {
               this.a[var1] = var2.getFriendlyName(false);
            } catch (IOException var6) {
               this.a[var1] = var2.getBluetoothAddress();
            }
         }

         this.b = 7;

         while (this.b != 1) {
            synchronized (this) {
               try {
                  this.wait(2000L);
               } catch (InterruptedException var4) {
               }
            }

            if (a == null) {
               return true;
            }
         }
      }

      UUID[] var7;
      (var7 = new UUID[2])[0] = new UUID(256L);
      var7[1] = new UUID(this.a, false);
      int var8 = this.a.size();

      while (var8-- > 0) {
         this.b = 4;
         if (this.a(var7, (RemoteDevice)this.a.elementAt(var8))) {
            return true;
         }

         this.b = 5;
         int var3 = this.b.size();

         while (var3-- > 0) {
            if (!this.a((ServiceRecord)this.b.elementAt(var3))) {
               this.b = 8;
               this.a = null;
               this.a = null;
               this.a = null;
               this.b = null;
               return false;
            }
         }
      }

      return true;
   }

   public static final boolean a(int var0) {
      if (a != null && a.b == 7) {
         try {
            RemoteDevice var4 = (RemoteDevice)a.a.elementAt(var0);
            a.a.removeAllElements();
            a.a.addElement(var4);
         } catch (ArrayIndexOutOfBoundsException var3) {
         }

         synchronized (a) {
            a.b = 1;
            a.notify();
            return false;
         }
      } else {
         return true;
      }
   }

   public static final boolean a(String var0, int var1, boolean var2) {
      if (a == null && var0 != null && var1 >= 0 && var1 <= 2) {
         try {
            new UUID(var0, false);
         } catch (NumberFormatException var4) {
            return true;
         } catch (IllegalArgumentException var5) {
            return true;
         }

         try {
            var2 = LocalDevice.getLocalDevice().getDiscoverable();
         } catch (BluetoothStateException var3) {
            return true;
         }

         if (var2 == 0) {
            return true;
         }

         (a = new f(var0, var1, var2)).start();
         return false;
      } else {
         return true;
      }
   }

   public static final int a() {
      return a == null ? 0 : a.b;
   }

   public static final boolean a(byte[] var0) {
      if (var0 != null && a != null && a.a != null) {
         try {
            a.a.send(var0);
            return false;
         } catch (IOException var1) {
            return true;
         }
      } else {
         return true;
      }
   }

   private final boolean e() {
      while (true) {
         if (this.f != 0) {
            synchronized (this) {
               try {
                  this.wait(2000L);
               } catch (InterruptedException var3) {
               }
            }

            if (a != null) {
               continue;
            }

            return true;
         }

         boolean var1;
         try {
            this.f = this.a.receive(this.a);
            var1 = false;
         } catch (IOException var6) {
            this.f = -1;
            var1 = true;
         }

         synchronized (this) {
            this.notify();
            return var1;
         }
      }
   }

   private final boolean a(byte[] var1, boolean var2) {
      while (true) {
         if (this.f <= 0) {
            synchronized (this) {
               try {
                  this.wait(2000L);
               } catch (InterruptedException var3) {
               }
            }

            if (this.f >= 0 && this.f != 0) {
               continue;
            }

            return true;
         }

         synchronized (this) {
            System.arraycopy(this.a, 0, var1, 0, this.f);
            this.f = 0;
            this.notify();
            return false;
         }
      }
   }

   public static final boolean b(byte[] var0) {
      if (var0 == null || a == null || a.a == null) {
         return true;
      }

      if (a.a) {
         return a.a(var0, true);
      }

      try {
         a.a.receive(var0);
         return false;
      } catch (IOException var1) {
         return true;
      }
   }

   public static final boolean a() {
      if (a.a) {
         return a != null && a.f != 0;
      }

      try {
         return a != null && a.a != null && a.a.ready();
      } catch (IOException var0) {
         return false;
      }
   }

   public static final void a() {
      if (a != null) {
         if (a.a != null) {
            if (a.e == -1) {
               a.a.cancelInquiry(a);
            } else {
               a.a.cancelServiceSearch(a.e);
            }
         }

         try {
            if (a.a != null) {
               a.a.close();
            }

            if (a.a != null) {
               a.a.close();
            }
         } catch (IOException var1) {
         }

         try {
            LocalDevice.getLocalDevice().setDiscoverable(a.c);
         } catch (BluetoothStateException var0) {
         }

         a = null;
      }
   }

   public final void deviceDiscovered(RemoteDevice var1, DeviceClass var2) {
      if (var2.getMajorDeviceClass() == this.d && !this.a.contains(var1)) {
         this.a.addElement(var1);
      }
   }

   public final void inquiryCompleted(int var1) {
      this.b = true;
      this.c = var1 == 5;
      synchronized (this) {
         this.notify();
      }
   }

   public final void servicesDiscovered(int var1, ServiceRecord[] var2) {
      if (var1 == this.e) {
         var1 = var2.length;

         while (var1-- > 0) {
            this.b.addElement(var2[var1]);
         }
      }
   }

   public final void serviceSearchCompleted(int var1, int var2) {
      this.e = -1;
      this.d = true;
      this.e = var2 == 2;
      synchronized (this) {
         this.notify();
      }
   }

   public final void run() {
      boolean var1;
      if (this.a == 0) {
         var1 = this.b();
      } else {
         var1 = this.d();
      }

      if (this.a) {
         while (!var1) {
            var1 = this.e();
         }
      }

      if (var1) {
         this.b = 0;
      }
   }
}
