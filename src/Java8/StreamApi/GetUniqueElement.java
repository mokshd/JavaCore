package Java8.StreamApi;

import java.util.*;
import java.util.stream.Collectors;

public class GetUniqueElement {
    public static void main(String[] args) {
        List<Integer> input= Arrays.asList(1,2,3,4,3,2,1,5);
        Set<Integer> output=input.stream()
                .collect(Collectors.groupingBy(x->x, LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue()==1)
                        .map(Map.Entry::getKey)
                                .collect(Collectors.toSet());

        System.out.println(output);

    }
}
