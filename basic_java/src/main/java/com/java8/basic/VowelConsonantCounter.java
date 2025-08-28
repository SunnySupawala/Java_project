package com.java8.basic;

import java.util.function.Predicate;
import java.util.stream.Collectors;

public class VowelConsonantCounter {


    public static void main(String[] args) {
        String str = "Hello world";

        Predicate<Character> isVowel = c -> "aeiou".indexOf(c) != -1;

        Long vowelCount = str.chars().mapToObj(c -> (char) c)
                .filter(isVowel)
                .count();

        Long isNotvowelCount = str.chars().mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .filter(isVowel.negate())
                .count();

        System.out.println("Vowel => " + vowelCount + " Conosonant ==> " + isNotvowelCount);


    }
}
