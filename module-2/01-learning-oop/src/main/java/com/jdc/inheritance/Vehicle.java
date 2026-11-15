package com.jdc.inheritance;

public class Vehicle {

    {
        System.out.println("Instance Block of Vehicle");
    }

    static {
        System.out.println("Static Block of Vehicle");
    }

    public Vehicle() {
        System.out.println("Constructor of Vehicle");
    }

    public Vehicle clone() {
        return new Vehicle();
    }
}
