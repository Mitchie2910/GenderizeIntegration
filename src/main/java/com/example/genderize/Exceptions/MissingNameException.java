package com.example.genderize.Exceptions;

public class MissingNameException extends RuntimeException{
    private final int statusCode;
    private final String message;

    public MissingNameException(int statusCode, String message){
        super(message);
        this.statusCode = statusCode;
        this.message = message;
    }
}
