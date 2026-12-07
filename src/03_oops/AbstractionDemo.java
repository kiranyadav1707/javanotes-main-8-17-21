public class AbstractionDemo {
    static abstract class Vehicle {
        protected final String plate;
        Vehicle(String plate) { this.plate = plate; }
        abstract double fare(double km);                           // each child decides
        void trip(double km) { System.out.println(getClass().getSimpleName() + " " + plate + " -> Rs." + fare(km)); }
    }
    static class Auto extends Vehicle {
        Auto(String p) { super(p); }
        double fare(double km) { return 30 + 12 * km; }
    }
    static class Cab extends Vehicle {
        Cab(String p) { super(p); }
        double fare(double km) { return 50 + 15 * km; }
    }
    public static void main(String[] args) {
        // new Vehicle("X");   <- not allowed, abstract
        new Auto("TS09-1234").trip(8);
        new Cab("TS10-9999").trip(8);
    }
}
