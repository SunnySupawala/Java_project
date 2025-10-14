package com.java8.functional;

import com.java8.advance.Department;
import com.java8.advance.Employee;

import java.util.List;

@FunctionalInterface
public interface EmployeeFunctional {
    List<Employee> add(Department emp);
}
