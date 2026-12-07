public class RaceConditionDemo {
    static int bookedSeats = 0;
    public static void main(String[] args) throws InterruptedException {
        Runnable booking = () -> { for (int i = 0; i < 100_000; i++) bookedSeats++; };
        Thread a = new Thread(booking), b = new Thread(booking);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Expected 200000, got " + bookedSeats);   // usually less
    }
}
