package com.thread;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.*;

public class CallableExample {

    static Callable<Integer> task = () -> {
        int sum =0;
        for (int i = 0; i < 5; i++){
            sum +=i;
        }
        return sum;
    };
    static Callable<Integer> task2 = () ->{
        System.out.println( "task 2 calling");
        return 10;
    };

    public static void main(String[] args) throws Exception {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        List<Callable<Integer>> listOfCall = List.of(task, task2);
        Future<Integer> ft =  executorService.submit(task);
        List<Future<Integer>> lfi = executorService.invokeAll(listOfCall);
        lfi.forEach(s -> {
            try {
                s.get();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });


        System.out.println(ft.get()); // block until results are ready
        executorService.shutdown();

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(
                () -> {
                    int sum =0;
                    for (int i = 0; i < 5 ; i++) {
                        sum += i;
                    }
                    return sum;
                }
        );
        future.thenApply(s -> s+ 10).thenAccept(System.out::println);
        MyThread thread = new MyThread();
        thread.start();
    }
}
