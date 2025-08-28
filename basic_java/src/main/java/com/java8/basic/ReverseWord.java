package com.java8.basic;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseWord {


    public static void main(String[] args) {
        String input = "Hello World";
        String reversed = Arrays.stream(input.split("\\s+"))
                .collect(Collectors.toList())
                .stream().collect(Collectors.collectingAndThen(Collectors.toList(),lst ->{
                    Collections.reverse(lst);
                    return lst.stream();
                        }

                )).collect(Collectors.joining(" "));

        System.out.println(reversed);

    }
}
