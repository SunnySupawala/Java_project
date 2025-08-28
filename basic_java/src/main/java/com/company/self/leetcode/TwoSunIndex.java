package com.company.self.leetcode;

import java.util.HashMap;
import java.util.Map;

public class TwoSunIndex {
    public static void main(String[] args) {
            int [] result = getArrayIndexOfSum(new int[]{1,2,4,6,7}, 10);
    }

    private static int[] getArrayIndexOfSum(int[] ints, int target) {
        int length = ints.length;
        System.out.println(length);
        for(int i = 0 ; i < length -1 ; i ++){
            for(int j = i+1 ; j < length; j ++){
                if (ints[i] + ints[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    // {1,3,5,6} ==> 11
    public static int[] usingMap(int[] array, int target){
        int length = array.length;
        Map<Integer, Integer> mapOfInteger = new HashMap<>();
        for(int i = 0 ; i < length ; i ++){
            mapOfInteger.put(array[i], i);
        }

        for(int i = 0 ; i < length ; i ++){
            int complement = target - array[i];
            if (mapOfInteger.containsKey(complement) && mapOfInteger.get(complement) != i ){
                return new int[]{i, mapOfInteger.get(complement)};
            }
        }

        return new int[]{};
    }
}
