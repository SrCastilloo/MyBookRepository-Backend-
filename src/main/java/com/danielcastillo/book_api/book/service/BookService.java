package com.danielcastillo.book_api.book.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.danielcastillo.book_api.book.dto.BookResponse;
import com.danielcastillo.book_api.book.dto.CreateBookRequest;
import com.danielcastillo.book_api.book.dto.ModifyBookRequest;
import com.danielcastillo.book_api.book.model.Book;
import com.danielcastillo.book_api.book.model.BookState;
import com.danielcastillo.book_api.book.repository.BookRepository;
import com.danielcastillo.book_api.common.exception.InvalidBookDataException;
import com.danielcastillo.book_api.user.model.User;
import com.danielcastillo.book_api.user.service.UserService;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final UserService userService;



    public BookService(BookRepository bookRepository, UserService userService)
    {
        this.bookRepository = bookRepository;
        this.userService = userService;
    }   
    

    public List<BookResponse> getUserBooks(String userId)
    {
        User user = userService.verifyUser(userId);

        List<Book> books = bookRepository.findByUserId(user.getId());

        List<BookResponse> allBooks = new ArrayList<>();

        for(Book book: books)
        {
            allBooks.add(
                new BookResponse(
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPages(),
                    book.getPagesRead(),
                    book.getPrice(),
                    book.getState(),
                    book.getPhotoUrl()
                )
            );
        }


        return allBooks;

    }

    public BookResponse getBook(String userId, String bookId)
    {        
        Optional<Book> optional = bookRepository.findByIdAndUserId(bookId, userId);
        Book book = optional.orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        return new BookResponse(
            book.getId(),
            book.getTitle(),
            book.getAuthor(),
            book.getPages(),
            book.getPagesRead(),
            book.getPrice(),
            book.getState(),
            book.getPhotoUrl()
        );
        
    }


    // Un usuario cuando crea un libro lo crea con páginas leídas igual a 0 y con el estado de 
    // PENDIENTE
    public BookResponse createBook(String userId, CreateBookRequest createBookRequest)
    {
        User user = userService.verifyUser(userId); //verficamos que el usuario existe
        Book book = new Book();

        book.setAuthor(createBookRequest.author());
        book.setPages(createBookRequest.pages());
        book.setPagesRead(0);
        book.setPhotoUrl(createBookRequest.photoUrl());
        book.setTitle(createBookRequest.title());
        book.setPrice(createBookRequest.price());
        book.setUserId(userId);
        book.setState(BookState.PENDING); //lo ponemos inicialmente como pendiente
        book.setUserId(userId); //asociamos el libro al usuario

        Book newBook = bookRepository.save(book);

        return new BookResponse(
            newBook.getId(),
            newBook.getTitle(),
            newBook.getAuthor(),
            newBook.getPages(),
            newBook.getPagesRead(),
            newBook.getPrice(),
            newBook.getState(),
            newBook.getPhotoUrl()
        );
    }

    public BookResponse modifyBook(String userId,ModifyBookRequest modifyBookRequest)
    {
        Optional<Book> optional = bookRepository.findByIdAndUserId(modifyBookRequest.id(), userId);
        Book book = optional.orElseThrow(() -> new RuntimeException("Libro no enconctrado"));

        if(modifyBookRequest.author().isBlank() || modifyBookRequest.pagesRead() < 0 || 
        modifyBookRequest.pages() < 0 || modifyBookRequest.pagesRead() > modifyBookRequest.pages() || 
        modifyBookRequest.price().compareTo(BigDecimal.ZERO) < 0)
            throw new InvalidBookDataException("Datos erróneos. Corrige algún dato del libro " + 
            "modificado");

        boolean hasAuthorChanged = book.getAuthor() != modifyBookRequest.author();
        boolean hasTitleChanged = book.getTitle() != modifyBookRequest.title();
        boolean hasPagesReadedChanged= book.getPagesRead() != modifyBookRequest.pagesRead();
        boolean hasPagesChanged = book.getPages() != modifyBookRequest.pages();
        boolean hasBookStateChanged = book.getState() != modifyBookRequest.state();
        boolean hasUrlChanged = book.getPhotoUrl() != modifyBookRequest.photoUrl();

        if(hasAuthorChanged)
            book.setAuthor(modifyBookRequest.author());

        if(hasTitleChanged)
            book.setTitle(modifyBookRequest.title());

        if(hasPagesReadedChanged)
            book.setPagesRead(modifyBookRequest.pagesRead());

        if(hasPagesChanged)
            book.setPages(modifyBookRequest.pages());

        if(hasBookStateChanged)
            book.setState(modifyBookRequest.state());

        if(hasUrlChanged)
            book.setPhotoUrl(modifyBookRequest.photoUrl());

        bookRepository.save(book);

        return new BookResponse(
            book.getId(),
            book.getTitle(),
            book.getAuthor(),
            book.getPages(),
            book.getPagesRead(),
            book.getPrice(),
            book.getState(),
            book.getPhotoUrl()
        );
    }

    public void deleteBook(String userId, String bookId)
    {
        Optional<Book> optional = bookRepository.findByIdAndUserId(bookId, userId); //encontramos el libro perteneciente al usuario
        Book book = optional.orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        bookRepository.delete(book);

    }

}
