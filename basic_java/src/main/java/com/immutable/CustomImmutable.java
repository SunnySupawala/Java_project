package com.immutable;
import java.util.HashMap;
import java.util.Map;

public class CustomImmutable {

    public static void main(String[] args) {

        Map<Integer, String> mapOfInteger = new HashMap<>();
        int idOfSunny = 1;
        String nameOfSunny = "Sunny";
        int idOfBhavika = 1;
        String nameOfBhavika = "Sunny";
        mapOfInteger.put(idOfSunny,nameOfSunny);
        mapOfInteger.put(2,"Bhavika");
        EmployeeImmutable employee = new EmployeeImmutable(idOfSunny, nameOfSunny, mapOfInteger);
        idOfSunny = 2;
        System.out.println("Before changing value");
        mapOfInteger.put(3,"New");
        System.out.println(employee);

    }


}
