package com.jdc.abstraction.feline;

import com.jdc.abstraction.Pet;

public class Cat extends Feline implements Pet {

    public Cat(String name) {
        super(name, "Cat");
    }

    @Override
    public void shakeHand() {
        System.out.println("Shake Hand with Cat");
    }
}
