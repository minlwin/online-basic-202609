package com.jdc.patterns;

public sealed interface Shape permits Square, Rectangle {
    int area();

    static void main() {
        showInfo(new Square(10));
        showInfo(new Rectangle(10, 5));
    }

    // Using Type Pattern
    static void showInfo(Shape shape) {
        if(shape instanceof Square square) {
            System.out.println("Type of shape is " + "Square");
            System.out.println("Side of Square is " + square.side());
        } else if(shape instanceof Rectangle rectangle) {
            System.out.println("Type of shape is " + "Rectangle");
            System.out.println("Base of Rectangle is " + rectangle.base());
            System.out.println("Height of Rectangle is " + rectangle.height());
        }
        System.out.println("Area of Shape is " + shape.area());
    }

    // Using Record Pattern
    static void showInfo2(Shape shape) {
        if(shape instanceof Square(var side)) {
            System.out.println("Type of shape is " + "Square");
            System.out.println("Side of Square is " + side);
        } else if(shape instanceof Rectangle(var base, var height)) {
            System.out.println("Type of shape is " + "Rectangle");
            System.out.println("Base of Rectangle is " + base);
            System.out.println("Height of Rectangle is " + height);
        }
        System.out.println("Area of Shape is " + shape.area());
    }

    // Pattern Matching In Switch
    static void showInfo3(Shape shape) {
        switch (shape) {
            case null -> System.out.println("Shape is Null");
            case Square(var side) -> System.out.println("Square with side " + side);
            case Rectangle(var width, var height) -> System.out.println("Rectangle width is " + width  + ", and height is " + height);
            default -> System.out.println("Other Types");
        }
        System.out.println("Area of Shape is " + shape.area());
    }
}

record Square(int side) implements Shape {

    @Override
    public int area() {
        return side * side;
    }
}

record Rectangle(int base, int height) implements Shape {

    @Override
    public int area() {
        return base * height;
    }
}
