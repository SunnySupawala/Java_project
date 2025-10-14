package com.java8.basic;

import java.util.*;
import java.util.stream.Collectors;

public class Demo {

    public static void main(String[] args) {
        int[] arr = {12,44,23,22,12,22,12,4, 56, 12};

        Map<Integer, Integer> mapOfInt = new HashMap<>();
        for (int x : arr) {
            mapOfInt.put(x , mapOfInt.getOrDefault(x, 0) +1 );
        }

        List<Map.Entry<Integer, Integer>> sortedEntries = mapOfInt.entrySet().stream()
                .sorted((a,b) -> b.getValue().compareTo(a.getValue())) // descending
                .collect(Collectors.toList());

        List<Map.Entry<Integer, Integer>> sortedEntriesC = mapOfInt.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())) // descending
                .collect(Collectors.toList());

        System.out.println(sortedEntries);
        System.out.println(sortedEntriesC);



    }
}
