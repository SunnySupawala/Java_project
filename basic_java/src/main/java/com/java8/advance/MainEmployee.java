package com.java8.advance;

import com.immutable.EmployeeImmutable;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class MainEmployee {

    public static void main(String[] args) {

        //getListOfEmployeName();
        //getEmployeeListWhoseSameDept();
        getDepartmentWithItHighestEmployeeSal();



    }

    private static void getDepartmentWithItHighestEmployeeSal() {
        List<Department> lstDepartment = Arrays.asList(
                new Department("IT",
                        Arrays.asList(
                                new Employee(101, "Sunny", 28, 92000, "IT"),
                                new Employee(101, "Harsh", 28, 45000, "CS"),
                                new Employee(101, "Sam", 28, 32000, "IT"),
                                new Employee(101, "Bhavika", 28, 85000, "HR"),
                                new Employee(101, "John", 28, 78000, "IT")

                        )
                        ),
                new Department("CS",
                        Arrays.asList(
                                new Employee(101, "Sunny", 28, 92000, "IT"),
                                new Employee(101, "Harsh", 28, 45000, "CS"),
                                new Employee(101, "Sam", 28, 32000, "IT"),
                                new Employee(101, "Bhavika", 28, 85000, "HR"),
                                new Employee(101, "John", 28, 78000, "IT")

                        )
                )

        );

        Map<String, Employee> mapOfEmployee = lstDepartment.stream().collect(Collectors.toMap(Department::getName, MainEmployee::getHighestSalaryEmploye));
        System.out.println(mapOfEmployee);

    }

    private static Employee getHighestSalaryEmploye(Department dept){
        return dept.getLstEmployee().stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);
    }


    private static void getEmployeeListWhoseSameDept() {
        List<Employee> listOfEmp = Arrays.asList(
                new Employee(101, "Sunny", 28, 92000, "IT"),
                new Employee(101, "Harsh", 28, 45000, "CS"),
                new Employee(101, "Sam", 28, 32000, "IT"),
                new Employee(101, "Bhavika", 28, 85000, "HR"),
                new Employee(101, "John", 28, 78000, "IT")

        );

        Map<String,List<Employee>> lstEmployee = listOfEmp.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(lstEmployee);


    }

    private static void getListOfEmployeName() {
        Map<Integer, Employee> mapOfInt = new HashMap<>();
        mapOfInt.put(101, new Employee(101, "John", 28, 45000));
        mapOfInt.put(102, new Employee(102, "Alice", 32, 60000));
        mapOfInt.put(103, new Employee(103, "Bob", 30, 52000));
        mapOfInt.put(104, new Employee(104, "David", 26, 48000));

        List<String> lstEmployeeName = mapOfInt.values().stream().filter(s -> s.getSalary() > 50000).map(Employee::getName).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(lstEmployeeName);

        List<String> lstEmployeeName1 = mapOfInt.entrySet().stream()
                .map( s-> s.getValue())
                .filter(s -> s.getSalary() > 50000)
                .map(s -> s.getName())
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(lstEmployeeName1);

        Double avgAge = mapOfInt.values().stream().mapToInt(Employee::getAge).average().orElse(0.0);
        Double avgAge1 = mapOfInt.entrySet().stream().mapToInt(s -> s.getValue().getAge()).average().orElse(0.0);

        System.out.println(avgAge1);

    }
}
