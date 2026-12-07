import java.util.*;
import java.util.stream.*;

public class StreamBasicsDemo {
    public static void main(String[] args) {
        List<Integer> prices = List.of(250, 40, 999, 40, 1500, 75);
        System.out.println(prices.stream().filter(p -> p > 100).collect(Collectors.toList()));
        System.out.println(prices.stream().map(p -> p * 0.9).toList());            // 10% off
        System.out.println(prices.stream().distinct().sorted().limit(3).toList());
        System.out.println(prices.stream().mapToInt(Integer::intValue).sum());
        System.out.println(prices.stream().reduce(0, Integer::sum));
        System.out.println(prices.stream().count() + " " + prices.stream().max(Integer::compare).get());
        System.out.println(prices.stream().anyMatch(p -> p > 1000) + " " + prices.stream().allMatch(p -> p > 50));
        System.out.println(prices.stream().findFirst().get());
        IntStream.rangeClosed(1, 5).forEach(i -> System.out.print(i + " "));
        System.out.println();
    }
}
