package com.danielcastillo.book_api.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

//datos que pueden llegar modificados desde el front por parte del usuario
public record UpdateUserRequest(
    @Size(min = 3, max =50, message = "Mínimo 3 caracteres y máximo 50 para el nombre")
    String name,

    @Size(min = 3, max = 100, message = "Mínimo 3 caracteres y máximo 50 para el apellido")
    String lastName,

    @Size(min = 1, max = 254, message = "No puedes introducir un correo de menos de 1 carácter")
    @Email(message = "El formato del correo no es válido")
    String email
) {
    
}
