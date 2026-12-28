package com.learningspring;

class Car implements Vehicle {

    private DiscountService discountService;
    private String brandName;
    private Double mrp;
    
    public Car(){}

    //Constructor Injection
    public Car(DiscountService discountService) {
        this.discountService = discountService;
    }

    //Setter Injection
    public void setDiscountService(DiscountService discountService) {
        this.discountService = discountService;
    }
    
    //Setter Injection
    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    //Setter Injection
    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }
    
    @Override
    public String getModelNumber() {
        return "Honda City";
    }

    @Override
    public void startEngine() {
        System.out.println("Car Engine Started!!");
    }

    @Override
    public void showDiscount() {
        discountService.getDiscount();
    }
    
    public void showBrandName(){
        System.out.println(brandName);
    }
    
    @Override
    public void showMrp() {
        System.out.println(mrp);
    }
}
