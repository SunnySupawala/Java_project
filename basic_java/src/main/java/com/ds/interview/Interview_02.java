package com.ds.interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Interview_02 {

    public static void main(String[] args) {

        List<String> lstStr = Arrays.asList("a", "bb", "ccc", "dd", "e", "yyy");

        Map<Integer, List<String>> mapOfresult = lstStr.stream().collect(Collectors.groupingBy(String::length,
                Collectors.mapping( String::toLowerCase,  Collectors.toList())));
        System.out.println(mapOfresult);

        lstStr.stream().collect(Collectors.groupingBy(String::length, Collectors.mapping(String::toLowerCase, Collectors.toList())));
    }
}
