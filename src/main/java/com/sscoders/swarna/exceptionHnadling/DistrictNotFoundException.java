package com.sscoders.swarna.exceptionHnadling;

public class DistrictNotFoundException extends RuntimeException{

    public DistrictNotFoundException(String message){
        super(message);
    }
}
