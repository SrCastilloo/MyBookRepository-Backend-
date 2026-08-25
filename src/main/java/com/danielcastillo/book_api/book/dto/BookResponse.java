package com.danielcastillo.book_api.book.dto;

import java.math.BigDecimal;

import com.danielcastillo.book_api.book.model.BookState;

public record BookResponse(
        String id,
        String title,
        String author,
        Integer pages,
        Integer pagesRead,
        BigDecimal price,
        BookState state,
        String photoUrl


) {


}
