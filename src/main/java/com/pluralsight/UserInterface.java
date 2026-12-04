package com.pluralsight;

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
                       [0]  Close Register
                    
                    ============================================
                    Select:\s""");

            String answer = scanner.nextLine().trim();
            switch (answer) {
                case "1" -> startNewOrder();
                case "0" -> {
                    System.out.println("Register closed. Goodbye!");
                    exit = true;
                }
                default -> System.out.println("\nInvalid choice, try again.");
            }
        }
    }

    private void startNewOrder() {
        System.out.print("Enter name for the order: ");
        String name = scanner.nextLine();
        this.order = new Order(name);
    }
}
