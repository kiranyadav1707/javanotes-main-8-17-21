import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> cart = new ArrayList<>();
        cart.add("Phone"); cart.add("Case"); cart.add(1, "Charger");   // insert at index 1
        System.out.println(cart + " size=" + cart.size());
        cart.set(0, "Laptop");                                        // replace
        cart.remove("Case");                                          // remove by value
        System.out.println(cart.get(0) + " " + cart.contains("Charger") + " idx=" + cart.indexOf("Charger"));
        for (String item : cart) System.out.println(" - " + item);
        Collections.sort(cart);
        System.out.println(cart + " empty? " + cart.isEmpty());
    }
}
