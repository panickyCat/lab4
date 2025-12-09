package org.example;

public class Tarif {
    private Destination destination;
    private double price;
    private Strategy strategy;

    public Tarif(Destination destination, double price, int discount) {
        this.destination = destination;
        this.price = price;
        this.strategy = new DiscountPriceStrategy(discount);
    }

    public Tarif(Destination destination, double price) {
        this.destination = destination;
        this.price = price;
        this.strategy = new FixedPriceStrategy();
    }

    public Destination getDestination() {
        return destination;
    }

    public double getPrice() {
        return strategy.getPrice(price);
    }

    @Override
    public String toString() {
        return "Tarif {" +
                "destination=" + destination +
                ", price=" + strategy.getPrice(price) +
                '}';
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
}
