package com.multithreading.concurrency;

public class VirtualThreadBatchDemo {
    public static void main(String[] args) {
        try(var executor = java.util.concurrent.Executors.newCachedThreadPool()){
            for(int i=0;i<10000;i++){
                int taskId = i;
                executor.submit(()->{
                   System.out.println("Task " + taskId
                           + " executed by "
                           + Thread.currentThread());
                });
            }
        }
        System.out.println("All tasks completed");
    }
}
