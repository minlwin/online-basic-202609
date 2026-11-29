package com.jdc.enums;

public enum OtherStatus {
    Success, Fails, NoResponse {
        @Override
        public String getDisplayName() {
            return "No Response";
        }
    };

    public String getDisplayName() {
        return name();
    }
}
