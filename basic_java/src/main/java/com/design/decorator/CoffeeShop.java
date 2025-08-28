package com.design.decorator;

public class CoffeeShop {

    public static void main(String[] args) {

        Baverages espresso = new Espresso();
        espresso = new Milk(espresso);
        espresso = new Mocha(espresso);
        System.out.println("Order :: " +espresso.getDescription());
        System.out.println("Cost" + espresso.getCost());





    }
}
