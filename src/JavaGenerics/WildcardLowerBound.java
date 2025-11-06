package JavaGenerics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WildcardLowerBound {

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1,2,3,4,5,6,7,7,7,7,7);
        System.out.println(sumOfNum(input));
    }

    private static double sumOfNum(List<? super Integer> input) {

        double i=0;
        for(Object val:input){
            if(val instanceof Number ){
                i+=((Number) val).doubleValue();
            }
        }
        return i;

    }
}
