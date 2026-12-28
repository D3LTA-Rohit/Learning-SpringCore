package com.learningspring.javaclassconfiguration;

import org.springframework.beans.factory.annotation.Value;

public class Employee {

    private static final String name;

    private Salary salary;
    
    @Value("${age}")
    private int age;
    static {
        name = "Rohit";
    }
    
    public Employee(Salary salary){
        this.salary=salary;
    }
    public void displayName() {
        System.out.println("Employee Name: " + name);
    }

    public void displaySalary() {
        System.out.println("Salary: " + salary.showSalary());
    }
    
    public void displayAge() {
        System.out.println("Age: " + age);
    }
}
