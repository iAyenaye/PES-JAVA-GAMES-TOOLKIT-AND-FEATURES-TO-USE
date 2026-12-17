import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/** Match overlay: sample the drawn pose, project only its anchor, then composite at HUD resolution. */
final class zMatchHud {
    private static final int[] PARTS={1,2,3,4,5,7};
    private static final int[] x=new int[3], y=new int[3], kind=new int[3];
    private static final boolean[] used=new boolean[3];
    private static final String[] name=new String[3];
    private static final Image[] badge=new Image[2];
    private static int badgeKey=-1, precipitation, phase;
    private static final int[][] edges=new int[32][6];
    private static int edgeCount;
    private static Image barSource, barBlank;
    private static final Image[] barBadge=new Image[2];
    private static int barStyle=-1;
    private static final int P1=1, P2=2, BLINK=3, GREEN=4, RED=5, WHITE=6;

    static void begin() {
        precipitation=0; edgeCount=0;
        for (int n=0;n<used.length;n++) { used[n]=false; name[n]=null; }
    }
    static void weather(int type,boolean paused,boolean replay) {
        precipitation=type;
        if (!paused || replay) phase=(phase+1)%320;
    }
    private static c at(c[] players,int index) {
        return players!=null && index>=0 && index<players.length ? players[index] : null;
    }
    static void offer(c player,int footX,int footY) {
        boolean arrows=zArrow.enabled(), markers=zPlayer.visible(), names=zPlayer.namesVisible();
        if (!markers && !names) return;
        int slot, marker;
        if (g.zzHudLocalActive() && player==at(g.zzHudLocalPlayers(),b.zzHudP1Index())) {
            slot=0; marker=arrows?GREEN:P1;
        } else if (g.zzHudRemoteActive() && player==at(g.zzHudRemotePlayers(),b.zzHudP2Index())) {
            slot=1; marker=arrows?RED:((player.zzHudStatus()&1)==0?P2:BLINK);
        } else if (g.zzHudRemoteActive() && player==at(g.zzHudReceivers(),b.zzHudP1Index())) {
            // The highlighted pass receiver may have a marker, never a name.
            if (!markers) return;
            slot=2; marker=arrows?WHITE:P1;
            names=false;
        } else return;
        d sprite=player.zzHudSprite();
        byte[][] atlas=sprite.zzHudRegions();
        int top=Integer.MAX_VALUE, center=footX;
        for (int p=0;p<PARTS.length;p++) {
            int part=PARTS[p];
            if (atlas==null || part>=atlas.length || atlas[part]==null) continue;
            int frame=sprite.zzHudFrame(part), region=sprite.zzHudAtlas(frame);
            byte[] bounds=atlas[part];
            if (region<0 || region+3>=bounds.length) continue;
            int w=bounds[region+2]&255, h=bounds[region+3]&255;
            if (w==0 || h==0) continue;
            int py=footY+sprite.zzHudY(part);
            if (py<top) {
                top=py;
                int width=(sprite.zzHudTransform(frame,true)&4)==0?w:h;
                center=footX+sprite.zzHudX(part)+width/2;
            }
        }
        if (top==Integer.MAX_VALUE) top=footY-36;
        record(slot,zCamera.zzArrowX(center),zCamera.zzArrowY(top),
               names && marker!=BLINK ? player.zzHudName():null,markers?marker:0);
    }
    static void record(int slot,int center,int top,String label,int marker) {
        x[slot]=center; y[slot]=top; name[slot]=label; kind[slot]=marker; used[slot]=true;
    }
    private static Image badge(int player,int style) {
        int size=b.zzPlayerSize();
        if (size<0||size>4) size=2;
        int key=style*5+size;
        if (badgeKey!=key) { badge[0]=null; badge[1]=null; badgeKey=key; }
        if (badge[player-1]==null) badge[player-1]=FontStyles.render(player==1?"P1":"P2",style,size,player);
        return badge[player-1];
    }
    private static void drawPlayer(Graphics out,int slot) {
        int cx=x[slot], top=y[slot], marker=kind[slot];
        if (cx<0 || cx>=240 || top<0 || top>=320) return;
        // PES2016 uses a two-pixel head gap; add two more in the normal 2D view.
        int bottom=top-(zPerf.camera(b.zzCameraMode())==0?4:2), height=0;
        if (marker==P1 || marker==P2 || marker==BLINK) {
            int style=FontStyles.style();
            if (style!=0) {
                Image im=badge(marker==P1?1:2,style);
                height=im.getHeight(); out.drawImage(im,cx-im.getWidth()/2,bottom-height,20);
            } else if (g.zzHudBadges()!=null) {
                zPlayer.region(out,g.zzHudBadges(),0,(marker-1)*6,10,6,0,cx,bottom,33);
                height=zPlayer.dimension(6);
            }
        } else if (marker!=0) {
            Image im=marker==GREEN?zArrow.controlledSprite():zArrow.sprite();
            zPlayer.region(out,im,0,marker==RED?6:0,10,6,0,cx,bottom,33);
            height=zPlayer.dimension(6);
        }
        if (name[slot]!=null && name[slot].length()!=0) {
            int nameBottom=bottom-(height==0?0:height+2);
            if (nameBottom>0) zCamera.smallName(out,name[slot],cx,nameBottom,33);
        }
    }
    private static int clamp(int n,int max) { return n<0?0:n>max?max:n; }
    private static void edge(Graphics out,int row,int transform,int px,int py,int anchor,int style) {
        Image im=badge(row==0?1:2,style);
        int w=im.getWidth(), h=im.getHeight();
        if (transform==5) px=0;
        else if (transform==6) px=240-w;
        else if ((anchor&8)!=0) px-=w;
        else if ((anchor&1)!=0) px-=w/2;
        if ((anchor&32)!=0) py-=h;
        else if ((anchor&2)!=0) py-=h/2;
        out.drawImage(im,clamp(px,240-w),clamp(py,320-h),20);
    }
    // Called only by the original e23 edge-indicator hook. Classic and arrow modes retain their stock path.
    static void edgeWorld(Graphics out,Image stock,int sx,int row,int w,int h,int transform,int px,int py,int anchor) {
        int style=FontStyles.style();
        if (style==0 || zArrow.enabled() || !zPlayer.visible()
                || w!=10 || h!=6 || (row!=0 && row!=6 && row!=12)) {
            zCamera.playerMarker(out,stock,sx,row,w,h,transform,px,py,anchor); return;
        }
        if (zCamera.zzArrowActive() && out==b.zzCameraGraphics()) {
            if (edgeCount<edges.length) {
                int[] e=edges[edgeCount++]; e[0]=row; e[1]=transform; e[2]=zCamera.zzArrowX(px);
                e[3]=zCamera.zzArrowY(py); e[4]=anchor; e[5]=style;
            }
        } else edge(out,row,transform,px,py,anchor,style);
    }
    // Preserve all pixels of the e23 player bar except the two baked labels in styled badge modes.
    static void drawBar(Graphics out,Image bar,int px,int py,int anchor) {
        int style=FontStyles.style();
        if (style==0 || zArrow.enabled() || !zPlayer.visible()
                || anchor!=20 || bar.getWidth()!=240 || bar.getHeight()!=22) {
            out.drawImage(bar,px,py,anchor); return;
        }
        if (barSource!=bar) {
            int[] rgb=new int[240*22]; bar.getRGB(rgb,0,240,0,0,240,22);
            for (int y=7;y<=14;y++) for (int x=0;x<15;x++) { rgb[y*240+3+x]=0; rgb[y*240+222+x]=0; }
            barBlank=Image.createRGBImage(rgb,240,22,true); barSource=bar;
        }
        if (barStyle!=style) {
            for (int j=0;j<2;j++) {
                String label=j==0?"P1":"P2";
                Image im=FontStyles.render(label,style,1,j+1);
                if (im.getWidth()>15 || im.getHeight()>10) im=FontStyles.render(label,style,0,j+1);
                barBadge[j]=im;
            }
            barStyle=style;
        }
        out.drawImage(barBlank,px,py,20);
        for (int j=0;j<2;j++) {
            Image im=barBadge[j];
            out.drawImage(im,px+(j==0?10:229)-im.getWidth()/2,py+11-im.getHeight()/2,20);
        }
    }
    static void flush(Graphics out) {
        if (out==null) return;
        int color=out.getColor();
        try {
            drawWeather(out);
            for (int n=0;n<used.length;n++) if (used[n]) drawPlayer(out,n);
            for (int n=0;n<edgeCount;n++) { int[] e=edges[n]; edge(out,e[0],e[1],e[2],e[3],e[4],e[5]); }
        } finally {
            out.setColor(color); begin();
        }
    }
    // Final-screen UI coordinates, not projected world coordinates. In Bar Pemain.png
    // the right badge frame begins at x=221 on the name row. Leave a 3px gap.
    private static final int AWAY_NAME_LEFT=120, AWAY_NAME_RIGHT=218;
    private static final int AWAY_NAME_TOP=297, AWAY_NAME_BOTTOM=308, NAME_CENTER_Y=303;

