import java.io.InputStream;
import java.io.IOException;
import java.util.jar.JarFile;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

/** e23-only slot manifest. For a different PES, remap and verify this manifest. */
final class LagPort implements Opcodes {
    private static final String IMAGE="javax/microedition/lcdui/Image";
    private static final String CREATE="(Ljava/lang/String;)L"+IMAGE+";";
    private static final String[][] MENU={
        {"j","(II)V","B/BG Suara.png","background","240","320"},
        {"E","()V","B/back.png","background","240","320"},
        {"ci","()V","B/BG Disclaimer.png","background","240","320"},
        {"aO","()V","B/Profil Tim.png","profile","240","44"},
        {"aQ","()V","B/BG Kostum.png","kit","200","58"},
        {"aQ","()V","B/Lantai.png","floor","200","60"},
        {"aW","()V","B/BG Formasi.png","formation","116","129"}
    };
    private static final String[][] MATCH={
        {"C","()V","G/BG Kedip.png","background","240","320"},
        {"v","()V","G/komentator.png","commentator","240","60"},
        {"v","()V","G/bgscore.png","score","240","58"}
    };

    private static MethodNode method(ClassNode c,String name,String desc) {
        for(Object o:c.methods) {
            MethodNode m=(MethodNode)o;
            if (name.equals(m.name) && desc.equals(m.desc)) return m;
        }
        throw new IllegalStateException(c.name+"."+name+desc);
    }
    private static AbstractInsnNode next(AbstractInsnNode n) {
        do {n=n.getNext();} while(n!=null && n.getOpcode()<0);
        return n;
    }
    private static boolean target(AbstractInsnNode n,String owner,String name,String desc) {
        if (!(n instanceof MethodInsnNode) || n.getOpcode()!=INVOKESTATIC) return false;
        MethodInsnNode m=(MethodInsnNode)n;
        return m.owner.equals(owner) && m.name.equals(name) && m.desc.equals(desc);
    }
    private static MethodInsnNode cache(String name,String desc) {
        return new MethodInsnNode(INVOKESTATIC,"zLagCache",name,desc,false);
    }
    private static int bigEndian(byte[] a,int i) {
        return (a[i]&255)<<24 | (a[i+1]&255)<<16 | (a[i+2]&255)<<8 | (a[i+3]&255);
    }
    private static void sites(ClassNode cls,JarFile baseline,String[][] map) throws IOException {
        for (String[] row:map) {
            String path="Latifanz/"+row[2];
            if (baseline.getJarEntry(path)==null) throw new IllegalStateException("Missing "+path);
            byte[] header=new byte[24];
            try (InputStream stream=baseline.getInputStream(baseline.getJarEntry(path))) {
                new java.io.DataInputStream(stream).readFully(header);
            }
            if (bigEndian(header,0)!=0x89504e47 || bigEndian(header,12)!=0x49484452 ||
                bigEndian(header,16)!=Integer.parseInt(row[4]) || bigEndian(header,20)!=Integer.parseInt(row[5]))
                throw new IllegalStateException("Unexpected dimensions or image format: "+path);
            MethodNode m=method(cls,row[0],row[1]); int count=0;
            for (AbstractInsnNode i:m.instructions.toArray()) {
                if (!(i instanceof LdcInsnNode) || !("/"+path).equals(((LdcInsnNode)i).cst)) continue;
                AbstractInsnNode n=next(i);
                if (target(n,IMAGE,"createImage",CREATE)) {
                    m.instructions.set(n,cache(row[3],CREATE)); count++;
                }
            }
            if (count!=1) throw new IllegalStateException(cls.name+"."+m.name+m.desc+": "+path+", sites="+count);
            System.out.println("Lag site: "+cls.name+"."+m.name+m.desc+" /"+path+" -> "+row[3]);
        }
    }
    static void menu(ClassNode b,JarFile baseline) throws IOException { sites(b,baseline,MENU); }
    static void match(ClassNode g,JarFile baseline) throws IOException {
        sites(g,baseline,MATCH);
        MethodNode transition=method(g,"C","()V");
        boolean timer=false; int exits=0;
        for(Object o:g.fields) {
            FieldNode f=(FieldNode)o;
            if (f.name.equals("an") && f.desc.equals("I") && (f.access&ACC_STATIC)!=0) timer=true;
        }
        if (!timer) throw new IllegalStateException("Missing g.an transition timer");
        for(AbstractInsnNode i:transition.instructions.toArray()) if(i.getOpcode()==RETURN) {
            InsnList hook=new InsnList(); hook.add(new FieldInsnNode(GETSTATIC,"g","an","I"));
            hook.add(cache("transitionFinished","(I)V")); transition.instructions.insertBefore(i,hook); exits++;
        }
        if(exits==0) throw new IllegalStateException("Missing g.C() normal exits");
        transition.maxStack=Math.max(transition.maxStack,1);

        MethodNode load=method(g,"a","(Z)V"); int resets=0;
        for(AbstractInsnNode i:load.instructions.toArray()) {
            if (i instanceof LdcInsnNode && "/t".equals(((LdcInsnNode)i).cst) &&
                target(next(i),"b","a","(Ljava/lang/String;)V")) {
                load.instructions.insertBefore(i, cache("reset","()V")); resets++;
            }
        }
        if (resets!=1) throw new IllegalStateException("Match load reset sites="+resets);
    }
}
