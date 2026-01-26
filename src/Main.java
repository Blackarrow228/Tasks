import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    private static final Integer GLOBAL_COUNT = 5;
    private static final int BLOCKING_QUEUE_CAPACITY = 3;

    public static void main(String[] args) {
        BlockingQueue queue = new BlockingQueue(BLOCKING_QUEUE_CAPACITY);
        try (ExecutorService globalPool = Executors.newFixedThreadPool(GLOBAL_COUNT)) {
            Producer producer = new Producer(queue, globalPool);
            Consumer consumer = new Consumer(queue, globalPool);

            Thread consumerThread = new Thread(() -> {
                try {
                    while (!globalPool.isTerminated() && !globalPool.isShutdown()) {
                        System.out.println("до вызова метода consume " + Thread.currentThread().getName() + " " +
                                Thread.currentThread().getState());

                        Integer consume = consumer.consume().get();

                        System.out.println("после вызова метода consume " + Thread.currentThread().getName() + " " +
                                Thread.currentThread().getState());
                        System.out.println(Thread.currentThread().getName() + " полученное значение из очереди: " + consume);

                        Thread.sleep(5);
                    }
                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }
            }, "consumer-thread");

            Thread producerThread = new Thread(() -> {
                try {
                    while (!globalPool.isTerminated() && !globalPool.isShutdown()) {
                        System.out.println("до вызова send " + Thread.currentThread().getName() + " " +
                                Thread.currentThread().getState());

                        producer.send();

                        System.out.println("после вызова send " + Thread.currentThread().getName() + " " +
                                Thread.currentThread().getState());

                        Thread.sleep(5);
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }, "producer-thread");

            producerThread.start();
            consumerThread.start();

            System.out.println(Thread.currentThread() + " попытка завершить работу потоков");

            try {
                Thread.sleep(1000);
                System.out.println(consumerThread.getName() + " " + consumerThread.getState());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                globalPool.shutdown();
            }
        }
    }
}