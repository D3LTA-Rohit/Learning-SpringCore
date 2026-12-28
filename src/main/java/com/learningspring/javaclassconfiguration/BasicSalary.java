package com.learningspring.javaclassconfiguration;

public class BasicSalary implements Salary {

    @Override
    public String showSalary() {
        return "300000 per annum";
    }
}
