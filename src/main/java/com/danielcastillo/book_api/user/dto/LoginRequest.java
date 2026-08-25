package com.danielcastillo.book_api.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

//datos recibidos del usuario cuando intenta iniciar sesión
public record LoginRequest(

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El formato del correo no es válido")
    String email,

    @NotBlank(message = "La contraseña es obligatoria")
    String password
    
) {
    
}
