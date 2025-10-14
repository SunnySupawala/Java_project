package com.dsa.prefixsuffixpattern;

public class SumWithoutOriginal {

    public static void main(String[] args) {
        int[] input = {1,4,5,6};
        int[] results = withDivision(input);
        int[] result1 = withLeftRight(input);
        for (int result :results){
            System.out.print(" "+result);

        }
        System.out.println();
    }

    private static int[] withLeftRight(int[] input) {
        int n = input.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] result = new int[n];

        // fill left array.
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i -1] * input[i -1];
        }
        // fill right array.
        right[n -1] = 1;
        for (int i = n-2; i <= 0; i--) {
            right[i] = right[i+1] * input[i+1];
        }

        // merge both array
        for (int i = 0; i < n; i++) {
            result[i] = left[i] * right[i];

        }

        return result;

    }

    private static int[] withDivision(int[] input) {
        int n = input.length;
        int[] result = new int[n];
        int sum = 1;
        for (int num : input){
            sum *= num;
        }

        for (int i = 0; i < n; i++) {
            result[i] = sum/input[i];
        }

        return result;
    }
}
