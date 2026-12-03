package com.pluralsight;

public class GarlicKnots extends Product {

    public GarlicKnots(int quantity) {
        super(quantity);
    }

    @Override
    public double getPrice() {
        return 1.50 * getQuantity();
    }

    @Override
    public String getReceiptText() {
        // Format the price first so the $ stays attached to the number
        String price = String.format("$%.2f", getPrice());   // "$1.50"

        // Left-align the description in 35 spaces and right-align the price in 8,
        // so every price on the receipt lines up in the same column
        // e.g. (Garlic Knots x1                     $1.50)

        return String.format("%-35s %8s\n",
                "Garlic Knots x" + getQuantity(), price);
    }
}
