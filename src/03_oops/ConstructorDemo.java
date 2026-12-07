public class ConstructorDemo {
    static class Room {
        int number; String type; double price;
        Room() { this(0, "Standard"); }                       // default values via chaining
        Room(int number, String type) { this(number, type, 2000); }
        Room(int number, String type, double price) {
            this.number = number; this.type = type; this.price = price;
        }
        Room(Room other) { this(other.number, other.type, other.price); }   // copy constructor
        public String toString() { return "Room " + number + " " + type + " Rs." + price; }
    }
    public static void main(String[] args) {
        System.out.println(new Room());
        System.out.println(new Room(101, "Deluxe"));
        Room r = new Room(102, "Suite", 9000);
        System.out.println(new Room(r));
    }
}
