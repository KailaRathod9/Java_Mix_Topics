package com.java.oops.Encapsulation;

/*
* Wrapping data and methods into one class and controlling access to data
* Ex: Bank account balance
* */
public class BankAccount {
    private  double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("deposited " + amount);
        } else{
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("withdrawn " + amount);
        } else {
            System.out.println("Insufficient amount or invalid amount");
        }
    }
}
