import java.util.*;
import java.util.function.Predicate;

public class PredicateDemo {
    record Employee(String name, String dept, double salary) {}
    public static void main(String[] args) {
        Predicate<Employee> isIT = e -> e.dept().equals("IT");
        Predicate<Employee> wellPaid = e -> e.salary() > 80000;
        List<Employee> staff = List.of(new Employee("Asha", "IT", 90000), new Employee("Ravi", "HR", 50000), new Employee("Meena", "IT", 70000));
        staff.stream().filter(isIT.and(wellPaid)).forEach(e -> System.out.println("IT + high: " + e.name()));
        staff.stream().filter(isIT.and(wellPaid.negate())).forEach(e -> System.out.println("IT, not high: " + e.name()));
        System.out.println(isIT.or(wellPaid).test(staff.get(1)));
    }
}
