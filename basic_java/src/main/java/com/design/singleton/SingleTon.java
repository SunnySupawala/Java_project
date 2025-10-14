package com.design.singleton;

public class SingleTon {

    private static SingleTon singleTon = null;

    private SingleTon(){
        if(singleTon == null){
            throw new RuntimeException(" please use singleton getInstance method");
        }

    }

    public static SingleTon getInstance(){
        if(singleTon == null ){
            singleTon = new SingleTon();
        }
        return singleTon;
    }
}
