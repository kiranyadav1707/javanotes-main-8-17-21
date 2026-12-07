import java.util.*;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        Map<String, String> steps = new LinkedHashMap<>();
        steps.put("1", "Cart"); steps.put("2", "Address"); steps.put("3", "Payment");
        steps.forEach((k, v) -> System.out.println("Step " + k + ": " + v));

        Map<String, Integer> cache = new LinkedHashMap<>(16, 0.75f, true) {   // LRU cache of size 2
            protected boolean removeEldestEntry(Map.Entry<String, Integer> e) { return size() > 2; }
        };
        cache.put("A", 1); cache.put("B", 2); cache.get("A"); cache.put("C", 3);
        System.out.println(cache);                                             // B was evicted
    }
}
