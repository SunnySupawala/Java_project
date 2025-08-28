package com.design.decorator;

public class Milk extends CondimentDecorator {

    Baverages baverages;

    Milk(Baverages baverages){
        this.baverages = baverages;
    }


    @Override
    public Double getCost() {
        return baverages.getCost() + 250.00;
    }

    @Override
    public String getDescription() {
        return baverages.getDescription() + "Milk";
    }
}
