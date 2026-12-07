public class ThreadLifecycleDemo {
    public static void main(String[] args) throws Exception {
        Thread worker = new Thread(() -> {
            try { Thread.sleep(300); System.out.println("Payment verified"); }
            catch (InterruptedException e) { System.out.println("Interrupted!"); }
        });
        System.out.println(worker.getState());      // NEW
        worker.start();
        Thread.sleep(100);
        System.out.println(worker.getState());      // TIMED_WAITING (inside sleep)
        worker.join();                              // main waits here
        System.out.println(worker.getState());      // TERMINATED

        Thread sleeper = new Thread(() -> {
            try { Thread.sleep(10_000); } catch (InterruptedException e) { System.out.println("Woken up early"); }
        });
        sleeper.start(); sleeper.interrupt(); sleeper.join();
    }
}
