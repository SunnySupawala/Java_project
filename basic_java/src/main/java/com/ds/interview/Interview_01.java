package com.ds.interview;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Interview_01 {

    public static void main(String[] args) {
        String input = "aabbcc";
        Character result = getNonRepeating(input);
        //System.out.println(getNonRepeating(input));
        System.out.println(result == null ? "NA" : result);
    }

    private static Character  getNonRepeating(String input) {
        Map<Character, Integer> mapOfchar = new LinkedHashMap<>();
        char[] arr = input.toCharArray();
        Character result = null;
        for (int i = 0 ; i < arr.length; i++){
            mapOfchar.put(arr[i], mapOfchar.getOrDefault(arr[i], 0) +1 );
        }
         List<Character> listCHar = mapOfchar.entrySet().stream().filter((s) -> s.getValue() == 1).map(Map.Entry::getKey).collect(Collectors.toList());

        result = listCHar.size() > 0 ? listCHar.get(0) : null;


        return result;
    }
}
