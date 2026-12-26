package com.jdc.basic;

public class GameBusinessException extends RuntimeException {

    private boolean fatalError;

    public GameBusinessException(String message) {
        super(message);
    }

    public GameBusinessException(String message, Throwable cause) {
        super(message, cause);
    }

    public GameBusinessException(String message, Throwable cause, boolean fatalError) {
        super(message, cause);
        this.fatalError = fatalError;
    }

    public boolean isFatalError() {
        return fatalError;
    }
}
