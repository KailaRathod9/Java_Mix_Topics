package com.java.oops.Polymorphism;

public class PolymorphismDemoMain {
    public static void main(String[] args) {
        Payment payment;

        payment = new UpiPayment();
        payment.pay(2500);

        payment = new CreditCardPayment();
        payment.pay(3000);

        payment = new NetBankingPayment();
        payment.pay(4000);

    }
}
