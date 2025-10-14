package com.java8.advance;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Department {

    String name;
    List<Employee> lstEmployee;

}
