package com.pluralsight;

// A single topping on a pizza. Not a Product, because toppings can't be ordered alone.
public class Topping {
    private String name;
    private String type;
    private boolean extra;

    public Topping(String name, String type, boolean extra) {
        this.name = name;
        this.type = type;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    // Calculate Meat and Cheese toppings, anything else (free/regular)
    public double getPrice(String pizzaSize) {
        double price = 0;
        double extraPrice = 0;

        if (type.equals("Meats")) {
            if (pizzaSize.equals("personal 8\"")) {
                price = 1.00;
                extraPrice = 0.50;
            } else if (pizzaSize.equals("medium 12\"")) {
                price = 2.00;
                extraPrice = 1.00;
            } else if (pizzaSize.equals("large 16\"")) {
                price = 3.00;
                extraPrice = 1.50;
            }
        }

        if (type.equals("Cheese")) {
            if (pizzaSize.equals("personal 8\"")) {
                price = 0.75;
                extraPrice = 0.30;
            } else if (pizzaSize.equals("medium 12\"")) {
                price = 1.50;
                extraPrice = 0.60;
            } else if (pizzaSize.equals("large 16\"")) {
                price = 2.25;
                extraPrice = 0.90;
            }
        }

        // "Extra" is charged on top of the base topping price
        if(extra){
            price = price + extraPrice;
        }
        return price;
    }

    public String getReceiptText(String pizzaSize) {

        // Format the price first so the $ stays attached to the number
        String price = String.format("$%.2f", getPrice(pizzaSize));   // "$2.25"

        // Left-align the description in 35 spaces and right-align the price in 8,
        // so every price on the receipt lines up in the same column
        // e.g.   Pepperoni (extra)                 $4.50
        String text = String.format("  %-33s %8s", name, price);
        if (extra) {
            text = String.format("  %-33s %8s", name + " (extra)", price);
        }
        return text;
    }
}
