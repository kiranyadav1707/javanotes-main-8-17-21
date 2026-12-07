import java.util.*;

public class LambdaDemo {
    interface Calculator { int calculate(int a, int b); }          // functional interface
    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> { int r = a * b; return r; };   // block body
        System.out.println(add.calculate(4, 5) + " " + multiply.calculate(4, 5));

        Runnable r = () -> System.out.println("Running in lambda");
        r.run();

        List<String> names = new ArrayList<>(List.of("Ravi", "asha", "Meena"));
        names.sort((x, y) -> x.compareToIgnoreCase(y));
        names.forEach(n -> System.out.println(n));
    }
}
