import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

/** Method-level port onto the hash-pinned e23 baseline. Build with build.py. */
public final class E23Port implements Opcodes {
    private final JarFile base, donor;
    private final Path out;
    private ClassNode current(ClassNode x, JarFile owner, String name) throws IOException {
        JarEntry e=owner.getJarEntry(name+".class");
        if(e==null) throw new IOException("Missing class: "+name);
        try(InputStream in=owner.getInputStream(e)) {
            new ClassReader(in).accept(x, ClassReader.EXPAND_FRAMES);
        }
        return x;
    }
    private E23Port(JarFile b, JarFile d, Path o) {base=b; donor=d; out=o;}
    private static MethodNode find(ClassNode c, String n, String desc) {
        for (Object o : c.methods) {
            MethodNode m=(MethodNode)o;
            if(m.name.equals(n)&&m.desc.equals(desc)) return m;
        }
        return null;
    }
    private static MethodNode get(ClassNode c,String n,String desc) {
        MethodNode m=find(c,n,desc);
        if(m==null) throw new IllegalStateException("Missing method "+c.name+"."+n+desc);
        return m;
    }
    private static void use(ClassNode to,ClassNode from,String n,String d,boolean add) {
        MethodNode prev=find(to,n,d), next=get(from,n,d);
        if (add ? prev!=null : prev==null || prev.access!=next.access)
            throw new IllegalStateException("Unexpected signature/access: "+to.name+"."+n+d);
        if (add) to.methods.add(next); else to.methods.set(to.methods.indexOf(prev),next);
    }
    private static void redirect(MethodNode m,String oldOwner,String oldName,String desc,String owner,String name) {
        int count=0;
        for(AbstractInsnNode i=m.instructions.getFirst();i!=null;i=i.getNext()) if(i instanceof MethodInsnNode) {
            MethodInsnNode x=(MethodInsnNode)i;
            if(x.getOpcode()==INVOKESTATIC && x.owner.equals(oldOwner)&&x.name.equals(oldName)&&x.desc.equals(desc)) {
                x.owner=owner; x.name=name; count++;
            }
        }
        if(count!=1) throw new IllegalStateException(m.name+": expected exactly one call to "+oldName+", found "+count);
    }
    private void write(ClassNode c) throws Exception {
        // Expanded legacy frames are emitted again as CLDC StackMap by ASM for Java <=5.
        ClassWriter cw=new ClassWriter(0); c.accept(cw); byte[] bytes=cw.toByteArray();
        ClassNode check=new ClassNode(); new ClassReader(bytes).accept(check,ClassReader.EXPAND_FRAMES);
        for(Object o:check.methods) {
            MethodNode m=(MethodNode)o;
            new Analyzer(new BasicVerifier()).analyze(c.name,m);
        }
        Files.write(out.resolve(c.name+".class"),bytes);
    }

