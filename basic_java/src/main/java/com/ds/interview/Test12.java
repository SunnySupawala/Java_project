package com.ds.interview;

import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


class User{

    int id ;
    String name;
    Integer age ;
}

public class Test12 {


    public static void main(String[] args) {
        Integer input = null;
        Optional<Integer> input1 = Optional.of(input);
        if(input1.isPresent()){
            System.out.println(input1.get());
        }
        User user = new User();

        //Optional.of(user).ifPresent(s -> s.age);

    }
    private int sum(int x, int y){
        return 12;
    }
}
