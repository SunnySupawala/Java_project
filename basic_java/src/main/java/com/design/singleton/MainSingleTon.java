package com.design.singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class MainSingleTon {

    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        SingleTon singleTon1 = SingleTon.getInstance();
        Constructor<SingleTon> constructor = SingleTon.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        SingleTon singleTon2 = constructor.newInstance();

        System.out.println(singleTon1 == singleTon2);
    }
}
