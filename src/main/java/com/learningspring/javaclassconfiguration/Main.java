
package com.learningspring.javaclassconfiguration;

import com.mycompany.temp.NewClass;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
        Employee employee = context.getBean("employee",Employee.class);
        employee.displayName();
        employee.displaySalary();
        employee.displayAge();
        Employee employee2 = context.getBean("employee",Employee.class);
        System.out.println("employee==employee2: " + (employee==employee2));        
        NewClass temp=context.getBean("newClass",NewClass.class);
        System.out.println(temp);
    }
}
