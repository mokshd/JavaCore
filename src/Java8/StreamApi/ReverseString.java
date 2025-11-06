package Java8.StreamApi;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseString {
    public static void main(String[] args) {
        String reverse="Reverse";
        String s1=new StringBuilder(reverse).reverse().toString();
        System.out.println(s1);

        String s2= Arrays.stream(reverse.split("")).reduce("",(a,b)->b+a);
        System.out.println(s2);

        String s3=reverse.chars().mapToObj(x->String.valueOf((char)x)).reduce("",(a,b)->b+a);
        System.out.println(s3);

        String input="Hello World Java";
        String s4=Arrays.stream(input.split(" ")).reduce("",(a,b)->b+" "+a);
        System.out.println(s4);

        String s5=Arrays.stream(input.split(" ")).collect(Collectors.collectingAndThen(Collectors.toList(),x->{
            Collections.reverse(x);
            return String.join(" ",x);
        }));
        System.out.println(s5);
    }
}
