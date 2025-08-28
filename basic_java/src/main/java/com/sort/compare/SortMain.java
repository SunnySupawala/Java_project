package com.sort.compare;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortMain {

    public static void main(String[] args) {
        List<Employee> listOfEmployee = new ArrayList<>();
        listOfEmployee.add(new Employee(1, "John"));
        listOfEmployee.add(new Employee(2, "Babe"));
        listOfEmployee.add((new Employee(3, "Sachin")));

        listOfEmployee.forEach(s -> System.out.println(s.getName()));
        System.out.println("After sorting with comparable");
        Collections.sort(listOfEmployee);
        listOfEmployee.forEach(s -> System.out.println(s.getName()));
        System.out.println("After sorting with comparator");
        Collections.sort(listOfEmployee, new NameCompare());
        listOfEmployee.forEach(s -> System.out.println(s.getName()));
    }
}
