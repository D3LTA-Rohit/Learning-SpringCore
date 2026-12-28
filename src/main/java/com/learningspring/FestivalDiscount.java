package com.learningspring;

class FestivalDiscount implements DiscountService {

    private static final String DISCOUNT = "20% off";

    @Override
    public String getDiscount() {
        return DISCOUNT;
    }

}
