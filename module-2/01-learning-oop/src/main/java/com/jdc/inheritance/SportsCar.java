package com.jdc.inheritance;

// SportsCar IS A Car
public class SportsCar extends Car {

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
