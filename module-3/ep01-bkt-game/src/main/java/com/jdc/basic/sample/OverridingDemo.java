package com.jdc.basic.sample;

import java.io.IOException;

public class OverridingDemo {

    static void main() {
        demo(new Parent());
        demo(new Child());
    }

    static void demo(Parent parent) {
        parent.method1();
        try {
            parent.method2();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

class Parent {

    // Unchecked Exception
    public void method1() throws IllegalArgumentException {

    }

    // Checked Exception
    public void method2() throws IOException {

    }

    // Doesn't throw any exception
    public void method3() {

    }
}

class Child extends  Parent {

    @Override
    public void method1()  {
        super.method1();
    }

    @Override
    public void method2() throws IOException {
        super.method2();
    }

    @Override
    public void method3() {
        super.method3();
    }
}