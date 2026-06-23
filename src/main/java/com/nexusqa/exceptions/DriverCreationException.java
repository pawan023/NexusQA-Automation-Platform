package com.nexusqa.exceptions;

public class DriverCreationException extends FrameworkException {

    public DriverCreationException(String message) {
        super(message);
    }

    public DriverCreationException(String message, Throwable cause) {
        super(message, cause);
    }
}
