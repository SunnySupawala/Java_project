package com.java8.basic;

    public class AllSubStringPalindrome {

        public static void main(String[] args) {
            String input = "abbac";
            char[] chr = input.toCharArray();

            for (int start = 0 ; start < input.length() ; start++){
                for(int end = start ; end < input.length() ; end ++){
                    if(palidrom(input.substring(start, end +1 ))){
                        System.out.println("Given String is Palidrom ::" + input.substring(start, end +1 ) );
                    }
                }

            }


        }

        private static boolean palidrom(String substring) {
            char[] arr = substring.toCharArray();
            int right = 0, left = substring.length() -1;
            while (right < left){
                if(arr[right] != arr[left]){
                    return Boolean.FALSE;
                }else {
                    right++;
                    left--;
                }
            }
            return Boolean.TRUE;


        }


}
