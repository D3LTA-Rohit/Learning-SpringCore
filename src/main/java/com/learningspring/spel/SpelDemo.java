package com.learningspring.spel;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SpelDemo {

    @Value("#{12+10}")
    private int x;

    @Value("#{names}")
    private List<String> names;

    @Value("#{new java.lang.String('Earth')}")
    private String planet;

    @Value("#{T(java.lang.Math).sqrt(25)}")
    private double y;

    @Value("#{T(java.lang.Math).PI}")
    private double pi;

    @Value("#{8>3}")
    private boolean isTrue;

    @Override
    public String toString() {
        return "SpelDemo{" 
                + "x=" + x 
                + ", names=" + names 
                + ", planet=" + planet 
                + ", y=" + y 
                + ", pi=" + pi 
                + ", isTrue=" + isTrue 
                + '}';
    }
}
