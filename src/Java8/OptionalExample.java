package Java8;

import java.util.Arrays;
import java.util.List;

public class OptionalExample {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,99,9,9,9,9,7);

        nums.parallelStream()
                .forEach(n -> System.out.println(n + " processed by " + Thread.currentThread().getName()));


        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        // -------------------------------
        // 1️⃣ Parallel stream: sum of squares
        // -------------------------------
        long startParallel = System.currentTimeMillis();

        int sumOfSquares = numbers.parallelStream()
                .map(n -> {
                    System.out.println("Processing " + n + " in " + Thread.currentThread().getName());
                    return n * n;
                })
                .reduce(0, Integer::sum);

        long endParallel = System.currentTimeMillis();
        System.out.println("Sum of squares (parallel): " + sumOfSquares);
        System.out.println("Parallel stream time: " + (endParallel - startParallel) + " ms");

        // -------------------------------
        // 2️⃣ forEachOrdered after doubling numbers
        // -------------------------------
        System.out.println("Doubled numbers in order:");
        numbers.parallelStream()
                .map(n -> n * 2)
                .forEachOrdered(n -> System.out.print(n + " "));
        System.out.println();

        // -------------------------------
        // 3️⃣ Sequential stream for comparison
        // -------------------------------
        long startSequential = System.currentTimeMillis();

        int sumOfSquaresSeq = numbers.stream()
                .map(n -> {
                    System.out.println("Sequential processing " + n + " in " + Thread.currentThread().getName());
                    return n * n;
                })
                .reduce(0, Integer::sum);

        long endSequential = System.currentTimeMillis();
        System.out.println("Sum of squares (sequential): " + sumOfSquaresSeq);
        System.out.println("Sequential stream time: " + (endSequential - startSequential) + " ms");
    }
}
