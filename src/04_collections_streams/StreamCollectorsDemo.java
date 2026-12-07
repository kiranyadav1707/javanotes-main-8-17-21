import java.util.*;
import java.util.stream.*;

public class StreamCollectorsDemo {
    record Order(int id, String customer, String category, double amount) {}
    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order(1, "Asha", "Electronics", 25000), new Order(2, "Ravi", "Books", 450),
            new Order(3, "Asha", "Books", 700), new Order(4, "Meena", "Fashion", 3200),
            new Order(5, "Ravi", "Electronics", 15000));
        System.out.println(orders.stream().collect(Collectors.groupingBy(Order::category, Collectors.counting())));
        //System.out.println(orders.stream().collect(Collectors.groupingBy(Order::customer, TreeMap::new, Collectors.summingDouble(Order::amount))));
        System.out.println((Object) orders.stream()
                .collect(Collectors.groupingBy(
                        Order::customer,
                        TreeMap::new,
                        Collectors.summingDouble(Order::amount)
                )));
        System.out.println(orders.stream().mapToDouble(Order::amount).average().orElse(0));
        System.out.println(orders.stream().map(Order::customer).distinct().collect(Collectors.joining(", ", "[", "]")));
        System.out.println(orders.stream().collect(Collectors.partitioningBy(o -> o.amount() > 1000)).get(true).size());
        System.out.println(orders.stream().sorted(Comparator.comparingDouble(Order::amount).reversed()).limit(2).map(Order::id).toList());
        System.out.println(orders.stream().collect(Collectors.toMap(Order::id, Order::amount)));
    }
}
