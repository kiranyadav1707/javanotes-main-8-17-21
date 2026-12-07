public class VariablesDemo {
    public static void main(String[] args) {
        int age = 20; double marks = 88.5; char grade = 'A'; boolean passed = true; String name = "Asha";
        long big = 9_000_000_000L; float f = 1.5f; byte b = 10; short s = 300;
        System.out.println(name + " " + age + " " + marks + " " + grade + " " + passed);

        int whole = (int) marks;          // narrowing: 88.5 becomes 88
        double wide = age;                // widening: 20 becomes 20.0 automatically
        System.out.println(whole + " " + wide + " " + big + " " + f + " " + b + " " + s);

        final double PI = 3.14159;        // constant, cannot change
        var city = "Hyderabad";           // Java infers String
        System.out.println(PI + " " + city);
    }
}
