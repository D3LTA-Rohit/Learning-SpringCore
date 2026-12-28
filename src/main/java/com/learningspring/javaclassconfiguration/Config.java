package com.learningspring.javaclassconfiguration;

import com.mycompany.temp.NewClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "com.mycompany.learningspring", 
            basePackageClasses = NewClass.class)
@PropertySource("employee.properties")
public class Config {

    @Bean
    @Scope("singleton")
    public Employee employee() {
        return new Employee(basicSalary());
    }

    @Bean
    public Salary basicSalary() {
        return new BasicSalary();
    }

}
