import java.io.*;
import java.lang.reflect.*;
import java.util.*;
import javax.microedition.lcdui.*;
import org.microemu.app.Headless;
import org.microemu.app.Common;
import org.microemu.device.DeviceFactory;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.app.util.DeviceEntry;
import javax.microedition.rms.RecordStore;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

public final class LanEditorTest {
    public static final class TestMIDlet extends javax.microedition.midlet.MIDlet {
        protected void startApp() { }
        protected void pauseApp() { }
        protected void destroyApp(boolean unconditional) { }
    }
    public static final class TestCanvas extends Canvas {
        protected void paint(Graphics graphics) { }
    }
    static void useReturnCanvas(Canvas canvas) throws Exception {
        Object editor = field(zLanEditor.class, "opened", zLanEditor.class).get(null);
        if (editor != null) field(zLanEditor.class, "caller", Canvas.class).set(editor, canvas);
    }
    static int checks;
    static void check(boolean value, String label) {
        checks++; if (!value) throw new AssertionError(label);
    }
    static Field field(Class c, String name, Class type) throws Exception {
        for (Field f : c.getDeclaredFields()) if (f.getName().equals(name) && f.getType() == type) { f.setAccessible(true); return f; }
        throw new NoSuchFieldException(name);
    }
    static Object value(Object o, String name, Class type) throws Exception { return field(o.getClass(), name, type).get(o); }
    static void setB(String name, Class type, Object val) throws Exception { field(b.class, name, type).set(null, val); }
    static void reload() throws Exception {
        field(zLanEditor.class, "loaded", Boolean.TYPE).setBoolean(null, false);
        field(zLanEditor.class, "active", Boolean.TYPE).setBoolean(null, false);
    }
    static void badHost(String h) {
        try { zLanEditor.validateHost(h); throw new AssertionError("accepted host " + h); }
        catch (IllegalArgumentException correct) { checks++; }
    }
    static void badPort(String p) {
        try { zLanEditor.parsePort(p); throw new AssertionError("accepted port " + p); }
        catch (IllegalArgumentException correct) { checks++; }
    }
    static void verifyLanConfig(String expectedHost, int expectedPort) throws Exception {
        Constructor cons = zLan.class.getDeclaredConstructor(String.class, Integer.TYPE); cons.setAccessible(true);
        for (int role = 0; role < 3; role++) {
            Object lan = cons.newInstance("test-session", Integer.valueOf(role));
            Method load = zLan.class.getDeclaredMethod("loadConfig"); load.setAccessible(true); load.invoke(lan);
            Vector hosts = (Vector)field(zLan.class, "hostList", Vector.class).get(lan);
            check(hosts.size() == 1 && expectedHost.equals(hosts.elementAt(0)), "actual zLan hosts, role " + role);
            check(field(zLan.class, "port", Integer.TYPE).getInt(lan) == expectedPort, "actual zLan port, role " + role);
        }
    }
    public static void main(String[] args) throws Exception {
        Headless head = new Headless();
        Field f = Headless.class.getDeclaredField("emulator"); f.setAccessible(true);
        Common emulator = (Common)f.get(head);
        emulator.initParams(new ArrayList(Arrays.asList("--rms", "memory")), new DeviceEntry("Default device", null, "org/microemu/device/default/device.xml", true, false), J2SEDevice.class);
        Field uf = sun.misc.Unsafe.class.getDeclaredField("theUnsafe"); uf.setAccessible(true);
        sun.misc.Unsafe unsafe = (sun.misc.Unsafe)uf.get(null);
        // Deliberately avoid starting the real game threads during the UI test.
        javax.microedition.midlet.MIDlet midlet = new TestMIDlet();
        Canvas canvas = (Canvas)unsafe.allocateInstance(b.class);
        Display display = Display.getDisplay(midlet);
        field(a.class, "a", Display.class).set(null, display);
        field(a.class, "a", b.class).set(null, canvas);
        Canvas returnCanvas = new TestCanvas();
        display.setCurrent(returnCanvas);
        try { RecordStore.deleteRecordStore("PES_LAN_EDITOR_V1"); } catch (Exception noStore) { }
        reload();
        Vector original = new Vector(); original.addElement("127.0.0.1");
        check(zLanEditor.configureHosts(original) == original, "untouched defaults preserve host list");
        check(zLanEditor.configurePort(5555) == 5555, "original default port");
        verifyLanConfig("127.0.0.1", 5555);
        for (String host : new String[]{"127.0.0.1", "10.147.17.20", "192.168.1.3", "255.255.255.255", "game-host.example", "localhost"}) { zLanEditor.validateHost(host); checks++; }
        for (String host : new String[]{"", "300.1.1.1", "1.2.3", "1..2.3", "1.2.3.4.5", "http://10.1.1.1", "10.1.1.1:5555", "a b", "-abc.test", "abc-.test", "a..b", "::1"}) badHost(host);
        for (String port : new String[]{"1", "5555", "65535"}) { check(zLanEditor.parsePort(port) == Integer.parseInt(port), "valid port"); }
        for (String port : new String[]{"", "0", "65536", "-1", "+5", "55x5", " 5555", "999999"}) badPort(port);
        short[] menu = new short[]{86,87,88,117,118,119,121};
        setB("c", short[].class, menu);
        setB("i", Integer.TYPE, Integer.valueOf(67)); setB("aa", Integer.TYPE, Integer.valueOf(67));
        for (int row = 0; row < menu.length; row++) {
            setB("X", Integer.TYPE, Integer.valueOf(row));
            check(b.zzLanEditable() == (row >= 3 && row <= 5), "gate menu row " + row);
        }
        setB("X", Integer.TYPE, Integer.valueOf(3));
        for (int state : new int[]{0,5,63,68,69,70,71}) {
            setB("i", Integer.TYPE, Integer.valueOf(state)); check(!b.zzLanEditable(), "not active outside LAN menu " + state); check(!zLanEditor.openIfLan(42,canvas), "star untouched outside LAN menu " + state);
        }
        setB("i", Integer.TYPE, Integer.valueOf(67)); setB("aa", Integer.TYPE, Integer.valueOf(68));
        check(!b.zzLanEditable(), "not during transition"); setB("aa", Integer.TYPE, Integer.valueOf(67));
        setB("X", Integer.TYPE, Integer.valueOf(-1)); check(!b.zzLanEditable(), "negative cursor guarded");
        setB("X", Integer.TYPE, Integer.valueOf(7)); check(!b.zzLanEditable(), "past end guarded");
        setB("X", Integer.TYPE, Integer.valueOf(3));
        ((b)canvas).keyPressed(53);
        check(field(b.class,"A",Integer.TYPE).getInt(null) == 4096, "5 retains original key mapping");
        b.zzLanReset(); ((b)canvas).keyPressed(-5);
        check(field(b.class,"A",Integer.TYPE).getInt(null) == 16, "Confirm retains original key mapping");
        check(!zLanEditor.openIfLan(-6, canvas), "old left softkey no longer opens editor");
        check(!zLanEditor.openIfLan(53, canvas), "5 is not intercepted by editor");
        check(!zLanEditor.openIfLan(-5, canvas), "Confirm is not intercepted by editor");
        b.zzLanReset(); ((b)canvas).keyPressed(42); useReturnCanvas(returnCanvas);
        Object editor = field(zLanEditor.class,"opened",zLanEditor.class).get(null);
        check(editor != null, "left softkey opens editor");
        check(field(b.class,"A",Integer.TYPE).getInt(null) == 0, "left softkey is consumed");
        Form form = (Form)value(editor,"form",Form.class);
        TextField address = (TextField)value(editor,"address",TextField.class);
        TextField port = (TextField)value(editor,"portField",TextField.class);
        check(address.getString().equals("127.0.0.1") && port.getString().equals("5555"), "editor prefilled with bundled defaults");
        address.setString("10.147.17.20"); port.setString("65536");
        ((CommandListener)editor).commandAction((Command)value(editor,"save",Command.class),form);
        check(field(zLanEditor.class,"opened",zLanEditor.class).get(null) == editor, "invalid port keeps editor open");
        verifyLanConfig("127.0.0.1",5555);
        port.setString("6000");
        ((CommandListener)editor).commandAction((Command)value(editor,"save",Command.class),form);
        check(field(zLanEditor.class,"opened",zLanEditor.class).get(null) == null, "Save closes editor");
        check(b.zzSel() == 117 && b.zzLanEditable(), "Save does not advance LAN menu");
        verifyLanConfig("10.147.17.20",6000);
        reload(); verifyLanConfig("10.147.17.20",6000);
        ((b)canvas).keyPressed(42); useReturnCanvas(returnCanvas); editor = field(zLanEditor.class,"opened",zLanEditor.class).get(null);
        form = (Form)value(editor,"form",Form.class); address = (TextField)value(editor,"address",TextField.class); port = (TextField)value(editor,"portField",TextField.class);
        check(address.getString().equals("10.147.17.20") && port.getString().equals("6000"), "reopen prefilled with saved settings");
        ((CommandListener)editor).commandAction((Command)value(editor,"defaults",Command.class),form);
        check(address.getString().equals("127.0.0.1") && port.getString().equals("5555"), "Defaults fills original values");
        ((CommandListener)editor).commandAction((Command)value(editor,"cancel",Command.class),form);
        verifyLanConfig("10.147.17.20",6000);
        ((b)canvas).keyPressed(42); useReturnCanvas(returnCanvas); editor = field(zLanEditor.class,"opened",zLanEditor.class).get(null); form=(Form)value(editor,"form",Form.class);
        ((CommandListener)editor).commandAction((Command)value(editor,"defaults",Command.class),form);
        ((CommandListener)editor).commandAction((Command)value(editor,"save",Command.class),form);
        reload(); verifyLanConfig("127.0.0.1",5555);
        RecordStore store = RecordStore.openRecordStore("PES_LAN_EDITOR_V1",false);
        byte[] corrupt = new byte[]{1,127}; store.setRecord(1,corrupt,0,corrupt.length); store.closeRecordStore();
        reload(); check(zLanEditor.configureHosts(original) == original, "corrupt storage preserves bundled configuration");
        verifyLanConfig("127.0.0.1",5555);
        System.out.println("PASS " + checks + " LAN editor checks: real key hooks, validation, Save/Cancel/Defaults, RMS reload, and actual LAN host/auto/manual role settings.");
    }
}
