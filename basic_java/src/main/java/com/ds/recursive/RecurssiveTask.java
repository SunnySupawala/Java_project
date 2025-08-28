package com.ds.recursive;

public class RecurssiveTask {

    public static void main(String[] args) {
        Factorial factorial = new Factorial();
        for(int counter = 0 ; counter <= 10 ; counter++){
            System.out.printf("%d! = %d\n", counter, factorial.factorial(counter));
        }

    }
}
