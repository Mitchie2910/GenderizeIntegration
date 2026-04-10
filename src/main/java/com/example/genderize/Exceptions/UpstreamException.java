package com.example.genderize.Exceptions;

public class UpstreamException extends RuntimeException{
    private final int statusCode;
    private final String message;

    public UpstreamException(int statusCode, String message){
        super(message);
        this.statusCode = statusCode;
        this.message = message;
    }

}
