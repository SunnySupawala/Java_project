package com.completablefuture;

import java.util.concurrent.CompletableFuture;

public class Example4 {
    public static void main(String[] args) {

        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> "API 1 result");
        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> "API 2 result");
        CompletableFuture<String> f3 = CompletableFuture.supplyAsync(() -> "API 3 result");

        CompletableFuture<Void> completableFuture = CompletableFuture.allOf(f1,f2,f3);
        completableFuture.thenRun(
                () ->{
                    try{
                        System.out.println(f1.get());
                        System.out.println(f2.get());
                        System.out.println(f3.get());
                    }catch (Exception ex){}
                }
        );
    }
}
