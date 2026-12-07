import java.util.function.*;

public class FunctionDemo {
    public static void main(String[] args) {
        Function<Double, Double> bonus = salary -> salary * 0.10;
        Function<Double, Double> afterTax = amount -> amount * 0.70;
        System.out.println(bonus.apply(50000.0));
        System.out.println(bonus.andThen(afterTax).apply(50000.0));     // bonus, then tax
        System.out.println(bonus.compose(afterTax).apply(50000.0));     // tax first, then bonus
        BiFunction<Double, Double, Double> raise = (salary, pct) -> salary * (1 + pct / 100);
        System.out.println(raise.apply(50000.0, 10.0));
        UnaryOperator<String> upper = String::toUpperCase;
        System.out.println(upper.apply("hr department"));
    }
}
