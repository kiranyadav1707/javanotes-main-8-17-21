public class Java17Features {
    record Product(String name, double price) {}                 // record
    sealed interface Coupon permits Flat, Percent {}             // sealed
    record Flat(double off) implements Coupon {}
    record Percent(double pct) implements Coupon {}

    public static void main(String[] args) {
        Product p = new Product("Pen", 10);
        System.out.println(p + " name=" + p.name());             // toString + getter free

        String bill = """
            Shop Bill
            Item : Pen
            Price: 10
            """;
        System.out.print(bill);

        int day = 3;
        String name = switch (day) { case 1 -> "Mon"; case 2 -> "Tue"; case 3 -> "Wed"; default -> "Other"; };
        System.out.println(name);

        Object o = p;
        if (o instanceof Product pr) System.out.println("Product: " + pr.name());  // pattern
        Coupon c = new Flat(5);
        System.out.println(c instanceof Flat);
    }
}
