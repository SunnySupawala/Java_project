package com.ds.interview;


public class query {
    public static void main(String[] args) {

        D test = new Test();
        test.m1();

    }
}

interface A {
    public void m1();
}

class C {
    public void m1(){
        System.out.println("print class C");
    }
}

class D implements A{

    @Override
    public void m1() {
        System.out.println("implements A in D");
    }
}

class Test extends D implements A {
    public void m1() {
        System.out.println("implements A in C");
    }
}