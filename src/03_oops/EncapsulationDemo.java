public class EncapsulationDemo {
    static class Account {
        private final String id;
        private double balance;
        Account(String id, double opening) { this.id = id; this.balance = opening; }
        void deposit(double amt) {
            if (amt <= 0) throw new IllegalArgumentException("Amount must be positive");
            balance += amt;
        }
        void withdraw(double amt) {
            if (amt > balance) throw new IllegalStateException("Insufficient funds");
            balance -= amt;
        }
        double getBalance() { return balance; }
        String getId() { return id; }
    }
    public static void main(String[] args) {
        Account a = new Account("ACC-101", 1000);
        a.deposit(500); a.withdraw(200);
        System.out.println(a.getId() + " = " + a.getBalance());
        // a.balance = 99999;   <- will not compile: balance is private
        try { a.withdraw(99999); } catch (IllegalStateException e) { System.out.println("Rejected: " + e.getMessage()); }
    }
}
