package com.sscoders.swarna.exceptionHnadling;

public class InvalidCountryException extends RuntimeException {
    public InvalidCountryException(String message) {
        super(message);
    }
}