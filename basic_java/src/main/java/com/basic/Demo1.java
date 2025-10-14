package com.basic;

public class Demo1 {

    public static void main(String[] args) {
        int[] arr = {5, 7, 7, 8, 8, 10};
        int target = 5;
        getIndex(arr, target);
    }


    private int getBinaryIndeSearchStart(int[] arr, int target) {
        int start =-1;
        int left =0, right = arr.length -1;
        while(left < right){
            int mid = left + (right -left)/2;
            if(arr[mid] == target){
                start = mid;
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid +1;
            }else {
                right = mid -1;
            }
        }
        return start;
    }

    private int getBinaryIndeSearchEnd(int[] arr, int target){
        int last = -1;
        int left =0, right = arr.length -1;
        while(left <= right){
            int mid  = left + (right -left)/2;
            if(arr[mid] == target){
                last = mid;
                left = mid +1;
            } else if (arr[mid] < target) {
                left = mid +1;
            }else {
                right = mid -1;
            }
        }
        return last;

    }

    private static void getIndex(int[] arr, int target) {
        int startIndex = -1;
        int endIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (arr[i] == -1) {
                    startIndex = i;
                    endIndex = i;
                }
                endIndex = i;
            }
            System.out.println(startIndex + " " + endIndex);
        }
    }
}
