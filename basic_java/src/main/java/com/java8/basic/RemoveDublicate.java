package com.java8.basic;

import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RemoveDublicate {

    public static void main(String[] args) throws FileNotFoundException {
        /*String str = "balloon";
        String result = str.chars().mapToObj(c -> (char) c).distinct()
                .map(String::valueOf)
                .collect(Collectors.joining());*/

        //System.out.println(result);

        String a = "welcome";

        /*String b = new String("welcome");

        Map map = new HashMap();
        map.put(a, "1");
        map.put(b, "2");
        System.out.println(("Map size:" + map.size()));*/
        convertTxtToConsole(new File("C:\\Users\\inb195sunsup\\Documents\\demo.txt"));



    }

    public static void convertTxtToConsole(File file) throws FileNotFoundException {

        List<String> l1 = new ArrayList<>();
        Map<Double, String> mapOfData = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] columns = line.split("\\t|,"); // Adjust delimiter as needed
                for (String col : columns) {
                    if(col.contains(".")){
                        mapOfData.put(Double.valueOf(col), line);
                    }
                    //System.out.print(col + "\t");
                }
                System.out.println();
            }
            System.out.println(mapOfData);

            mapOfData.entrySet().stream().sorted((e1, e2) -> e2.getKey().compareTo(e1.getKey()))
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }


}
