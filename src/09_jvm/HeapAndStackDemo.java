public class HeapAndStackDemo {
    static class Sensor { int id; Sensor(int id) { this.id = id; } }   // objects live on heap
    static int depth = 0;
    static void recurse() { depth++; recurse(); }

    public static void main(String[] args) {
        int reading = 42;                       // primitive local variable -> stack
        Sensor s = new Sensor(7);               // reference 's' on stack, object on heap
        Sensor same = s;                        // both references point to the same heap object
        same.id = 99;
        System.out.println(reading + " " + s.id);

        Runtime rt = Runtime.getRuntime();
        System.out.println("Max heap MB: " + rt.maxMemory() / (1024 * 1024));
        System.out.println("Used MB    : " + (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024));
        try { recurse(); } catch (StackOverflowError e) { System.out.println("Stack overflow at depth ~" + depth); }
    }
}
