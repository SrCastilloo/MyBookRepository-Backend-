package com.danielcastillo.book_api.user.dto;

//respuesta que le damos al usuario cuando crea un usuario
public record UserResponse (
    String id,
    String name,
    String lastName,
    String email
) {
   
}
