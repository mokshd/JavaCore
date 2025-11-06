package Oops;

 class Parent{
    Object getValue(Object input){
        return input;
    }


}

class Child extends Parent{
    @Override
    String getValue(Object input) {
        return (String) input;
    }
}

public class Covariance {
    public static void main(String[] args) {
        Parent parent=new Parent() ;
        System.out.println(        parent.getValue(10)
        );
        Child child=new Child();
        System.out.println(child.getValue("moksh"));

    }}
