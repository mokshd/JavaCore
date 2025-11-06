package Exception;

public class DefaultUncaughtExceptionHandler {
    public static void main(String[] args) {

        Thread.setDefaultUncaughtExceptionHandler((t,e)->{
            System.out.println("Thread Name :"+t.getName()+" Exception "+e.getMessage());
        });

            Thread t1=new Thread(()->{
                throw new RuntimeException("Its me again bro");
            },"t1Buddy");
            t1.setUncaughtExceptionHandler((t,e)->{
                System.out.println("Thread Name :"+t.getName()+" Exception "+e.getMessage());

            });
            t1.start();
        Thread t2=new Thread(()->{
            throw new RuntimeException("Its me again brob 2");
        },"t2Buddy");

        t2.start();

    }
}
