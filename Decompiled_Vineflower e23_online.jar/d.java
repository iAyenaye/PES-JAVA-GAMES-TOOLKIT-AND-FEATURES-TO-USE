import javax.microedition.lcdui.Image;

public final class d {
   int a;
   int b = -1;
   private int j;
   int c;
   private byte[] a;
   public byte[][] a;
   private short[] a;
   public int d;
   int e = 20;
   public int f;
   private int k;
   int g;
   int h;
   int i;
   Image[] a;

   d(int var1, byte[] var2, short[] var3) {
      this.i = var1;
      this.a = new Image[this.i];
      this.a = new byte[this.i][];
      this.a = var2;
      this.a = var3;
   }

   public final boolean a(int var1, int var2) {
      if ((this.a[(var1 << 1) + 1] & '\uffff') == 0) {
         return false;
      }

      this.c = var1 << 1;
      this.j = var2;
      this.a = 0;
      this.h = 0;
      this.a(0);
      return true;
   }

   public final void a(int var1, boolean var2) {
      this.g = var1;
      if (this.k > this.g || var2) {
         this.k = 0;
      }
   }

   public final boolean a(int var1) {
      return (this.a[(var1 << 1) + 1] & '\uffff') != 0;
   }

   public final boolean a() {
      return this.j == 2 && this.k >= this.g;
   }

   public final void a(int var1) {
      if (this.a != null) {
         var1 = (this.a[this.c] & '\uffff') + var1 * (this.a[this.c + 1] & '\uffff') * (this.i << 2);
      } else {
         var1 = 0;
      }

      if (this.b != var1) {
         this.b = var1;
         this.d = this.b + this.a * 4 * this.i;
      }
   }

   public final void a() {
      if (this.a != null && this.k >= this.g && this.j != 2) {
         this.k = 0;
         this.a++;
         int var1 = (this.a[this.c + 1] & '\uffff') - 1;
         if (this.j == 1) {
            if (this.a > var1) {
               this.a = 0;
            }
         } else if (this.a >= var1) {
            this.a = var1;
            this.j = 2;
         }

         this.d = this.b + this.a * 4 * this.i;
      } else {
         this.k++;
      }

      this.h++;
   }

   private final int c(int var1) {
      return this.d < 0 ? var1 << 2 : this.d + (var1 << 2);
   }

   private int d(int var1) {
      int var2;
      return (var2 = this.b + var1 * 4 * this.i) < 0 ? 0 : var2;
   }

   private final int e(int var1) {
      return ((this.a[var1] & 31) << 8 | this.a[var1 + 1] & 0xFF) << 2;
   }

   public final int a(int var1) {
      int var2 = this.c(var1);
      byte var3 = this.a[var2 + 2];
      if ((this.f & 2) == 0) {
         return var3;
      }

      int var4 = this.e(var2);
      int var5;
      if ((this.a(var2, true) & 4) != 0) {
         var5 = this.a[var1][var4 + 3] & 255;
      } else {
         var5 = this.a[var1][var4 + 2] & 255;
      }

      return 1 - var5 - var3;
   }

   public final int b(int var1) {
      int var2 = this.c(var1);
      byte var3 = this.a[var2 + 3];
      if ((this.f & 1) == 0) {
         return var3;
      }

      int var4 = this.e(var2);
      int var5;
      if ((this.a(var2, true) & 4) != 0) {
         var5 = this.a[var1][var4 + 2] & 255;
      } else {
         var5 = this.a[var1][var4 + 3] & 255;
      }

      return 1 - var5 - var3;
   }

   public final short a(int var1) {
      int var2 = this.c(var1);
      int var3 = this.e(var2);
      return (this.a(var2, true) & 4) != 0 ? (short)(this.a[var1][var3 + 3] & 0xFF) : (short)(this.a[var1][var3 + 2] & 0xFF);
   }

   public final short a(int var1, int var2) {
      var1 = this.d(var2);
      var2 = this.e(var1);
      return (this.a(var1, true) & 4) != 0 ? (short)(this.a[0][var2 + 3] & 0xFF) : (short)(this.a[0][var2 + 2] & 0xFF);
   }

   public final short b(int var1) {
      int var2 = this.c(var1);
      int var3 = this.e(var2);
      return (this.a(var2, true) & 4) != 0 ? (short)(this.a[var1][var3 + 2] & 0xFF) : (short)(this.a[var1][var3 + 3] & 0xFF);
   }

   public final short b(int var1, int var2) {
      var1 = this.d(0);
      var2 = this.e(var1);
      return (this.a(var1, true) & 4) != 0 ? (short)(this.a[0][var2 + 2] & 0xFF) : (short)(this.a[0][var2 + 3] & 0xFF);
   }

   private final int a(int var1, boolean var2) {
      if (!var2) {
         var2 = 0;
      } else {
         var2 = this.f;
      }

      int var3 = (this.a[var1] & 224) >> 5;
      if (var2 != 2) {
         return var3;
      } else {
         return (var3 & 4) != 0 ? var3 ^ 1 : var3 ^ 2;
      }
   }

   public final void a(int var1, int var2, int var3, boolean var4) {
      int var5 = this.c(var3);
      int var6 = this.e(var5);
      int var7;
      if ((var7 = this.a[var3][var6 + 2] & 255) != 0) {
         int var8 = this.a[var3][var6] & 255;
         int var9 = this.a[var3][var6 + 1] & 255;
         var6 = this.a[var3][var6 + 3] & 255;
         var1 += this.a(var3);
         var2 += this.b(var3);
         b.a.drawRegion(this.a[var3], var8, var9, var7, var6, this.a(var5, var4), var1, var2, 20);
      }
   }

   final int zzHudFrame(int var1) {
      return this.c(var1);
   }

   final int zzHudAtlas(int var1) {
      return this.e(var1);
   }

   final int zzHudX(int var1) {
      return this.a(var1);
   }

   final int zzHudY(int var1) {
      return this.b(var1);
   }

   final int zzHudTransform(int var1, boolean var2) {
      return this.a(var1, var2);
   }

   final byte[][] zzHudRegions() {
      return this.a;
   }
}
