package com.jdc.basic.sample;

import java.io.IOException;

public class ExceptionTypeDeclaration {

    static void main() {
        method1();

       // method2();

        method3();
    }

    // Throw Error
    static void method1() throws Error {

    }

    // Throw Checked Exception
    static void method2() throws Exception {

    }

    // Throw Unchecked Exception
    static void method3() {
        serviceMethod();
    }

    static void controllerMethod() {

    }

    static void serviceMethod() {
        try {
            daoMethod();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void daoMethod() throws IOException {

    }
}
