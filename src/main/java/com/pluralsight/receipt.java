package com.pluralsight;

public class receipt {
    public static void main(String[] args) {
        //create variables for item name and item price
        String itemname="GTA 6";
        double itemprice= 100.12;
        int quantity =1;
        double total = quantity + itemprice;
                System.out.println("your total for"+ quantity+ " " + itemname+" "+ "is"+" " +total );
    }

}
