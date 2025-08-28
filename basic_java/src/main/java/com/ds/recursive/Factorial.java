package com.ds.recursive;

public class Factorial {

    public Integer factorial(Integer number){
        if (number <= 1 ){
            return 1;
        }else{
            return number * factorial(number -1);
        }

    }
}
