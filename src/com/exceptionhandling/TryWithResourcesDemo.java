package com.exceptionhandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TryWithResourcesDemo {
    public static void main(String[] args) {
        try(BufferedReader reader = new BufferedReader(new FileReader("employee.txt"))){
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("File operation failed"+e.getMessage());
        }
    }
}
