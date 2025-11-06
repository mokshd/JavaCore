package Java8.StreamApi;

import java.util.List;

public class chkAnangram {
    public static void main(String[] args) {
        String s1="aabbcc";
        String s2="abacbc";
        List<Character> l1=s1.chars().mapToObj(x->(char)x).sorted().toList();
        List<Character> l2=s2.chars().mapToObj(x->(char)x).sorted().toList();
        System.out.println(l1.equals(l2));
        System.out.println(l1);



    }
}
