package Multithreading;import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


class DeadlockPrevention {
    private static final Lock lock1 = new ReentrantLock();
    private static final Lock lock2 = new ReentrantLock();

    public static void main(String[] args) {
        Runnable task1 = () -> {
            try {
                if (lock1.tryLock()) {
                    System.out.println("Thread-1 acquired lock1");
                    Thread.sleep(50);
                    if (lock2.tryLock()) {
                        System.out.println("Thread-1 acquired lock2");
                        lock2.unlock();
                    }
                    lock1.unlock();
                }
            } catch (InterruptedException e) { e.printStackTrace(); }
        };

        Runnable task2 = () -> {
            try {
                if (lock2.tryLock()) {
                    System.out.println("Thread-2 acquired lock2");
                    Thread.sleep(50);
                    if (lock1.tryLock()) {
                        System.out.println("Thread-2 acquired lock1");
                        lock1.unlock();
                    }
                    lock2.unlock();
                }
            } catch (InterruptedException e) { e.printStackTrace(); }
        };

        new Thread(task1).start();
        new Thread(task2).start();
    }
}
