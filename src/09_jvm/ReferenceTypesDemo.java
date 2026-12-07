import java.lang.ref.*;

public class ReferenceTypesDemo {
    static class Reading { final byte[] data = new byte[1024 * 1024]; }
    public static void main(String[] args) throws Exception {
        Reading strong = new Reading();
        WeakReference<Reading> weak = new WeakReference<>(new Reading());
        SoftReference<Reading> soft = new SoftReference<>(new Reading());
        System.gc(); Thread.sleep(300);
        System.out.println("Strong alive: " + (strong != null));
        System.out.println("Weak cleared: " + (weak.get() == null));      // normally true
        System.out.println("Soft cleared: " + (soft.get() == null));      // normally false (memory is fine)
    }
}
