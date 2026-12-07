import java.util.*;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        Deque<String> history = new ArrayDeque<>();      // stack
        history.push("home"); history.push("shoes"); history.push("cart");
        System.out.println("Back from: " + history.pop() + ", now at " + history.peek());

        Queue<String> orders = new ArrayDeque<>();       // queue
        orders.offer("order1"); orders.offer("order2"); orders.offer("order3");
        System.out.println("Process: " + orders.poll() + ", next " + orders.peek() + ", left " + orders.size());
    }
}
