package com.thread.semaphore;

import java.util.concurrent.Semaphore;

public class FooBar {

    Semaphore fooLock = new Semaphore(1);
    Semaphore barLock = new Semaphore(0);
    int n ;
    FooBar(int n){
        this.n = n;
    }

    public void foo(Runnable print) throws InterruptedException {

        for (int i = 0; i < n; i++) {
            fooLock.acquire();
            print.run();
            barLock.release();
        }
    }

    public void bar(Runnable print) throws InterruptedException {

        for (int i = 0; i < n; i++) {
            barLock.acquire();
            print.run();
            fooLock.release();
        }
    }
}
