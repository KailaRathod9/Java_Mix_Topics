package com.exceptionhandling;

public class ThrowDemo {
    static void withdraw(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Withdrawl amount must be greater than zero"
            );
        }
        System.out.println("Withdrawl amount is " + amount);
    }
    public static void main(String[] args) {
        withdraw(5000);
        // Try changing this to withdraw(-500)
        // withdraw(-500);
    }
}
