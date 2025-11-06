package Multithreading;

class NumberPrinter{
    private int num=0;
    private final int max=10;

    public synchronized void printNumber() throws InterruptedException {
        while (num<=max){
            System.out.println("Print num" + num +" ThreadName "+ Thread.currentThread().getName());
            num++;
            notifyAll();
            if(num<=max){
                wait();
            }
        }
    }

}
public class WaitNotifyDemo {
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
