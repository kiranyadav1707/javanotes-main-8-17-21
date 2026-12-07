public class TryCatchFinallyDemo {
    public static void main(String[] args) {
        try { System.out.println(10 / 0); }
        catch (ArithmeticException e) { System.out.println("Cannot divide by zero: " + e.getMessage()); }

        try { int[] a = new int[3]; a[5] = 1; }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("Bad index: " + e.getMessage()); }

        try { Integer.parseInt("12abc"); }
        catch (NumberFormatException e) { System.out.println("Not a number"); }

        try { String s = null; s.length(); }
        catch (NullPointerException e) { System.out.println("Null found"); }
        catch (Exception e) { System.out.println("General"); }          // general goes last
        finally { System.out.println("finally always runs"); }
        System.out.println("Program continues...");
    }
}
