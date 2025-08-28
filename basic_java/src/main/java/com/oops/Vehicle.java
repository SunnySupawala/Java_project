package com.oops;

public sealed  abstract class Vehicle permits Car, Bike, Truck {


        abstract VehicleType getType();


}

