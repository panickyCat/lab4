package org.example;

public class FixedPriceStrategy implements Strategy {

    @Override
    public double getPrice(double price) {
        return price;
    }
}
