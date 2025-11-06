package Multithreading;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class NumberPrinterLock{
    private int num=1;
    private final int max=10;
    Lock lock=new ReentrantLock(true);
    Condition condition= lock.newCondition();

    public void printNumber(){
        while (true){
            lock.lock();
            if(num>max){
                condition.signalAll();
                break;
            }
            System.out.println("Print num" + num +" ThreadName "+ Thread.currentThread().getName());
            num++;
            if (num<=max){
                try {
                    condition.await();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    lock.unlock();
                }
            }
        }
    }
}
public class AwaitSignalDemo {
    public static void main(String[] args) throws InterruptedException {
        NumberPrinter numberPrinter=new NumberPrinter();
        Thread t1=new Thread(()-> {
            try {
                numberPrinter.printNumber();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Thread-1");
        Thread t2=new Thread(()-> {
            try {
                numberPrinter.printNumber();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        },"Thread-2");
        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
