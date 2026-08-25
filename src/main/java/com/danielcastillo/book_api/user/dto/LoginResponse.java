package com.danielcastillo.book_api.user.dto;

public record LoginResponse(

    String accessToken,
    UserResponse user
) {
    
}
