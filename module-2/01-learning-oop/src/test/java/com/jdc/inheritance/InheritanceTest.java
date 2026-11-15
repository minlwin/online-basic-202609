package com.jdc.inheritance;

import org.junit.jupiter.api.Test;

public class InheritanceTest {

    @Test
    void test_inheritance() {
        var sportsCar = new SportsCar();
        sportsCar.startTurbo();

        // SportsCar IS A Car
        test_drive(sportsCar);

        // Type Casting (Implicit Casting)
        Car otherCar = sportsCar;
        otherCar = new Car("RAV4", 2.0);

        // Instance of Pattern Matching
        if(otherCar instanceof SportsCar otherSportsCar) {
            // Type Casting (Explicit Casting)
            otherSportsCar.startTurbo();
        }
    }

    void test_drive(Car car) {
        System.out.println("Power of Car is " + car.power);
        car.drive();
        car.park();
    }

    void test_clone(Car car) {
        Car cloneCar = car.clone();
    }
}
