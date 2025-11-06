package Multithreading;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchDemo {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch=new CountDownLatch(3);

        Runnable runnable= ()->{
            System.out.println(Thread.currentThread().getName() + " Done Work");
            latch.countDown();
        };
        Thread t1=new Thread(runnable,"T1");
        Thread t2=new Thread(runnable,"T2");
        Thread t3=new Thread(runnable,"T3");

        t1.start();
        t2.start();
        t3.start();
        latch.await();
        System.out.println("All Done");


    }
}
