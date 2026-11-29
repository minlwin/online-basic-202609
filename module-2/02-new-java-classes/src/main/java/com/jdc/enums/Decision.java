package com.jdc.enums;

public enum Decision {
    Yes {
        @Override
        public String getMessage() {
            return "You can go";
        }
    }, No {
        @Override
        public String getMessage() {
            return "You can't go";
        }
    };

    public abstract String getMessage();
}
