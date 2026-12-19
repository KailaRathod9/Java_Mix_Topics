package com.java.oops.Inheritance;

/*
* Inheritance is nothing but acquiring properties and methods of another class
* we use 'extends' keyword here
* Ex: Manager extends Employee
* */
public class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public void displayEmployeeDetails(){
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }
}
