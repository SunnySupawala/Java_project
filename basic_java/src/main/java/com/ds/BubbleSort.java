package com.ds;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BubbleSort {

    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2};
        bubbleSort(arr);
    }

    private static void bubbleSort(int[] arr) {
        boolean swapped = false;
        for (int i =0; i < arr.length; i ++){

            for(int j = 0 ; j < arr.length -i - 1 ; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j +1];
                    arr[j+1] = temp;
                    swapped= true;

                }

            }
            if (!swapped) break;
        }
        List<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.toList());

        System.out.println(collect);

    }
}
