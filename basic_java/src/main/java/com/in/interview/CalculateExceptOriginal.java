package com.in.interview;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.stream.Collectors;

public class CalculateExceptOriginal {

    public static void main(String[] args) {
        int[] input = {1, 4, 5, 6};
        int n = input.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        for(int i = 1 ; i < n; i++){
            left[i] = left[i -1] * input[i -1];
        }

        right[n-1] = 1;
        for (int i = n -2; i >= 0 ; i--){
            right[i] = right[i+1] * input[i+1];
        }
        //
        int[] results = new int[n];
        for(int i = 0 ; i < n ; i ++){

            results[i] = left[i] * right[i];
        }

        for(int i = 0 ; i < n ; i ++){
            System.out.print(results[i]+" ");
        }
    }
}
