package com.pluralsight;

public class Drink extends Product{
    private String size;
    private String flavor;

    public Drink(int quantity, String size, String flavor) {
        super(quantity);
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    // Price depends only on size; flavor is for the receipt.
    @Override
    public double getPrice() {
        double price = 0;

        switch (size) {
            case "Large" -> price = 3.00;
            case "Medium" -> price = 2.50;
            case "Small" -> price = 2.00;
        }
        return price * getQuantity();
    }

    @Override
    public String getReceiptText() {
        // Format the price first so the $ stays attached to the number
        String price = String.format("$%.2f", getPrice());   // "$5.00"

        // Left-align the description in 35 spaces and right-align the price in 8,
        // so every price on the receipt lines up in the same column
        // e.g. (Drink - Medium Sprite x2            $5.00)

        return String.format("%-35s %8s\n",
                "Drink - " + size + " " + flavor + " x" + getQuantity(), price);
    }
}
