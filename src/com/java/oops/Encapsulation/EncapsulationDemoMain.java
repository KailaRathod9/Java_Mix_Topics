package com.java.oops.Encapsulation;

public class EncapsulationDemoMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(50000);

        account.deposit(10000);
        account.withdraw(15000);

        System.out.println("Available balance: " +account.getBalance());

    }

}

/*Interview explanation: We use private variables and public methods to control access to the data. This is encapsulation.*/

/*
* Wrapping data and methods into one class and controlling access to data.

Example: Bank account balance.
* */