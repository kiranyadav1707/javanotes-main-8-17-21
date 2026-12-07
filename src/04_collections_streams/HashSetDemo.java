import java.util.*;

public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> visitors = new HashSet<>();
        System.out.println(visitors.add("Asha"));   // true
        System.out.println(visitors.add("Asha"));   // false (duplicate)
        visitors.add("Ravi"); visitors.add("Meena");
        System.out.println(visitors + " size=" + visitors.size());
        System.out.println(visitors.contains("Ravi"));
        visitors.remove("Ravi");
        Set<String> other = new HashSet<>(Set.of("Meena", "Zed"));
        visitors.retainAll(other);                   // intersection
        System.out.println(visitors);
    }
}
