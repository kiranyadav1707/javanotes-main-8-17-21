import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {
    public static void main(String[] args) throws Exception {
        CompletableFuture<Double> price = CompletableFuture.supplyAsync(() -> 500.0);
        CompletableFuture<Double> delivery = CompletableFuture.supplyAsync(() -> 50.0);
        CompletableFuture<String> bill = price.thenApply(p -> p * 1.18)         // add GST
                .thenCombine(delivery, Double::sum)                              // add delivery
                .thenApply(total -> "Total payable: " + total);
        System.out.println(bill.get());

        CompletableFuture<Integer> risky = CompletableFuture.supplyAsync(() -> { if (true) throw new RuntimeException("Payment gateway down"); return 1; });
        System.out.println(risky.exceptionally(ex -> -1).get());                 // fallback -1

        CompletableFuture.allOf(price, delivery).join();
        System.out.println("All done");
    }
}
