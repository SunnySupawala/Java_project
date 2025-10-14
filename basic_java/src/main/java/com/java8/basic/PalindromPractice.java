package com.java8.basic;

public class PalindromPractice {

    public static void main(String[] args) {
            isPalindrome("Madam 09-");
    }

    public static boolean isPalindrome(String str) {
            String clean = str.replaceAll("[^a-zA-Z]","").toLowerCase();
            char[] character = clean.toCharArray();
            int right = 0;
            int left = character.length-1;
            while(left < right){
                if(character[left] != character[right]){
                    return false;
                }
                left++;
                right--;
            }
            return true;
    }

    //reverse a string

    public static String reverse(String str){
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length-1;

        while(left < right){
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
        }
        return String.valueOf(chars);
    }
}
