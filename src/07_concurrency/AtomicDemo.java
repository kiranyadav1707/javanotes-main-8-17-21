import java.util.concurrent.atomic.AtomicInteger;

public class AtomicDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger tickets = new AtomicInteger(0);
        Runnable r = () -> { for (int i = 0; i < 100_000; i++) tickets.incrementAndGet(); };
        Thread a = new Thread(r), b = new Thread(r);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Sold: " + tickets.get());                 // 200000
        System.out.println(tickets.compareAndSet(200000, 5) + " -> " + tickets.get());  // true -> 5
        System.out.println(tickets.addAndGet(10));
    }
}
