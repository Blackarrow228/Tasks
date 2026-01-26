import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;

public final class BlockingQueue {
    private final Random random = new Random();
    private final Queue<Integer> queue = new PriorityQueue<>();
    private final int capacity;
    private int counter = 0;

    public BlockingQueue(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void enqueue() throws InterruptedException {
        if (size() >= capacity) {
            System.out.println(Thread.currentThread().getName() + " достиг максимального колличества значений: " + size());
        } else {
            int randomInt = random.nextInt();
            queue.add(randomInt);
            counter++;
            System.out.println(Thread.currentThread().getName() + " поток положил значение: " + randomInt + " колличсетво записей = " + size());
            notify();
        }
    }

    public synchronized Integer dequeue() throws InterruptedException {
        System.out.println("dequeue начало " + Thread.currentThread().getName() + " " + Thread.currentThread().getState());
        Integer result = null;
        if (size() == 0) {
            System.out.println(Thread.currentThread().getName() + " достиг минимума колличества значений: " + size());
            wait();
        } else {
            result = queue.poll();
            counter--;
            System.out.println(Thread.currentThread().getName() + " поток взял значение: " + result + " колличсетво записей = " + size());
        }
        System.out.println("dequeue конец " + Thread.currentThread().getName() + " " + Thread.currentThread().getState());
        return result;
    }

    public synchronized Integer size() {
        return counter;
    }
}
