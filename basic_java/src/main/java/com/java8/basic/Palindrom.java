package com.java8.basic;

import java.util.stream.Collectors;

public class Palindrom {

    static String input = "A man, a plan, a canal, Panama";
    static String input1 = "Madam";

    public static void main(String[] args) {

        String normalized = input.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .map(Character::toLowerCase)
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println("normalized string :: "+ normalized );

        Boolean isPalindrom = new StringBuilder(normalized).reverse().toString().equals(normalized);

        System.out.println("String is Palidrom "+ isPalindrom);

    }
}
