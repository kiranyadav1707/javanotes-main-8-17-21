public class OperatorsDemo {
    public static void main(String[] args) {
        int a = 7, b = 2;
        System.out.println(a + b + " " + (a - b) + " " + a * b + " " + a / b + " " + a % b); // 9 5 14 3 1
        System.out.println(7 / 2.0);                       // 3.5 (one side is double)
        System.out.println((a > b) + " " + (a == b) + " " + (a != b));
        boolean ok = a > 5 && b < 5;                       // both must be true
        System.out.println(ok + " " + (a < 5 || b < 5) + " " + !ok);
        int x = 5; x++; x += 10;                           // 6 then 16
        System.out.println(x + " " + (x > 10 ? "big" : "small"));
    }
}
