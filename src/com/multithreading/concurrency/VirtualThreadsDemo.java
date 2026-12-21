package com.multithreading.concurrency;

public class VirtualThreadsDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = Thread.ofVirtual().start(()->{
            for(int i=0;i<10;i++){
                System.out.println("Thread"+Thread.currentThread().getName()+":"+i);
            }
        });
        thread.join();
        System.out.println("Virtual thread completed");
    }
}
