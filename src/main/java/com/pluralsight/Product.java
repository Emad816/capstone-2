package com.pluralsight;

// Base class for everything a customer can add to an order (Pizza, Drink, GarlicKnots).
public abstract class Product implements Receiptable {

    private int quantity;

    public Product(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Each product calculates its own price differently, so subclasses must define it.
    // This lets Order total any product without knowing what type it is.
    public abstract double getPrice();
}
