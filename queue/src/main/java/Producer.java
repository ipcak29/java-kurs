import java.util.concurrent.ThreadLocalRandom;

public class Producer implements Runnable{
    private final DataQueue dataQueue;

    public Producer(DataQueue dataQueue) {
        this.dataQueue = dataQueue;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 30; i++) {
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(100, 200));
                dataQueue.put(i);
                System.out.println("Produkuje " + Thread.currentThread().getName() + " " + i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}