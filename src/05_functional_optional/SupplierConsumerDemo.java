import java.util.*;
import java.util.function.*;

public class SupplierConsumerDemo {
    public static void main(String[] args) {
        Supplier<String> empId = () -> "EMP-" + (int) (Math.random() * 9000 + 1000);
        System.out.println(empId.get() + " " + empId.get());
        Supplier<List<String>> newList = ArrayList::new;
        System.out.println(newList.get());

        Consumer<String> print = s -> System.out.println("Welcome " + s);
        Consumer<String> log = s -> System.out.println("LOG: joined " + s);
        print.andThen(log).accept("Asha");
        BiConsumer<String, Integer> show = (n, sal) -> System.out.println(n + " earns " + sal);
        show.accept("Ravi", 50000);
    }
}
