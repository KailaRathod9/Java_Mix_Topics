package com.multithreading.concurrency;

public class ThreadCreationDemo {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
          for(int i=1; i<=5; i++){
           System.out.println(Thread.currentThread().getName()+": " +i);
          }
        });
        thread.setName("My Thread");
//        thread.getContextClassLoader();
//        thread.getPriority();
//        thread.setDaemon(true);
//        thread.isAlive();
        thread.getName();
        thread.start();
        System.out.println("Main thread execution started");
        thread.run();
    }
}
/*
* Output order can vary because the main thread and child thread execute independently.
* Calling run() directly is an ordinary method call. It does not start a new thread.
* Creates a new thread of execution and schedules its run() method.
* */
