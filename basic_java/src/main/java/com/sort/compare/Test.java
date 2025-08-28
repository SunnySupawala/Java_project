package com.sort.compare;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Test {

    //count the occurrences of each char. India -> i:2, n:1, d:1, a:1

    public static void main(String[] args) {
        String str = "India";
        int length = str.length();
        Map<Character, Integer> mapOfCount = new HashMap<>();
        for(int i = 0 ; i < str.length() ; i++){
            if (mapOfCount.containsKey(str.charAt(i))){
                mapOfCount.put(str.charAt(i), mapOfCount.get(i)+1);
            }else{
                mapOfCount.put(str.charAt(i), 1);
            }
        }
        System.out.println(mapOfCount);


        String a = "hello";
        String b = "he"+"llo";
        System.out.println("a==b" + a==b);

        String c = "he";
        String d = c+"llo";
        System.out.println(c==d);







    }

}
