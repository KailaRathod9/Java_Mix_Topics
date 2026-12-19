package com.java.oops.Abstraction;

public abstract class ATM {
    abstract void withdraw(double amount);

    public void checkBalance(double balance){
        System.out.println("Available balance: " + balance);
    }
}
