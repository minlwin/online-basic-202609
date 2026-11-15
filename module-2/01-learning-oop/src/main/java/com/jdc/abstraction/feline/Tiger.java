package com.jdc.abstraction.feline;

public class Tiger extends Feline{

    public Tiger(String name) {
        super(name, "Tiger");
    }

    @Override
    public void eat() {
        System.out.println("Tiger is eating");
    }
}
