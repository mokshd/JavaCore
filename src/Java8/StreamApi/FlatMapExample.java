package Java8.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMapExample {
    public static void main(String[] args) {

        List<List<String>> names = Arrays.asList(
                Arrays.asList("Alice", "Bob"),
                Arrays.asList("Charlie", "David")
        );
        System.out.println(names.stream().flatMap(List::stream).filter(name -> name.startsWith("A") || name.startsWith("D")).map(String::toUpperCase).collect(Collectors.toList()));

    }
}
