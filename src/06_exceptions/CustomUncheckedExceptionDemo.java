import java.time.LocalDate;

public class CustomUncheckedExceptionDemo {
    static class InvalidMembershipException extends RuntimeException {
        InvalidMembershipException(String msg) { super(msg); }
    }
    static void checkMembership(String member, LocalDate expiry) {
        if (expiry.isBefore(LocalDate.now()))
            throw new InvalidMembershipException(member + "'s membership expired on " + expiry);
        System.out.println(member + " is active");
    }
    public static void main(String[] args) {
        checkMembership("Asha", LocalDate.now().plusDays(30));
        try { checkMembership("Ravi", LocalDate.of(2020, 1, 1)); }
        catch (InvalidMembershipException e) { System.out.println("Blocked: " + e.getMessage()); }
    }
}
