import java.util.*;

public class EqualsHashCodeDemo {
    static class Employee {
        int id; String name;
        Employee(int id, String name) { this.id = id; this.name = name; }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Employee e)) return false;
            return id == e.id && name.equals(e.name);
        }
        @Override public int hashCode() { return Objects.hash(id, name); }
        @Override public String toString() { return "Employee[" + id + "," + name + "]"; }
    }
    public static void main(String[] args) {
        Employee a = new Employee(1, "Asha"), b = new Employee(1, "Asha");
        System.out.println((a == b) + " " + a.equals(b));         // false true
        Set<Employee> set = new HashSet<>(List.of(a));
        System.out.println(set.contains(b) + " " + a);            // true (thanks to hashCode)
    }
}
