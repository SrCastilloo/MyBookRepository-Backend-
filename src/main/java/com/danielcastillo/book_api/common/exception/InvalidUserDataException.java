package com.danielcastillo.book_api.common.exception;

public class InvalidUserDataException  extends RuntimeException{

    public InvalidUserDataException(String message)
    {
        super(message);
    }
    
}
