package com.jdc.records;

public record Employee(int id, String name) {

    public Employee {
        if(id <= 0) {
            throw new IllegalArgumentException("Invalid id");
        }

        if(null == name || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }
    }
}
