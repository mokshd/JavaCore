package Oops;

import java.util.Arrays;
import java.util.List;

public class VaargsEx {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1,2,3,4,5,6,7,8,9);
        Integer input1 =1;

        System.out.println(getSum(input1));
        System.out.println(getSum(1,2,3,45,6,5));

        System.out.println(getSum());

    }
    public static int getSum(int... input){
        int x=0;
        for(int i:input){
            x+=i;
        }
        return x;
    }
}
