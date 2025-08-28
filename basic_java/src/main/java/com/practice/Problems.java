package com.practice;

import java.util.HashMap;
import java.util.Map;

public class Problems {

    public static void main(String[] args) {
        int [] arr = {1, 2, 1, 1, 1, 2, 3};
        int k = 5;
        //System.out.printf("longestSubarrayWithSumK :: " + longestSubarrayWithSumK(arr, k));
        int [] num = {2, 2, 1, 1, 2};
        System.out.println("majorityElements ::"+ majorityElements(num));
    }

    public static int  longestSubarrayWithSumK(int[] arr, int k ){
        int right = 0, left = 0 , sum =0, maxLength=0;
        while(right < arr.length){
            sum += arr[right]; // add current element
            while(sum > k){
                sum -= arr[left];
            }
            if(sum == k){
                maxLength = Math.max(maxLength, right - left +1);
            }
            right++;
        }
        return maxLength;
    }

    //Return the element that appears more than n/2 times (Majority Element).
    public static int majorityElements(int[] nums){

        Map<Integer, Integer> mapOfreq = new HashMap<>();
        for(int num : nums){
            mapOfreq.put(num, mapOfreq.getOrDefault(num, 0)+1);
            if(mapOfreq.get(num) > nums.length/2)
                return num;
        }
        return -1;
    }



}
