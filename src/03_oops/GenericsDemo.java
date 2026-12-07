import java.util.*;

public class GenericsDemo {
    static class Box<T> {
        private T item;
        void set(T item) { this.item = item; }
        T get() { return item; }
    }
    static <T> void printAll(List<T> list) { for (T t : list) System.out.print(t + " "); System.out.println(); }
    static <T extends Number> double sum(List<T> nums) {          // only numbers allowed
        double s = 0; for (T n : nums) s += n.doubleValue(); return s;
    }
    public static void main(String[] args) {
        Box<String> b = new Box<>(); b.set("Gift"); System.out.println(b.get());
        Box<Integer> n = new Box<>(); n.set(42); System.out.println(n.get() + 1);
        printAll(List.of("a", "b")); printAll(List.of(1, 2, 3));
        System.out.println(sum(List.of(1, 2, 3)) + " " + sum(List.of(1.5, 2.5)));
        // b.set(10);   <- compile error: Box<String> only accepts String
    }
}
