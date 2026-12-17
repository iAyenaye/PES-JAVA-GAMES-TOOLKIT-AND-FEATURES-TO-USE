import java.util.ArrayList;
import java.util.Arrays;
import javax.microedition.lcdui.Image;
import org.microemu.app.Headless;
import org.microemu.app.Common;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.j2se.J2SEDevice;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

public final class LagCacheTest {
    static int checks;
    static void ok(boolean test,String why) { if(!test) throw new AssertionError(why); checks++; }
    private static final String RET="(Ljava/lang/String;)Ljavax/microedition/lcdui/Image;";
    static void site(Class<?> owner,String method,String desc,String path,String route) throws Exception {
        int hits=0;
        for(AbstractInsnNode i:OpponentHudTest.method(owner,method,desc).instructions.toArray()) {
            if (!(i instanceof LdcInsnNode) || !("/Latifanz/"+path).equals(((LdcInsnNode)i).cst)) continue;
            AbstractInsnNode n=i.getNext(); while(n!=null && n.getOpcode()<0) n=n.getNext();
            ok(OpponentHudTest.called(n,"zLagCache",route,RET),"correct cache route "+path); hits++;
        }
        ok(hits==1,"exactly one site for "+path);
    }
    static void same(Image a,Image b,String label) {
        ok(a==b,label+" returns the same decoded image on consecutive calls");
    }
    static int[] pixels(Image image) {
        int w=image.getWidth(),h=image.getHeight();
        int[] data=new int[w*h]; image.getRGB(data,0,w,0,0,w,h); return data;
    }
    public static void main(String[] args) throws Exception {
        Headless head=new Headless();
        Common emulator=(Common)MatchHudTest.f(Headless.class,"emulator",Common.class).get(head);
        emulator.initParams(new ArrayList(Arrays.asList("--rms","memory")),new DeviceEntry("Default device",null,"org/microemu/device/default/device.xml",true,false),J2SEDevice.class);
        site(b.class,"j","(II)V","B/BG Suara.png","background");
        site(b.class,"E","()V","B/back.png","background");
        site(b.class,"ci","()V","B/BG Disclaimer.png","background");
        site(b.class,"aO","()V","B/Profil Tim.png","profile");
        site(b.class,"aQ","()V","B/BG Kostum.png","kit");
        site(b.class,"aQ","()V","B/Lantai.png","floor");
        site(b.class,"aW","()V","B/BG Formasi.png","formation");
        site(g.class,"C","()V","G/BG Kedip.png","background");
        site(g.class,"v","()V","G/komentator.png","commentator");
        site(g.class,"v","()V","G/bgscore.png","score");
        int exits=0, reset=0;
        for(AbstractInsnNode i:OpponentHudTest.method(g.class,"C","()V").instructions.toArray()) if(i.getOpcode()==Opcodes.RETURN) {
            AbstractInsnNode n=i.getPrevious(); while(n!=null && n.getOpcode()<0) n=n.getPrevious();
            ok(OpponentHudTest.called(n,"zLagCache","transitionFinished","(I)V"),"transition exit trims its background"); exits++;
        }
        ok(exits>0,"at least one transition exit");
        for(AbstractInsnNode i:OpponentHudTest.method(g.class,"a","(Z)V").instructions.toArray())
            if(OpponentHudTest.called(i,"zLagCache","reset","()V")) reset++;
        ok(reset==1,"one match-load reset");

        String sound="/Latifanz/B/BG Suara.png", wipe="/Latifanz/G/BG Kedip.png";
        String profile="/Latifanz/B/Profil Tim.png", kit="/Latifanz/B/BG Kostum.png", floor="/Latifanz/B/Lantai.png";
        String formation="/Latifanz/B/BG Formasi.png", commentator="/Latifanz/G/komentator.png", score="/Latifanz/G/bgscore.png";
        Image sound1=zLagCache.background(sound);
        same(sound1,zLagCache.background(new String(sound)),"sound background");
        zLagCache.transitionFinished(0);
        same(sound1,zLagCache.background(sound),"unrelated background survives transition check");
        Image wipe1=zLagCache.background(wipe);
        zLagCache.transitionFinished(1);
        same(wipe1,zLagCache.background(wipe),"active transition");
        zLagCache.transitionFinished(0);
        ok(wipe1!=zLagCache.background(wipe),"finished transition released");
        ok(sound1!=zLagCache.background(sound),"shared slot evicted sound when the wipe loaded");
        Image a=zLagCache.profile(profile), b=zLagCache.kit(kit), c=zLagCache.floor(floor), d=zLagCache.formation(formation);
        Image e=zLagCache.commentator(commentator), f=zLagCache.score(score);
        same(a,zLagCache.profile(profile),"profile"); same(b,zLagCache.kit(kit),"kit"); same(c,zLagCache.floor(floor),"floor");
        same(d,zLagCache.formation(formation),"formation"); same(e,zLagCache.commentator(commentator),"commentator"); same(f,zLagCache.score(score),"score");
        ok(Arrays.equals(pixels(Image.createImage(score)),pixels(f)),"cache preserves PNG pixel data");
        Image before=zLagCache.background(sound);
        zLagCache.reset();
        ok(before!=zLagCache.background(sound),"match load drops shared image");
        ok(a!=zLagCache.profile(profile) && b!=zLagCache.kit(kit) && c!=zLagCache.floor(floor) && d!=zLagCache.formation(formation)
           && e!=zLagCache.commentator(commentator) && f!=zLagCache.score(score),"match load drops all six overlays");
        System.out.println("PASS "+checks+" e23 lag cache checks (10 guarded routes, image identity/pixels, single-slot eviction, transition/match lifecycle).");
    }
}
