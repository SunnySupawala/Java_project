package com.in.interview;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccurenceNumber {
    public static void main(String[] args) {
        List<Integer> list1 = List.of(13,61,8,3,1,9);

        List<Integer> list2 = List.of(18,1,81,37,3,81);

        List<Integer> list3 = List.of(99,16,1,38,1,5);

        List<List<Integer>> inputList = List.of(list1, list2, list3);

        Map<Integer, Long> mapOfFre = inputList.stream().flatMap(List::stream).collect(
                Collectors.groupingBy(Function.identity(), Collectors.counting())
        );

        Map<Integer, Long> mapOfFre2 = inputList.stream().flatMap(List::stream).collect(
                Collectors.groupingBy(num -> num, Collectors.counting())
        );

        mapOfFre.entrySet().forEach(s ->{
            System.out.println("key :: "+s.getKey() + " Value:: "+ s.getValue());
        });

        System.out.println(mapOfFre);
        System.out.println(mapOfFre2);

    }
}
