package com.exceptionhandling;
import java.util.Scanner;

public class TryCatchDemo {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);
        try{
            System.out.println("Enter amount to transfer");
            int amount = Integer.parseInt(input.nextLine());
            System.out.println("Transfer amount to " + amount);
            int result = 10000/amount;
        }catch(NumberFormatException e){
           System.out.println("Error: Please enter a valid input");
        }catch (ArithmeticException e){
            System.out.println("Error: Amount can't be zero");
        }finally {
            System.out.println("Transaction processing completed.");
        }
    }
}
