package Oops;

import java.util.ArrayList;
import java.util.List;

class Shape{
    public void draw(){
        System.out.println("Drawing Shapes");
    }
}

class Circle extends Shape{
    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}
class Square extends  Shape{
    @Override
    public void draw() {
        System.out.println("Drawing Square");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        List<Shape> shapes=new ArrayList<>();
        shapes.add(new Circle());
        shapes.add(new Square());
        shapes.stream().forEach(x->x.draw());
    }
}
