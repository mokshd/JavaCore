package Exception;

import java.io.Closeable;
import java.util.concurrent.*;

public class ExecutorServiceException {
    public static void main(String[] args) {
        ExecutorService executorService= Executors.newFixedThreadPool(2);

        Future<Integer> future=executorService.submit(()->{
            if(true) throw new RuntimeException("Im back");
            return 10;
        });

        try{
            Integer res=future.get();
        }catch (ExecutionException e){
            System.out.println("Execption "+e.getCause());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        executorService.shutdown();

    }
}
