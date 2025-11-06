package Enum;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Day day=Day.Wednesday;
        System.out.println(day.name());
        System.out.println(day.ordinal());
        Arrays.stream(Day.values()).forEach(System.out::println);
        System.out.println(Day.valueOf("Tuesday"));

    }
}
