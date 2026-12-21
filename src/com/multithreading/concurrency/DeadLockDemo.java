package com.multithreading.concurrency;

public class DeadLockDemo {
    public static void main(String[] args) throws InterruptedException {
        Object lockA = new Object();
        Object lockB = new Object();

        Thread t1 = new Thread(()->{
           synchronized (lockA){
               System.out.println("Thread 1 holds A");
               synchronized (lockB){
                   System.out.println("Thread 1 holds B");
               }
           }
        });
        Thread t2 = new Thread(()->{
            synchronized (lockB){
                System.out.println("Thread 2 holds B");
                synchronized (lockA){
                    System.out.println("Thread 2 holds A");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
