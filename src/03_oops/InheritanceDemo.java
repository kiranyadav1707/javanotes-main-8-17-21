public class InheritanceDemo {
    static class Person {
        protected String name; protected int age;
        Person(String name, int age) { this.name = name; this.age = age; }
        String describe() { return name + " (" + age + ")"; }
    }
    static class Staff extends Person {                       // level 2
        protected double salary;
        Staff(String n, int a, double salary) { super(n, a); this.salary = salary; }
    }
    static class Doctor extends Staff {                       // level 3
        private final String speciality;
        Doctor(String n, int a, double s, String sp) { super(n, a, s); speciality = sp; }
        @Override String describe() { return "Dr. " + super.describe() + " - " + speciality; }
    }
    static class Patient extends Person {
        Patient(String n, int a) { super(n, a); }
        @Override String describe() { return "Patient " + super.describe(); }
    }
    public static void main(String[] args) {
        System.out.println(new Doctor("Rao", 45, 150000, "Cardiology").describe());
        System.out.println(new Patient("Sita", 30).describe());
    }
}
