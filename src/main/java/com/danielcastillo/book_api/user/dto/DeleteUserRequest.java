package com.danielcastillo.book_api.user.dto;

import jakarta.validation.constraints.NotBlank;

public record DeleteUserRequest(

        @NotBlank
        String currentPassword

) {
}