package Java8.ParallelStreamApi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class IncorrectSum {
    public static void main(String[] args) {
        List<Integer> nums= IntStream.range(1,10000).boxed().collect(Collectors.toList());
        List<Integer> record=new ArrayList<>();

        nums.parallelStream().forEach(record::add);
        System.out.println(record.size());
    }
}
