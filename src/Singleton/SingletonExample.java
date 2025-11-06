package Singleton;

enum Singleton{
    INSTANCE;
    private int i=0;

    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }
}
public class SingletonExample {

    public static void main(String[] args) {
        Singleton.INSTANCE.setI(10);
        System.out.println(Singleton.INSTANCE.getI());
    }


}
