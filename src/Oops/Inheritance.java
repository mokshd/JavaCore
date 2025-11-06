package Oops;

class Animal{
    public void makeSound(){
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal{

    public void makeSound(){
        System.out.println("Dog Sound");
    }

}
public class Inheritance {

    public static void main(String[] args) {
        Animal animal=new Animal();
        animal.makeSound();
        Animal animal1=new Dog();
        animal1.makeSound();
    }
}
