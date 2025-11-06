package Java8.Flatmap;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ForOptional {
    public static void main(String[] args) {

        //List Stream
        List<List<Integer>> list = List.of(
                List.of(1, 2),
                List.of(3, 4)
        );

        System.out.println(list.stream().flatMap(List::stream).collect(Collectors.toList()));

        Optional<String> name=Optional.ofNullable("moksk");
        Optional<Integer> length=name.flatMap(x->Optional.ofNullable(x.length()));

        System.out.println(length);

        Optional<String> first = Optional.of("Hello");
        Optional<String> second = Optional.of("World");
    }



}
