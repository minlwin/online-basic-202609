package com.jdc.encapsulation;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private List<User> users;

    public UserRepository() {
        this.users = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    public int getUserCount() {
        return  users.size();
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(this.users);
    }

}
