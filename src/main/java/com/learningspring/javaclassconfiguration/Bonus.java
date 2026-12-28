
package com.learningspring.javaclassconfiguration;

import org.springframework.stereotype.Component;

@Component
public class Bonus implements Salary {

    @Override
    public String showSalary() {
        return "20000";
    }
    
}
