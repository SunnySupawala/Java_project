package com.ds.recursive;

import java.util.Arrays;

public class demo {

    public static void main(String[] args) {
        int[] arr = {3,6,8,6,9,0};

        //
        int secondLargest = -1;
        int largest = -1;

        for(int i = 0 ; i < arr.length; i++ ){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];

            }else if(arr[i] > secondLargest && arr[i] != largest){
                secondLargest = arr[i];
            }

        }
        System.out.println(secondLargest);

    }
}
