package com.java8.basic;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentlyCharacter {

    public static void main(String[] args) {
        String str = "success";
        Map<Character, Long> map = str.chars()
                .mapToObj(c -> (char) c )
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        //Most frequency word
        char ch = map.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();

        System.out.println(ch);
    }
}
