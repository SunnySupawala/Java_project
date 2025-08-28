package com;

import java.util.ArrayList;
import java.util.List;

public class ListTEst {
    public static void main(String[] args) {
        List<String> ids = new ArrayList<>();
        ids.add("0");
        ids.add("1");
        ids.add("2");
        ids.add("3");
        ids.add("4");
        ids.add("5");
        ids.add("6");
        ids.add("7");
        ids.add("8");
        ids.add("9");
        ids.add("10");
        ids.add("11");
        ids.add("12");
        ids.add("12");
        ids.add("12");
        ids.add("12");

        List<String> strings = ids.subList(0, 5);
        System.out.println(ids.size());
        System.out.println(strings);
        System.out.println(strings.size());

        List<String> stringss = ids.subList(6, 10);
        System.out.println(ids.size());
        System.out.println(stringss);
        System.out.println(stringss.size());
    }


}
