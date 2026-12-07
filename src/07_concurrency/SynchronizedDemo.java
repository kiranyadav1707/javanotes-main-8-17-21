public class SynchronizedDemo {
    static int seats = 0;
    static final Object LOCK = new Object();
    static synchronized void bookWithMethod() { seats++; }           // lock on the class
    static void bookWithBlock() { synchronized (LOCK) { seats++; } } // lock on an object

    public static void main(String[] args) throws InterruptedException {
        Runnable r = () -> { for (int i = 0; i < 100_000; i++) { bookWithMethod(); bookWithBlock(); } };
        Thread a = new Thread(r), b = new Thread(r);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Expected 400000, got " + seats);          // always correct
    }
}
