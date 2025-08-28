package com;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Anagram {
    public static void main(String[] args) {
        String input1 = "Listen", input2 = "Silent";
        System.out.println("Above strings are :: " + isAnagram1(input1, input2));


    }

    private static String isAngram(String input1, String input2) {
        input1 = input1.replaceAll("\\s", "").toLowerCase();
        input2 = input2.replaceAll("\\s", "").toLowerCase();

        if(input1.length() != input2.length()){
            return "NO";
        }

        Map<Character, Integer> mapOfFreqCount = new HashMap<>();
        for(char x : input1.toCharArray()){
            mapOfFreqCount.put(x, mapOfFreqCount.getOrDefault(x, 0) +1);
        }
        for(char x : input2.toCharArray()){
            if(!mapOfFreqCount.containsKey(x)){
                return "NO";
            }
            mapOfFreqCount.put(x,mapOfFreqCount.get(x) -1);
            if(mapOfFreqCount.get(x) == 0){
                mapOfFreqCount.remove(x);
            }
        }
        return mapOfFreqCount.isEmpty() ? "YES" : "NO";
    }


    private static String isAnagram1(String input1, String input2){
        input1 = input1.replaceAll("\\s", "").toLowerCase();
        input2 = input2.replaceAll("\\s", "").toLowerCase();

        if(input1.length() != input2.length()){
            return "NO";
        }
        //Convert strings to character arrays

        char[] arr1 = input1.toCharArray();
        char[] arr2 = input2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        Boolean result = Arrays.equals(arr1, arr2);
        return result.equals(Boolean.TRUE) ? "YES" : "NO";
    }
}
