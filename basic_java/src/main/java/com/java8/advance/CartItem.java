package com.java8.advance;

class CartItem {
    private String name;
    private Double price; // can be null
    private Integer rating;

    public CartItem(String name, Double price, Integer rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    public String getName() { return name; }
    public Double getPrice() { return price; }
    public Integer getRating() { return rating; }

    @Override
    public String toString() {
        return name + " | Price=" + price + " | Rating=" + rating;
    }
}
