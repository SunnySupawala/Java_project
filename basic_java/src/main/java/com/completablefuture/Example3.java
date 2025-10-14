package com.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;

public class Example3 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> "Hello ");
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> "World ");

        CompletableFuture<String> completableFuture1 = future1.thenCombine(future2, (f1, f2) -> f1 + " setting "+ f2);
        System.out.println(completableFuture1.get());

    }
}
