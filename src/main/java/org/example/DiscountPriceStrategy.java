package org.example;

public class DiscountPriceStrategy implements Strategy {
    private int discount;
    public DiscountPriceStrategy(int discount) {
        this.discount = discount;
    }
    @Override
    public double getPrice(double price) {
        return (1 - discount/100.0) * price;
    }
}
