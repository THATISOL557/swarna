package com.sscoders.swarna.exceptionHnadling;

public class CountryNotFoundException extends RuntimeException{
    public CountryNotFoundException(String message){
        super(message);
    }
}
