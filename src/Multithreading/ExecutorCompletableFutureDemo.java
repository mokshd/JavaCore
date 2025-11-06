package Multithreading;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ExecutorCompletableFutureDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService= Executors.newFixedThreadPool(5);
        BlockingQueue<Integer> bq= new LinkedBlockingQueue<>();
        AtomicInteger totalSum = new AtomicInteger(0);

        CompletableFuture<Void> producer1=CompletableFuture.runAsync(()->{
            for(int i=1;i<51;i++){
                try {
                    bq.put(i);
                    System.out.println("Producer1 produced: " + i);
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },executorService);

        CompletableFuture<Void> producer2=CompletableFuture.runAsync(()->{
            for(int i=51;i<=100;i++){
                try {
                    bq.put(i);
                    System.out.println("Producer2 produced: " + i);
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },executorService);

        CompletableFuture<Void> allProducers = CompletableFuture.allOf(producer1, producer2);

        CompletableFuture<Void> consumer1 = allProducers.thenRunAsync(() -> {
            try {
                while (!bq.isEmpty()) {
                    int val = bq.take();
                    System.out.println("Consumer1 consumed: " + val);
                    totalSum.addAndGet(val);
                    Thread.sleep(50);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, executorService);

        // Consumer 2
        CompletableFuture<Void> consumer2 = allProducers.thenRunAsync(() -> {
            try {
                while (!bq.isEmpty()) {
                    int val = bq.take();
                    System.out.println("Consumer2 consumed: " + val);
                    totalSum.addAndGet(val);
                    Thread.sleep(50);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, executorService);

        // Wait for consumers to finish
        CompletableFuture<Void> allConsumers = CompletableFuture.allOf(consumer1, consumer2);
        allConsumers.get();

        System.out.println("Total Sum: " + totalSum.get());

        executorService.shutdown();


    }
}
