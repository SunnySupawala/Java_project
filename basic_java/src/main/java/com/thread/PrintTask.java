package com.thread;

public class PrintTask implements Runnable{

    int n ;
    int threadId ;
    private static final Object lock = new Object();
    private static int turn = 1;
    private static int counter = 1;

    PrintTask(int threadId, int n){
        this.threadId = threadId;
        this.n = n;
    }

    @Override
    public void run() {
        while (true){
            synchronized (lock){
                System.out.println("Before turn "+ turn + "|| threadId " + threadId);
                while (turn != threadId){
                    System.out.println("After lock turn "+ turn + "|| threadId" + threadId);
                    try {
                        lock.wait();
                    }catch (InterruptedException ex){
                        System.out.println("Interrupt");
                        Thread.currentThread().interrupt();
                    }
                }

                if (counter > n) {   // exit condition
                    lock.notifyAll();
                    break;
                }

                System.out.println("T" + threadId + "turn "+ turn+ " -> " + counter);
                System.out.println("T" + threadId + " -> " + counter++);

                // switch turn: 1→2→3→1...
                turn = (turn % 3) + 1;

                lock.notifyAll();
            }
        }

    }
}
