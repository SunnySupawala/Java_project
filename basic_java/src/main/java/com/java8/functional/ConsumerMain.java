package com.java8.functional;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerMain {
    static ConsumerFunction consumerFunction = (x, y, z) ->
    {
        int sum = x + y + z;
        System.out.println(sum);
    };

    static Consumer<List<Integer>> csm = (list) -> {
        int sum = list.stream().mapToInt(s -> s).sum();
        System.out.println(sum);
    };

    public static void main(String[] args) {
        List<Integer> lstInt = Arrays.asList(10,20,30);
        csm.accept(lstInt);
    }
}
