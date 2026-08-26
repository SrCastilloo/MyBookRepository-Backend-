package com.danielcastillo.book_api.book.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.danielcastillo.book_api.book.dto.BookResponse;
import com.danielcastillo.book_api.book.dto.CreateBookRequest;
import com.danielcastillo.book_api.book.dto.ModifyBookRequest;
import com.danielcastillo.book_api.book.service.BookService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService)
    {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getBooks(
        @AuthenticationPrincipal Jwt jwt
    )
    {
        String userId = jwt.getSubject();

        List<BookResponse> books = bookService.getUserBooks(userId);

        return ResponseEntity.ok(books);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookResponse> getBook(
        @PathVariable("bookId") String bookId, @AuthenticationPrincipal Jwt jwt
    )
    {   
        String userId = jwt.getSubject();
        BookResponse book = bookService.getBook(userId, bookId);
        return ResponseEntity.ok(book); //esta forma la usamos para el get
    }
    
    
    
    @PostMapping("/createBook")
    public ResponseEntity<BookResponse> createBook(
        @AuthenticationPrincipal Jwt jwt, 
        @Valid @RequestBody CreateBookRequest createBookRequest
    )
    {
        String userId = jwt.getSubject();
        BookResponse book = bookService.createBook(userId, createBookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(book); //esta forma para el post
    }

    @PutMapping("/modifyBook/{bookId}")
    public ResponseEntity<BookResponse> modifyBook(
        @AuthenticationPrincipal Jwt jwt,
        @PathVariable("bookId") String bookId,
        @Valid @RequestBody ModifyBookRequest modifyBookRequest
    )
    {
        String userId = jwt.getSubject();
        BookResponse book = bookService.modifyBook(userId,bookId, modifyBookRequest);
        return ResponseEntity.ok(book);
    }


    @DeleteMapping("/deleteBook/{bookId}")
    public ResponseEntity<Void> deleteBook(
        @AuthenticationPrincipal Jwt jwt,
        @PathVariable("bookId") String bookId

    )
    {
        String userId = jwt.getSubject();
        bookService.deleteBook(userId, bookId);
        return ResponseEntity.noContent().build();
    }

    
    
    
}
