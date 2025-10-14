package com.dsa.prefixsuffixpattern;

public class WaterTrap {

    public static void main(String[] args) {

        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int n = height.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = height[0];
        right[n-1] = height[n-1];
        int[] water = new int[n];
        // fill left array
        for (int i = 1; i < n ; i ++){
            left[i] = Math.max(left[i-1], height[i]);
        }
        // fill right array
        for (int i = n -2; i >= 0 ; i--) {
            right[i] = Math.max(right[i+1], height[i]);
        }

        //calculate water
        for (int i = 0; i < n; i++) {
            water[i] = Math.min(left[i], right[i] - height[i]);
        }

        //print result
        for (int i = 0; i < n; i++) {
            System.out.print(" "+water[i]);
        }
        System.out.println();
    }
}
