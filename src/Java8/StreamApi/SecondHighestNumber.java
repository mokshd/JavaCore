package Java8.StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHighestNumber {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(1,2,3,4,3,2,9,2,4,4);
        Integer res=nums.stream()
                .distinct()
                .sorted((x,y)->y-x)
                .skip(1).findFirst().get();
        System.out.println(res);
    }
}
