package com.danielcastillo.book_api.common.exception;

public class EmailDoesntExistsException extends RuntimeException {

    public EmailDoesntExistsException(String message)
    {
        super(message);
    }
}
