package com.completablefuture;

import java.util.concurrent.CompletableFuture;

public class Example2 {

    public static void main(String[] args) throws InterruptedException {
        CompletableFuture.supplyAsync(() ->"This is expmple2 ")
                .thenApply(msg -> msg + " Processed")
                .thenApply(msg -> msg +" processed2")
                .thenAccept(System.out::println);

        Thread.sleep(500); // let async task finish
    }
}
