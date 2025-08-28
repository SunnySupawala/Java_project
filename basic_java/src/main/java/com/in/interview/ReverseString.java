package com.in.interview;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {
    public static void main(String[] args) {
        String input = "sunnySupawala";
        IntStream.range(0, input.length())
                .mapToObj(i -> input.charAt(input.length() - 1))
                .map(String::valueOf)
                .collect(Collectors.joining());

        //

    }
}
