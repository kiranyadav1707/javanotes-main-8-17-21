public class ThreadCreationDemo {
    static class Counter extends Thread {
        public void run() { System.out.println("Counter thread: " + getName()); }
    }
    static class Printer implements Runnable {
        public void run() { System.out.println("Printer thread: " + Thread.currentThread().getName()); }
    }
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Counter();
        Thread t2 = new Thread(new Printer(), "printer-1");
        Thread t3 = new Thread(() -> System.out.println("Lambda thread"), "lambda-1");
        t1.start(); t2.start(); t3.start();
        t1.join(); t2.join(); t3.join();                       // wait for all
        new Printer().run();                                   // NOT a new thread: runs on main
        System.out.println("main finished");
    }
}
