//package com.multithreading.concurrency;
//
//import java.util.concurrent.CompletableFuture;
//import java.util.concurrent.ExecutionException;
//
//public class CompletableFutureExcepHandling {CompletableFuture<Integer> future =
//        CompletableFuture.supplyAsync(() -> {
//
//            if (true) {
//                throw new RuntimeException("Payment service failed");
//            }
//
//            return 1000;
//        });
//
//future.exceptionally(ex -> {
//
//        System.out.println("Error: " + ex.getMessage());
//
//        return 0;
//
//    }).thenAccept(System.out::println).join();
//}
