package Oops.AnonymousClass;

class Animal{
    void sound(){
        System.out.println("Unknonwn Animal Sound");
    }
}

public class AnonymousClassExample2 {
    public static void main(String[] args) {
        Animal dog=new Animal(){
            @Override
            void sound() {
                System.out.println("Its me Dogesh Bhai");
            }
        };
        dog.sound();
    }
}
