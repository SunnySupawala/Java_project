package com.company.self.leetcode;

import com.java8.basic.RemoveDublicate;

import java.util.*;
import java.util.stream.Collectors;

public class LeetCodeArraysEasy1 {


    public static void main(String[] args) {
        /*int[] input1 = {1,4,5,5,6,6,7,7,7,8};
        Integer result = removeDublicateNumberFromArrayA_1(input1);
        System.out.println(result);
        int[] input2 = {7,1,5,3,6,4};
        Integer maxProfit = maxProfit(input2);
        System.out.println(maxProfit);*/
        //int[] input3 = {1,2,3,4,5,6,7};
        //rotateArrayKtimes(input3, 3);
        /*int[] nums1 ={1,2,2,1};
        int[] nums2 = {2,2};
        intersectionOfTwoArrays(nums1, nums2);*/
        //plusOne(new int[]{9,9, 9,});
        twoSum(new int[]{2,7,11,15}, 9);
    }



    //Remove Duplicates from Sorted Array
    /*
    Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same. Then return the number of unique elements in nums.
    Consider the number of unique elements of nums to be k, to get accepted, you need to do the following things:
    Change the array nums such that the first k elements of nums contain the unique elements in the order they were present in nums initially. The remaining elements of nums are not important as well as the size of nums.
    Return k.
    */
    //Solution-1.1
    private static Integer removeDublicateNumberFromArrayA(int[] input1) {
        Set<Integer> setOfInteger = new HashSet<>();
        for(int i = 0;i < input1.length ; i++){
            setOfInteger.add(input1[i]);
        }
        return setOfInteger.size();
    }

    //Solution 1.2
    private static Integer removeDublicateNumberFromArrayA_1(int[] input1) {
        int k = 1;
        for(int i = 1 ; i < input1.length; i ++){
            if(input1[i] != input1[i-1]){
                input1[k] = input1[i];
                k++;
            }
        }
        return k;
    }

    /*
        You are given an integer array prices where prices[i] is the price of a given stock on the ith day.
        On each day, you may decide to buy and/or sell the stock. You can only hold at most one share of the stock at any time. However, you can buy it then immediately sell it on the same day.
        Find and return the maximum profit you can achieve.
        Example 1
        Input: prices = [7,1,5,3,6,4]
        Output: 7
        Explanation: Buy on day 2 (price = 1) and sell on day 3 (price = 5), profit = 5-1 = 4.
        Then buy on day 4 (price = 3) and sell on day 5 (price = 6), profit = 6-3 = 3.
        Total profit is 4 + 3 = 7.
    */

    private static Integer maxProfit(int[] input2){
        Integer maxProfit = 0;
        for(int i= 1 ; i < input2.length ; i++){
            if(input2[i] > input2[i-1]){
                maxProfit += input2[i] - input2[i-1];
            }
        }
        return maxProfit;
    }


    /*
        Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
        Input: nums = [1,2,3,4,5,6,7], k = 3
        Output: [5,6,7,1,2,3,4]
        Explanation:
        rotate 1 steps to the right: [7,1,2,3,4,5,6]
        rotate 2 steps to the right: [6,7,1,2,3,4,5]
        rotate 3 steps to the right: [5,6,7,1,2,3,4]
    */

    private static void rotateArrayKtimes(int[] input3, int k) {
        System.out.println("input array "+ Arrays.toString(input3));
        int n = input3.length;
        k = k % n;
        rotate(input3, 0, n-1);
        rotate(input3, 0, k-1);
        rotate(input3, k-1, n -1);
        System.out.println("output array" + Arrays.toString(input3));
    }

    private static void rotate(int[] nums, int start, int end){
        while(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start ++;
            end --;
        }
    }

    /*
        Given an integer array nums,
        return true if any value appears at least twice in the array,
        and return false if every element is distinct.

        Input: nums = [1,2,3,1]
        Output: true
        Explanation:
        The element 1 occurs at the indices 0 and 3.
    */

    //Sol 4.1
    private static boolean containsDuplicate(int[] nums ){

        HashSet<Integer> seenNumber = new HashSet<>();

        for(int num : nums){
            if(seenNumber.contains(num)){
                return true;
            }
            seenNumber.add(num);
        }
        return false;
    }

    //solution 4.2

    private static boolean isDuplicateJava8(int[] num){

        Set<Integer> setOfArray = Arrays.stream(num).boxed().collect(Collectors.toSet());

        return num.length > setOfArray.size();

    }

    /*
        Given a non-empty array of integers nums,
        every element appears twice except for one. Find that single one.

        You must implement a solution with a linear runtime complexity
        and use only constant extra space.
    */

    //Sol 5.1
    private static void singleNumber(int[] nums){
        int result = 0;
        for(int num : nums){
            result ^= num ;
        }
        System.out.println(result);
    }

    //Sol 5.2
    //not fisible in terms of time cmplexity and space complexity
    private static void singleNumberJava8(int[] nums){
        Arrays.stream(nums)
                .distinct() // Keep only distinct elements
                .filter(num -> Arrays.stream(nums).filter(x -> x == num).count() == 1) // Keep only the unique number
                .findFirst();

    }

    /*

        Given two integer arrays nums1 and nums2,
        return an array of their intersection.
        Each element in the result must appear as many times as it shows
        in both arrays and you may return the result in any order.

        Input: nums1 = [1,2,2,1], nums2 = [2,2]
        Output: [2,2]
    */

