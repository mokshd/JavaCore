package Java8.Optional;

import java.util.Optional;

public class ChkUsrnameExist {
    public static void main(String[] args) {
        System.out.println(getInUsercase("moksh"));
        System.out.println(getInUsercase("moksh"));
    }

    private static String getInUsercase(String s) {
        return Optional.ofNullable(s)
                .map(String::toUpperCase)
                .orElseThrow(()->new RuntimeException("Null values not allowed"));
    }
}
