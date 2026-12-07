import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> minFirst = new PriorityQueue<>(List.of(40, 10, 30, 20));
        while (!minFirst.isEmpty()) System.out.print(minFirst.poll() + " ");   // 10 20 30 40
        System.out.println();

        PriorityQueue<String> byLength = new PriorityQueue<>(Comparator.comparingInt(String::length));
        byLength.addAll(List.of("Express", "Std", "SameDayDelivery", "Eco"));
        System.out.println(byLength.poll() + " " + byLength.poll());           // shortest first

        PriorityQueue<Integer> maxFirst = new PriorityQueue<>(Collections.reverseOrder());
        maxFirst.addAll(List.of(5, 50, 15));
        System.out.println(maxFirst.peek());                                    // 50
    }
}
