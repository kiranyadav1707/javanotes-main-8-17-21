public class PolymorphismDemo {
    interface Payment { void pay(double amount); }
    static class Upi implements Payment { public void pay(double a) { System.out.println("UPI paid " + a); } }
    static class Card implements Payment { public void pay(double a) { System.out.println("Card paid " + a * 1.02 + " (2% fee)"); } }
    static class Wallet implements Payment { public void pay(double a) { System.out.println("Wallet paid " + a); } }

    static double total(double a, double b) { return a + b; }
    static double total(double a, double b, double tax) { return a + b + tax; }

    public static void main(String[] args) {
        Payment[] options = { new Upi(), new Card(), new Wallet() };
        for (Payment p : options) p.pay(1000);                // same call, different behaviour
        System.out.println(total(10, 20) + " " + total(10, 20, 5));
    }
}
