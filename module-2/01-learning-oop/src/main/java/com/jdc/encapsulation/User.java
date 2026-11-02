package com.jdc.encapsulation;

public class User {

    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;

        if(age < 0 || age > 120) {
            throw new IllegalArgumentException("Impossible age value");
        }

        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {

        if(age < 0 || age > 120) {
            throw new IllegalArgumentException("Impossible age value");
        }

        this.age = age;
    }

    public void greet() {
        System.out.println("Hello I am %s and %d years old.".formatted(name, age));
    }
}
