import java.util.*;
import java.util.function.*;

public class MethodReferenceDemo {
    static boolean isLong(String s) { return s.length() > 4; }
    public static void main(String[] args) {
        List<String> items = List.of("Phone", "Pen", "Laptop");
        items.forEach(System.out::println);                          // object::method
        Predicate<String> p = MethodReferenceDemo::isLong;           // static method
        System.out.println(p.test("Phone") + " " + p.test("Pen"));
        Function<String, Integer> len = String::length;              // instance method of type
        System.out.println(len.apply("Laptop"));
        Supplier<List<String>> maker = ArrayList::new;               // constructor
        System.out.println(maker.get().size());
    }
}
