package Java8.ParallelStreamApi;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CountEvenNumber {
    public static void main(String[] args) {

        List<Integer> nums= IntStream.range(1,1000000).boxed().collect(Collectors.toList());

        long res=nums.parallelStream().filter(x->x%2==0).count();

        System.out.println(res);
    }
}
