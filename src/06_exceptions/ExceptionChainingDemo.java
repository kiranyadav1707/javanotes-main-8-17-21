import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ExceptionChainingDemo {
    static class ReturnDateException extends RuntimeException {
        ReturnDateException(String msg, Throwable cause) { super(msg, cause); }
    }
    static LocalDate parse(String text) {
        try { return LocalDate.parse(text); }
        catch (DateTimeParseException e) { throw new ReturnDateException("Invalid return date: " + text, e); }
    }
    public static void main(String[] args) {
        try { Object o = "abc"; Integer i = (Integer) o; }
        catch (ClassCastException | NumberFormatException e) { System.out.println("Multi-catch: " + e.getClass().getSimpleName()); }
        try { parse("31-12-2024"); }
        catch (ReturnDateException e) {
            System.out.println(e.getMessage());
            System.out.println("Root cause: " + e.getCause().getClass().getSimpleName());
        }
    }
}
