package Multithreading;

import java.util.concurrent.Semaphore;

public class SemaphoreDemo {
    public static void main(String[] args) {
        Semaphore semaphore= new Semaphore(2);
        Runnable runnable=()->{
            try {
                semaphore.acquire();
                System.out.println(Thread.currentThread().getName()+" permit acquire");
                Thread.sleep(500);
                System.out.println(Thread.currentThread().getName()+" permit release");
                semaphore.release();

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
        for(int i=1;i<=5;i++){
            new Thread(runnable, "Thread-" + i).start();
        }
    }
}