    private static final String GFX="Ljavax/microedition/lcdui/Graphics;";
    private static final String IMG="Ljavax/microedition/lcdui/Image;";
    private static MethodInsnNode call(String owner,String name,String sig) {
        return new MethodInsnNode(INVOKESTATIC,owner,name,sig,false);
    }
    private static boolean invokes(AbstractInsnNode n,String owner,String name,String sig) {
        if (!(n instanceof MethodInsnNode)) return false;
        MethodInsnNode m=(MethodInsnNode)n;
        return owner.equals(m.owner)&&name.equals(m.name)&&sig.equals(m.desc);
    }
    private static void getter(ClassNode c,String method,String field,String type,boolean stat,int ret) {
        if (find(c,method,"()"+type)!=null) throw new IllegalStateException(method);
        MethodNode m=new MethodNode(stat ? ACC_STATIC : ACC_FINAL,method,"()"+type,null,null);
        if(!stat) m.instructions.add(new VarInsnNode(ALOAD,0));
        m.instructions.add(new FieldInsnNode(stat ? GETSTATIC : GETFIELD,c.name,field,type));
        m.instructions.add(new InsnNode(ret));
        m.maxStack=1; m.maxLocals=stat ? 0 : 1; c.methods.add(m);
    }
    private static InsnList actorCall(String name) {
        InsnList out=new InsnList();
        out.add(new VarInsnNode(ALOAD,0)); out.add(new VarInsnNode(ILOAD,1)); out.add(new VarInsnNode(ILOAD,2));
        out.add(call("zMatchHud",name,"(Lc;II)V")); return out;
    }
    private static void actorHook(MethodNode m) {
        AbstractInsnNode arrow=null, update=null;
        for(AbstractInsnNode i:m.instructions.toArray()) {
            if(i.getOpcode()==GETSTATIC) {
                FieldInsnNode f=(FieldInsnNode)i;
                if(f.owner.equals("g")&&f.name.equals("a")&&f.desc.equals("Z")) update=i;
            }
            if(invokes(i,"zArrow","enabled","()Z")) { arrow=i; break; }
        }
        if(arrow==null||update==null||!m.tryCatchBlocks.isEmpty()) throw new IllegalStateException("unexpected actor renderer");
        // Sample the pose just drawn, before the original animation advance, not the next pose.
        m.instructions.insertBefore(update,actorCall("offer"));
        for(AbstractInsnNode i=arrow;i!=null;) { AbstractInsnNode next=i.getNext(); m.instructions.remove(i); i=next; }
        m.localVariables=null;
        m.instructions.add(new InsnNode(RETURN));
    }
    // Only in presentation methods: keep the exact normal-mode renderer and its decisions.
    private static void useNormalPresentation(MethodNode m) {
        int changed=0;
        for (AbstractInsnNode x:m.instructions.toArray()) if (invokes(x,"zLowMemory","enabled","()Z")) {
            m.instructions.set(x,new InsnNode(ICONST_0)); changed++;
        }
        if(changed!=1) throw new IllegalStateException("Expected one Low Memory gate in "+m.name+m.desc+", found "+changed);
    }
    private static AbstractInsnNode nextOp(AbstractInsnNode x) {
        do { x=x.getNext(); } while(x!=null && x.getOpcode()<0);
        if(x==null) throw new IllegalStateException("Unexpected end of method");
        return x;
    }
    /** e23 starts both sides at 65536. Zero the signed exertion delta, not the displayed bar. */
    private static void freezeStamina(ClassNode actor) {
        MethodNode m=get(actor,"j","(I)V");
        AbstractInsnNode arg=nextOp(m.instructions.getFirst());
        if (m.instructions.getFirst().getOpcode()>=0) arg=m.instructions.getFirst();
        AbstractInsnNode scale=nextOp(arg), mul=nextOp(scale), store=nextOp(mul);
        if(!(arg instanceof VarInsnNode) || arg.getOpcode()!=ILOAD || ((VarInsnNode)arg).var!=1
           || !(scale instanceof FieldInsnNode) || scale.getOpcode()!=GETSTATIC
           || !"g".equals(((FieldInsnNode)scale).owner) || !"b".equals(((FieldInsnNode)scale).name)
           || !"I".equals(((FieldInsnNode)scale).desc) || mul.getOpcode()!=IMUL
           || !(store instanceof VarInsnNode) || store.getOpcode()!=ISTORE || ((VarInsnNode)store).var!=1)
            throw new IllegalStateException("Unexpected c.j(I)V stamina multiplier");
        int staminaWrites=0;
        for (AbstractInsnNode x:m.instructions.toArray()) if(x.getOpcode()==PUTFIELD) {
            FieldInsnNode f=(FieldInsnNode)x;
            if ("c".equals(f.owner) && "F".equals(f.name) && "I".equals(f.desc)) staminaWrites++;
        }
        if(staminaWrites!=4) throw new IllegalStateException("Unexpected c.F writes in exertion: "+staminaWrites);
        m.instructions.set(scale,new InsnNode(ICONST_0));
    }
    private void match(ClassNode camera,ClassNode font) throws Exception {
        ClassNode actor=current(new ClassNode(),base,"c");
        getter(actor,"zzHudSprite","a","Ld;",false,ARETURN);
        getter(actor,"zzHudName","a","Ljava/lang/String;",false,ARETURN);
        getter(actor,"zzHudStatus","u","I",false,IRETURN);
        actorHook(get(actor,"a","(II)V"));
        freezeStamina(actor); write(actor);
        ClassNode sprite=current(new ClassNode(),base,"d"), wd=current(new ClassNode(),donor,"d");
        for(String m:new String[]{"zzHudFrame","zzHudAtlas","zzHudX","zzHudY"}) use(sprite,wd,m,"(I)I",true);
        use(sprite,wd,"zzHudTransform","(IZ)I",true);
        getter(sprite,"zzHudRegions","a","[[B",false,ARETURN); write(sprite);
        ClassNode game=current(new ClassNode(),base,"g");
        getter(game,"zzHudLocalActive","c","Z",true,IRETURN);
        getter(game,"zzHudRemoteActive","d","Z",true,IRETURN);
        getter(game,"zzHudLocalPlayers","c","[Lc;",true,ARETURN);
        getter(game,"zzHudRemotePlayers","d","[Lc;",true,ARETURN);
        getter(game,"zzHudReceivers","e","[Lc;",true,ARETURN);
        getter(game,"zzHudBadges","d",IMG,true,ARETURN);
        // Wok selects the rival footballer from the current away control slot.
        use(game,current(new ClassNode(),donor,"g"),"zzOpponentHudName","()Ljava/lang/String;",true);
        MethodNode matchRender=get(game,"v","()V"); int drawExits=0;
        // Match Wok's normal, replay and paused frame exits: all are after camera compositing.
        for(AbstractInsnNode i:matchRender.instructions.toArray()) if(i.getOpcode()==RETURN) {
            InsnList hud=new InsnList(); hud.add(call("b","zzCameraGraphics","()"+GFX));
            hud.add(call("zMatchHud","drawOpponent","("+GFX+")V"));
            matchRender.instructions.insertBefore(i,hud); drawExits++;
        }
        if(drawExits!=3) throw new IllegalStateException("match render exits "+drawExits);
        // Only the e23 player bar (not any other match image) gets Wok's styled end badges.
        int bars=0;
        for(AbstractInsnNode i:matchRender.instructions.toArray()) if(i instanceof FieldInsnNode) {
            FieldInsnNode f=(FieldInsnNode)i;
            if(!f.owner.equals("g") || !f.name.equals("nama") || !f.desc.equals(IMG)) continue;
            AbstractInsnNode next=i.getNext(); int hops=0;
            while(next!=null && hops++<16 && !invokes(next,"javax/microedition/lcdui/Graphics","drawImage","("+IMG+"III)V")) next=next.getNext();
            if(next==null || !invokes(next,"javax/microedition/lcdui/Graphics","drawImage","("+IMG+"III)V")) throw new IllegalStateException("player bar draw");
            matchRender.instructions.set(next,call("zMatchHud","drawBar","("+GFX+IMG+"III)V")); bars++;
        }
        if(bars!=1) throw new IllegalStateException("player bar draw count "+bars);
        matchRender.maxStack=Math.max(matchRender.maxStack,1);
        MethodNode weather=get(game,"E","()V"); int hits=0;
        for(AbstractInsnNode i:weather.instructions.toArray()) {
            if(invokes(i,"javax/microedition/lcdui/Graphics","drawLine","(IIII)V")||
               invokes(i,"javax/microedition/lcdui/Graphics","fillRect","(IIII)V")) {
                // Retain legacy visual RNG consumption; replace its clipped negative-origin strokes.
                InsnList drop=new InsnList(); drop.add(new InsnNode(POP2)); drop.add(new InsnNode(POP2)); drop.add(new InsnNode(POP));
                weather.instructions.insertBefore(i,drop); weather.instructions.remove(i); hits++;
            }
        }
        if(hits!=2) throw new IllegalStateException("weather draw count "+hits);
        InsnList w=new InsnList();
        w.add(new FieldInsnNode(GETSTATIC,"b","b","[I")); w.add(new IntInsnNode(BIPUSH,12)); w.add(new InsnNode(IALOAD));
        w.add(new FieldInsnNode(GETSTATIC,"g","a","Z")); w.add(new FieldInsnNode(GETSTATIC,"g","e","Z"));
        w.add(call("zMatchHud","weather","(IZZ)V")); weather.instructions.insert(w); LagPort.match(game,base); write(game);
        String marker="("+GFX+IMG+"IIIIIIII)V";
        redirect(get(camera,"edgeMarker",marker),"zCamera","playerMarker",marker,"zMatchHud","edgeWorld");
        get(camera,"smallName","("+GFX+"Ljava/lang/String;III)V").access &= ~ACC_PRIVATE;
        get(font,"render","(Ljava/lang/String;III)"+IMG).access &= ~ACC_PRIVATE;
        get(camera,"begin","()V").instructions.insert(call("zMatchHud","begin","()V"));
        MethodNode end=get(camera,"end","()V"); int exits=0;
        for(AbstractInsnNode i:end.instructions.toArray()) if(i.getOpcode()==RETURN) {
            InsnList flush=new InsnList(); flush.add(call("b","zzCameraGraphics","()"+GFX));
            flush.add(call("zMatchHud","flush","("+GFX+")V")); end.instructions.insertBefore(i,flush); exits++;
        }
        if(exits!=2) throw new IllegalStateException("camera end exits "+exits);
    }
    private void run() throws Exception {
        ClassNode b=current(new ClassNode(),base,"b"), wb=current(new ClassNode(),donor,"b");
        redirect(get(b,"keyPressed","(I)V"),"zLanEditor","openIfLan","(ILjavax/microedition/lcdui/Canvas;)Z","zOnlineEditor","openEditors");
        redirect(get(b,"paint","(Ljavax/microedition/lcdui/Graphics;)V"),"zLanEditor","drawHint","(Ljavax/microedition/lcdui/Graphics;Ljavax/microedition/lcdui/Canvas;)V","zOnlineEditor","drawEditors");
        use(b,wb,"zzOnlineEditable","()Z",true);
        getter(b,"zzHudP1Index","j","I",true,IRETURN);
        getter(b,"zzHudP2Index","k","I",true,IRETURN);
        CameraLock.menu(b);
        LagPort.menu(b,base); write(b);
        ClassNode online=current(new ClassNode(),base,"zOnline");
        redirect(get(online,"run","()V"),"java/lang/System","getProperty","(Ljava/lang/String;)Ljava/lang/String;","zOnlineEditor","effectiveAddress");
        write(online);
        ClassNode local=current(new ClassNode(),base,"zLocal");
        use(local,current(new ClassNode(),donor,"zLocal"),"extMenu","([[S)[[S",false); write(local);
        ClassNode player=current(new ClassNode(),base,"zPlayer"), wp=current(new ClassNode(),donor,"zPlayer");
        use(player,wp,"state","([I)[I",false);
        use(player,wp,"table","([S)[S",false);
        use(player,wp,"labels","([Ljava/lang/String;)[Ljava/lang/String;",false);
        use(player,wp,"menus","([[S)[[S",false);
        use(player,wp,"load","()V",false); // includes zLowMemory.load(); only font default and valid mode range change.
        use(player,wp,"namesVisible","()Z",false);
        // In a zoomed camera, classic name glyphs share an image buffer with markers.
        // Draw them with the Wok name-specific size/visibility predicate, not the marker predicate.
        String glyph="(Ljavax/microedition/lcdui/Graphics;IIIIIIIIZ)V";
        use(player,wp,"namePixels",glyph,true);
        useNormalPresentation(get(player,"percent","()I"));
        useNormalPresentation(get(player,"region","("+GFX+IMG+"IIIIIIII)V"));
        write(player);
        ClassNode camera=current(new ClassNode(),base,"zCamera");
        // Keep the base normal-camera guard in zPerf and zoom-buffer release in begin().
        redirect(get(camera,"smallPixels",glyph),"zPlayer","pixels",glyph,"zPlayer","namePixels");
        ClassNode menu=current(new ClassNode(),base,"PlayerMenuOrder"), wm=current(new ClassNode(),donor,"PlayerMenuOrder");
        use(menu,wm,"<clinit>","()V",false); use(menu,wm,"fromMenu","(I)I",false); use(menu,wm,"toMenu","(I)I",false);
        // Neutralize the old name-only helper without changing legacy marker callers.
        MethodNode receiverName=get(menu,"receiverName","(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZZLjava/lang/String;II)V");
        receiverName.instructions.clear(); receiverName.tryCatchBlocks.clear(); receiverName.localVariables=null;
        receiverName.instructions.add(new InsnNode(RETURN)); receiverName.maxStack=0;
        write(menu);
        ClassNode font=current(new ClassNode(),base,"FontStyles");
        ClassNode wokFont=current(new ClassNode(),donor,"FontStyles");
        use(font,wokFont,"style","()I",false);
        useNormalPresentation(get(font,"marker","("+GFX+IMG+"IIIIIIII)Z"));
        // Wok's renderer has distinct 3x5 and 4x6 Retro Cup glyphs at 50% and 75%.
        String render="(Ljava/lang/String;III)"+IMG;
        get(wokFont,"render",render).access=get(font,"render",render).access;
        use(font,wokFont,"render",render,false);
        int relabel=0;
        for(AbstractInsnNode i=get(font,"<clinit>","()V").instructions.getFirst(); i!=null; i=i.getNext())
            if(i instanceof LdcInsnNode && "CLASSIC PES".equals(((LdcInsnNode)i).cst)) { ((LdcInsnNode)i).cst="PES CLASSIC"; relabel++; }
        if(relabel!=1) throw new IllegalStateException("Unexpected font label count: "+relabel);
        match(camera,font);
        write(camera);
        write(font);
        // Match the legacy e23 class-file version while preserving the verified donor frames.
        ClassNode editor=current(new ClassNode(),donor,"zOnlineEditor"); editor.version=b.version; write(editor);
    }
    public static void main(String[] args) throws Exception {
        if (args.length==4 && "--legacy".equals(args[0])) {
            Path out=Paths.get(args[3]);
            try(JarFile base=new JarFile(args[2]); InputStream in=Files.newInputStream(Paths.get(args[1]))) {
                ClassNode c=new ClassNode(); new ClassReader(in).accept(c,ClassReader.EXPAND_FRAMES);
                if(!"zMatchHud".equals(c.name) && !"zLagCache".equals(c.name)) throw new IllegalArgumentException(c.name);
                c.version=V1_1; new E23Port(base,base,out).write(c);
            }
            return;
        }
        if(args.length!=3) throw new IllegalArgumentException("E23Port BASE.jar WOK.jar CLASS_OUTPUT_DIR");
        try(JarFile b=new JarFile(args[0]); JarFile w=new JarFile(args[1])) {
            new E23Port(b,w,Paths.get(args[2])).run();
        }
    }
}
