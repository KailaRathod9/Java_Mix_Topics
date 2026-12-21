package com.multithreading.concurrency;

public class VolatileDemo {
    private static  volatile boolean running = true;
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(()->{
            while(running){
                System.out.println("Worker is running");
            }
           System.out.println("Worker is stopped");
        });
        worker.start();
        Thread.sleep(1000);
        running = false;
        worker.join();
        System.out.println("Main completed");

    }
}
