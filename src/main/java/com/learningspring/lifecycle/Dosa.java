package com.learningspring.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Dosa implements InitializingBean, DisposableBean {

    private Integer price;

    public Dosa(int price) {
        System.out.println("Inside Constructor Dosa");
        this.price = price;
    } 

    @Override
    public String toString() {
        return "Dosa{" + "price=" + price + '}';
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        //this is our init method
        System.out.println("Inside init method Dosa");
    }

    @Override
    public void destroy() throws Exception {
        //this is our destroy method
        System.out.println("Inside destroy method Dosa");
    }

}
