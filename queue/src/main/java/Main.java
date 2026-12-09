public class Main {
    public static void main(String[] args) {
        DataQueue dataQueue = new DataQueue(5);

        Thread producer = new Thread(new Producer(dataQueue));

        Thread consumer = new Thread(new Consumer(dataQueue));
        Thread consumer2 = new Thread(new Consumer(dataQueue));
        Thread consumer3 = new Thread(new Consumer(dataQueue));

        producer.start();
        consumer.start();
        consumer2.start();
        consumer3.start();

        try {
            producer.join();
            dataQueue.put(-1);
            dataQueue.put(-1);
            dataQueue.put(-1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}