package Multithreading;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class ProducerConsumerAwaitSignal{
    private final Queue<Integer> queue=new LinkedList<>();
    private final int max=5;
    Lock lock=new ReentrantLock();
    Condition full= lock.newCondition();
    Condition empty=lock.newCondition();

    public void producer(){
        int val=0;
        while (true){
            lock.lock();
            if(queue.size()==max){
                try {
                    full.await();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            queue.add(val);
            System.out.println("Produced "+val );
            val++;
            full.signalAll();
            lock.unlock();
        }
    }
    public void consumer(){

        while (true){
            lock.lock();
            if(queue.isEmpty()){
                try {
                    empty.await();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            System.out.println("Consumed : "+queue.poll() );

            empty.signalAll();
            lock.unlock();
        }
    }
}
public class ProdConsAwaitSignalDemo {
    public static void main(String[] args) {
        ProducerConsumerAwaitSignal pc = new ProducerConsumerAwaitSignal();

        Thread producer = new Thread(() -> {
            pc.producer();
        });

        Thread consumer = new Thread(() -> {
            pc.consumer();
        });

        producer.start();
        consumer.start();
    }
}