    /** Selected opponent in the bottom HUD; independent of overhead names and Low Memory. */
    static void drawOpponent(Graphics out) {
        if (out==null) return;
        String label=g.zzOpponentHudName();
        if (label==null) return;
        label=label.trim();
        if (label.length()==0) return;
        int cx=out.getClipX(), cy=out.getClipY(), cw=out.getClipWidth(), ch=out.getClipHeight();
        int color=out.getColor();
        Graphics previous=b.zzCameraGraphics();
        try {
            // The stock bitmap font subtracts the measured width for RIGHT.
            // Keep the normal reading order; excess width clips at the center line.
            out.setClip(AWAY_NAME_LEFT,AWAY_NAME_TOP,AWAY_NAME_RIGHT-AWAY_NAME_LEFT,AWAY_NAME_BOTTOM-AWAY_NAME_TOP);
            b.zzCameraSetGraphics(out);
            b.a(label,AWAY_NAME_RIGHT,NAME_CENTER_Y,Graphics.RIGHT | Graphics.VCENTER);
        } finally {
            b.zzCameraSetGraphics(previous);
            out.setClip(cx,cy,cw,ch);
            out.setColor(color);
        }
    }
    private static void drawWeather(Graphics out) {
        if (precipitation!=1 && precipitation!=2) return;
        boolean rain=precipitation==1, low=zLowMemory.enabled();
        int count=rain?(low?28:56):(low?25:48);
        out.setColor(rain?0xA9B6CE:0xF6FAFF);
        for (int n=0;n<count;n++) {
            int seed=n*73+n*n*13;
            int py=(seed+phase*(rain?5+n%5:1+n%3))%320;
            int px=(n*67+n*n*11+py/(rain?3:13))%240;
            if (rain) out.drawLine(px,py,px+2,py+6+n%4);
            else { int size=n%7==0?2:1; out.fillRect(px,py,size,size); }
        }
    }
}
