package com;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class OccurenceNumner {
    public static void main(String[] args) {
        int[] arrayInt = {1,2,3,3,3,3,5};
        Map<Integer, Integer> mapOfCount = buildMapCountNumberOccurence(arrayInt);

        for (Map.Entry<Integer, Integer> mapOfResult : mapOfCount.entrySet()){
            System.out.println(mapOfResult.getKey() + "\t\t" + mapOfResult.getValue());
        }

        Map<Integer, Long> arr = Arrays.stream(arrayInt).boxed().collect(Collectors.groupingBy(num -> num, Collectors.counting()));
        System.out.println(arr);
    }

    private static Map<Integer, Integer> buildMapCountNumberOccurence(int[] arrayInt) {
        Map<Integer, Integer> occurrences = new HashMap<>();

        for (int number : arrayInt){
            if (occurrences.containsKey(number)){
                occurrences.put(number, occurrences.get(number) + 1);

            } else {
                occurrences.put(number, 1);
            }
        }
        return occurrences;
    }

}
