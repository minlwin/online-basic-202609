package com.jdc.enums;

public enum ResponseStatus implements ResponseStatusDto {

    Success("Success"), Fails("Fails"), NoResponse("No Response");

    private String displayName;

    private ResponseStatus(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }

    @Override
    public int displayNumber() {
        return ordinal() + 1;
    }
}
