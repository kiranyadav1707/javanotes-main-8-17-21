import java.lang.management.*;
import java.util.*;

public class GarbageCollectionDemo {
    static long usedMb() { Runtime r = Runtime.getRuntime(); return (r.totalMemory() - r.freeMemory()) / (1024 * 1024); }
    public static void main(String[] args) throws Exception {
        System.out.println("Used at start      : " + usedMb() + " MB");
        List<byte[]> readings = new ArrayList<>();
        for (int i = 0; i < 50; i++) readings.add(new byte[1024 * 1024]);       // 50 MB of sensor data
        System.out.println("After allocating   : " + usedMb() + " MB");
        readings = null;                                                          // now unreachable
        System.gc(); Thread.sleep(300);
        System.out.println("After GC           : " + usedMb() + " MB");
        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans())
            System.out.println(gc.getName() + " runs=" + gc.getCollectionCount());
    }
}
