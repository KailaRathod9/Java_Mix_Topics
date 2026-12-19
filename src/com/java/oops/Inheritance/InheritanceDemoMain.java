package com.java.oops.Inheritance;

public class InheritanceDemoMain {
    public static void main(String[] args) {
        Manager manager = new Manager(
                "Kaila", 100000,"AI"
        );
        Employee employee = new Employee(
                "Cherry",50000
        );
        manager.displayManagerDetails();
        manager.displayEmployeeDetails();
        employee.displayEmployeeDetails();
       // employee.displayManagerDetails();
    }
}
/*
* Interview explanation: Manager inherits Employee properties and methods using extends. The super() keyword invokes the parent constructor.
* */