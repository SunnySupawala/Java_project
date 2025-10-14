package com.java8.functional;

import com.java8.advance.Department;
import com.java8.advance.Employee;

import java.util.Arrays;
import java.util.List;

public class CustomFunctionalInterface {

    static EmployeeFunctional empFunction = (dept -> {
        dept.setLstEmployee(Arrays.asList(new Employee(1, "IT", 54, 90000.00)));
        return dept.getLstEmployee();
    });

    public static void main(String[] args) {
        Department dept = new Department("Sunny", null);
        List<Employee> employeeList = empFunction.add(dept);
        System.out.println(employeeList);

    }
}
