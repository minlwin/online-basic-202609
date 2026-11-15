package com.jdc.abstraction.canine;

public class Wolf extends Canine{

    public Wolf(String name) {
        super(name, "Wolf");
    }

    @Override
    public void eat() {
        System.out.println("Wolf is eating");
    }
}
