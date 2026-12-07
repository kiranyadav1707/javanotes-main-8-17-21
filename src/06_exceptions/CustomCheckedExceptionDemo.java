import java.util.*;

public class CustomCheckedExceptionDemo {
    static class BookNotAvailableException extends Exception {
        private final String title;
        BookNotAvailableException(String title) { super("'" + title + "' is not available"); this.title = title; }
        String getTitle() { return title; }
    }
    static final Map<String, Integer> STOCK = new HashMap<>(Map.of("Java", 1, "Spring", 0));

    static void borrow(String title) throws BookNotAvailableException {
        Integer copies = STOCK.get(title);
        if (copies == null || copies == 0) throw new BookNotAvailableException(title);
        STOCK.put(title, copies - 1);
        System.out.println("Issued " + title);
    }
    public static void main(String[] args) {
        for (String t : List.of("Java", "Java", "Spring")) {
            try { borrow(t); }
            catch (BookNotAvailableException e) { System.out.println("Sorry: " + e.getMessage() + " -> try reserving " + e.getTitle()); }
        }
    }
}
