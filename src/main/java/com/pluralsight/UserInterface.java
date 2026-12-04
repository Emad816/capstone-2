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
            System.out.println(order.getReceiptText());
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
                case "4" -> {
                    checkout();
                    if (order == null) {
                        exit = true;
                    }
                }
                case "0" -> {
                    order = null;
                    System.out.println("Order Cancelled.");
                    exit = true;
                }
                default -> {
                    System.out.println("Invalid choice, try again.");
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
        Pizza pizza = new Pizza(1, crust, size);
        chooseToppings(pizza);
        chooseSides(pizza);
        System.out.print("Stuffed crust?  [1] Yes  [0] No: ");
        pizza.setStuffed(scanner.nextLine().trim().equals("1"));
        System.out.print("Qty: ");
        pizza.setQuantity(Integer.parseInt(scanner.nextLine().trim()));
        order.addItem(pizza);
        System.out.println("Pizza added to your order!");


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

    private void chooseToppings(Pizza pizza) {
        chooseMeats(pizza);
        chooseCheeses(pizza);
        chooseOtherToppings(pizza);
        chooseSauces(pizza);
    }

    private void chooseMeats(Pizza pizza) {
        while (true) {
            System.out.print("""
                
                Meats (add as many as you like, 0 to move on):
                   [1] Pepperoni   [2] Sausage   [3] Ham
                   [4] Bacon       [5] Chicken   [6] Meatball
                   [0] Skip
                Enter your choice:\s""");
            String input = scanner.nextLine().trim();

            String name;
            switch (input) {
                case "1" -> name = "Pepperoni";
                case "2" -> name = "Sausage";
                case "3" -> name = "Ham";
                case "4" -> name = "Bacon";
                case "5" -> name = "Chicken";
                case "6" -> name = "Meatball";
                case "0" -> { return; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                    continue;
                }
            }

            boolean extra = false;
            System.out.print("Extra " + name + "?  [1] Yes  [0] No: ");
            String answer = scanner.nextLine().trim();
            if (answer.equals("1")) {
                extra = true;
            }

            pizza.addTopping(new Topping(name, "Meats", extra));
        }
    }

    private void chooseCheeses(Pizza pizza) {
        while (true) {
            System.out.print("""
                
                Cheeses (add as many as you like, 0 to move on):
                   [1] Mozzarella   [2] Parmesan   [3] Ricotta
                   [4] Goat Cheese  [5] Feta
                   [0] Skip
                Enter your choice:\s""");
            String input = scanner.nextLine().trim();

            String name;
            switch (input) {
                case "1" -> name = "Mozzarella";
                case "2" -> name = "Parmesan";
                case "3" -> name = "Ricotta";
                case "4" -> name = "Goat Cheese";
                case "5" -> name = "Feta";
                case "0" -> { return; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                    continue;
                }
            }

            boolean extra = false;
            System.out.print("Extra " + name + "?  [1] Yes  [0] No: ");
            String answer = scanner.nextLine().trim();
            if (answer.equals("1")) {
                extra = true;
            }

            pizza.addTopping(new Topping(name, "Cheese", extra));
        }
    }

    private void chooseOtherToppings(Pizza pizza) {
        while (true) {
            System.out.print("""
                
                Other toppings (add as many as you like, 0 to move on):
                   [1] Onions      [2] Mushrooms   [3] Bell Peppers
                   [4] Olives      [5] Tomatoes    [6] Spinach
                   [7] Basil       [8] Pineapple   [9] Anchovies
                   [0] Skip
                Enter your choice:\s""");
            String input = scanner.nextLine().trim();

            String name;
            switch (input) {
                case "1" -> name = "Onions";
                case "2" -> name = "Mushrooms";
                case "3" -> name = "Bell Peppers";
                case "4" -> name = "Olives";
                case "5" -> name = "Tomatoes";
                case "6" -> name = "Spinach";
                case "7" -> name = "Basil";
                case "8" -> name = "Pineapple";
                case "9" -> name = "Anchovies";
                case "0" -> { return; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                    continue;
                }
            }

            boolean extra = false;
            System.out.print("Extra " + name + "?  [1] Yes  [0] No: ");
            String answer = scanner.nextLine().trim();
            if (answer.equals("1")) {
                extra = true;
            }

            pizza.addTopping(new Topping(name, "Regular", extra));
        }
    }

    private void chooseSauces(Pizza pizza) {
        while (true) {
            System.out.print("""
                
                Sauces (add as many as you like, 0 to move on):
                   [1] Marinara   [2] Alfredo   [3] Pesto
                   [4] BBQ        [5] Buffalo   [6] Olive Oil
                   [0] Skip
                Enter your choice:\s""");
            String input = scanner.nextLine().trim();

            String name;
            switch (input) {
                case "1" -> name = "Marinara";
                case "2" -> name = "Alfredo";
                case "3" -> name = "Pesto";
                case "4" -> name = "BBQ";
                case "5" -> name = "Buffalo";
                case "6" -> name = "Olive Oil";
                case "0" -> { return; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                    continue;
                }
            }

            pizza.addSauce(name);
        }
    }

    private void chooseSides(Pizza pizza) {
        while (true) {
            System.out.print("""
                
                Sides (add as many as you like, 0 to move on):
                   [1] Red Pepper
                   [2] Parmesan
                   [0] Skip
                Enter your choice:\s""");
            String input = scanner.nextLine().trim();

            String name;
            switch (input) {
                case "1" -> name = "Red Pepper";
                case "2" -> name = "Parmesan";
                case "0" -> { return; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                    continue;
                }
            }

            pizza.addSide(name);
        }
    }

    private void addDrink() {
        System.out.print("""
            
            ============================================
                             Add a Drink
            ============================================
            """);
        String size = chooseDrinkSize();
        String flavor = chooseDrinkFlavor();
        Drink drink = new Drink(1, size, flavor);
        System.out.print("Qty: ");
        drink.setQuantity(Integer.parseInt(scanner.nextLine().trim()));
        order.addItem(drink);
        System.out.println("Drink added to your order!");
    }

    private String chooseDrinkSize() {
        while (true) {
            System.out.print("""
                Select your drink size:
                [1] Small   - $2.00
                [2] Medium  - $2.50
                [3] Large   - $3.00
                Enter your choice:\s""");
            String answer = scanner.nextLine().trim();
            switch (answer) {
                case "1" -> { return "Small"; }
                case "2" -> { return "Medium"; }
                case "3" -> { return "Large"; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                }
            }
        }
    }

    private String chooseDrinkFlavor() {
        while (true) {
            System.out.print("""
                Select your flavor:
                [1] Coke
                [2] Sprite
                [3] Fanta
                [4] Lemonade
                [5] Iced Tea
                Enter your choice:\s""");
            String answer = scanner.nextLine().trim();
            switch (answer) {
                case "1" -> { return "Coke"; }
                case "2" -> { return "Sprite"; }
                case "3" -> { return "Fanta"; }
                case "4" -> { return "Lemonade"; }
                case "5" -> { return "Iced Tea"; }
                default -> {
                    System.out.println("Invalid choice, try again.");
                }
            }
        }
    }

    private void addGarlicKnots() {
        GarlicKnots knots = new GarlicKnots(1);
        System.out.print("Qty: ");
        knots.setQuantity(Integer.parseInt(scanner.nextLine().trim()));
        order.addItem(knots);
        System.out.println("Garlic knots added to your order!");
    }

    private void checkout() {

        // Case customer pressed checkout before adding any items
        // If a customer places an order with 0 pizzas, they must purchase garlic knots or a drink.
        if (order.getItems().isEmpty()) {
            System.out.println("\nPlease add at least a pizza, drink, or garlic knots before checking out.");
            return;                               // order still exists go back to order screen
        }

        System.out.println(order.getReceiptText());

        while (true) {
            System.out.print("""
                [1] Confirm
                [0] Cancel
                Enter your choice:\s""");
            switch (scanner.nextLine().trim()) {
                case "1" -> {
                    order.completeOrder();
                    // Saves receipt to receipt folder
                    Utils.saveReceipt(order);
                    System.out.println("Order confirmed! Thank you.\n");
                    order = null;                 // order finished
                    return;
                }
                case "0" -> {
                    System.out.println("Order cancelled.\n");
                    order = null;                 // order deleted
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }
}
