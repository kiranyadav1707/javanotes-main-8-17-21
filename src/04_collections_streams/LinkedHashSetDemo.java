import java.util.*;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        Set<String> viewed = new LinkedHashSet<>();
        viewed.add("Shoes"); viewed.add("Watch"); viewed.add("Shoes"); viewed.add("Bag");
        System.out.println(viewed);                  // [Shoes, Watch, Bag]
        System.out.println(new HashSet<>(viewed));   // order may differ
    }
}
