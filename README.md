# Capstone 2: PIZZA-licious POS

A console point-of-sale app for PIZZA-licious, a custom pizza shop. Customers build an order with pizzas, drinks, and garlic knots, review the full order and total, and get a receipt saved to a file.

## Features

- **Home screen**: start a new order or exit; the app keeps running until you exit
- **Order screen**: shows the current order (most recent item last), then add a pizza, drink, or garlic knots, check out, or cancel
- **Build a pizza step by step**:
   - Crust: thin, regular, thick, or cauliflower
   - Size: Personal 8", Medium 12", or Large 16"
   - Meats and cheeses (premium, extra charge for extras)
   - Other toppings (included, extras are free)
   - Sauces and sides
   - Stuffed crust
   - Quantity
- **Drinks**: size, flavor, and quantity
- **Garlic knots**: quantity
- **Checkout**: shows every item with its toppings and prices, plus the order total, then Confirm or Cancel
- **Order rule**: an order can't be checked out empty, so an order with 0 pizzas must have a drink or garlic knots
- **Receipt files**: confirming saves the receipt to the `receipts` folder, one file per order, named by date and time (e.g. `receipts/20261204-043438.txt`)

## Pricing

| Item | Personal 8" | Medium 12" | Large 16" |
|---|---|---|---|
| Base pizza | $8.50 | $12.00 | $16.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra cheese | $0.30 | $0.60 | $0.90 |
| Other toppings, sauces, sides | Included | Included | Included |

Drinks: Small $2.00, Medium $2.50, Large $3.00. Garlic knots: $1.50.

## Class Diagram

![Class Diagram](docs/Pizza-Store-POS-diagram.png)

## OOP Design

I built the app from the smallest pieces up, so each class has one job and Order just combines them.

- **Encapsulation:** Each class keeps its data private and handles it itself. Pizza manages its own toppings, sauces, and sides.
- **Inheritance:** Pizza, Drink, and GarlicKnots all extend the abstract `Product` class, which holds the shared `quantity`.
- **Polymorphism:** Order stores every item as a `Product`. To get the total and build the receipt, it calls `getPrice()` and `getReceiptText()` on each one, and every product answers in its own way. There are no type checks.
- **Abstraction:** The `Receiptable` interface and the abstract `Product` class define what every item can do without saying how.
- **Single responsibility:** Topping prices toppings, Pizza builds a pizza, Order holds the items and the total, Utils saves the receipt file, and UserInterface handles the screens.
- **Easy to extend:** Adding a new product only means writing a new class. Order doesn't change.

## Interesting Code

The piece I'm most proud of is how `Order` calculates its total in `Order.java`:

```java
public double getTotalPrice() {
    double totalPrice = 0;
    for (Product product : items) {
        totalPrice += product.getPrice();
    }
    return totalPrice;
}
```

`Order` keeps one list of `Product`, which holds pizzas, drinks, and garlic knots together. This loop calls `getPrice()` on each item, and each product answers in its own way:

- a **Pizza** adds its base price to the price of each topping for its size
- a **Drink** uses its size
- **Garlic Knots** are a flat price

The same method call gives different behavior depending on the object. That's **polymorphism**. `Order` never checks whether an item is a pizza or a drink.

The receipt works the same way. `Order` prints the header and the total, and in between it just asks every product for its own receipt text:

```java
for (Product product : items) {
    orderReceipt.append(product.getReceiptText()).append("\n");
}
```

Because of this, adding a new product, like a salad, only means writing a `Salad` class that extends `Product`. `Order` wouldn't change at all.

## How to Run

### Option 1: IntelliJ IDEA
1. Clone the repo, or click **Code → Download ZIP** on GitHub and unzip it.
2. Open the folder in IntelliJ IDEA.
3. Run the `main` method in `Main.java`.

### Option 2: Terminal
Requires Java 17 and Maven.

1. Download the project (clone it or use **Code → Download ZIP** and unzip it).
2. Open a terminal in the project folder.
3. Build it:
   ```
   mvn clean compile
   ```
4. Run it:
   ```
   java -cp target/classes com.pluralsight.Main
   ```

Receipts are saved to the `receipts` folder in the project root.

## Project Structure

```
capstone-2/
├── docs/                  class diagram and screenshots
├── receipts/              saved receipt files
└── src/main/java/com/pluralsight/
    ├── Main.java          starts the app
    ├── UserInterface.java all the screens and menus
    ├── Order.java         holds the items, total, and full receipt
    ├── Product.java       abstract parent for everything you can buy
    ├── Receiptable.java   interface for anything that prints on a receipt
    ├── Pizza.java
    ├── Topping.java
    ├── Drink.java
    ├── GarlicKnots.java
    └── Utils.java         saves the receipt file
```

## What I Learned

- **Designing before coding.** Starting with a class diagram and building the smallest classes first made the bigger ones simple. By the time I got to Order, its total was a four-line loop.
- **Polymorphism in practice.** One list of `Product` handles pizzas, drinks, and garlic knots without checking which is which.
- **Static vs. objects.** In Capstone 1 everything was static in one class. Here only `main` is static, and the app runs as objects.
- **Keeping logic separate from the screens.** None of the pricing or receipt classes know about the console, so the screens could be replaced without changing them.
- **Git workflow.** One feature branch per part of the app, small commits, and pull requests that close project board tickets.

## Next Steps

- Use enums for pizza sizes and toppings to shorten the code, so each topping's name, type, and price live in one place

## Author

Emad Alhanoun
- GitHub: https://github.com/Emad816
- LinkedIn: https://www.linkedin.com/in/emadalhanoun/