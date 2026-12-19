package com.java.oops.Polymorphism;

public class UpiPayment extends Payment{
    @Override
    public void pay(double amount) {
        System.out.println("UPI payment: " + amount);
    }
}
