import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;
import javax.microedition.rms.RecordStore;

public final class zOnlineEditor implements CommandListener {
   private static final String STORE = "PES_ONLINE_EDITOR_V1";
   private static boolean loaded;
   private static boolean active;
   private static String defaultHost = "88988m63.free.tryportwarp.cc";
   private static String host = "88988m63.free.tryportwarp.cc";
   private static int defaultPort = 17019;
   private static int port = 17019;
   private static zOnlineEditor opened;
   private final Canvas caller;
   private final Display display;
   private final Form form;
   private final TextField address;
   private final TextField portField;
   private final StringItem message;
   private final Command save = new Command("Save", 4, 1);
   private final Command cancel = new Command("Cancel", 2, 2);
   private final Command defaults = new Command("Defaults", 1, 3);

   private zOnlineEditor(Canvas var1) {
      load();
      this.caller = var1;
      this.display = b.zzLanDisplay();
      this.form = new Form("Online Relay Settings");
      this.form
         .append(new StringItem("Controls", "Press * on Online to edit. Save, then select Online normally to connect. Saving settings does not connect."));
      this.form.append(new StringItem("Build defaults", defaultHost + " : " + defaultPort));
      this.address = new TextField("Relay host or IPv4", host, 253, 0);
      this.portField = new TextField("Relay TCP port", String.valueOf(port), 5, 2);
      this.form.append(this.address);
      this.form.append(this.portField);
      this.form
         .append(
            new StringItem(
               "Options & connection help",
               "Enter the hostname or IPv4 address of a compatible PES raw TCP relay and its port. Do not include a URL scheme or path. A website or WebSocket endpoint will not work. Both players should use the same relay. An emulator property can override the build default until you save an address here."
            )
         );
      this.message = new StringItem(
         "", "Save keeps your relay host and port. Cancel keeps the old settings. Defaults fills the original address; press Save to apply."
      );
      this.form.append(this.message);
      this.form.addCommand(this.save);
      this.form.addCommand(this.cancel);
      this.form.addCommand(this.defaults);
      this.form.setCommandListener(this);
   }

   public static boolean openIfOnline(int var0, Canvas var1) {
      if (opened != null) {
         return true;
      } else if (var0 == 42 && b.zzOnlineEditable()) {
         zOnlineEditor var2 = new zOnlineEditor(var1);
         clearKeys();
         opened = var2;
         var2.display.setCurrent(var2.form);
         return true;
      } else {
         return false;
      }
   }

