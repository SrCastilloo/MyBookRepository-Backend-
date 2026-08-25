package com.danielcastillo.book_api.common.exception;

public class InvalidBookDataException extends RuntimeException {

    public InvalidBookDataException(String message)
    {
        super(message);
    }
    
}
