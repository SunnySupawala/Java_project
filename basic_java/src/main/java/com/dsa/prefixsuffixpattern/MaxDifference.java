package com.dsa.prefixsuffixpattern;

public class MaxDifference {
    public static void main(String[] args) {
        int[] input = {2, 3, 10, 6, 4, 8, 1};
        int[] maxDifference = getMaxDifference(input);
        for (int num :maxDifference){
            System.out.print(" "+ num);
        }
    }

    private static int[] getMaxDifference(int[] input) {
        int n = input.length;
        int[] result = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = input[0];
        right[n-1] = input[n-1];
        for (int i = 1; i < n; i++) {
            left[i] = Math.min(left[i - 1], input[i]);
        }
        for (int i = n-2; i >= 0 ; i--) {
            right[i] = Math.max(right[i +1 ], input[i]);
        }

        for (int i = 0; i < n; i++) {
            result[i] = right[i] - left[i];
        }
        return result;
    }
}
