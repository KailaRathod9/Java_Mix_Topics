package com.multithreading.concurrency;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {

    public static void main(String[] args) {

        CompletableFuture<String> customerFuture =
                CompletableFuture.supplyAsync(() -> {

                    sleep(1000);

                    return "Customer details fetched";
                });

        CompletableFuture<String> inventoryFuture =
                CompletableFuture.supplyAsync(() -> {

                    sleep(1500);

                    return "Inventory checked";
                });

        CompletableFuture<String> deliveryFuture =
                CompletableFuture.supplyAsync(() -> {

                    sleep(800);

                    return "Delivery charges calculated";
                });

        CompletableFuture<Void> allTasks =
                CompletableFuture.allOf(
                        customerFuture,
                        inventoryFuture,
                        deliveryFuture
                );

        allTasks.thenRun(() -> {

            System.out.println(customerFuture.join());

            System.out.println(inventoryFuture.join());

            System.out.println(deliveryFuture.join());

            System.out.println("Order processing completed");

        }).join();
    }

    private static void sleep(long milliseconds) {

        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}