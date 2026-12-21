package com.multithreading.concurrency;

import java.util.concurrent.Semaphore;

public class SemaPhoreDemo {
    public static void main(String[] args) throws InterruptedException {
        Semaphore semaphore = new Semaphore(3);

        for (int i = 0; i < 6; i++) {
            int userId = i;
            new Thread(()->{
                try {
                    semaphore.acquire();
                    System.out.println("User" +userId+"accessing resource");
                    Thread.sleep(1000);
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                }
                finally {
                    semaphore.release();
                }
            }).start();
        }
    }
}
