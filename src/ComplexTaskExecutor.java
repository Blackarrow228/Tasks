import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

import static java.util.concurrent.Executors.newFixedThreadPool;

public class ComplexTaskExecutor {

    private final CyclicBarrier barrier;
    private final ExecutorService pool;

    public ComplexTaskExecutor(int numberOfTasks) {
        this.pool = newFixedThreadPool(numberOfTasks);
        this.barrier = new CyclicBarrier(numberOfTasks + 1, () -> System.out.println("\nвсе " + numberOfTasks +
                " потока достигли барьера"));
    }

    public synchronized void executeTasks(int numberOfTasks) {
        try {
            for (int i = 1; i <= numberOfTasks; i++) {
                System.out.println("создание и выполнение " + i + " задачи");
                pool.execute(new ComplexTask(barrier));
                System.out.println("все задачи выполнены");
            }
            barrier.await();
            System.out.println("все потоки завершили выполнение задачи");
        } catch (InterruptedException | BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }

    public void shutdown() {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
