package com.multithreading.concurrency;

import java.util.concurrent.*;

public class CallableFutureDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Callable<Integer> task =()->{
            System.out.println("Calculating total...");
            Thread.sleep(1000);
            return 10000;
        };
        Future<Integer> future = executorService.submit(task);

        System.out.println("Main thread continues.. ");
        Integer result = future.get();
        System.out.println("Total amount: " + result);
        executorService.shutdown();
    }
}
