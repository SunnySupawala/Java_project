package com;

import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

public class DateTest {

    public static void main(String[] args) {
        //List<Integer> listOfInteger =Arrays.asList(1, 2, 5 , 6 ,10, 11);
        //List<String> filtered = listOfInteger.stream().map(s -> String.valueOf(s)).filter( s -> s.startsWith("1")).collect(Collectors.toList());
        //filtered.forEach( s -> System.out.println(s));

        //String1 mad = dam
        String s1 = "mad";
        String s2 = "ddaammmmm";
        char[] a1 = s1.toCharArray();
        char[] a2 = s2.toCharArray();
        int lenght1 = s1.length();
        int lenght2 = s2.length();
       /* if(lenght1 != lenght2){
            System.out.println("It is not anagram");
            return;
        }*/
       int count = 0;
        for(int i = 0 ; i < lenght1 ; i++){
            for (int j = 0; j < lenght2; j++){
                if(a1[i] == a2[j]){
                    count++;
                }
            }
        }

        if(count == lenght1){
            System.out.println("It is anagram");
        }else {
            System.out.println("It is not anagram");
        }



    }
}
