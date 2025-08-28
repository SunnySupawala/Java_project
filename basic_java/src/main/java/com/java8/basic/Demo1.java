package com.java8.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo1 {

    public static void main(String[] args) {
        List<Integer> l1 = List.of(10,3,2,4,5,6,7,8,9,1);

        List<Integer> result = l1.stream().filter(s -> s%2==0).collect(Collectors.toList());
        System.out.println(result);
        int rs = l1.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
        System.out.println(rs);
        //System.out.println(rs.get(1));



    }
}
