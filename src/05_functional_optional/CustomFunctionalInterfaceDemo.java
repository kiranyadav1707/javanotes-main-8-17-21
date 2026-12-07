public class CustomFunctionalInterfaceDemo {
    @FunctionalInterface
    interface SalaryRule { double calculate(double basic, double hra, double tax); }

    static void run(String label, SalaryRule rule) {
        System.out.println(label + " = " + rule.calculate(50000, 20000, 5000));
    }
    public static void main(String[] args) {
        run("Take home", (basic, hra, tax) -> basic + hra - tax);
        run("Gross", (basic, hra, tax) -> basic + hra);
    }
}
