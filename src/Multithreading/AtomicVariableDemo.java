package Multithreading;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicVariableDemo {
    public static void main(String[] args) {
        AtomicInteger atomicInteger=new AtomicInteger(0);

        Runnable runnable =()->{
            for(int i=0;i<5;i++){
                int value=atomicInteger.incrementAndGet();
                System.out.println("Value :"+ value + " Thread Name "+ Thread.currentThread().getName());
            }
        };

        Thread t1=new Thread(runnable,"t1");
        Thread t2=new Thread(runnable,"t2");
        Thread t3=new Thread(runnable,"t3");

        t1.start();
        t2.start();
        t3.start();
    }
}
