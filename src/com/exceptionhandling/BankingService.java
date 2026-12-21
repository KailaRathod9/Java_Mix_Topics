package com.exceptionhandling;

public class BankingService {
    private double balance = 20000;

    public void withdraw(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Withdrawl amount must be positive");
        }
        if(amount > balance){
            throw new IllegalArgumentException("Insufficient balance. Available balance: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawl amount " + amount);
        System.out.println("Remaining Balance " + balance);
    }
    public static void main(String[] args) {
        BankingService bankingService = new BankingService();

        try {
            bankingService.withdraw(50000);
        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Banking application is running.");
    }
}
