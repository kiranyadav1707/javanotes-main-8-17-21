import java.util.*;
import java.util.concurrent.*;

public class ConcurrentCollectionsDemo {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> sales = new ConcurrentHashMap<>();
        CopyOnWriteArrayList<String> log = new CopyOnWriteArrayList<>();
        Runnable r = () -> { for (int i = 0; i < 1000; i++) sales.merge("Movie-A", 1, Integer::sum); log.add(Thread.currentThread().getName()); };
        Thread a = new Thread(r, "T1"), b = new Thread(r, "T2");
        a.start(); b.start(); a.join(); b.join();
        System.out.println(sales + " " + log.size());          // {Movie-A=2000} 2
    }
}
