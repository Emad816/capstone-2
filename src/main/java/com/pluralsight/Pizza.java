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

    @Override
    public double getPrice() {
        double price = 0;

        return price;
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
        StringBuilder saucesText = new StringBuilder();
        saucesText.append("  Sauce: \n");
        for (String sauce : sauces) {
            saucesText.append("   ").append(sauce).append("\n");
        }

        receipt.append(saucesText);

        // Body-sides
        StringBuilder sidesText = new StringBuilder();
        sidesText.append("  Sides: \n");
        for (String side : sides) {
            sidesText.append("   ").append(side).append("\n");
        }

        //

        receipt.append(sidesText);
        return receipt.toString();
    }
}
