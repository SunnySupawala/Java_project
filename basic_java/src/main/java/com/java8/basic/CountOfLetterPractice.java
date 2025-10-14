package com.java8.basic;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOfLetterPractice {

    public static void main(String[] args) {
        String str = "Engineer";
        str.chars().mapToObj(i -> (char) i ).collect(
                Collectors.groupingBy(Function.identity(), Collectors.counting())
        );
    }
}
