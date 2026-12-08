import java.util.ArrayDeque;
import java.util.Queue;

public class DataQueue {
    private final int capacity;
    private final Queue<Integer> queue = new ArrayDeque<>();

    public DataQueue(int quantity) {
        this.capacity = quantity;
    }

    public void put(int item) throws InterruptedException {
        synchronized (queue) {
            while (queue.size() == capacity) {
                queue.wait();
            }

            queue.add(item);
            queue.notifyAll();
        }
    }

    public int take() throws InterruptedException {
        synchronized (queue) {
            while (queue.isEmpty()) {
                queue.wait();
            }

            int item = queue.remove();
            queue.notifyAll();
            return item;
        }
    }
}