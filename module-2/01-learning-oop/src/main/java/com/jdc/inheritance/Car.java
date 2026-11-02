package com.jdc.inheritance;

public class Car extends Vehicle{
    private String model;
    public double power;

    public void park() {
        System.out.println("Car is parking");
    }

    protected void drive() {
        System.out.println("Car is Driving");
    }

    @Override
    public Car clone() {
        return new Car();
    }
}
