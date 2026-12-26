package com.jdc.basic.sample;

public class ExceptionHandlingStatements {

    static void main() {
        divide(10, 2);
        divide(10, 0);
    }

    static int divide(int value, int divisor) {
        try {
            return value / divisor;
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException");
            return 0;
        } catch (ArithmeticException e) {
            System.err.println("ArithmeticException");
            return 0;
        } finally {
            System.out.println("Finish Divide Method");
        }
    }
}
