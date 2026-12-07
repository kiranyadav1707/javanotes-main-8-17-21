import java.util.*;
import java.util.concurrent.*;

public class VirtualThreadDemo {
    public static void main(String[] args) throws Exception {
        Thread vt = Thread.ofVirtual().name("rider-1").start(() ->
            System.out.println("Hello from " + Thread.currentThread().getName() + ", virtual=" + Thread.currentThread().isVirtual()));
        vt.join();

        long start = System.currentTimeMillis();
        try (ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<Integer>> deliveries = new ArrayList<>();
            for (int i = 0; i < 10_000; i++) {
                int id = i;
                deliveries.add(ex.submit(() -> { Thread.sleep(100); return id; }));   // each waits 100 ms
            }
            long sum = 0;
            for (Future<Integer> f : deliveries) sum += f.get();
            System.out.println("10,000 deliveries done, checksum " + sum + " in " + (System.currentTimeMillis() - start) + " ms");
        }
    }
}
