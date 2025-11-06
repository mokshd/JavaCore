package Java8.StreamApi;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class StringFrequency {
    public static void main(String[] args) {
        String input="Moksh Agrawal";
        Map<Character,Long> output=input.chars().mapToObj(x->(char)x)
                .collect(Collectors.groupingBy(x->x, LinkedHashMap::new,Collectors.counting()));
        output.entrySet().stream().forEach(System.out::println);
    }
}
