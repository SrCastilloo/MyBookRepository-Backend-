package com.danielcastillo.book_api.book.dto;

import java.math.BigDecimal;

import com.danielcastillo.book_api.book.model.BookState;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ModifyBookRequest (

        String id,

        @NotBlank(message =  "El titulo es obligatorio")
        @Size(min = 3, message = "Mínimo 3 caracteres para el título")
        String title,

        @NotBlank(message =  "El autor es obligatorio")
        String author,
        @NotEmpty(message = "Introduce un número")
        @Positive(message = "Las páginas no pueden ser negativas o cero")
        Integer pages,

        @Positive(message = "Las páginas no pueden ser negativas o cero")
        Integer pagesRead,

        @PositiveOrZero(message = "El precio no puede ser negativo")
        BigDecimal price,
        
        BookState state,
        String photoUrl
) {


}