import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        DataQueue dataQueue = new DataQueue(5);
        ExecutorService executor = Executors.newFixedThreadPool(4);

        CompletableFuture<Void> producerTask = CompletableFuture.runAsync(new Producer(dataQueue), executor);

        executor.execute(new Consumer(dataQueue));
        executor.execute(new Consumer(dataQueue));
        executor.execute(new Consumer(dataQueue));

        try {
            producerTask.join();
            dataQueue.put(-1);
            dataQueue.put(-1);
            dataQueue.put(-1);
            executor.shutdown();
        } catch (InterruptedException | CompletionException e) {
            throw new RuntimeException(e);
        }
    }
}