package com.basic;

public class MainBasic {

    static int x = 10;

    public static void main(String[] args) {
        //SuperClass subClass = new SubClass();
        //subClass.x = 30;
        //subClass.m1();

        MainBasic mb = new MainBasic();
        mb.x = 20;
        System.out.println(x);
        System.out.println(mb.x);
    }

}
