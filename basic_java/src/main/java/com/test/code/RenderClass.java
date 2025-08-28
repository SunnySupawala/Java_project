package com.test.code;

public class RenderClass {

    public static void main(String[] args) {
        SuperClass.setX(10);
        ChildClass.setX(10);

        SuperClass sp = new ChildClass();
        sp.setX(10);

    }
}
