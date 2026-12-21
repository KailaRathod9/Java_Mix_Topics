package com.exceptionhandling;

import java.io.FileReader;
import java.io.IOException;

public class ThrowsDemo {
    static void readFile() throws IOException {
        FileReader reader = new FileReader("employee.txt");
        reader.close();
    }
    public static void main(String[] args) {
        try {
            readFile();
        } catch(IOException e) {
            System.out.println("File operation failed");
        }
    }
}
