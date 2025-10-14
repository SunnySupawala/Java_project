package com.completablefuture;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Example5 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> slow = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
                return "Slow Response";
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        CompletableFuture<String> fast = CompletableFuture.supplyAsync(() -> "Fast response");

        CompletableFuture<Object> result = CompletableFuture.anyOf(slow, fast);

        System.out.println(result.get());
    }
}
