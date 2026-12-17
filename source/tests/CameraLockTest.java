import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Graphics;
import org.microemu.app.Headless;
import org.microemu.app.Common;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.j2se.J2SEDevice;

public final class CameraLockTest {
    private static int checks;
    private static void check(boolean ok,String message) {
        if (!ok) throw new AssertionError(message);
        checks++;
    }
    public static void main(String[] args) throws Exception {
        Headless head=new Headless();
        Common em=(Common)MatchHudTest.f(Headless.class,"emulator",Common.class).get(head);
        em.initParams(new ArrayList(Arrays.asList("--rms","memory")),new DeviceEntry("Default device",null,"org/microemu/device/default/device.xml",true,false),J2SEDevice.class);
        int[] values=(int[])MatchHudTest.f(b.class,"b",int[].class).get(null);
        MatchHudTest.f(zLowMemory.class,"values",int[].class).set(null,values);
        Method read=b.class.getDeclaredMethod("zzReadMenuOption",int[].class,int.class);
        Method write=b.class.getDeclaredMethod("zzWriteMenuOption",int[].class,int.class,int.class);
        read.setAccessible(true); write.setAccessible(true);
        Graphics screen=Image.createImage(240,320).getGraphics();
        b.zzCameraSetGraphics(screen);
        for(int preferred=0;preferred<4;preferred++) {
            write.invoke(null,values,46,0);
            write.invoke(null,values,38,preferred);
            check((Integer)read.invoke(null,values,38)==preferred,"Camera View mirrors preference while Off");
            check(zPerf.camera(b.zzCameraMode())==preferred,"Off uses saved selection");
            zCamera.begin();
            check((b.zzCameraGraphics()!=screen)==(preferred!=0),"Off uses zoom buffer only for zoom views");
            zCamera.end();
            write.invoke(null,values,46,1);
            check((Integer)read.invoke(null,values,46)==1,"Low Memory row remains editable and displays On");
            check((Integer)read.invoke(null,values,38)==0,"Camera View displays Normal while On");
            write.invoke(null,values,38,(preferred+1)%4);
            write.invoke(null,values,38,(preferred+3)%4);
            check(b.zzCameraMode()==preferred,"Locked menu ignores both cycle directions");
            zCamera.begin();
            check(zCamera.width()==240 && zCamera.height()==320 && b.zzCameraGraphics()==screen,"On uses Normal 2D render surface");
            check(MatchHudTest.f(zCamera.class,"world",Image.class).get(null)==null,"On releases zoom image");
            zCamera.end();
            zCamera.save();
            b.zzCameraSetMode((preferred+1)%4); values[46]=0;
            zCamera.load();
            check(zLowMemory.enabled() && b.zzCameraMode()==preferred,"RMS reload restores Low Memory and stored preference independently");
            check(zPerf.camera(b.zzCameraMode())==0,"Reloaded Low Memory still locks the renderer");
            write.invoke(null,values,46,0);
            check((Integer)read.invoke(null,values,38)==preferred && zPerf.camera(b.zzCameraMode())==preferred,"Turning Off restores the prior camera immediately");
        }
        System.out.println("PASS "+checks+" e23 Camera View lock, zoom buffer, and RMS checks.");
    }
}
