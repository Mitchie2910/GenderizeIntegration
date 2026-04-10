package com.example.genderize.Exceptions;

public class NoPredictionException extends RuntimeException{
    private final int statusCode;
    private final String message;

    public NoPredictionException(int statusCode, String message){
        super(message);
        this.statusCode = statusCode;
        this.message = message;
    }
}
