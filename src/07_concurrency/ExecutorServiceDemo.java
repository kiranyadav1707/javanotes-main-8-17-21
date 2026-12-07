import java.util.*;
import java.util.concurrent.*;

public class ExecutorServiceDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Future<String>> results = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            int id = i;
            results.add(pool.submit(() -> "Customer " + id + " served by " + Thread.currentThread().getName()));
        }
        for (Future<String> f : results) System.out.println(f.get());     // waits if not ready
        pool.submit(() -> System.out.println("Runnable task, no result"));
        pool.shutdown();
        System.out.println("Finished in time? " + pool.awaitTermination(2, TimeUnit.SECONDS));
    }
}
