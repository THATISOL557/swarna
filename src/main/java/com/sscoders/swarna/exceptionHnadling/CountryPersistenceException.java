package com.sscoders.swarna.exceptionHnadling;

public class CountryPersistenceException extends RuntimeException {
    public CountryPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}
