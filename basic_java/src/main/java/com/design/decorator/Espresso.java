package com.design.decorator;

public class Espresso extends Baverages{

    Espresso(){
        description = "Espresso coffee";
    }


    @Override
    public Double getCost() {
        return 200.00;
    }
}
