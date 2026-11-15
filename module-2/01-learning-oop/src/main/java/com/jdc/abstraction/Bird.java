package com.jdc.abstraction;

public abstract class Bird extends Animal{

    public Bird(String name) {
        super(name, "Bird");
    }

    public  void fly() {
        System.out.println("Flying Bird");
    }
}
