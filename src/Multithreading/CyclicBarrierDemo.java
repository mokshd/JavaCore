package Multithreading;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierDemo {
    public static void main(String[] args) {
        CyclicBarrier barrier=new CyclicBarrier(3,()->{
            System.out.println("All done");
        });
        Runnable runnable=()->{
            System.out.println("Barrier Name :" + Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
                barrier.await();
            } catch (InterruptedException | BrokenBarrierException e) {
                throw new RuntimeException(e);
            }
        };
        Thread t1= new Thread(runnable,"T1");
        Thread t3= new Thread(runnable,"T3");
        Thread t2= new Thread(runnable,"T2");

        t1.start();
        t2.start();
        t3.start();
        System.out.println("checking for wait");

    }
}
