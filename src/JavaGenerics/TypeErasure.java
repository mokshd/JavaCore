package JavaGenerics;

import java.util.ArrayList;
import java.util.List;

public class TypeErasure {
    public static void main(String[] args) {
        List<Integer> num; num = new ArrayList<>();
        List<String> int1=new ArrayList<>();

        System.out.println(num.getClass()==int1.getClass());
        System.out.println(num.getClass());
    }
}
