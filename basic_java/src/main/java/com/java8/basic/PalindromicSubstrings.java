package com.java8.basic;

public class PalindromicSubstrings {

    public static void main(String[] args) {
        String input = "abacdfgdcaba";
        findPalindromicSubstrings(input, 3);

        }

    private static void findPalindromicSubstrings(String input, int min) {
        int n = input.length();
        for(int start = 0; start < n; start++){
            for (int end = start + min -1 ; end < n; end++){
                String subString = input.substring(start, end+1);
                    if(isPalidrome(subString)){
                        System.out.println(subString);
                    }
                }
            }
        }


    private static boolean isPalidrome(String subString) {
        int left = 0, right = subString.length()-1;
        while (left < right){
            if(subString.charAt(left) != subString.charAt(right)){
                return false;
            }
            left++;
            right--;

        }
        return true;
    }

}
