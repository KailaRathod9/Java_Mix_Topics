package com.exceptionhandling;

public class FinallyDemo {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println("Result is " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception handled");
            return;
        } finally {
            System.out.println("Finally Demo has been executed");
        }
        System.out.println("After try-catch-finally");
    }
}
