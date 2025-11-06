package Java8;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FunctionalInterfaceExample {
    public static void main(String[] args) {
        Function<Integer,Integer> sq=(Integer a)->{return a*a;};
        System.out.println(sq.andThen(x->x+10).apply(4));

        Consumer<String> name=(String s)-> System.out.println(s.toUpperCase());
        Consumer<String> length=(String s)-> System.out.println("Length : "+s.length());
        name.andThen(length).accept("moksh");

        Predicate<Integer> chkEnven=(Integer a)->a%2==0;
        System.out.println(chkEnven.and(x->x>10).test(5));

        String sample="bedyvuy3dffyug7y98g9gu4biubug8ydfyf";
        Random random=new Random();
        Supplier<String> pwd=()->Stream.generate(()->String.valueOf(sample.charAt(random.nextInt(sample.length()))))
                        .limit(6)
                                .collect(Collectors.joining());
        System.out.println(pwd.get());


    }
}
