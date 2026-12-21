package com.multithreading.concurrency;

public class RunnableDemo {
    public static void main(String[] args) {
        Runnable task = ()->{
            System.out.println("Executing task: " + Thread.currentThread().getName());
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
    }
}
