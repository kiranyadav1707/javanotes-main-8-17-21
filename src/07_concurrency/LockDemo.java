import java.util.concurrent.locks.ReentrantLock;

public class LockDemo {
    static final ReentrantLock lock = new ReentrantLock();
    static int seats = 10;
    static void book(String who) {
        lock.lock();
        try {
            if (seats > 0) { seats--; System.out.println(who + " booked, left " + seats); }
            else System.out.println(who + " sold out");
        } finally { lock.unlock(); }                                 // always release
    }
    public static void main(String[] args) throws InterruptedException {
        Thread[] ts = new Thread[12];
        for (int i = 0; i < ts.length; i++) { String n = "User" + i; ts[i] = new Thread(() -> book(n)); ts[i].start(); }
        for (Thread t : ts) t.join();
        System.out.println("tryLock available? " + lock.tryLock());
        lock.unlock();
    }
}
