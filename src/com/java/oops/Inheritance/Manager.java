package com.java.oops.Inheritance;

public class Manager extends Employee{
    private String department;

    public Manager(String name,double salary,String department){
        super(name,salary);
        this.department=department;
    }
    public void displayManagerDetails(){
        displayEmployeeDetails();
        System.out.println("Department: "+department);
    }
}
