package com.in.interview;

import java.util.HashSet;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] arr = {1, 100, 200, 2, 4, 3};
        System.out.println(" LongestConsecutiveSequence " + consecutiveNumber(arr));
    }
    private static Integer consecutiveNumber(int[] nums) {
        HashSet<Integer> setOfNumbers = new HashSet<>();
        for(int num : nums){
            setOfNumbers.add(num);
        }
        int longestStreak = 0;
        for(int num : nums){
            if(!setOfNumbers.contains(num -1)){
                int currentNumber = num;
                int currentStreak = 1;

                while(setOfNumbers.contains(currentNumber +1)){
                    currentNumber += 1;
                    currentStreak += 1;
                }
                longestStreak = Math.max(longestStreak, currentStreak);
            }
        }
        return longestStreak;
    }
}
