package com.java.oops.Abstraction;

public class AbstractionDemoMain {
    public static void main(String[] args) {
        ATM atm = new SBIATM();
        atm.withdraw(5000);
        atm.checkBalance(250000);
    }
}
