import java.io.IOException;
import javax.microedition.lcdui.Image;

/** Lag only: reuse decoded immutable PNGs at the audited render sites. */
final class zLagCache {
    static final String WIPE = "/Latifanz/G/BG Kedip.png";
    private static Image full;
    private static String fullPath;
    private static final Image[] overlay = new Image[6];

    private zLagCache() {}

    static Image background(String path) throws IOException {
        if (full != null && path.equals(fullPath)) return full;
        // Drop the old large image before asking MIDP to allocate the next one.
        full = null;
        fullPath = null;
        full = Image.createImage(path);
        fullPath = path;
        return full;
    }

    private static Image fixed(String path, int index) throws IOException {
        Image image = overlay[index];
        if (image == null) overlay[index] = image = Image.createImage(path);
        return image;
    }

    static Image profile(String path) throws IOException { return fixed(path,0); }
    static Image kit(String path) throws IOException { return fixed(path,1); }
    static Image floor(String path) throws IOException { return fixed(path,2); }
    static Image formation(String path) throws IOException { return fixed(path,3); }
    static Image commentator(String path) throws IOException { return fixed(path,4); }
    static Image score(String path) throws IOException { return fixed(path,5); }

    static void transitionFinished(int remaining) {
        if (remaining <= 0 && WIPE.equals(fullPath)) {
            full = null;
            fullPath = null;
        }
    }

    static void reset() {
        full = null;
        fullPath = null;
        for (int i=0; i<overlay.length; i++) overlay[i]=null;
    }
}
