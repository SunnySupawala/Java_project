package com.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() ->{
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Hello From CompletableFuture";
        });
        completableFuture.thenApply(msg -> msg + "Processed")
                .thenAccept(System.out::println);

        Thread.sleep(6000);
        System.out.println(completableFuture.get());;
    }




}
