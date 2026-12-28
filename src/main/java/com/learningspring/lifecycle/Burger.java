package com.learningspring.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Burger {

    private Integer price;

    public Burger(Integer price) {
        System.out.println("Inside Constructor Burger");
        this.price = price;
    }

    @Override
    public String toString() {
        return "Burger{" + "price=" + price + '}';
    }

    @PostConstruct
    public void init() {
        System.out.println("Inside init Burger");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Inside destroy Burger");
    }
}