   private static void clearKeys() {
      b.zzLanReset();
      int[] var0 = b.zzLanKeys();

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = 0;
      }
   }

   public void commandAction(Command var1, Displayable var2) {
      if (var2 == this.form) {
         if (var1 == this.cancel) {
            this.finish(true);
         } else if (var1 == this.defaults) {
            this.address.setString(defaultHost);
            this.portField.setString(String.valueOf(defaultPort));
            this.message.setText("Defaults filled. Save to apply, or Cancel to keep your previous settings.");
         } else if (var1 == this.save) {
            String var3 = this.address.getString().trim();

            int var4;
            try {
               var4 = parsePort(this.portField.getString());
               validateHost(var3);
            } catch (IllegalArgumentException var6) {
               this.message.setText(var6.getMessage());
               return;
            }

            boolean var5 = saveSettings(var3, var4);
            this.finish(var5);
         }
      }
   }

   private void finish(boolean var1) {
      clearKeys();
      opened = null;
      if (var1) {
         this.display.setCurrent(this.caller);
      } else {
         Alert var2 = new Alert(
            "Online relay settings",
            "Applied for this session, but device storage was unavailable. You may need to enter the settings again after restarting.",
            null,
            AlertType.WARNING
         );
         var2.setTimeout(-2);
         this.display.setCurrent(var2, this.caller);
      }

      this.caller.repaint();
   }

   static int parsePort(String var0) {
      if (var0 != null && var0.length() != 0 && var0.length() <= 5) {
         int var1 = 0;

         for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3 = var0.charAt(var2);
            if (var3 < '0' || var3 > '9') {
               throw new IllegalArgumentException("Port must contain digits only (1-65535).");
            }

            var1 = var1 * 10 + var3 - 48;
         }

         if (var1 >= 1 && var1 <= 65535) {
            return var1;
         } else {
            throw new IllegalArgumentException("Port must be from 1 to 65535.");
         }
      } else {
         throw new IllegalArgumentException("Enter a TCP port from 1 to 65535.");
      }
   }

   static void validateHost(String var0) {
      if (var0 != null && var0.length() != 0 && var0.length() <= 253) {
         boolean var1 = true;

         for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3 = var0.charAt(var2);
            if ((var3 < '0' || var3 > '9') && var3 != '.') {
               var1 = false;
            }
         }

         if (var1) {
            int var6 = 0;
            int var8 = 0;

            for (int var4 = 0; var4 <= var0.length(); var4++) {
               if (var4 == var0.length() || var0.charAt(var4) == '.') {
                  if (var4 == var8 || var4 - var8 > 3) {
                     throw new IllegalArgumentException("IPv4 must have four numbers, each from 0 to 255.");
                  }

                  int var5 = Integer.parseInt(var0.substring(var8, var4));
                  if (var5 > 255) {
                     throw new IllegalArgumentException("IPv4 numbers must be from 0 to 255.");
                  }

                  var6++;
                  var8 = var4 + 1;
               }
            }

            if (var6 != 4) {
               throw new IllegalArgumentException("IPv4 must have four numbers, for example 10.147.17.20.");
            }
         } else {
            int var7 = 0;

            for (int var9 = 0; var9 <= var0.length(); var9++) {
               if (var9 != var0.length() && var0.charAt(var9) != '.') {
                  char var10 = var0.charAt(var9);
                  if ((var10 < 'a' || var10 > 'z') && (var10 < 'A' || var10 > 'Z') && (var10 < '0' || var10 > '9') && var10 != '-') {
                     throw new IllegalArgumentException("IP/address only: no spaces, URL prefix, slash, or port. Use the TCP port field.");
                  }
               } else {
                  if (var9 == var7 || var9 - var7 > 63 || var0.charAt(var7) == '-' || var0.charAt(var9 - 1) == '-') {
                     throw new IllegalArgumentException("Enter an IPv4 address or valid hostname, without a URL or port.");
                  }

                  var7 = var9 + 1;
               }
            }
         }
      } else {
         throw new IllegalArgumentException("Enter the host's IPv4 address or hostname.");
      }
   }

   private static synchronized void load() {
      if (!loaded) {
         InputStream var0 = null;

         try {
            var0 = Class.forName("zOnlineEditor").getResourceAsStream("/online.txt");
            if (var0 != null) {
               StringBuffer var1 = new StringBuffer();

               int var2;
               while ((var2 = var0.read()) != -1) {
                  var1.append((char)var2);
               }

               String var3 = var1.toString();
               boolean var4 = true;
               int var5 = 0;

               for (int var6 = 0; var6 <= var3.length(); var6++) {
                  if (var6 == var3.length() || var3.charAt(var6) == '\n' || var3.charAt(var6) == '\r') {
                     String var7 = var3.substring(var5, var6).trim();
                     var5 = var6 + 1;
                     if (var7.startsWith("port=")) {
                        defaultPort = parsePort(var7.substring(5).trim());
                     } else if (var4 && var7.length() > 0 && var7.charAt(0) != '#' && (var7.startsWith("host=") || var7.indexOf(61) < 0)) {
                        defaultHost = var7.startsWith("host=") ? var7.substring(5).trim() : var7;
                        var4 = false;
                     }
                  }
               }

               int var40 = defaultHost.indexOf(58);
               if (var40 >= 0) {
                  defaultPort = parsePort(defaultHost.substring(var40 + 1));
                  defaultHost = defaultHost.substring(0, var40);
               }

               validateHost(defaultHost);
            }
         } catch (Exception var34) {
            defaultHost = "88988m63.free.tryportwarp.cc";
            defaultPort = 17019;
         } finally {
            if (var0 != null) {
               try {
                  var0.close();
               } catch (IOException var31) {
               }
            }
         }

         host = defaultHost;
         port = defaultPort;
         RecordStore var36 = null;

         try {
            var36 = RecordStore.openRecordStore("PES_ONLINE_EDITOR_V1", false);
            DataInputStream var37 = new DataInputStream(new ByteArrayInputStream(var36.getRecord(1)));
            if (var37.readUnsignedByte() == 1) {
               String var38 = var37.readUTF();
               int var39 = var37.readUnsignedShort();
               validateHost(var38);
               parsePort(String.valueOf(var39));
               host = var38;
               port = var39;
               active = true;
            }
         } catch (Exception var32) {
         } finally {
            if (var36 != null) {
               try {
                  var36.closeRecordStore();
               } catch (Exception var30) {
               }
            }
         }

         loaded = true;
      }
   }

   static synchronized boolean saveSettings(String var0, int var1) {
      validateHost(var0);
      parsePort(String.valueOf(var1));
      load();
      host = var0;
      port = var1;
      active = true;
      RecordStore var2 = null;

      try {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var4 = new DataOutputStream(var3);
         var4.writeByte(1);
         var4.writeUTF(host);
         var4.writeShort(port);
         var4.flush();
         byte[] var5 = var3.toByteArray();
         var2 = RecordStore.openRecordStore("PES_ONLINE_EDITOR_V1", true);
         if (var2.getNumRecords() == 0) {
            var2.addRecord(var5, 0, var5.length);
         } else {
            var2.setRecord(1, var5, 0, var5.length);
         }

         return true;
      } catch (Exception var16) {
         return false;
      } finally {
         if (var2 != null) {
            try {
               var2.closeRecordStore();
            } catch (Exception var15) {
            }
         }
      }
   }

   public static void drawHint(Graphics var0, Canvas var1) {
      if (opened == null && b.zzOnlineEditable()) {
         int var2 = var0.getClipX();
         int var3 = var0.getClipY();
         int var4 = var0.getClipWidth();
         int var5 = var0.getClipHeight();
         var0.setClip(0, 0, var1.getWidth(), var1.getHeight());
         b.zzLanHint();
         var0.setClip(var2, var3, var4, var5);
      }
   }

   static synchronized String effectiveAddress(String var0) {
      load();
      return !active ? System.getProperty(var0) : host + ':' + port;
   }

   public static boolean openEditors(int var0, Canvas var1) {
      return openIfOnline(var0, var1) ? true : zLanEditor.openIfLan(var0, var1);
   }

   public static void drawEditors(Graphics var0, Canvas var1) {
      zLanEditor.drawHint(var0, var1);
      drawHint(var0, var1);
   }
}
