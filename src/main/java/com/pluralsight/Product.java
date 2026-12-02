package com.pluralsight;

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

    public abstract double getPrice();
}
