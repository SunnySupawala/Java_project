package com.design.decorator;

public abstract class Baverages {

    String description = "Unknown Beverages";

    public String getDescription() {
        return description;
    }

    public abstract Double getCost();
}
