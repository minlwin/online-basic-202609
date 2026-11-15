package com.jdc.ddod;

public interface BaseInterface {

    void methodA();

    static void someMethod() {

    }
}

interface SubAInterface extends BaseInterface{
    default void showSimething() {
        System.out.println("Showing Something from A");
    }
}

interface SubBInterface extends BaseInterface{
    default void showSimething() {
        System.out.println("Showing Something from A");
    }
}

interface ChildInterface extends SubAInterface, SubBInterface{
    @Override
    default void showSimething() {
        SubBInterface.super.showSimething();
    }
}
