package Multithreading;

import java.util.LinkedList;
import java.util.Queue;

class ProducerConsumerWaitNotify{
    private final Queue<Integer> queue=new LinkedList<>();
    private final int max=5;

    public void producer() throws InterruptedException {
        int i=0;
        while (true){
            synchronized (this) {
                while (queue.size() == max) {
                    wait();
                }
                queue.add(i);
                System.out.println("Produced : " + i);
                i++;
                notifyAll();
                Thread.sleep(500
                );
            }
        }
    }

    public void consumer() throws InterruptedException {
        int i=0;
        while (true){
            synchronized (this) {
                while (queue.isEmpty()) {
                    wait();
                }
                queue.add(i);
                System.out.println("Consumer : " + queue.poll());
                notifyAll();
                Thread.sleep(500
                );
            }
        }
    }
}
public class ProdConsWaitNotifyDemo {
    public static void main(String[] args) {
        ProducerConsumerWaitNotify pc=new ProducerConsumerWaitNotify();
        Thread producer = new Thread(() -> {
            try {
                pc.producer();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                pc.consumer();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        producer.start();
        consumer.start();
    }
}
