package com.design.decorator;

public class Mocha extends CondimentDecorator{


    Baverages baverages;

    Mocha(Baverages baverages){
        this.baverages = baverages;
    }
    @Override
    public Double getCost() {
        return baverages.getCost() + 120.00;
    }

    @Override
    public String getDescription() {
        return baverages.getDescription() + "Mocha ";
    }
}
