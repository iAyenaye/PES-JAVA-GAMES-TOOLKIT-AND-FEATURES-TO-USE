import java.lang.reflect.Method;

/** Tests the real fixed-point state read by Formation, on both sides. */
public final class StaminaTest {
    static final int FULL=65536;
    static int checks;
    static void ok(boolean value,String label) {
        if(!value) throw new AssertionError(label); checks++;
    }
    public static void main(String[] args) throws Exception {
        c[] roster=new c[22];
        Method update=c.class.getDeclaredMethod("j",int.class);
        update.setAccessible(true);
        // Populated by stock team loading in a live match; supply both sides in headless tests.
        int[][] form=new int[2][32];
        MatchHudTest.set(g.class,"e",int[][].class,null,form);
        for(int side=0;side<2;side++) for(int n=0;n<11;n++) {
            c p=new c(n+side*11); roster[side*11+n]=p;
            MatchHudTest.set(c.class,"a",int.class,p,side);
            MatchHudTest.set(c.class,"d",byte.class,p,(byte)n);
            form[side][n]=n*7-25;
            ok(p.F==FULL,"new player stamina");
        }
        MatchHudTest.set(g.class,"b",c[].class,null,roster);
        MatchHudTest.set(g.class,"b",int.class,null,5);
        for(int tick=0;tick<540;tick++) {
            for(c p:roster) {
                // -8 and -20 are the signed costs at the original match call sites.
                update.invoke(p,(tick&1)==0?-8:-20);
                ok(p.F==FULL,"engine stamina after exertion, tick "+tick);
            }
            if(tick%9==0)c.d(tick%2==0?1:15); // Real recovery path; make sure it cannot affect the maximum.
        }
        for(c p:roster)ok((26*p.F>>16)==26,"full-width Formation bar input after play");
        // The patch zeroes the delta, not the bar or all stores. Stock recovery is still live.
        roster[0].F=32000; update.invoke(roster[0],-20);
        ok(roster[0].F==32000,"exertion delta itself is zero");
        c.d(15); ok(roster[0].F>32000,"normal recovery path still operates");
        System.out.println("PASS "+checks+" e23 match stamina and Formation-value checks (both teams).");
    }
}
