package Java8.StreamApi;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateFromList {
    public static void main(String[] args) {
        List<Integer> input= Arrays.asList(1,2,3,4,3,2,1);
        List<Integer> output=input.stream().distinct().collect(Collectors.toCollection(LinkedList::new));
        System.out.println(output);

    }
}
