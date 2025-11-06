package Java8.StreamApi;

import java.util.stream.IntStream;

public class ChkPalindrome {
    public static void main(String[] args) {
        String input ="aabaa";
        System.out.println(input.equals(new StringBuilder(input).reverse().toString()));
        System.out.println(IntStream.range(0,input.length()/2).allMatch(i->input.charAt(i)==input.charAt(input.length()-i-1)));
    }
}
