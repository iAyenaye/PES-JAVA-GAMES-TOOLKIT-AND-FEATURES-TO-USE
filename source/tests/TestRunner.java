public final class TestRunner {
    public static void main(String[] args) {
        try { Class.forName(args[0]).getMethod("main",String[].class).invoke(null,(Object)new String[0]); System.exit(0); }
        catch(Throwable t) { t.printStackTrace(); System.exit(1); }
    }
}