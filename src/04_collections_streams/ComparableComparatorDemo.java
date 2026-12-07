import java.util.*;

public class ComparableComparatorDemo {
    static class Product implements Comparable<Product> {
        String name; double price;
        Product(String n, double p) { name = n; price = p; }
        @Override public int compareTo(Product o) { return Double.compare(price, o.price); }  // natural: by price
        public String toString() { return name + ":" + price; }
    }
    public static void main(String[] args) {
        List<Product> list = new ArrayList<>(List.of(new Product("Watch", 2500), new Product("Pen", 10), new Product("Bag", 900)));
        Collections.sort(list);                                              // uses compareTo
        System.out.println(list);
        list.sort(Comparator.comparing(p -> p.name));                         // by name
        System.out.println(list);
        list.sort(Comparator.comparingDouble((Product p) -> p.price).reversed());  // high to low
        System.out.println(list);
    }
}
