package Java8.StreamApi;

import java.util.*;
import java.util.stream.Collectors;

public class GetDuplicateFromList {
    public static void main(String[] args) {
        List<Integer> input= Arrays.asList(1,2,3,4,3,2,1,5);
        HashSet<Integer> seen=new HashSet<>();
        Set<Integer> output=input.stream().filter(x->!seen.add(x)).collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(output);
        List<Integer> s2=input.stream()
                .collect(Collectors.groupingBy(x->x,LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x->x.getValue()>1)
                .map(x->x.getKey())
                .toList();
        System.out.println(s2);

    }
}
