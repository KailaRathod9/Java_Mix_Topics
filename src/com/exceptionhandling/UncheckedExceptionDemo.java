package com.exceptionhandling;

/*
* Unchecked exceptions occur at runtime.

The compiler does not force you to handle them using try-catch or declare them using throws.

Examples:
- ArithmeticException
- NullPointerException
- ArrayIndexOutOfBoundsException
- NumberFormatException
- IllegalArgumentException
* */
public class UncheckedExceptionDemo {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        try {

            int result = a / b;

            System.out.println(result);

        } catch (ArithmeticException e) {

            System.out.println(
                    "Exception: " + e.getMessage()
            );
        }
    }
}
