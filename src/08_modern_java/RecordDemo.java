public class RecordDemo {
    record Item(String name, int qty, double price) {
        Item {                                                   // compact constructor = validation
            if (qty <= 0) throw new IllegalArgumentException("qty must be > 0");
        }
        double total() { return qty * price; }
        static Item single(String name, double price) { return new Item(name, 1, price); }
    }
    public static void main(String[] args) {
        Item biryani = new Item("Biryani", 2, 250);
        System.out.println(biryani);                            // Item[name=Biryani, qty=2, price=250.0]
        System.out.println(biryani.name() + " " + biryani.total());
        System.out.println(biryani.equals(new Item("Biryani", 2, 250)));   // true
        System.out.println(Item.single("Tea", 20));
        try { new Item("Ghost", 0, 10); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
