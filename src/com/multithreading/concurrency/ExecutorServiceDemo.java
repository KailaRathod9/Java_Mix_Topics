package com.multithreading.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (int i = 0; i < 10; i++) {
            int orderId=i;
            executor.submit(()-> {
                System.out.println("Processing order "+orderId+"by" + Thread.currentThread().getName());
            });
        }
        executor.shutdown();
    }
}
/*
* Here:
- Three worker threads are created.
- Ten tasks are submitted.
- Tasks are executed using available worker threads.
- shutdown() stops accepting new tasks while allowing submitted tasks to finish.
*Executor	Usage
newFixedThreadPool()	Fixed number of platform threads
newSingleThreadExecutor()	One worker thread
newCachedThreadPool()	Dynamically grows and reuses threads
newScheduledThreadPool()	Delayed and periodic tasks
newWorkStealingPool()	Work-stealing execution
* */
