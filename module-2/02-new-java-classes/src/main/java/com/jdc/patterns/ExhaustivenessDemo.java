package com.jdc.patterns;

public class ExhaustivenessDemo {

    enum Status {
        Pending, Success, Error
    }

    static void doJobForStatus(Status status) {
        switch (status) {
            case Error -> System.out.println("Wow! What happen!");
        }
    }

    static String getMessageForStatus(Status status) {
        return switch (status) {
            case Error -> "Wow! What happen!";
            case Success -> "Well done!";
            case Pending -> "You have to wait";
        };
    }

    static void showArea(Shape shape) {
        switch (shape) {
            case Square(var side) -> {
                System.out.println("Shape is Square with side : " + side);
                System.out.println("Area is " + (side * side));
            }
            case Rectangle(var base, var height) -> {
                System.out.println("Shape is Rectangle and base : " + base + " and height : " + height);
            }
        }
    }
}
