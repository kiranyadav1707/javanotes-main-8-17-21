import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;

public class Java8Features {
    interface Greeter {
        String greet(String name);
        default String hello() { return "Hello"; }      // default method (new in 8)
    }
    public static void main(String[] args) {
        Greeter g = name -> "Welcome, " + name;         // lambda
        System.out.println(g.hello() + " / " + g.greet("Asha"));

        List<Integer> prices = Arrays.asList(120, 80, 450, 30);
        List<Integer> doubled = prices.stream()         // stream pipeline
                .filter(p -> p > 50)                    // keep prices above 50
                .map(p -> p * 2)                        // double each
                .collect(Collectors.toList());
        System.out.println(doubled);

        Optional<String> coupon = Optional.empty();     // no coupon given
        System.out.println(coupon.orElse("NO-COUPON"));
        System.out.println(LocalDate.of(2024, 1, 15).plusDays(30));
    }
}
