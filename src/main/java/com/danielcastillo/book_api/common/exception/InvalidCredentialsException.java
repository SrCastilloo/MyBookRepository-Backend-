package com.danielcastillo.book_api.common.exception;

public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException(String message)
    {
        super(message);
    }
    
}
