package com.immutable;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
public final class EmployeeImmutable {

    private final int id ;
    private final String name;
    private final Map<Integer, String> map;

    EmployeeImmutable(int id, String name, Map<Integer, String> testMap){
        System.out.println("Performing Deep Copy for Object initialization");
        this.id = id;
        this.name = name;

        map = testMap.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));


    }

    @Override
    public String toString() {
        return "EmployeeImmutable{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", map=" + map +
                '}';
    }
}
