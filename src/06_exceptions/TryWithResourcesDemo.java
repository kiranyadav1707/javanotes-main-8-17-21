public class TryWithResourcesDemo {
    static class IssueDesk implements AutoCloseable {
        private final String name;
        IssueDesk(String name) { this.name = name; System.out.println(name + " opened"); }
        void issue(String book) { System.out.println(name + " issued " + book); }
        @Override public void close() { System.out.println(name + " closed"); }
    }
    public static void main(String[] args) {
        try (IssueDesk d1 = new IssueDesk("Desk-1"); IssueDesk d2 = new IssueDesk("Desk-2")) {
            d1.issue("Java"); d2.issue("Spring");
            throw new RuntimeException("Power cut!");
        } catch (RuntimeException e) {
            System.out.println("Handled: " + e.getMessage());
        }
    }
}
