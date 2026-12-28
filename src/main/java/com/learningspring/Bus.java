package com.learningspring;

class Bus implements Vehicle {

    private DiscountService discountService;
    private String brandName;
    private Double mrp;

    public Bus() {
    }

    //Constructor Injection
    public Bus(DiscountService discountService) {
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
        return "Bus Model";
    }

    @Override
    public void startEngine() {
        System.out.println("Bus Engine Start!!");
    }
    
    @Override
    public void showDiscount() {
        System.out.println(discountService.getDiscount());
    }

    @Override
    public void showBrandName() {
        System.out.println(brandName);
    }

    @Override
    public void showMrp() {
        System.out.println(mrp);
    }

}
