package com.hashmap;

import java.util.HashMap;

public class HashMapMain {

    public static void main(String[] args) {
        HashMap<EmployeeHashmap, String> map = new HashMap<>();
        map.put(new EmployeeHashmap(1, "Bhavika", 678907.66), "Test1");
        map.put(new EmployeeHashmap(1, "Bhavika", 678907.66), "Test1");
        map.put(new EmployeeHashmap(1, "Bhavika", 678907.66), "Test1");
        map.put(new EmployeeHashmap(1, "Bhavika", 678907.66), "Test1");
        map.put(new EmployeeHashmap(1, "Bhavika", 678907.66), "Test1");
        map.put(new EmployeeHashmap(1, "Bhavika", 678907.66), "Test1");
        map.put(new EmployeeHashmap(1, "Bhavika", 678907.66), "Test1");

        System.out.println(map);
    }
}
