package com.akindu.vehicle.model;

public abstract class Vehicle {
    protected String plate;
    protected String make;
    protected String model;
    protected int year;

    public Vehicle(String plate, String make, String model, int year) {
        this.plate = plate;
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public abstract String getType();

    public String displayInfo() {
        return getType() + " | " + plate + " | " + make + " " + model + " (" + year + ")";
    }
}
