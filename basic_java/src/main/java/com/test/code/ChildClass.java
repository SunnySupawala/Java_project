package com.test.code;

public class ChildClass extends SuperClass{

    public static void setX(int i){
        System.out.println("Child class");
        int sum = i + 20;
        System.out.println("sum :: "+ sum);
    }

}
