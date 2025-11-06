package Java8.ParallelStreamApi;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SumOfSquare {
    public static void main(String[] args) {
        List<Integer> nums=IntStream.range(1,1000).boxed().collect(Collectors.toList());
        int res=nums.parallelStream().mapToInt(x->x*x).sum();
        System.out.println(res);
    }
}
