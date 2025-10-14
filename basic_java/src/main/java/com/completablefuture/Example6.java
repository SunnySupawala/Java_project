package com.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Example6 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> cf = CompletableFuture.supplyAsync(() ->{
            if(true) throw new RuntimeException("hhjvdchsv");
            return "Success";
        });

        CompletableFuture<String> cf1 =  cf.exceptionally(ex -> "Recovered "+ ex.getMessage());
        System.out.println(cf1.get());
    }
}
