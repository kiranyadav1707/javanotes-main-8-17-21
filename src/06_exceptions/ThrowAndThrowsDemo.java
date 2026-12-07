public class ThrowAndThrowsDemo {
    static void register(String name, int age) {
        if (age < 12) throw new IllegalArgumentException("Library members must be 12+ (got " + age + ")");
        System.out.println(name + " registered");
    }
    static void borrow(String book) throws Exception {               // warns the caller
        if (book.isEmpty()) throw new Exception("Book title missing");
        System.out.println("Borrowed " + book);
    }
    public static void main(String[] args) {
        try { register("Asha", 20); register("Tiny", 8); }
        catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }
        try { borrow("Java"); borrow(""); }
        catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }
}
