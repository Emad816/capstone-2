package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order order;

    public void start() {
        homeScreen();
    }

    private void homeScreen() {
        boolean exit = false;
        while (!exit) {
            System.out.print("""
                    ============================================
                          🍕  PIZZA-licious  🍕
                          Custom Pizza • Since 2026
                    ============================================
                    
                       [1]  Start a New Order
                       [0]  Exit
                    
                    ============================================
                    Enter your choice:\s""");

            String answer = scanner.nextLine().trim();
            switch (answer) {
                case "1" -> startNewOrder();
                case "0" -> {
                    System.out.println("Goodbye!");
                    exit = true;
                }
                default -> System.out.println("\nInvalid choice, try again.");
            }
        }
    }

    private void startNewOrder() {
        System.out.print("\nEnter name for the order: ");
        String name = scanner.nextLine();
        this.order = new Order(name);
        orderScreen();
    }

    private void orderScreen() {
        boolean exit = false;
        while (!exit) {
            order.getReceiptText();
            System.out.print("""
                    
                    1) Add Pizza
                    2) Add Drink
                    3) Add Garlic Knots
                    4) Checkout
                    0) Cancel Order
                    Enter your choice:\s""");
            String answer = scanner.nextLine().trim();
            switch (answer) {
                case "1" -> addPizza();
                case "2" -> addDrink();
                case "3" -> addGarlicKnots();
                case "4" -> checkout():
                case "0" -> {
                    order = null;
                    System.out.println("Order Cancelled.");
                    exit = true;
                }
            }
        }
    }

    private void addPizza() {
        System.out.print("""
                    
                    ============================================
                                  Build Your Pizza
                    ============================================
                    """);
        String crust = chooseCrust();
        String size = chooseSize();
        ArrayList<String> toppings = chooseToppings();
        boolean stuffed = chooseStuffedCrust()

    }

    private String chooseCrust() {
        while (true) {
            System.out.print("""
                    Select your crust:
                    [1] Thin
                    [2] Regular
                    [3] Thick
                    [4] Cauliflower
                    Enter your choice:\s""");
            String answer = scanner.nextLine().trim();
            switch (answer) {
                case "1" -> { return "Thin"; }
                case "2" -> { return "Regular"; }
                case "3" -> { return "Thick"; }
                case "4" -> { return "Cauliflower"; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                }
            }
        }
    }

    private String chooseSize() {
        while (true) {
            System.out.print("""
                    Select your size:
                    [1] Personal 8"  - $8.50
                    [2] Medium 12"   - $12.00
                    [3] Large 16"    - $16.50
                    Enter your choice:\s""");
            String answer = scanner.nextLine().trim();
            switch (answer) {
                case "1" -> { return "Personal 8\""; }
                case "2" -> { return "Medium 12\""; }
                case "3" -> { return "Large 16\""; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                }
            }
        }
    }
}
