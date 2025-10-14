package com.in.interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListMerge {

    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 3, 5, 7);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8);

        List<Integer> mergedList = getMergedList(list1, list2);
        System.out.println(mergedList);
    }

    private static List<Integer> getMergedList(List<Integer> list1, List<Integer> list2) {
        List<Integer> mergedList = new ArrayList<>();
        int left = 0, right = 0;
        while (left < list1.size() && right < list2.size()){
            if(list1.get(left) <= list2.get(right)){
                mergedList.add(list1.get(left));
                left++;
            }else {
                mergedList.add(list2.get(right));
                right++;
            }
        }

        while (left < list1.size()) mergedList.add(left++);
        while (right < list2.size()) mergedList.add(right++);

        return mergedList;

    }
}
