package com.learningspring.lifecycle;

public class Pizza {
    private Integer price;
    
    public Pizza(int price){
        System.out.println("Inside Constructor Pizza");
        this.price=price;
    }

    @Override
    public String toString() {
        return "Pizza{" + "price=" + price + '}';
    }
    
    public void hello(){
        System.out.println("Inside init method Pizza");
    }
    
    public void bye(){
        System.out.println("Inside destroy method Pizza");
    }
}
