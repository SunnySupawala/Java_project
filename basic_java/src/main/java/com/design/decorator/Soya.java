package com.design.decorator;

public class Soya extends CondimentDecorator{
    Baverages baverages;

    Soya(Baverages baverages){
        this.baverages = baverages;
    }


    @Override
    public Double getCost() {
        return baverages.getCost() + 20.00;
    }

    @Override
    public String getDescription() {
        return baverages.getDescription() + "Soya";
    }
}
