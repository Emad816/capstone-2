package com.pluralsight;

// Anything that can appear on a receipt must be able to describe itself as text.
public interface Receiptable {
    String getReceiptText();
}
