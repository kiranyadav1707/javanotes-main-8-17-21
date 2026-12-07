public class LoopsDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) System.out.print(i + " ");
        System.out.println();
        int n = 3;
        while (n > 0) { System.out.print(n-- + " "); }       // 3 2 1
        System.out.println();
        int k = 10;
        do { System.out.println("runs once even though k>5 is false"); } while (k < 5);
        for (String s : new String[]{"a", "b", "c"}) System.out.print(s);
        System.out.println();
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;     // skip even
            if (i > 7) break;             // stop
            System.out.print(i + " ");    // 1 3 5 7
        }
        System.out.println();
        for (int r = 1; r <= 3; r++) { for (int c = 1; c <= 3; c++) System.out.print(r * c + "	"); System.out.println(); }
    }
}
