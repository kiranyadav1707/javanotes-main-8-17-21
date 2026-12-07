import java.util.*;

public class MemoryLeakDemo {
    static final List<byte[]> HISTORY = new ArrayList<>();               // static = lives forever
    static long usedMb() { Runtime r = Runtime.getRuntime(); return (r.totalMemory() - r.freeMemory()) / (1024 * 1024); }

    static void record(byte[] reading) {
        HISTORY.add(reading);
        if (HISTORY.size() > 5) HISTORY.remove(0);                        // FIX: keep only latest 5
        // Without the line above the list grows forever = memory leak
    }
    public static void main(String[] args) throws Exception {
        for (int i = 0; i < 100; i++) record(new byte[1024 * 1024]);      // 100 MB produced overall
        System.gc(); Thread.sleep(300);
        System.out.println("History size: " + HISTORY.size() + ", used " + usedMb() + " MB (small thanks to the fix)");
        HISTORY.clear();
    }
}
