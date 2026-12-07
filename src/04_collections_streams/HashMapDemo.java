import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Pen", 100); stock.put("Book", 40); stock.put("Bag", 15);
        stock.put("Pen", 120);                                   // replaces old value
        System.out.println(stock.get("Pen") + " " + stock.getOrDefault("Ink", 0));
        stock.putIfAbsent("Bag", 999);                           // ignored, key exists
        stock.merge("Book", 10, Integer::sum);                   // 40 + 10
        System.out.println(stock.containsKey("Bag") + " " + stock.containsValue(50));
        for (Map.Entry<String, Integer> e : stock.entrySet())
            System.out.println(e.getKey() + " -> " + e.getValue());
        stock.remove("Bag");
        System.out.println(stock.keySet() + " " + stock.values());
    }
}
