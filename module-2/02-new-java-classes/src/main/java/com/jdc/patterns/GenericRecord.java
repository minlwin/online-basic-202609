package com.jdc.patterns;

public class GenericRecord {

    static void show(Dot dot) {
        dot.showPosition();

    }
}

interface Dot<T> {
    void showPosition();
}

record Point<T extends Number>(T x, T y) implements Dot<T> {
    @Override
    public void showPosition() {
        System.out.println("X : " + x);
        System.out.println("Y : " + y);
    }
}
