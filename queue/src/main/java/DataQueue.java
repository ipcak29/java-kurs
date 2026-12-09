import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class DataQueue {
    private final int capacity;
    private final Queue<Integer> queue = new LinkedList<>();
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public DataQueue(int quantity) {
        this.capacity = quantity;
    }

    public void put(int item) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                System.out.println(Thread.currentThread().getName() + " kolejka pełna, czekam na miejsce");
                notFull.await();
            }

            queue.add(item);
            notEmpty.signalAll();

        } finally {
            lock.unlock();
        }
    }

    public int take() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println(Thread.currentThread().getName() + " kolejka pusta, czekam na element");
                notEmpty.await();
            }

            int item = queue.remove();
            notFull.signalAll();
            return item;

        } finally {
            lock.unlock();
        }
    }
}