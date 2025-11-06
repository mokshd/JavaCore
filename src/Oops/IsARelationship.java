package Oops;

class FlyingAnimal{

    void makeSound(){
        System.out.println("Sound of Animel");
    }
}

class Sparrow extends FlyingAnimal{
    @Override
    void makeSound() {
        System.out.println("Sparrow is flying");
    }
}

public class IsARelationship {
    public static void main(String[] args) {
        FlyingAnimal animal=new FlyingAnimal();
        animal.makeSound();
        FlyingAnimal animal1=new Sparrow();
        animal1.makeSound();
        Sparrow sparrow=new Sparrow();
        sparrow.makeSound();
    }

}
