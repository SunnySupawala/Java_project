package com;

import java.util.*;
import java.util.stream.Collectors;

public class MapDEmo{

    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Aj");
        map.put(2, "MG");
        map.put(3, "Ay");
        map.put(4, "Bh");

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.stream().collect(Collectors.toMap(s -> s, s -> map.get(s)));
        int target = 2;
        //Collectors.toMap(s-> s.getKey(), s-> s.getValue()
        //map.entrySet().stream().filter(s -> s.getValue().startsWith("A")).map( s-> s.getValue()).collect(Comparator.reverseOrder())
        //list.st
        String str = "I am a good programmer";








    }

}
