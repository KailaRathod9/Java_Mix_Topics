package com.exceptionhandling;

import java.util.Scanner;

public class CustomExInsufficientBalance extends RuntimeException {
    public CustomExInsufficientBalance(String message){
        super(message);
    }
}
 class CustomException{
  public static void main(String args[]) throws Exception{
   double balance = 5000;
   double withdrawAmount = 7000;

   try {
       if(withdrawAmount > balance){
           throw new CustomExInsufficientBalance("Withdraw amount exceeds balance");
       }
       balance = balance - withdrawAmount;
       System.out.println("Balance is "+balance);
       System.out.println("Withdraw amount is "+withdrawAmount);
   }catch(CustomExInsufficientBalance e){
       System.out.println("Exception:" +e.getMessage());
   } finally {
       System.out.println("Transaction Completed, Final Balance is "+balance);
   }
  }
}
