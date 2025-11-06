package Multithreading;

public class DeadlockDemo {
    private  static final Object obj1=new Object();
    private  static final Object obj2=new Object();

    public static void main(String[] args) {

        Thread t1=new Thread(()->{
            synchronized (obj1){
                System.out.println("Lock acquired for obj1 "+Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                    synchronized (obj2){
                        System.out.println("Lock acquired for obj2 "+Thread.currentThread().getName());

                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },"Thread 1");
        Thread t2=new Thread(()->{
            synchronized (obj2){
                System.out.println("Lock acquired for obj2 "+Thread.currentThread().getName());
                try {
                    Thread.sleep(500);
                    synchronized (obj1){
                        System.out.println("Lock acquired for obj1 "+Thread.currentThread().getName());

                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },"Thread 2");
        t1.start();
        t2.start();
    }

}
