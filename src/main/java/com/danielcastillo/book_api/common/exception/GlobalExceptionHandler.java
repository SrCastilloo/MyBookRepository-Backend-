package com.danielcastillo.book_api.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleEmailAlreadyExists(
            EmailAlreadyExistsException exception
    ) {
        ApiErrorResponse error = new ApiErrorResponse(
                "EMAIL_ALREADY_EXISTS",
                exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(error);
    }

    @ExceptionHandler(EmailDoesntExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleDoesntExistsException(
        EmailDoesntExistsException exception
    )
    {
        ApiErrorResponse error = new ApiErrorResponse(
            "EMAIL_DOESNT_EXISTS",
            exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);

    }

    @ExceptionHandler(InvalidBookDataException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidBookDataException(
        InvalidBookDataException exception
    )
    {
        ApiErrorResponse error = new ApiErrorResponse(
            "INVALID_BOOK_DATA",
            exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidCredentialsException(
        InvalidCredentialsException exception
    )
    {
        ApiErrorResponse error = new ApiErrorResponse(
            "INVALID_CREDENTIALS",
            exception.getMessage()
        );
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }


    @ExceptionHandler(InvalidUserDataException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidUserDataeException(
        InvalidUserDataException exception
    )
    {
        ApiErrorResponse error = new ApiErrorResponse(
            "INVALID_USER_DATA",
            exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }
}