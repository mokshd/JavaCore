package Singleton;

class Singleton2{

    private Singleton2(){}

    static class  MakeInstance{
        private static Singleton2 instance=new Singleton2();
    }

    public static Singleton2 getInstance(){
        return MakeInstance.instance;
    }
}
public class SingletonLazy {
    public static void main(String[] args) {
        Singleton2 singleton2=Singleton2.getInstance();
    }
}
