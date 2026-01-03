package com.akindu.vehicle.model;

public class Car extends Vehicle {
    public Car(String plate, String make, String model, int year) {
        super(plate, make, model, year);
    }

    @Override
    public String getType() {
        return "Car";
    }
}
