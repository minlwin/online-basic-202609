package com.jdc.annotations;

public class UserMain {

    static void main() {
        var user = new User();
        DefaultValueProcessor.setDefaultValue(user);
        System.out.println(user);
    }
}
