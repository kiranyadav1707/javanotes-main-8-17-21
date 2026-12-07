public class SealedClassDemo {
    sealed interface Delivery permits Bike, Car, Drone {}
    record Bike(String rider) implements Delivery {}
    record Car(String driver, int seats) implements Delivery {}
    record Drone(double maxWeightKg) implements Delivery {}
    // record Cycle() implements Delivery {}   <- error: not permitted

    static double charge(Delivery d) {
        return switch (d) {                                        // exhaustive: no default needed
            case Bike b -> 30;
            case Car c -> 60 + c.seats();
            case Drone dr -> 100;
        };
    }
    public static void main(String[] args) {
        System.out.println(charge(new Bike("Ravi")) + " " + charge(new Car("Asha", 4)) + " " + charge(new Drone(2.5)));
    }
}
