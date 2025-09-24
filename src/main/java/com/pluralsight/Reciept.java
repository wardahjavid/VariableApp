package com.pluralsight;

public class Reciept {
    public static void main(String[] args) {
        String itemName = "watermelons";
        double itemPrice = 10.75;
        int itemQuantity = 6;
        double total = itemPrice * itemQuantity;
        System.out.println("You bought " + itemQuantity + " " + itemName + " for" + " $" + total + ".");
    }
}
