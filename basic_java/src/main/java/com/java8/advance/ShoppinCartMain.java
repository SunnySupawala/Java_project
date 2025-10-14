package com.java8.advance;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ShoppinCartMain {

    public static void main(String[] args) {
        List<CartItem> cart = Arrays.asList(
                new CartItem("Shoes", 2000.0, 4),
                new CartItem("Watch", null, 5),
                new CartItem("Bag", 1500.0, 5),
                new CartItem("Pen", 1500.0, 3),
                new CartItem("Laptop", 60000.0, 5),
                new CartItem("Book", null, 4)
        );

        List<CartItem> lst = cart.stream().filter(s -> s.getPrice() != null)
                .sorted(Comparator.comparing(CartItem::getPrice, Comparator.reverseOrder())
                        .thenComparing(CartItem::getRating, Comparator.reverseOrder()))
                .collect(Collectors.toList());

        System.out.println(lst);


    }
}
