package com.pluralsight;

import java.util.ArrayList;

public class Pizza extends Product{
    private String crust;
    private String size;
    private ArrayList<Topping> toppings;
    private ArrayList<String> sauces;
    private boolean stuffed;
    private ArrayList<String> sides;

    public Pizza(int quantity, String crust, String size, boolean stuffed) {
        super(quantity);
        this.crust = crust;
        this.size = size;
        this.stuffed = stuffed;
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
        this.toppings = new ArrayList<>();
    }

    public String getCrust() {
        return crust;
    }

    public String getSize() {
        return size;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public ArrayList<String> getSauces() {
        return sauces;
    }

    public boolean isStuffed() {
        return stuffed;
    }

    public ArrayList<String> getSides() {
        return sides;
    }

    public void addTopping(Topping topping){
        this.toppings.add(topping);
    }

    public void addSauce(String sauce){
        this.sauces.add(sauce);
    }

    public void addSide(String side) {
        this.sides.add(side);
    }

    public double getBasePrice() {
        double basePrice = 0.00;
        switch (size) {
            case "personal 8\"" -> basePrice = 8.50;
            case "medium 12\"" -> basePrice = 12.00;
            case "large 16\"" -> basePrice = 16.50;
        }
        return basePrice;
    }

    @Override
    public double getPrice() {
        double price = getBasePrice();
        for (Topping topping : toppings) {
            price += topping.getPrice(size);
        }
        return price * getQuantity();
    }

    @Override
    public String getReceiptText() {

        StringBuilder receipt = new StringBuilder();

        // Header line for pizza
        // e.g. Pizza - Large 16" - Thin crust
        String headerLine = "Pizza - " + size + " - " + crust;

        // e.g. Pizza - Large 16" - Thin crust (Stuffed)
        if (stuffed) {
            headerLine = "Pizza - " + size + " - " + crust + " (Stuffed)";
        }

        receipt.append(headerLine).append("\n");

        // Body-toppings
        StringBuilder toppingText = new StringBuilder();

        for (Topping topping : toppings) {
            toppingText.append(topping.getReceiptText(size)).append("\n");
        }

        receipt.append(toppingText);

        // Body-Sauces
        if (!sauces.isEmpty()) {
            StringBuilder saucesText = new StringBuilder();
            saucesText.append("  Sauce: \n");
            for (String sauce : sauces) {
                saucesText.append("   ").append(sauce).append("\n");
            }

            receipt.append(saucesText);
        }

        // Body-sides
        if (!sides.isEmpty()) {
            StringBuilder sidesText = new StringBuilder();
            sidesText.append("  Sides: \n");
            for (String side : sides) {
                sidesText.append("   ").append(side).append("\n");
            }

            receipt.append(sidesText);
        }

        // Base-price
        String basePrice = String.format("$%.2f", getBasePrice());   // "$16.50"
        String basePriceText = String.format("%-35s %8s\n", "Base price", basePrice);
        receipt.append(basePriceText);

        // Pizza-Total
        String totalPrice = String.format("$%.2f", getPrice());   // "$26.50"
        String totalPriceText = String.format("%-35s %8s\n", "Pizza Total", totalPrice);
        receipt.append(totalPriceText);

        return receipt.toString();
    }
}
