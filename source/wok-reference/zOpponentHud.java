/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class zOpponentHud {
    public static final int RIGHT = 228;
    public static final int TOP = 299;

    private zOpponentHud() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void draw(Graphics graphics) {
        if (graphics == null) {
            return;
        }
        String string = g.zzOpponentHudName();
        if (string == null || string.length() == 0) {
            return;
        }
        int n = graphics.getClipX();
        int n2 = graphics.getClipY();
        int n3 = graphics.getClipWidth();
        int n4 = graphics.getClipHeight();
        int n5 = graphics.getColor();
        Graphics graphics2 = b.zzCameraGraphics();
        try {
            graphics.setClip(4, 295, 224, 20);
            b.zzCameraSetGraphics(graphics);
            b.a(string, 228, 299, 24);
        }
        finally {
            b.zzCameraSetGraphics(graphics2);
            graphics.setClip(n, n2, n3, n4);
            graphics.setColor(n5);
        }
    }
}

