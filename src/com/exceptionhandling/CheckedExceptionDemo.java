package com.exceptionhandling;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
/*
* 1. Checked Exceptions
Checked exceptions are checked by the compiler at compile time.

You must either:
- Handle them using try-catch.
- Declare them using throws.
Examples:
- IOException
- SQLException
- FileNotFoundException
- ClassNotFoundException
- InterruptedException
* */

public class CheckedExceptionDemo {

    public static void main(String[] args) {

        try {
            FileReader reader =
                    new FileReader("test.txt");

            System.out.println("File opened successfully");

            reader.close();

        } catch (IOException e) {

            System.out.println(
                    "Exception: " + e.getMessage()
            );
        }
    }
}