package JavaGenerics;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class WildcardUpperBound {

    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(1, 2, 3, 4);
        System.out.println(sumNumbers(nums)); // Output: 10.0

        List<Double> nums2 = Arrays.asList(1.5, 2.5, 3.5);
        System.out.println(sumNumbers(nums2)); // Output: 7.5
    }

    private static  double sumNumbers(List<? extends Number> nums) {

        Double i=0.0;
        for(Number ini:nums){
            i+=ini.doubleValue();
        }
        return i;
    }
}
