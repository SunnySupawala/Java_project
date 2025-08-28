package com.java8.basic;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOfLetter {

    public static void main(String[] args) {
        String input = "Engineering";
        input.toCharArray();
        Map<Character, Long> frequencyMap = input.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("Result without sequence");

        frequencyMap.forEach((s,b) -> {
            System.out.println( s + "==>" + b);
        });

        System.out.println("Result with sequence");

        frequencyMap = input.chars().mapToObj(c -> {
            System.out.println("Test c ==> " + c);
            System.out.println("Test ==> " + (char) c);
            return (char) c;
        }
                )
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        frequencyMap.forEach((s,b) -> {
            System.out.println( s + "==>" + b);
        });
        
    }
}
