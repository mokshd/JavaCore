package Oops.AnonymousObject;


class Calculator{
     int add(int a,int b){
         return a+b;
     }
}
public class AnonymousObjectExample1 {
    public static void main(String[] args) {
        System.out.println(new Calculator().add(1,3));
    }
}
