import java.lang.reflect.*;
import java.util.*;
import javax.microedition.lcdui.*;
import org.microemu.app.Headless;
import org.microemu.app.Common;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.j2se.J2SEDevice;

public final class MatchHudTest {
    static int checks;
    static Field f(Class<?> type,String name,Class<?> fieldType) throws Exception {return PortTest.field(type,name,fieldType);}
    static void set(Class<?> type,String name,Class<?> fieldType,Object obj,Object v) throws Exception {f(type,name,fieldType).set(obj,v);}
    static void check(boolean yes,String msg) { if(!yes) throw new AssertionError(msg); checks++; }
    static int[] settings;
    static final int SPRITE=0x202080, RAIN=0xA9B6CE, SNOW=0xF6FAFF;
    static int white(int p) { return p&0xffffff; }
    static int[] pixels(Image out) {
        int[] rgb=new int[240*320]; out.getRGB(rgb,0,240,0,0,240,320);return rgb;
    }
    static int count(int[] a,int color) {int n=0;for(int p:a)if(white(p)==color)n++;return n;}
    static Image tile(int w,int h,int color) {
        Image i=Image.createImage(w,h);Graphics g=i.getGraphics();g.setColor(color);g.fillRect(0,0,w,h);return i;
    }
    static int[] renderWeather(Method legacy,int type,boolean pause,boolean replay) throws Exception {
        settings[12]=type;
        set(g.class,"a",boolean.class,null,pause);set(g.class,"e",boolean.class,null,replay);
        if(type!=0) {int[] old=new int[type==1?20:64];Arrays.fill(old,7680);set(g.class,"E",int[].class,null,old);}
        Image out=tile(240,320,0);Graphics graphics=out.getGraphics();b.zzCameraSetGraphics(graphics);
        zCamera.begin(); legacy.invoke(null); zCamera.end();
        check(b.zzCameraGraphics()==graphics,"restore screen graphics after weather");
        return pixels(out);
    }
    static c actor(String name) throws Exception {
        byte[] frames=new byte[64];
        // Pose 0 head: part 1 at (-5,-32), rotated 90 degrees (12x6 source => 6-pixel rendered width).
        frames[4]=(byte)0xa0; frames[6]=-5; frames[7]=-32;
        // Pose 1 uses a visibly different anchor; drawing it early would fail the test.
        frames[38]=12; frames[39]=-13;
        d sprite=new d(8,frames,new short[]{0,2});
        byte[][] bounds=new byte[8][4];bounds[1]=new byte[]{0,0,12,6};
        Image[] images=new Image[8];images[1]=tile(12,6,SPRITE);
        set(d.class,"a",byte[][].class,sprite,bounds);set(d.class,"a",Image[].class,sprite,images);
        set(d.class,"b",int.class,sprite,0);
        set(d.class,"d",int.class,sprite,0);set(d.class,"g",int.class,sprite,0);set(d.class,"j",int.class,sprite,1);
        c player=new c(0);set(c.class,"a",d.class,player,sprite);set(c.class,"a",String.class,player,name);return player;
    }
    static int[] bounds(int[] pixels,int cx,int top) {
        int left=240,right=-1,t=320,bottom=-1;
        for(int yy=Math.max(0,top-58);yy<top-1;yy++)for(int xx=cx-36;xx<=cx+36;xx++) {
            if(white(pixels[yy*240+xx])==0)continue;
            left=Math.min(left,xx);right=Math.max(right,xx);t=Math.min(t,yy);bottom=Math.max(bottom,yy);
        }
        return new int[]{left,right,t,bottom};
    }
    static int[] playerFrame(int camera,int size,int style,int playerMode,Method draw,c p1,c p2) throws Exception {
        b.zzCameraSetMode(camera);b.zzPlayerSetMode(playerMode);b.zzPlayerSetSize(size);b.zzFontSetStyle(style);
        Image out=tile(240,320,0);Graphics graphics=out.getGraphics();b.zzCameraSetGraphics(graphics);
        zCamera.begin();
        for (int side=0;side<2;side++) {
            c actor=side==0?p1:p2; d sprite=actor.zzHudSprite();
            set(d.class,"d",int.class,sprite,0);set(d.class,"a",int.class,sprite,0);set(d.class,"k",int.class,sprite,0);
            int center=side==0?76:164;
            int wx=(center*zCamera.width()+239)/240+2,wy=(138*zCamera.height()+319)/320+32;
            draw.invoke(actor,wx,wy);
            int pose=f(d.class,"d",int.class).getInt(sprite);
            check(pose==32,"original sprite animation advanced after pose capture: "+pose);
        }
        zCamera.end();check(b.zzCameraGraphics()==graphics,"camera restored after actor frame");
        return pixels(out);
    }
    public static void main(String[] arg) throws Exception {
        Headless head=new Headless();
        Common emulator=(Common)f(Headless.class,"emulator",Common.class).get(head);
        emulator.initParams(new ArrayList(Arrays.asList("--rms","memory")),new DeviceEntry("Default device",null,"org/microemu/device/default/device.xml",true,false),J2SEDevice.class);
        settings=(int[])f(b.class,"b",int[].class).get(null);
        set(zLowMemory.class,"values",int[].class,null,settings);
        set(i.class,"a",long[].class,null,new long[]{123,456});
        check(b.zzHudP1Index()==0&&b.zzHudP2Index()==0,"real P1/P2 selection indexes");
        Method legacy=g.class.getDeclaredMethod("E");legacy.setAccessible(true);
        for (int mode=0;mode<4;mode++) {
            b.zzCameraSetMode(mode);
            for (int type=1;type<=2;type++) {
                int color=type==1?RAIN:SNOW;
                int[] first=renderWeather(legacy,type,false,false), second=renderWeather(legacy,type,false,false);
                check(count(first,color)>45&&count(second,color)>45,"visible precipitation / camera "+mode+" / type "+type);
                check(!Arrays.equals(first,second),"moving precipitation");
                check(Arrays.equals(second,renderWeather(legacy,type,true,false)),"weather freezes while paused");
                check(!Arrays.equals(second,renderWeather(legacy,type,true,true)),"weather still moves in replay");
                check(count(renderWeather(legacy,0,false,false),color)==0,"clear doesn't retain particles");
            }
        }
        settings[46]=1;b.zzCameraSetMode(3);
        for (int type=1;type<=2;type++) {
            int[] screen=renderWeather(legacy,type,false,false);
            check(count(screen,type==1?RAIN:SNOW)>20,"weather enabled with Low Memory "+type);
        }
        settings[46]=0;
        // Stock classic names require the bitmap-font atlas normally loaded by the MIDlet.
        d font=new d(1,new byte[4],new short[]{0,1});
        set(d.class,"a",byte[][].class,font,new byte[][]{{0,0,5,7}});
        set(d.class,"a",Image[].class,font,new Image[]{tile(5,7,0xe8e8e8)});
        set(b.class,"c",d.class,null,font); set(b.class,"k",byte[].class,null,new byte[256]);
        set(b.class,"d",int.class,null,7);
        // A synthetic atlas with separate P1/P2/blink colors verifies classic badge centering.
        Image atlas=tile(10,18,0);Graphics ag=atlas.getGraphics();
        for(int i=0;i<3;i++){ag.setColor(0x80ae00+i*25);ag.fillRect(0,i*6,10,6);}
        set(g.class,"d",Image.class,null,atlas);
        set(g.class,"c",boolean.class,null,true);set(g.class,"d",boolean.class,null,true);
        set(g.class,"a",boolean.class,null,false);set(g.class,"e",boolean.class,null,false);
        c p1=actor("HOME"),p2=actor("AWAY");
        set(g.class,"c",c[].class,null,new c[]{p1});set(g.class,"d",c[].class,null,new c[]{p2});
        set(g.class,"e",c[].class,null,new c[]{null});
        Method draw=null;for(Method m:c.class.getDeclaredMethods()) if(m.getName().equals("a")&&m.getReturnType()==void.class&&Arrays.equals(m.getParameterTypes(),new Class<?>[]{int.class,int.class}))draw=m;
        check(draw!=null,"real sprite drawing hook");draw.setAccessible(true);
        // Compare named and unnamed versions of the same receiver in the same PLAYER mode.
        c receiver=actor("PASS");
        set(g.class,"e",c[].class,null,new c[]{receiver});
        for(int low=0;low<2;low++) {
            settings[46]=low;
            for(int camera=0;camera<4;camera++) for(int style=0;style<6;style++) {
                for(int mode=0;mode<6;mode++) {
                    set(c.class,"a",String.class,receiver,"PASS");
                    int[] named=HudRegressionTest.pass(camera,style,mode,receiver,draw);
                    set(c.class,"a",String.class,receiver,"");
                    int[] unnamed=HudRegressionTest.pass(camera,style,mode,receiver,draw);
                    check(Arrays.equals(named,unnamed),"receiver name visible: low="+low+" camera="+camera+" font="+style+" PLAYER="+mode);
                }
            }
        }
        settings[46]=0;
        set(g.class,"e",c[].class,null,new c[]{null});
        b.zzPlayerSetMode(0); b.zzCameraSetMode(0); b.zzFontSetStyle(0);
        Image legacyReceiver=tile(240,320,0);
        b.zzCameraSetGraphics(legacyReceiver.getGraphics());
        zCamera.begin();
        PlayerMenuOrder.receiverName(receiver,receiver,p1,p2,true,true,"PASS",84,180);
        zCamera.end();
        check(Arrays.equals(pixels(legacyReceiver),pixels(tile(240,320,0))),"legacy receiver-name helper draws nothing");
        // Markers-only isolates the badges from stock HUD glyph/resource setup.
        for(int camera=0;camera<4;camera++)for(int size=0;size<5;size++)for(int style=0;style<6;style++) {
            int[] frame=playerFrame(camera,size,style,2,draw,p1,p2);
            for(int center:new int[]{76,164}) {
                int[] area=bounds(frame,center,138);
                check(area[1]>=area[0],"badge rendered / "+camera+" / "+size+" / "+style+" / "+center);
                check(Math.abs((area[0]+area[1])-2*center)<=4,"P1/P2 centered on the current transformed head: "+Arrays.toString(area));
                check(area[3]<138&&area[3]>115,"badge above head");
            }
            if(style==0)check(count(frame,0x80ae00)>0&&count(frame,0x80ae19)>0,"distinct PES CLASSIC P1/P2 atlas rows");
        }
        int[] classic=playerFrame(3,2,0,2,draw,p1,p2), styled=playerFrame(3,2,3,2,draw,p1,p2);
        check(!Arrays.equals(classic,styled),"HUD changes when font style changes");
        int[] off=playerFrame(3,2,3,1,draw,p1,p2);
        check(bounds(off,76,138)[1]<0,"Off suppresses overlays");
        for(int camera=0;camera<4;camera++) {
            int[] names=playerFrame(camera,4,3,5,draw,p1,p2);
            for(int center:new int[]{76,164}) {
                int[] area=bounds(names,center,138);
                check(area[1]>=area[0]&&Math.abs(area[0]+area[1]-2*center)<=4,"Name-only centers on both heads");
            }
            int[] arrows=playerFrame(camera,2,3,4,draw,p1,p2);
            check(bounds(arrows,76,138)[1]>=0&&bounds(arrows,164,138)[1]>=0,"both indicator arrows drawn");
        }
        settings[46]=1;
        int[] plainNames=playerFrame(3,2,3,5,draw,p1,p2);
        check(zPlayer.namesVisible() && !zPlayer.visible(),"Low Memory honors Name only");
        check(bounds(plainNames,76,138)[1]>=0 && bounds(plainNames,164,138)[1]>=0,"Low Memory draws both names");
        int[] hidden=playerFrame(3,2,3,1,draw,p1,p2);
        check(!zPlayer.namesVisible() && bounds(hidden,76,138)[1]<0,"Low Memory honors Off");
        settings[46]=0;
        // Compare exact pixels on the real actor-render -> projection -> final HUD path.
        for (int camera=0;camera<4;camera++) for(int size=0;size<5;size++) for(int style=0;style<6;style++) {
            for(int mode:new int[]{0,4,5,1}) {
                settings[46]=0;
                int[] normal=playerFrame(0,size,style,mode,draw,p1,p2);
                settings[46]=1;
                int[] low=playerFrame(camera,size,style,mode,draw,p1,p2);
                check(FontStyles.style()==style && zPlayer.percent()==50+25*size,
                    "Low Memory still uses the selected size and font");
                check(zPerf.camera(camera)==0,"Low Memory forces Normal 2D");
                check(Arrays.equals(normal,low),"Normal 2D HUD parity (preferred camera/size/style/mode): "+camera+"/"+size+"/"+style+"/"+mode);
            }
        }
        settings[46]=0;

        // The same HUD anchor isolates the final-screen offset from camera projection.
        for (int marker=0;marker<=6;marker++) {
            int[] rows=new int[2];
            for(int camera=0;camera<=1;camera++) {
                b.zzCameraSetMode(camera);b.zzPlayerSetMode(0);b.zzFontSetStyle(3);
                Image out=tile(240,320,0);b.zzCameraSetGraphics(out.getGraphics());
                zMatchHud.begin();zMatchHud.record(0,76,138,"HOME",marker);
                zMatchHud.flush(b.zzCameraGraphics());rows[camera]=bounds(pixels(out),76,138)[2];
            }
            check(rows[0]+2==rows[1],"Only Normal moves head HUD up two pixels, kind "+marker);
        }
        System.out.println("PASS "+checks+" e23 match HUD and weather checks (4 cameras, 5 sizes, 6 styles).");
    }
}
