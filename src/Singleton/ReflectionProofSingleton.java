package Singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

class Singleton4{
    private  static  Singleton4 instance;
    private Singleton4(){
        if(instance!=null){
            throw new RuntimeException("Its exception baby");
        }

    }
    public static Singleton4 getInstance(){
        if(instance==null){
            instance=new Singleton4();
        }
        return instance;
    }

}
public class ReflectionProofSingleton {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Singleton4 singleton4=Singleton4.getInstance();
        Singleton4 reflectProne=null;
        Constructor<Singleton4> constructor= Singleton4.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        reflectProne=constructor.newInstance();

    }
}
