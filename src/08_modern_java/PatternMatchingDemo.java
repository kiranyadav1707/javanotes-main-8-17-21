public class PatternMatchingDemo {
    sealed interface OrderStatus permits Placed, Delivered, Cancelled {}
    record Placed(String id) implements OrderStatus {}
    record Delivered(String id, int minutes) implements OrderStatus {}
    record Cancelled(String id, String reason) implements OrderStatus {}

    static String message(OrderStatus s) {
        return switch (s) {
            case Placed(String id) -> id + ": preparing";
            case Delivered(String id, int m) when m > 45 -> id + ": LATE by " + (m - 45) + " min";
            case Delivered(String id, int m) -> id + ": delivered in " + m + " min";
            case Cancelled(String id, String why) -> id + ": cancelled (" + why + ")";
        };
    }
    static String kind(Object o) {
        if (o instanceof String s && s.length() > 3) return "long text " + s;        // type + condition
        return switch (o) { case null -> "null"; case Integer i -> "int " + i; case String s -> "short text"; default -> "other"; };
    }
    public static void main(String[] args) {
        System.out.println(message(new Placed("O1")));
        System.out.println(message(new Delivered("O2", 30)));
        System.out.println(message(new Delivered("O3", 60)));
        System.out.println(message(new Cancelled("O4", "out of stock")));
        System.out.println(kind("pizza") + " | " + kind("hi") + " | " + kind(7) + " | " + kind(null));
    }
}
