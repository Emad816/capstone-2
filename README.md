# Capstone 2

A console point-of-sale app for a custom pizza shop. Customers build an order with pizzas, drinks, and garlic knots, review the total, and get a receipt file saved.

## Features (in progress)

- Home screen with New Order and Exit
- Order screen to add pizzas, drinks, and garlic knots, check out, or cancel
- Custom pizzas: size, crust, toppings (with extras), sauces, sides, and stuffed crust
- Price calculated from size and toppings
- Order summary with the total before confirming
- Receipt saved to a file named by date and time (for example 20261201-210500.txt)

## Class Diagram

![Class Diagram](docs/Pizza-Store-POS-diagram.png)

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
   mvn clean compile
4. Run it:
   java -cp target/classes com.pluralsight.Main

## Screenshots

Coming soon.

## Project Structure

- `src/main/java/com/pluralsight` has the source code
- `docs` has the class diagram

## What I Learned

Coming soon.

## Author

Emad Alhanoun
- GitHub: https://github.com/Emad816
- LinkedIn: https://www.linkedin.com/in/emadalhanoun/