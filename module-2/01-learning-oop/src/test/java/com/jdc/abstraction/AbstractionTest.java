package com.jdc.abstraction;

import com.jdc.abstraction.canine.Dog;
import org.junit.jupiter.api.Test;

public class AbstractionTest {

    @Test
    void test_object_creation() {
        // Anonymous Inner Class
        var bird = new Bird("Chicken") {
            @Override
            public void eat() {
                System.out.println("Bird is eating");
            }
        };
        var dog = new Dog("Aung Net");

        useAnimal(bird);
        useAnimal(dog);
    }

    void useAnimal(Animal animal) {

    }
}