    private static void intersectionOfTwoArrays(int[] nums1, int[] nums2){
        Map<Integer, Integer> counts = new HashMap<>();

        for(int num : nums1){
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }
        List<Integer> results = new ArrayList<>();
        for( int num : nums2){
            if(counts.containsKey(num) && counts.get(num) > 0){
                results.add(num);
                counts.put(num, counts.get(num) - 1);
            }
        }
        System.out.println("Output" + results);
        System.out.println(results.stream().mapToInt(i -> 1).toArray());

    }

    /*
        You are given a large integer represented as an integer array digits,
            where each digits[i] is the ith digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.
        Increment the large integer by one and return the resulting array of digits.

        Input: digits = [1,2,3]
        Output: [1,2,4]
        Explanation: The array represents the integer 123.
        Incrementing by one gives 123 + 1 = 124.
        Thus, the result should be [1,2,4].

        Input: digits = [9]
        Output: [1,0]
        Explanation: The array represents the integer 9.
        Incrementing by one gives 9 + 1 = 10.
        Thus, the result should be [1,0].
    */

    private static void plusOne(int[] digits){
        int[] result = plusOneResults(digits);
        System.out.println(Arrays.toString(result));

    }

    private static int[] plusOneResults(int[] digits){
        int n = digits.length;
        for(int i = n-1 ; i >= 0 ; i--){
            if(digits[i] < 9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] newDigits = new int[n+1];
        newDigits[0] = 1;
        return newDigits;
    }

    /*
    *   Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
    *    Note that you must do this in-place without making a copy of the array.
    *   Input: nums = [0,1,0,3,12]
    *   Output: [1,3,12,0,0]
    *
    * */

    private static void moveZeros(int[] nums){
        int nonZeroIndex = 0;
        for (int i =0; i< nums.length; i ++){
            if(nums[i] != 0){
                nums[nonZeroIndex] = nums[i];
                nonZeroIndex++;
            }

        }
        for(int i = nonZeroIndex ; i < nums.length; i++){
            nums[i] = 0;
        }

        System.out.println(Arrays.toString(nums));
    }

    /*
    * Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

        You may assume that each input would have exactly one solution, and you may not use the same element twice.

        You can return the answer in any order.
        *
        *
        * Input: nums = [2,7,11,15], target = 9
            Output: [0,1]
            Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
    * */

    private static void twoSum(int[] nums, int target){
        Map<Integer,Integer> map = new HashMap<>();
        for (int i = 0 ; i < nums.length ;  i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                System.out.println(" "+ map.get(complement)+" "+i );;
            }
            map.put(nums[i],i);

        }
    }

   /*
           Determine if a 9 x 9 Sudoku board is valid. Only the filled cells need to be validated according to the following rules:

            Each row must contain the digits 1-9 without repetition.
            Each column must contain the digits 1-9 without repetition.
            Each of the nine 3 x 3 sub-boxes of the grid must contain the digits 1-9 without repetition.

            Note:

            A Sudoku board (partially filled) could be valid but is not necessarily solvable.
            Only the filled cells need to be validated according to the mentioned rules.

                    Input: board =
                    [["5","3",".",".","7",".",".",".","."]
                    ,["6",".",".","1","9","5",".",".","."]
                    ,[".","9","8",".",".",".",".","6","."]
                    ,["8",".",".",".","6",".",".",".","3"]
                    ,["4",".",".","8",".","3",".",".","1"]
                    ,["7",".",".",".","2",".",".",".","6"]
                    ,[".","6",".",".",".",".","2","8","."]
                    ,[".",".",".","4","1","9",".",".","5"]
                    ,[".",".",".",".","8",".",".","7","9"]]
            Output: true
    */

    private static boolean isSoduko(char[][] board){

        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] columns = new HashSet[9];
        Set<Character>[] boxes = new HashSet[9];

        for(int i =0 ; i < 9; i ++){
            rows[i] = new HashSet<>();
            columns[i] = new HashSet<>();
            boxes[i] =new HashSet<>();
        }
        for(int i =0; i <9 ; i ++){
            for (int j = 0 ; j < 9 ; j++){
                char num = board[i][j];
                if (num == '.') continue;
                int boxIndex = (i/3) * 3 + (j/3);

                if(rows[i].contains(num) || columns[j].contains(num) || boxes[boxIndex].contains(num)){
                    return false;
                }
                rows[i].add(num);
                columns[j].add(num);
                boxes[boxIndex].add(num);
                return true;
            }
        }
        return true;
    }


    /*
        You are given an n x n 2D matrix representing an image, rotate the image by 90 degrees (clockwise).
        You have to rotate the image in-place, which means you have to modify the input 2D matrix directly.
        DO NOT allocate another 2D matrix and do the rotation.

    */
    public static void rotate90Degree(int[][] matrix){

        int matrixLength = matrix.length;
        System.out.println(matrixLength);
        printMatrix(matrix);
        rotate90(matrix, matrixLength);
        System.out.println("Rotate matrix ==========");
        printMatrix(matrix);

    }


    private static void rotate90(int[][] matrix, int length) {
        // Step 1: Transpose the matrix

        for(int i =0 ; i < length ; i++){
            for(int j = i ; j < length ; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse each row

        for(int i = 0 ; i < length ; i ++){
            for(int j = 0 ; j < length/2 ; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][length - 1 - j];
                matrix[i][length - 1 -j] = temp;
            }
        }
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix){
                for(int value : row){
                    System.out.print(value + " ");
                }
            System.out.println();
        }
    }

    public record Employee(int i, String name){

    }

}
