import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

import static java.util.concurrent.Executors.newFixedThreadPool;

public class ComplexTaskExecutor {

    private final CyclicBarrier barrier;
    private final ExecutorService pool;

    public ComplexTaskExecutor(int nThreads) {
        this.pool = newFixedThreadPool(nThreads);
        this.barrier = new CyclicBarrier(nThreads, () -> System.out.println("\nвсе потоки (" + nThreads +
                ") достигли барьера\n"));
    }

    public synchronized void executeTasks(int numberOfTasks) {
            for (int i = 1; i <= numberOfTasks; i++) {
                System.out.println("создание и отправка на выполнение " + i + " задачи");
                pool.execute(new ComplexTask(barrier));
            }
            System.out.println("ComplexTaskExecutor выполнен");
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
