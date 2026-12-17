import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.app.Headless;
import org.microemu.app.Common;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.j2se.J2SEDevice;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

public final class OpponentHudTest {
    private static final int GLYPH=0xDEB633;
    private static int checks;
    static void check(boolean condition,String label) {if (!condition) throw new AssertionError(label); checks++;}
    static void put(Class<?> type,String name,Class<?> field,Object obj,Object value) throws Exception {
        MatchHudTest.set(type,name,field,obj,value);
    }
    static int render(int expected, int expectedLeft) {
        Image image=MatchHudTest.tile(240,320,0);
        Graphics screen=image.getGraphics(), previous=MatchHudTest.tile(240,320,0).getGraphics();
        b.zzCameraSetGraphics(previous);
        screen.setClip(10,20,90,50);screen.setColor(0x193754);
        zMatchHud.drawOpponent(screen);
        check(b.zzCameraGraphics()==previous,"original graphics target restored");
        check(screen.getClipX()==10 && screen.getClipY()==20 && screen.getClipWidth()==90 && screen.getClipHeight()==50,"incoming clip restored");
        check(screen.getColor()==0x193754,"incoming draw color restored");
        int count=0; int minX=240,maxX=-1; int[] pixels=MatchHudTest.pixels(image);
        for (int p=0;p<pixels.length;p++) if (MatchHudTest.white(pixels[p])==GLYPH) {
            if (p/240<300 || p/240>=307 || p%240<120 || p%240>=218)
                throw new AssertionError("away label crossed its safe region or is off the P1 name row");
            count++;minX=Math.min(minX,p%240);maxX=Math.max(maxX,p%240);
        }
        if (expected>=0) check(count==expected,"expected "+expected+" corner pixels, drew "+count);
        if (count>0) {
            check(minX==expectedLeft,"label grows leftward with width (left edge "+minX+")");
            check(maxX==217,"last glyph stays three pixels clear of the P2 frame");
        }
        return count;
    }
    static void checkBar(Image bar) {
        // Verify the production bar and label together in every font style.
        for (int style=0;style<6;style++) {
            b.zzFontSetStyle(style);
            Image screen=MatchHudTest.tile(240,320,0);
            Graphics out=screen.getGraphics();
            zMatchHud.drawBar(out,bar,0,297,20);
            int[] before=MatchHudTest.pixels(screen);
            // The asset has an actual P2 outline edge at (221,303) in all styles.
            check(MatchHudTest.white(before[303*240+221])!=0,"P2 frame exists at the expected x");
            zMatchHud.drawOpponent(out);
            int[] after=MatchHudTest.pixels(screen);
            int changed=0;
            for (int p=0;p<after.length;p++) if(before[p]!=after[p]) {
                if (p%240<120 || p%240>=218 || p/240<300 || p/240>=307 || MatchHudTest.white(before[p])!=0)
                    throw new AssertionError("away text modified the bar, badges, or left HUD");
                changed++;
            }
            check(changed==119,"all away glyphs beside the actual P2 frame without covering the bar");
        }
        b.zzFontSetStyle(0);
    }
    static MethodNode method(Class<?> type,String name,String desc) throws Exception {
        ClassNode node=new ClassNode();
        try (InputStream in=type.getResourceAsStream("/"+type.getName()+".class")) {new ClassReader(in).accept(node,0);}
        for(Object m:node.methods) if(((MethodNode)m).name.equals(name) && ((MethodNode)m).desc.equals(desc)) return (MethodNode)m;
        throw new AssertionError("missing method "+name);
    }
    static boolean called(AbstractInsnNode i,String owner,String name,String desc) {
        if (!(i instanceof MethodInsnNode) || i.getOpcode()!=Opcodes.INVOKESTATIC) return false;
        MethodInsnNode m=(MethodInsnNode)i;
        return owner.equals(m.owner) && name.equals(m.name) && desc.equals(m.desc);
    }
    public static void main(String[] args) throws Exception {
        Headless head=new Headless();
        Common emulator=(Common)MatchHudTest.f(Headless.class,"emulator",Common.class).get(head);
        emulator.initParams(new ArrayList(Arrays.asList("--rms","memory")),new DeviceEntry("Default device",null,"org/microemu/device/default/device.xml",true,false),J2SEDevice.class);
        int[] settings=(int[])MatchHudTest.f(b.class,"b",int[].class).get(null);
        put(zLowMemory.class,"values",int[].class,null,settings);
        d atlas=new d(1,new byte[4],new short[]{0,1});
        put(d.class,"a",byte[][].class,atlas,new byte[][]{{0,0,5,7}});
        put(d.class,"a",Image[].class,atlas,new Image[]{MatchHudTest.tile(5,7,GLYPH)});
        put(b.class,"c",d.class,null,atlas); put(b.class,"k",byte[].class,null,new byte[256]);
        put(b.class,"d",int.class,null,7);
        c home=MatchHudTest.actor("HOME"), first=MatchHudTest.actor("A"), second=MatchHudTest.actor("AWAY");
        put(g.class,"c",c[].class,null,new c[]{home}); put(g.class,"d",c[].class,null,new c[]{first,second});
        for (int camera=0;camera<4;camera++) {
            b.zzCameraSetMode(camera);
            b.zzPlayerSetMode(0);
            put(b.class,"k",int.class,null,0);
            check("A".equals(g.zzOpponentHudName()),"first away footballer selected"); render(35,213);
            put(b.class,"k",int.class,null,1);
            check("AWAY".equals(g.zzOpponentHudName()),"switch away footballer"); render(119,201);
            b.zzPlayerSetMode(5); render(119,201);
            b.zzPlayerSetMode(1); render(119,201);
            b.zzPlayerSetMode(2); render(119,201);
            b.zzPlayerSetMode(4); render(119,201);
        }
        b.zzPlayerSetMode(1); settings[46]=1; render(119,201); settings[46]=0;
        b.zzPlayerSetMode(2);
        checkBar(Image.createImage("/Latifanz/G/Bar Pemain.png"));
        for(int index:new int[]{-1,2}) {put(b.class,"k",int.class,null,index); check(g.zzOpponentHudName()==null,"invalid player index"); render(0,-1);}
        put(b.class,"k",int.class,null,0);
        for(c[] away:new c[][]{null,new c[0],new c[]{null},new c[]{MatchHudTest.actor("")},new c[]{MatchHudTest.actor(null)}}) {
            put(g.class,"d",c[].class,null,away); render(0,-1);
        }
        put(g.class,"d",c[].class,null,new c[]{MatchHudTest.actor("  A   ")});
        render(35,213);
        put(g.class,"d",c[].class,null,new c[]{MatchHudTest.actor("A A")});
        render(70,206); // Two 5px glyphs + 4px space - 2px of tracking.
        put(g.class,"d",c[].class,null,new c[]{MatchHudTest.actor("   ")});
        render(0,-1);
        char[] longLabel=new char[90]; Arrays.fill(longLabel,'A');
        put(g.class,"d",c[].class,null,new c[]{MatchHudTest.actor(new String(longLabel))});
        render(98*7,120);
        zMatchHud.drawOpponent(null);
        String gfx="(Ljavax/microedition/lcdui/Graphics;)V";
        int exits=0;
        for(AbstractInsnNode i:method(g.class,"v","()V").instructions.toArray()) if(i.getOpcode()==Opcodes.RETURN) {
            AbstractInsnNode previous=i.getPrevious();while(previous!=null&&previous.getOpcode()<0)previous=previous.getPrevious();
            check(called(previous,"zMatchHud","drawOpponent",gfx),"render exit has one final-screen HUD call");exits++;
        }
        check(exits==3,"three original match renderer branches covered");
        for(AbstractInsnNode i:method(zMatchHud.class,"offer","(Lc;II)V").instructions.toArray())
            if(called(i,"zCamera","fixedLabel","(Ljava/lang/String;III)V")) throw new AssertionError("old label still present");
        checks++;
        System.out.println("PASS "+checks+" e23 opponent HUD checks (four cameras, fixed right edge, selection, bar and glyph pixels, modes, safe inputs and renderer exits).");
    }
}
