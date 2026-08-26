package com.danielcastillo.book_api.common.exception;

public record ApiErrorResponse(
    String code,
    String message
) {
    
}
