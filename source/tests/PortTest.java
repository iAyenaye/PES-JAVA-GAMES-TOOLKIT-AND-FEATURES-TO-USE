import java.io.*;
import java.lang.reflect.*;
import java.util.*;
import javax.microedition.lcdui.*;
import javax.microedition.rms.*;
import org.microemu.app.Headless;
import org.microemu.app.Common;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.j2se.J2SEDevice;

public final class PortTest {
    static int checks;
    static void check(boolean yes,String message) { if(!yes) throw new AssertionError(message); checks++; }
    static Field field(Class<?> cls,String name,Class<?> type) throws Exception {
        for(Field f:cls.getDeclaredFields()) if(f.getName().equals(name)&&f.getType()==type){ f.setAccessible(true); return f; }
        throw new NoSuchFieldException(cls.getName()+"."+name+":"+type);
    }
    static Object val(Object o,String n,Class<?> type) throws Exception { return field(o.getClass(),n,type).get(o); }
    static void setB(String name,Class<?> type,Object x) throws Exception { field(b.class,name,type).set(null,x); }
    static class Stub extends javax.microedition.midlet.MIDlet {
        protected void startApp() {} protected void pauseApp() {} protected void destroyApp(boolean force) {}
    }
    static class Screen extends Canvas { protected void paint(Graphics g) {} }
    static void relayReload() throws Exception {
        field(zOnlineEditor.class,"loaded",boolean.class).setBoolean(null,false);
        field(zOnlineEditor.class,"active",boolean.class).setBoolean(null,false);
    }
    static final String PROP="pes.online.address";
    static final String RELAY="PES_ONLINE_EDITOR_V1";
    static Object open(b canvas, Display display, Canvas idle) throws Exception {
        canvas.keyPressed(42); // Exercise the actual patched game key hook.
        Object editor=field(zOnlineEditor.class,"opened",zOnlineEditor.class).get(null);
        check(editor!=null,"Online key opens editor");
        display.setCurrent(idle); // Keep game Canvas paint/threads out of this isolated UI test.
        field(zOnlineEditor.class,"caller",Canvas.class).set(editor,idle);
        return editor;
    }
    static void cmd(Object editor,String n) throws Exception {
        ((CommandListener)editor).commandAction((Command)val(editor,n,Command.class),(Form)val(editor,"form",Form.class));
    }
    public static void main(String[] args) throws Exception {
        Headless head=new Headless();
        Common emulator=(Common)field(Headless.class,"emulator",Common.class).get(head);
        emulator.initParams(new ArrayList(Arrays.asList("--rms","memory")),new DeviceEntry("Default device",null,"org/microemu/device/default/device.xml",true,false),J2SEDevice.class);
        Field uf=field(sun.misc.Unsafe.class,"theUnsafe",sun.misc.Unsafe.class);
        b canvas=(b)((sun.misc.Unsafe)uf.get(null)).allocateInstance(b.class);
        Display display=Display.getDisplay(new Stub());
        Canvas idle=new Screen();
        field(a.class,"a",Display.class).set(null,display); field(a.class,"a",b.class).set(null,canvas);
        display.setCurrent(idle);
        Properties config=new Properties(); try(InputStream in=zOnlineEditor.class.getResourceAsStream("/online.txt")){config.load(in);}
        String defaults=config.getProperty("host")+":"+config.getProperty("port");
        check(defaults.indexOf("null")==-1,"online.txt values");
        System.setProperty(PROP,"override.example:6210");
        check("override.example:6210".equals(zOnlineEditor.effectiveAddress(PROP)),"emulator property before an explicit save");
        short[][] menu=new short[50][]; menu[49]=new short[]{86,87,88};
        check(Arrays.equals(zLocal.extMenu(menu)[49],new short[]{121,117,118,119,86,87,88}),"Wok submenu order");
        setB("i",int.class,67); setB("aa",int.class,67); setB("c",short[].class,menu[49]);
        setB("X",int.class,1); check(!b.zzOnlineEditable()&&b.zzLanEditable(),"LAN row uses LAN editor only");
        setB("X",int.class,0); check(b.zzOnlineEditable()&&!b.zzLanEditable(),"Online row uses Online editor only");
        setB("X",int.class,7); check(!b.zzOnlineEditable(),"invalid selection guarded"); setB("X",int.class,0);
        Object editor=open(canvas,display,idle); TextField host=(TextField)val(editor,"address",TextField.class), port=(TextField)val(editor,"portField",TextField.class);
        check(defaults.equals(host.getString()+":"+port.getString()),"editor shows bundled default");
        host.setString("relay.example"); port.setString("70000"); cmd(editor,"save");
        check(field(zOnlineEditor.class,"opened",zOnlineEditor.class).get(null)!=null,"reject invalid port without closing");
        port.setString("6001"); cmd(editor,"save"); relayReload();
        check("relay.example:6001".equals(zOnlineEditor.effectiveAddress(PROP)),"Save/reload overrides property");
        editor=open(canvas,display,idle); cmd(editor,"defaults");
        check(defaults.equals(((TextField)val(editor,"address",TextField.class)).getString()+":"+((TextField)val(editor,"portField",TextField.class)).getString()),"Defaults fills shipped values");
        cmd(editor,"cancel"); check("relay.example:6001".equals(zOnlineEditor.effectiveAddress(PROP)),"Cancel keeps saved values");
        editor=open(canvas,display,idle); cmd(editor,"defaults"); cmd(editor,"save"); relayReload();
        check(defaults.equals(zOnlineEditor.effectiveAddress(PROP)),"Defaults + Save restores shipped address");
        RecordStore rec=RecordStore.openRecordStore(RELAY,false); byte[] bad={1}; rec.setRecord(1,bad,0,bad.length); rec.closeRecordStore(); relayReload();
        check("override.example:6210".equals(zOnlineEditor.effectiveAddress(PROP)),"invalid saved data falls back to property");
        System.clearProperty(PROP);
        for(int idx=0;idx<6;idx++) check(PlayerMenuOrder.toMenu(PlayerMenuOrder.fromMenu(idx))==idx,"player-menu round trip "+idx);
        String[] labels=zPlayer.labels(new String[468]);
        check("FONT STYLE".equals(labels[469])&&"NAME".equals(labels[483]),"Wok font and player labels");
        int[] optionState=zPlayer.state(new int[40]);
        check(optionState[41]==6&&optionState[42]==2&&optionState[44]==0,"menu default positions and option count");
        b.zzCameraSetMode(3); b.zzPlayerSetMode(5); b.zzPlayerSetSize(4); b.zzFontSetStyle(5);
        zCamera.load();
        check(b.zzCameraMode()==0&&b.zzPlayerMode()==0&&b.zzPlayerSize()==2&&FontStyles.style()==0,"fresh RMS defaults");
        b.zzFontSetStyle(99); check(FontStyles.style()==0,"bad font index falls back to stock");
        b.zzCameraSetMode(2); b.zzPlayerSetMode(5); b.zzPlayerSetSize(4); b.zzFontSetStyle(3);
        check(zPlayer.namesVisible()&&!zPlayer.visible()&&zPlayer.percent()==150,"Name-only mode, indicator hidden, and selected sizing");
        zCamera.save();
        b.zzCameraSetMode(0); b.zzPlayerSetMode(0); b.zzPlayerSetSize(2); b.zzFontSetStyle(0); zCamera.load();
        check(b.zzCameraMode()==2&&b.zzPlayerMode()==5&&b.zzPlayerSize()==4&&FontStyles.style()==3,"camera, player mode, size and font save/reload together");
        b.zzPlayerSetMode(1); check(!zPlayer.namesVisible()&&!zPlayer.visible(),"Off hides name and marker");
        short[][] optionMenus=zPlayer.menus(new short[][]{{54,122,16}});
        check(Arrays.equals(optionMenus[0],new short[]{54,126,122,123,124,125,16}),"camera/player/size/font rows plus e23 Low Memory: "+Arrays.toString(optionMenus[0]));
        check("PES CLASSIC".equals(FontStyles.LABELS[0]),"stock font uses the Wok label");
        // Check that the real zoomed-camera path sizes the name and does not treat it as a marker.
        b.zzPlayerSetMode(5); b.zzPlayerSetSize(4); b.zzFontSetStyle(0);
        int[] scratch=new int[256*2]; field(zCamera.class,"smallSource",int[].class).set(null,scratch);
        scratch[0]=0xFFFFFFFF; scratch[1]=0xFFFFFFFF; scratch[256]=0xFFFFFFFF; scratch[257]=0xFFFFFFFF;
        Class<?>[] types={Graphics.class,int.class,int.class,int.class,int.class,int.class,int.class,int.class,int.class,boolean.class};
        Method small=zCamera.class.getDeclaredMethod("smallPixels",types); small.setAccessible(true);
        Image target=Image.createImage(10,10); Graphics g=target.getGraphics(); g.setColor(0); g.fillRect(0,0,10,10);
        small.invoke(null,g,256,0,0,2,2,0,0,20,false);
        int[] rgb=new int[100]; target.getRGB(rgb,0,10,0,0,10,10);
        check((rgb[22]&0xffffff)==0xffffff&&(rgb[23]&0xffffff)==0,"zoomed camera renders name-only glyph at 150% size: "+Integer.toHexString(rgb[22])+" / "+Integer.toHexString(rgb[23]));
        System.out.println("PASS "+checks+" e23 port checks: menu order, Online editor lifecycle and defaults, settings mapping and RMS persistence.");
    }
}
