package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class Utils {

    private static final DateTimeFormatter FILE_NAME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    //Can't create objects
    private Utils() {
    }

    public static void saveReceipt(Order order) {
        String fileName = "receipts/" + order.getOrderDateTime().format(FILE_NAME_FORMATTER) + ".txt";

        try {
            FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(order.getReceiptText());
            bufferedWriter.close();
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
        }
    }
}

