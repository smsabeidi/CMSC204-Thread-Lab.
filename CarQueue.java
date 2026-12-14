import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class CarQueue {
    private final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(20);
    private final Random random = new Random();

    public CarQueue() {
        for (int i = 0; i < 6; i++) {
            queue.add(random.nextInt(4));
        }
    }

    // 0 = up, 1 = down, 2 = right, 3 = left
    public void addToQueue() {
        class QueueRunnable implements Runnable {
            public void run() {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        queue.put(random.nextInt(4));
                        Thread.sleep(50);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        Runnable r = new QueueRunnable();
        Thread t = new Thread(r);
        t.start();
    }

    public Integer deleteQueue() throws InterruptedException {
        return queue.take();
    }
}
