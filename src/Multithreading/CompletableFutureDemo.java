package Multithreading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        CompletableFuture<Integer> task1= CompletableFuture.supplyAsync(()->{
            System.out.println(Thread.currentThread().getName() + " Thread name");
            return 10+20;
        });

        CompletableFuture<Integer> teas2=task1.thenApply(x->x*2);
        System.out.println(teas2.get());


        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Integer> combined = f1.thenCombine(f2, Integer::sum);

        System.out.println("Combined Result: " + combined.get()); // 30
    }
}
