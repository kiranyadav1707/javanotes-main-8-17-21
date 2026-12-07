import java.util.*;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> prices = new TreeSet<>(List.of(499, 99, 1299, 249, 99));
        System.out.println(prices);                          // sorted, no duplicates
        System.out.println(prices.first() + " " + prices.last());
        System.out.println("Below 300: " + prices.headSet(300));
        System.out.println("From 300: " + prices.tailSet(300));
        System.out.println(prices.floor(300) + " " + prices.ceiling(300));
        System.out.println(prices.descendingSet());
    }
}
