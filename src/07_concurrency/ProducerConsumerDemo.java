import java.util.concurrent.*;

public class ProducerConsumerDemo {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(2);       // small buffer
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) { queue.put("Request-" + i); System.out.println("Produced " + i); }
                queue.put("STOP");
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try {
                String item;
                while (!(item = queue.take()).equals("STOP")) { System.out.println("  Consumed " + item); Thread.sleep(50); }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start(); producer.join(); consumer.join();
    }
}
