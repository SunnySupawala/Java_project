package com;

import org.apache.commons.lang.StringUtils;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class PredicateTest {

    Consumer<List<Integer>> consume = (list) -> {
        int sum = list.stream().mapToInt(s -> s).sum();
        System.out.println(sum);
    };

    public static void main(String[] args) {

        Predicate<String> isUserPreference = s ->  s.equals("N");
        Predicate<String> isNotNull = s -> StringUtils.isNotEmpty(s);
        String value = "N";
        String valueY = "Y";
        String valueNull = null;
        isNotNull.and(isUserPreference).test(valueNull);
        System.out.println("isNot null "+ isNotNull.test(valueNull));

        System.out.println(isNotNull.and(isUserPreference).test(value));




    }
}
