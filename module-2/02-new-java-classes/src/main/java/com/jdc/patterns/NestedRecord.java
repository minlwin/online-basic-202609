package com.jdc.patterns;

public class NestedRecord {

    static void show(Graphic graphic) {
        if(graphic instanceof Line(Points(var startX, var startY), Points(var endX, var endY))) {

        }
    }
}

interface Graphic {}

record Points(int x, int y) implements Graphic{}

record Line(Points start, Points end) implements Graphic{}