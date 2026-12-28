package com.learningspring;

import com.learningspring.annotations.Employee;
import com.learningspring.autowire.Person;
import com.learningspring.lifecycle.Burger;
import com.learningspring.lifecycle.Dosa;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import com.learningspring.lifecycle.Pizza;
import com.learningspring.spel.SpelDemo;
import com.learningspring.standalonecollection.Fiona;
import org.springframework.context.ApplicationContext;

public class Main {

    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml", "collectionConfig.xml");
        Vehicle vehicle = context.getBean("car", Vehicle.class);
        vehicle.startEngine();
        String modelNumber = vehicle.getModelNumber();
        System.out.println(modelNumber);
        vehicle.showDiscount();
        vehicle.showBrandName();
        vehicle.showMrp();
        Vehicle vehicle2 = context.getBean("car", Vehicle.class);
        System.out.println("vehicle == vehicle2: " + (vehicle == vehicle2));

        System.out.println("\n");

        Students students = (Students) context.getBean("students");
        System.out.println(students);

        System.out.println("\n");
        //Annotations

        Employee employee = context.getBean("employee", Employee.class);
        employee.displayName();
        employee.displaySalary();
        employee.displayAge();
        employee.displayMail();
        employee.displayOsName();

        Employee employee2 = context.getBean("employee", Employee.class);
        System.out.println("employee == employee2: " + (employee == employee2));

        System.out.println("\n");
        //life-cycle

        AbstractApplicationContext lifeCycleContext = new ClassPathXmlApplicationContext("lifeCycleConfig.xml");
        Pizza pizza = lifeCycleContext.getBean("pizza", Pizza.class);
        System.out.println(pizza);

        //registering shutdown hook
        lifeCycleContext.registerShutdownHook();

        Dosa dosa = lifeCycleContext.getBean("dosa", Dosa.class);
        System.out.println(dosa);
        
        Burger burger = lifeCycleContext.getBean("burger",Burger.class);
        System.out.println(burger);
        
        System.out.println("\n");
        //Autowire
        
        ApplicationContext autowireContext = new ClassPathXmlApplicationContext("autowireConfig.xml");
        Person person = autowireContext.getBean("person", Person.class );
        System.out.println(person);
        
        System.out.println("\n");
        //Standalone collection
        
        ApplicationContext standaloneContext = new ClassPathXmlApplicationContext("standaloneCollectionConfig.xml");
        Fiona fiona= standaloneContext.getBean("fiona", Fiona.class );
        System.out.println(fiona);
        
        System.out.println("\n");
        //Spring Expression Language
        
        ApplicationContext spelContext = new ClassPathXmlApplicationContext("spelConfig.xml");
        SpelDemo spelDemo = spelContext.getBean("spelDemo",SpelDemo.class);
        System.out.println(spelDemo);
    }
}
