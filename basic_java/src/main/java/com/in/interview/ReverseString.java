package com.in.interview;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {
    public static void main(String[] args) {
        String input = "sunnySupawala";
        String collect = IntStream.range(0, input.length())
                .mapToObj(i -> input.charAt(input.length() - 1))
                .map(String::valueOf)
                .collect(Collectors.joining());

        int left =0, right = input.length() -1;
        char[] chars = input.toCharArray();
       while (left < right){
           char temp = chars[left];
           chars[left] = chars[right];
           chars[right] = (char) temp;
           left++;
           right--;
       }



    }

}
