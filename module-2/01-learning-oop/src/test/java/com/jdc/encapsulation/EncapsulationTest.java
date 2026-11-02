package com.jdc.encapsulation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class EncapsulationTest {

    @Test
    public void test_user() {
        var user = new User("Aung Aung", 130);
        user.greet();
    }

    @Test
    public void test_user_repo() {
        var repo = new UserRepository();

        repo.addUser(new User("Aung Aung", 20));

        System.out.println("Count of User is " + repo.getUserCount());

        var allUsers = repo.getAllUsers();
        allUsers.clear();

        System.out.println("Count of User is " + repo.getUserCount());
    }
}
