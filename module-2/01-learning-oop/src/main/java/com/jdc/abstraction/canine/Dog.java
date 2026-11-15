package com.jdc.abstraction.canine;

import com.jdc.abstraction.Pet;

public class Dog extends Canine implements Pet {

    public Dog(String name) {
        super(name, "Dog");
    }

    public void bark() {
        System.out.println("Dog is barking");
    }

    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }

    @Override
    public void shakeHand() {
        System.out.println("Shake Hand with dog");
    }
}
