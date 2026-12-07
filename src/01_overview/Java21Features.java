import java.util.*;

public class Java21Features {
    record Point(int x, int y) {}

    static String describe(Object o) {
        return switch (o) {
            case Integer i when i > 100 -> "big number " + i;     // type + condition
            case Integer i -> "number " + i;
            case String s -> "text of length " + s.length();
            case Point(int x, int y) -> "point " + x + "," + y;   // record pattern
            default -> "something else";
        };
    }
    public static void main(String[] args) throws Exception {
        System.out.println(describe(500) + " | " + describe("Hi") + " | " + describe(new Point(2, 3)));

        List<String> items = new ArrayList<>(List.of("Pen", "Book", "Bag"));
        System.out.println(items.getFirst() + " " + items.getLast() + " " + items.reversed());

        Thread t = Thread.ofVirtual().start(() ->
            System.out.println("Virtual? " + Thread.currentThread().isVirtual()));
        t.join();                                                // wait for it to finish
    }
}
