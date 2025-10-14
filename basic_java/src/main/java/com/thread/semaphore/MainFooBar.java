package com.thread.semaphore;

public class MainFooBar {
    public static void main(String[] args) {

        FooBar fooBar = new FooBar(5);
        Runnable r1 = () -> System.out.print("foo");
        Runnable r2 = () -> System.out.println("bar");

        Thread t1 = new Thread( () ->{
            try {
                fooBar.foo(r1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread t2 = new Thread( () ->{
            try {
                fooBar.bar(r2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();

    }
}
