package Oops.AnonymousClass;

interface Greeting{
    void greet();
}
public class AnonymousClassExample1 {
    public static void main(String[] args) {
//        Greeting greeting=new Greeting() {
//            @Override
//            public void greet() {
//                System.out.println("Boy your success in near , Keep grinding");
//            }
//        };

        Greeting greeting=() ->{

                System.out.println("Boy your success in near , Keep grinding");
        };

        greeting.greet();
    }
}
