public class EnumDemo {
    enum OrderStatus {
        PLACED("Order received"), SHIPPED("On the way"), DELIVERED("Handed over");
        private final String message;
        OrderStatus(String message) { this.message = message; }
        String getMessage() { return message; }
    }
    public static void main(String[] args) {
        for (OrderStatus s : OrderStatus.values())
            System.out.println(s + " (" + s.ordinal() + "): " + s.getMessage());
        OrderStatus st = OrderStatus.valueOf("SHIPPED");
        switch (st) {
            case PLACED -> System.out.println("Packing");
            case SHIPPED -> System.out.println("Track it");
            case DELIVERED -> System.out.println("Rate it");
        }
        System.out.println(st == OrderStatus.SHIPPED);
    }
}
