package com.example.genderize.Exceptions;

import org.springframework.core.ExceptionDepthComparator;

public class NonStringNameException extends RuntimeException {
    private final int statusCode;
    private final String message;

    public NonStringNameException(int statusCode, String message){
        super(message);
        this.statusCode = statusCode;
        this.message = message;
    }
}
