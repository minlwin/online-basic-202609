package com.jdc.inheritance;

public class Car extends Vehicle {
    private String model;
    public double power;

    {
        System.out.println("Instance Block of Car");
    }

    static {
        System.out.println("Static Block of Car");
    }


    public Car(String model, double power) {
        System.out.println("Constructor of Car");
        this.model = model;
        this.power = power;
    }

    public void showInfo() {
        System.out.println("Model : " + model);
        System.out.println("Power : " + power);
    }

    public void park() {
        System.out.println("Car is parking");
    }

    protected void drive() {
        System.out.println("Car is Driving");
    }

    @Override
    public Car clone() {
        return new Car(this.model, this.power);
    }
}
