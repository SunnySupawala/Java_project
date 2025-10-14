package com.optional;

import com.java8.advance.Employee;

import java.util.Optional;

public class CustomOptional {
    public static void main(String[] args) {
        Employee emp = new Employee(1, "Sunny", 45, 78000.00);
        String name = "";
        Optional<String> name1 = Optional.of(emp.getName());
        Optional<String> nameOptional = Optional.of(name);
        System.out.println(nameOptional.get());
        Optional<String> emp1 = Optional.ofNullable(emp.getName());
                //.orElse("Unknown");

        //nameOptional.isEmpty()
    }

}
