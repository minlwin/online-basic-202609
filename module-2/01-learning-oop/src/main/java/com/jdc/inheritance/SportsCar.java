package com.jdc.inheritance;

// SportsCar IS A Car
public class SportsCar extends Car {

    {
        System.out.println("Instance Block of Sport Car");
    }

    static {
        System.out.println("Static Block of Sport Car");
    }

    public SportsCar(String model, double power) {
        System.out.println("Constructor of Sport Car");
        super(model, power);
    }

    public SportsCar(String model) {
        super(model, 8.0);
    }

    public SportsCar() {
        super("GTR", 10.0);
    }

    public void startTurbo() {
        System.out.println("Turbo ON");
    }

    @Override
    public void drive() {
        System.out.println("Driving Start");
        startTurbo();
    }

    @Override
    public SportsCar clone() {
        return new SportsCar();
    }
}
