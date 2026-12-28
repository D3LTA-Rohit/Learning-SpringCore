package com.learningspring.autowire;

public class Person {

    private Address address;
    
    public Person(){

    }

    public Person(Address address) {
        this.address = address;
        System.out.println("Address set through Constructor");
    }

    public void setAddress(Address address) {
        this.address = address;
        System.out.println("Address set through Setter");
    }

    @Override
    public String toString() {
        return "Person{" + "address=" + address + '}';
    }

}
