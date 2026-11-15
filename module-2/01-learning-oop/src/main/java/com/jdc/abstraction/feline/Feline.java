package com.jdc.abstraction.feline;

import com.jdc.abstraction.Animal;

public abstract class Feline extends Animal {

    public Feline(String name, String type) {
        super(name, type);
    }

    @Override
    public void eat() {
        System.out.println("Feline is eating");
    }
}
