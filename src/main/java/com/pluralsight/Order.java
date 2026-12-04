package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order implements Receiptable{

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private String customerName;
    private ArrayList<Product> items;
    private LocalDateTime orderDateTime = LocalDateTime.now();
    private String orderStatus = "Open";


    public Order(String customerName) {
        this.customerName = customerName;
        this.items = new ArrayList<>();
    }

    public ArrayList<Product> getItems() {
        return items;
    }


    public LocalDateTime getOrderDateTime() {
        return orderDateTime;
    }

    public void addItem(Product product){
        this.items.add(product);
    }

    public double getTotalPrice() {
        double totalPrice = 0;
        for (Product product : items) {
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }

    // Stamps the time once the order is placed, not when it's started
    public void completeOrder(){
        orderDateTime = LocalDateTime.now();
        orderStatus = "Complete";
    }

    @Override
    public String getReceiptText() {

        String formatted = getOrderDateTime().format(FORMATTER);

        // Format the price first so the $ stays attached to the number
        String totalPriceText = String.format("$%.2f", getTotalPrice());   // "$28.25"

        StringBuilder orderReceipt = new StringBuilder();
        orderReceipt.append("============================================\n");
        orderReceipt.append("                PIZZA-licious               \n");
        orderReceipt.append("============================================\n");
        orderReceipt.append("Order Date: " + formatted + "\n");
        orderReceipt.append("Customer:   " + customerName + "\n");
        orderReceipt.append("--------------------------------------------\n\n");
        for (Product product : items) {
            orderReceipt.append(product.getReceiptText()).append("\n");
        }
        orderReceipt.append("--------------------------------------------\n");
        orderReceipt.append(String.format("%-35s %8s\n", "TOTAL",totalPriceText));
        orderReceipt.append("============================================\n");

        // Don't print these lines in running screen
        if (orderStatus.equals("Complete")) {
            orderReceipt.append("          Thank you for your order!         \n");
            orderReceipt.append("============================================\n");
        }

        return orderReceipt.toString();
    }
}
