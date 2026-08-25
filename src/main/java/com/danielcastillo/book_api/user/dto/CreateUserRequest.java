package com.danielcastillo.book_api.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//datos que recibimos del usuario cuando intenta crearse una cuenta
public record CreateUserRequest(
    @NotBlank(message = "El nombre es obligatorio")
    String name,
    
    @NotBlank(message = "El apellido es obligatorio")
    String lastName,

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El formato del correo no es válido")
    String email,

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener mínimo 8 caracteres")
    String password
) {
    
}
