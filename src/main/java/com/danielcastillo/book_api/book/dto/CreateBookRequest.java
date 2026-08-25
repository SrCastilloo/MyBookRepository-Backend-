package com.danielcastillo.book_api.book.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateBookRequest(

    //validaciones con jakarta
    @NotBlank(message =  "El titulo es obligatorio")
    String title,

    @NotBlank(message =  "El autor es obligatorio")
    String author,
    
    @NotNull(message = "El número de páginas es obligatorio")
    @Positive(message = "El número de páginas debe ser mayor que cero")
    Integer pages,
        
    @NotNull(message = "El precio es obligatorio")
    @PositiveOrZero(message = "El precio no puede ser negativo")
    BigDecimal price,

    String photoUrl
) {

   
} 
