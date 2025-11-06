package Java8.StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HighestFrequency {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(1,2,3,3,4,34,3,4,3,4,3,8,4);
        Integer num=nums.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .get();
        System.out.println(num);
    }
}
