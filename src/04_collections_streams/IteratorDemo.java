import java.util.*;

public class IteratorDemo {
    public static void main(String[] args) {
        List<Integer> prices = new ArrayList<>(List.of(50, 500, 20, 800));
        try { for (Integer p : prices) if (p < 100) prices.remove(p); }
        catch (ConcurrentModificationException e) { System.out.println("Cannot remove inside for-each!"); }

        prices = new ArrayList<>(List.of(50, 500, 20, 800));
        Iterator<Integer> it = prices.iterator();
        while (it.hasNext()) if (it.next() < 100) it.remove();     // safe
        System.out.println(prices);
        prices.removeIf(p -> p > 600);                              // shortest way
        System.out.println(prices);
    }
}
