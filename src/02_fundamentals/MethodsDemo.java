public class MethodsDemo {
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }       // overloaded
    static int sum(int... nums) { int t = 0; for (int n : nums) t += n; return t; }
    static int factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }
    static void greet(String name) { System.out.println("Hi " + name); }

    public static void main(String[] args) {
        System.out.println(add(2, 3) + " " + add(2.5, 3.5));
        System.out.println(sum() + " " + sum(1, 2, 3, 4));
        System.out.println(factorial(5));                           // 120
        greet("Ravi");
    }
}
