package com.hashmap;

import com.java8.advance.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Objects;

@AllArgsConstructor
@Data
public class EmployeeHashmap {

    int id;
    String name;
    Double salary;

    @Override
    public int hashCode(){
        return Objects.hash(id, name, salary);
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeHashmap emp = (EmployeeHashmap) o;
        return id == emp.getId() && Objects.equals(name, emp.getName());
    }
}
