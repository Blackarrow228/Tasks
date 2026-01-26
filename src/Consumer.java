import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class Consumer {
    private final BlockingQueue queue;
    private final ExecutorService pool;

    public Consumer(BlockingQueue queue, ExecutorService globalPool) {
        this.queue = queue;
        pool = globalPool;
    }

    public synchronized Future<Integer> consume() {
        return pool.submit(() -> {
            try {
                return queue.dequeue();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
