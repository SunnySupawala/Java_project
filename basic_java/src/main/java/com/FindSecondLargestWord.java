package com;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class FindSecondLargestWord {

    public static void main(String[] args) {
        System.out.println(secondLargestWord("I am a good developer"));
    }

    private static String secondLargestWord(String str) {
           String[] strings =  str.split(" ");
           String largestWord = "";
           String secondLargestWord = "";

           for(String word : strings){
               if(word.length() > largestWord.length() ){
                   secondLargestWord = largestWord;
                   largestWord = word;
               } else if (word.length() > secondLargestWord.length() && !word.equalsIgnoreCase(largestWord)) {
                   secondLargestWord =word;
               }
           }
           return secondLargestWord;

    }
    private static String secondLargestWordJava8(String str) {

        Optional<String> first = Arrays.stream(str.split("//s+"))
                .distinct()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .skip(1)
                .findFirst();

        return first.isPresent() ? first.get() : null;


    }


}
