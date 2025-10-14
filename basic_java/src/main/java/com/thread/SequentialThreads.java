package com.thread;

public class SequentialThreads {
    public static void main(String[] args) {
        int n = 15;
        Thread t1 = new Thread(new PrintTask(1, n));
        Thread t2 = new Thread(new PrintTask(2,n));
        Thread t3 = new Thread(new PrintTask(3,n));
        t1.start();
        t2.start();
        t3.start();
    }
}
