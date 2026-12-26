package com.jdc.basic.sample;

public class HandlingExceptionDemo {

    static void main() {
        for(var i = 1; i >= 0; i --) {
            method1(i);
        }
    }

    static void method1(int devisor) {

        try {
            System.out.println("Method 1 Start");
            method2(devisor);
            System.out.println("Method 1 End");
        } catch (RuntimeException e) {
            System.err.println("Runtime Exception has thrown");
        }

    }

    static void method2(int devisor) {
        System.out.println("Method 2 Start");
        method3(devisor);
        System.out.println("Method 2 End");
    }

    static void method3(int devisor) {

        try {
            System.out.println("Method 3 Start");
            var result = 10 / devisor;
            System.out.println("Result is %d".formatted(result));
            System.out.println("Method 3 End");
        } catch (IllegalArgumentException e) {
            System.err.println("Illegal Argument Exception");
        }
    }
}
