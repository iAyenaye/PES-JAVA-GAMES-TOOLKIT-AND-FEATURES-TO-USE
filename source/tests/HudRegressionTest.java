import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.app.Common;
import org.microemu.app.Headless;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.j2se.J2SEDevice;

public final class HudRegressionTest {
    static int checks;
    static final int STOCK1=0x80ae00, STOCK2=0x80ae19;
    static void check(boolean v,String why) { if (!v) throw new AssertionError(why); checks++; }
    static void set(Class<?> c,String n,Class<?> t,Object o,Object v)throws Exception{MatchHudTest.set(c,n,t,o,v);}
    static Image tile(int w,int h,int color){return MatchHudTest.tile(w,h,color);}
    static int[] pixels(Image i){return MatchHudTest.pixels(i);}
    static int ink(Image image) {
        int[] p=new int[image.getWidth()*image.getHeight()];
        image.getRGB(p,0,image.getWidth(),0,0,image.getWidth(),image.getHeight());
        int n=0;for(int v:p)if((v>>>24)!=0)n++;
        return n;
    }
    static int[] borders(int[] p,int l,int r,int t,int b) {
        int[] box={240,-1,320,-1};
        for(int y=t;y<b;y++) for(int x=l;x<r;x++) if((p[y*240+x]&0xffffff)!=0) {
            box[0]=Math.min(box[0],x);box[1]=Math.max(box[1],x);
            box[2]=Math.min(box[2],y);box[3]=Math.max(box[3],y);
        }
        return box;
    }
    static int[] edges(int style,int camera,Image stock) {
        b.zzCameraSetMode(camera);b.zzPlayerSetMode(2);b.zzFontSetStyle(style);
        Image im=tile(240,320,0); b.zzCameraSetGraphics(im.getGraphics());
        zCamera.begin();Graphics g=b.zzCameraGraphics();
        int w=zCamera.width(), h=zCamera.height();
        zCamera.edgeMarker(g,stock,0,0,10,6,5,5,h/2,3);
        zCamera.edgeMarker(g,stock,0,12,10,6,6,w-5,h/2,3);
        zCamera.edgeMarker(g,stock,0,6,10,6,0,w/2,-2,17);
        zCamera.edgeMarker(g,stock,0,0,10,6,0,w/2,h+2,33);
        zCamera.end();return pixels(im);
    }
    static int[] pass(int camera,int style,int mode,c target,Method actor) throws Exception {
        b.zzCameraSetMode(camera);b.zzPlayerSetMode(mode);b.zzFontSetStyle(style);
        d sprite=target.zzHudSprite();set(d.class,"d",int.class,sprite,0);set(d.class,"a",int.class,sprite,0);set(d.class,"k",int.class,sprite,0);
        Image im=tile(240,320,0);b.zzCameraSetGraphics(im.getGraphics());
        zCamera.begin();actor.invoke(target,zCamera.width()/2,zCamera.height()/2);zCamera.end();return pixels(im);
    }
    public static void main(String[] args) throws Exception {
        Headless head=new Headless();
        Common em=(Common)MatchHudTest.f(Headless.class,"emulator",Common.class).get(head);
        em.initParams(new ArrayList(Arrays.asList("--rms","memory")),new DeviceEntry("Default device",null,"org/microemu/device/default/device.xml",true,false),J2SEDevice.class);
        int[] settings=(int[])MatchHudTest.f(b.class,"b",int[].class).get(null);set(zLowMemory.class,"values",int[].class,null,settings);
        for(int side=0;side<3;side++) for(String label:new String[]{"P1","P2","MARTIN"}) {
            Image a=FontStyles.render(label,4,0,side), b=FontStyles.render(label,4,1,side), c=FontStyles.render(label,4,2,side);
            check(a.getWidth()<b.getWidth() && b.getWidth()<=c.getWidth(),"distinct Retro Cup widths "+label);
            check(a.getHeight()<b.getHeight() && b.getHeight()<c.getHeight(),"distinct Retro Cup heights "+label);
            check(ink(a)>0 && ink(b)>0,"nonempty Retro Cup glyphs "+label);
        }
        Image stock=tile(10,18,0);Graphics sg=stock.getGraphics();
        sg.setColor(STOCK1);sg.fillRect(0,0,10,6);sg.setColor(STOCK2);sg.fillRect(0,6,10,12);
        set(g.class,"d",Image.class,null,stock);
        c home=MatchHudTest.actor("HOME"), away=MatchHudTest.actor("AWAY"), target=MatchHudTest.actor("PASS");
        set(g.class,"c",c[].class,null,new c[]{home});set(g.class,"d",c[].class,null,new c[]{away});
        set(g.class,"e",c[].class,null,new c[]{target});set(g.class,"c",boolean.class,null,true);set(g.class,"d",boolean.class,null,true);
        Method actor=null;for(Method m:c.class.getDeclaredMethods())if(m.getName().equals("a")&&m.getReturnType()==void.class&&Arrays.equals(m.getParameterTypes(),new Class<?>[]{int.class,int.class}))actor=m;
        check(actor!=null,"real match actor draw method");actor.setAccessible(true);
        b.zzPlayerSetSize(2);
        for(int camera=0;camera<4;camera++) {
            int[] classic=edges(0,camera,stock);check(MatchHudTest.count(classic,STOCK1)>0&&MatchHudTest.count(classic,STOCK2)>0,"classic edge path preserved camera "+camera);
            int[] off=pass(camera,4,1,target,actor);
            set(g.class,"e",c[].class,null,new c[]{null});
            int[] notTarget=pass(camera,4,2,target,actor);
            check(Arrays.equals(off,notTarget),"Off hides receiver badge without changing the drawn actor");
            set(g.class,"e",c[].class,null,new c[]{target});
            for(int style=1;style<=5;style++) {
                int[] styled=edges(style,camera,stock);
                check(MatchHudTest.count(styled,STOCK1)==0&&MatchHudTest.count(styled,STOCK2)==0,"edge uses styled badges camera "+camera+" style "+style);
                int[] l=borders(styled,0,40,140,180),r=borders(styled,200,240,140,180);
                int[] t=borders(styled,90,150,0,25),bt=borders(styled,90,150,295,320);
                check(l[1]>l[0]&&r[1]>r[0]&&l[0]<4&&r[1]>=236,"left/right edge badges fully on screen camera "+camera);
                check(t[3]>t[2]&&bt[3]>bt[2]&&t[2]<4&&bt[3]>=316,"top/bottom edge badges fully on screen camera "+camera);
                int[] frame=pass(camera,style,2,target,actor);
                check(MatchHudTest.count(frame,STOCK1)==0,"receiver doesn't fall back to old P1");
                int changed=0; for(int i=0;i<frame.length;i++) if(frame[i]!=notTarget[i]) {
                    if (i/240>=150 || i/240<97 || i%240<95 || i%240>=145) throw new AssertionError("pass indicator changed pixels outside the head area");
                    changed++;
                }
                check(changed>5,"styled pass-target badge rendered camera "+camera+" style "+style);
            }
            check(MatchHudTest.count(pass(camera,0,2,target,actor),STOCK1)>0,"classic pass-target P1 preserved");
        }
        Image bar=Image.createImage("/Latifanz/G/Bar Pemain.png");
        b.zzPlayerSetMode(2);b.zzFontSetStyle(0);Image classic=tile(240,320,0);
        zMatchHud.drawBar(classic.getGraphics(),bar,0,200,20);
        int[] old=pixels(classic);
        for(int style=1;style<=5;style++) {
            b.zzFontSetStyle(style);Image styled=tile(240,320,0);
            zMatchHud.drawBar(styled.getGraphics(),bar,0,200,20);int[] px=pixels(styled);
            int left=0,right=0,center=0;
            for(int y=200;y<222;y++) for(int x=0;x<240;x++) if(old[y*240+x]!=px[y*240+x]) {
                if(x<19)left++;else if(x>220)right++;else center++;
            }
            check(left>0&&right>0&&center==0,"both end badges styled; central e23 artwork preserved");
        }
        System.out.println("PASS "+checks+" e23 edge badges, player bar, Retro Cup sizes and pass-target regressions.");
    }
}
