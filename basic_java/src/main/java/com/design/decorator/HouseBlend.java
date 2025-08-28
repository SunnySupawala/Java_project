package com.design.decorator;

public class HouseBlend extends Baverages{


    HouseBlend(){
        description = "House Blend";
    }


    @Override
    public Double getCost() {
        return 510.00;
    }
}
