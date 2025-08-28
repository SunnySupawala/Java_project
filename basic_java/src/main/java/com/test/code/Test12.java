package com.test.code;

public class Test12 {

    public static void main(String[] args) {
        String input = "sunnpypawasupawala";
        String input2 = "pawa";

        char[] chr = input.toCharArray();
        char[] find = input2.toCharArray();

        int result = -1; // Default -1 means not found
        for (int i = 0; i <= chr.length - find.length; i++) {
            int j;
            for (j = 0; j < find.length; j++) {
                if (chr[i + j] != find[j]) {
                    break;
                }
            }
            if (j == find.length) {
                result = i;
                break;
            }
        }


        System.out.println(result);

    }
}
