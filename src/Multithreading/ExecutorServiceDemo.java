package Multithreading;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.*;

public class ExecutorServiceDemo {
    public static void main(String[] args) {
        ExecutorService executorService= Executors.newFixedThreadPool(4);

        for (int i=0;i<5;i++){
            int task=i;
            executorService.submit(()-> System.out.println("Task being executer" + task + " BY Thread "+ Thread.currentThread().getName()));
        }

        executorService.shutdown();
        System.out.println("All tasks completed.");
    }
}
