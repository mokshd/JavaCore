package Singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

class Singleton3{
    private static Singleton3 instance;
    private Singleton3(){}

    public static Singleton3 getInstance(){
        if (instance==null){
         instance=new Singleton3();
        }
        return instance;
    }
}
public class BrkSingletonReflection {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Singleton3 singleton3=Singleton3.getInstance();
        System.out.println(singleton3);
        Singleton3 singleton4=Singleton3.getInstance();
        System.out.println(singleton4);
        Constructor<Singleton3> constructor=Singleton3.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        Singleton3 s3=constructor.newInstance();
        System.out.println(s3);


    }
}
