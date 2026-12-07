import java.util.*;

public class OptionalDemo {
    record Employee(String name, String email) {}
    static final List<Employee> STAFF = List.of(new Employee("Asha", "asha@corp.com"), new Employee("Ravi", null));

    static Optional<Employee> find(String name) {
        return STAFF.stream().filter(e -> e.name().equalsIgnoreCase(name)).findFirst();
    }
    public static void main(String[] args) {
        System.out.println(find("asha").map(Employee::email).orElse("no email"));
        System.out.println(find("ravi").map(Employee::email).orElse("no email"));  // email null -> empty
        System.out.println(find("zed").map(Employee::name).orElseGet(() -> "Not found"));
        find("asha").ifPresent(e -> System.out.println("Found " + e.name()));
        find("zed").ifPresentOrElse(e -> System.out.println("Found"), () -> System.out.println("Nobody"));
        System.out.println(Optional.ofNullable(null).isPresent());
        try { find("zed").orElseThrow(() -> new IllegalArgumentException("No such employee")); }
        catch (IllegalArgumentException ex) { System.out.println(ex.getMessage()); }
    }
}
