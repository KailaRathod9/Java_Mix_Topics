package com.java.oops.Abstraction;

public class SBIATM extends ATM{

    @Override
    void withdraw(double amount) {
        System.out.println("Withdrawing: " +amount);
    }
}
