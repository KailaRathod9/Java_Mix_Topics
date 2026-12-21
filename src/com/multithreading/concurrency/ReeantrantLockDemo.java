package com.multithreading.concurrency;

import java.util.concurrent.locks.ReentrantLock;

public class ReeantrantLockDemo {
    private static final ReentrantLock lock =
            new ReentrantLock();
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Thread 1 acquired lock");
            } finally {
                lock.unlock();
            }
        });
        Thread t2 =new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Thread 2 acquired lock");
            } finally {
                lock.unlock();
            }
        });
        t1.start();
        t2.start();
    }
}
