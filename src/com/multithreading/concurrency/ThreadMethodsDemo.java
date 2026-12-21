package com.multithreading.concurrency;

public class ThreadMethodsDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(()->{
           try{
               for(int i=0;i<3;i++){
                   System.out.println("Worker "+i+" started");
                   Thread.sleep(1000);
               }
           } catch(InterruptedException e){
               Thread.currentThread().interrupt();
            }
        });
        worker.start();
        worker.join();
        System.out.println("Main thread completed");
       worker.yield();
       worker.notify();
       worker.notifyAll();

        System.out.println("Main thread completed");


    }
}
