import java.util.*;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> tickets = new LinkedList<>();
        tickets.add("T1"); tickets.addLast("T2"); tickets.addFirst("URGENT");
        System.out.println(tickets);
        System.out.println(tickets.getFirst() + " " + tickets.getLast());
        System.out.println("Serving: " + tickets.poll());     // removes first
        System.out.println("Next: " + tickets.peek());        // looks, does not remove
        tickets.removeLast();
        System.out.println(tickets);
    }
}
