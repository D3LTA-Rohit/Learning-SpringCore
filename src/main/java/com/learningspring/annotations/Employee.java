package com.learningspring.annotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Employee {

    private static final String name;
    /*  @Autowired is used for Dependency Injection, Spring will Scan the 
        list of beans marked by @Component and search the implemented class of 
        the required-type interface 
    */
    @Autowired
    @Qualifier("basicSalary")
    private Salary salary;

    @Value("${age:24}")
    private int age;
    private String eMail;

    @Value("#{systemProperties ['os.name']}")
    private String osName;

    public Employee(@Value("${eMail:default@example.com}") String eMail) {
        this.eMail = eMail;
    }

    static {
        name = "Rohit";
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

    public void displayMail() {
        System.out.println("Email: " + eMail);
    }

    public void displayOsName() {
        System.out.println("OsName: " + osName);;
    }

}
