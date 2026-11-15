package com.jdc.abstraction;

import com.jdc.abstraction.canine.Dog;
import com.jdc.abstraction.feline.Cat;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class InterfaceTest {

    @Test
    public void test_interface_objects() {
        use(new Dog("Aung Net"));
        use(new Cat("Kitty"));
        use(new Pet() {
            @Override
            public void shakeHand() {
                System.out.println("Shake Hand with Pet");
            }
        });

        use(() -> System.out.println("Shake Hand By Lambda"));
    }

    void use(Pet pet) {
        List<String> list = new ArrayList<>();
        list.forEach(value -> System.out.println("value"));
    }
}
