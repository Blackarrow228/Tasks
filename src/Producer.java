import java.util.concurrent.ExecutorService;

public class Producer {

    private final BlockingQueue queue;
    private final ExecutorService pool;

    public Producer(BlockingQueue queue, ExecutorService globalPool) {
        this.queue = queue;
        pool = globalPool;
    }

    public void send() {
        pool.execute(() -> {
            try {
                queue.enqueue();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
