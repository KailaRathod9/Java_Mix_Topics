package com.multithreading.concurrency;

class BankAccount {
    private int balance = 10000;
    public  void deposit(int amount) {
        balance += amount;
    }
    public synchronized void withdraw(int amount) {
        if (balance < amount) {
            balance -= amount;
        }
    }
    public synchronized int getBalance() {
        return balance;
    }
}
public class SynchronizationDemo {
    public static void main(String[] args) throws InterruptedException {
        BankAccount bankAccount = new BankAccount();
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                bankAccount.deposit(100);
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                bankAccount.withdraw(100);
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final balance:" +bankAccount.getBalance()); //10000

    }
}
