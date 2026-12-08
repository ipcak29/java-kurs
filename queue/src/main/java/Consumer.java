public class Consumer implements Runnable{
    private final DataQueue dataQueue;

    public Consumer(DataQueue dataQueue) {
        this.dataQueue = dataQueue;
    }

    @Override
    public void run() {
        try {
            while (true){
                int item = dataQueue.take();

                if (item == -1){
                    break;
                }

                System.out.println("Consuming " + Thread.currentThread().getName()+ " " + item);
                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}