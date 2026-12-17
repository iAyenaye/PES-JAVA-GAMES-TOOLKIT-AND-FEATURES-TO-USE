import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

/** e23 bindings for the camera options UI. Rendering remains guarded by stock zPerf. */
final class CameraLock implements Opcodes {
    private static final int CAMERA = 38; // Raw preference; never replace it with the effective view.
    private static final String READ = "zzReadMenuOption", WRITE = "zzWriteMenuOption";

    private static AbstractInsnNode next(AbstractInsnNode x) {
        do { x=x.getNext(); } while(x!=null && x.getOpcode()<0);
        return x;
    }
    private static boolean iload(AbstractInsnNode x,int n) {
        return x instanceof VarInsnNode && x.getOpcode()==ILOAD && ((VarInsnNode)x).var==n;
    }
    private static boolean settings(AbstractInsnNode x,String owner) {
        if (!(x instanceof FieldInsnNode) || x.getOpcode()!=GETSTATIC) return false;
        FieldInsnNode f=(FieldInsnNode)x;
        return owner.equals(f.owner) && "b".equals(f.name) && "[I".equals(f.desc);
    }
    private static MethodNode method(ClassNode owner,String name,String desc) {
        for (Object o:owner.methods) {
            MethodNode m=(MethodNode)o;
            if (name.equals(m.name) && desc.equals(m.desc)) return m;
        }
        throw new IllegalStateException("Missing "+owner.name+"."+name+desc);
    }
    static void menu(ClassNode owner) {
        MethodNode draw=method(owner,"a","([Ljava/lang/String;)V"), input=method(owner,"d","(Z)V");
        int reads=0,writes=0;
        for (AbstractInsnNode x:draw.instructions.toArray()) if(settings(x,owner.name)) {
            AbstractInsnNode index=next(x);
            if(iload(index,6) && next(index)!=null && next(index).getOpcode()==IALOAD) {
                draw.instructions.set(next(index),new MethodInsnNode(INVOKESTATIC,owner.name,READ,"([II)I",false));
                reads++;
            }
        }
        for (AbstractInsnNode x:input.instructions.toArray()) if(settings(x,owner.name)) {
            AbstractInsnNode index=next(x);
            if(iload(index,1) && iload(next(index),2) && next(next(index))!=null && next(next(index)).getOpcode()==IASTORE) {
                input.instructions.set(next(next(index)),new MethodInsnNode(INVOKESTATIC,owner.name,WRITE,"([III)V",false));
                writes++;
            }
        }
        if (reads!=2 || writes!=1) throw new IllegalStateException("Camera menu hook counts: "+reads+" reads, "+writes+" writes");
        for (Object o:owner.methods) {
            String n=((MethodNode)o).name;
            if (READ.equals(n) || WRITE.equals(n)) throw new IllegalStateException("Camera menu helper exists: "+n);
        }
        owner.methods.add(helper(false)); owner.methods.add(helper(true));
    }
    private static MethodNode helper(boolean write) {
        String desc=write?"([III)V":"([II)I";
        MethodNode m=new MethodNode(ACC_PRIVATE|ACC_STATIC,write?WRITE:READ,desc,null,null);
        InsnList code=m.instructions;
        LabelNode ordinary=new LabelNode();
        code.add(new VarInsnNode(ILOAD,1)); code.add(new IntInsnNode(BIPUSH,CAMERA));
        code.add(new JumpInsnNode(IF_ICMPNE,ordinary));
        code.add(new MethodInsnNode(INVOKESTATIC,"zLowMemory","enabled","()Z",false));
        code.add(new JumpInsnNode(IFEQ,ordinary));
        if (!write) code.add(new InsnNode(ICONST_0)); // Normal 2D
        code.add(new InsnNode(write?RETURN:IRETURN));
        code.add(ordinary);
        Object[] locals=write?new Object[]{"[I",INTEGER,INTEGER}:new Object[]{"[I",INTEGER};
        code.add(new FrameNode(F_NEW,locals.length,locals,0,new Object[0]));
        code.add(new VarInsnNode(ALOAD,0)); code.add(new VarInsnNode(ILOAD,1));
        if (write) code.add(new VarInsnNode(ILOAD,2));
        code.add(new InsnNode(write?IASTORE:IALOAD)); code.add(new InsnNode(write?RETURN:IRETURN));
        m.maxLocals=locals.length; m.maxStack=write?3:2;
        return m;
    }
}
