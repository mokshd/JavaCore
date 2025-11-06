package JavaGenerics;

import javax.swing.*;

 class Box<T>{

    private T value;
    Box(T value){
        this.value=value;
        }
    public void setValue(T value){

        this.value=value;
        }
    public T getValue(){
        return this.value;
        }
        }
public class GenericExample {
    public static void main(String[] args) {
        Box<Integer> box =new Box(10);
        System.out.println(box.getValue());
        Box<String> boxString =new Box("Moksh");
        System.out.println(boxString.getValue());
        boxString.setValue("moksh1");
        System.out.println(boxString.getValue());

    }
}
