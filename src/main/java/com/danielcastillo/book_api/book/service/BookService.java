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

    public BookService(BookRepository bookRepository, UserService userService) {
        this.bookRepository = bookRepository;
        this.userService = userService;
    }

    public List<BookResponse> getUserBooks(String userId) {
        User user = userService.verifyUser(userId);

        List<Book> books = bookRepository.findByUserId(user.getId());

        List<BookResponse> allBooks = new ArrayList<>();

        for (Book book : books) {
            allBooks.add(
                    new BookResponse(
                            book.getId(),
                            book.getTitle(),
                            book.getAuthor(),
                            book.getPages(),
                            book.getPagesRead(),
                            book.getPrice(),
                            book.getState(),
                            book.getPhotoUrl()));
        }

        return allBooks;

    }

    public BookResponse getBook(String userId, String bookId) {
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
                book.getPhotoUrl());

    }

    // Un usuario cuando crea un libro lo crea con páginas leídas igual a 0 y con el
    // estado de
    // PENDIENTE
    public BookResponse createBook(String userId, CreateBookRequest createBookRequest) {
        User user = userService.verifyUser(userId); // verficamos que el usuario existe
        Book book = new Book();

        book.setAuthor(createBookRequest.author());
        book.setPages(createBookRequest.pages());
        book.setPagesRead(0);
        book.setPhotoUrl(createBookRequest.photoUrl());
        book.setTitle(createBookRequest.title());
        book.setPrice(createBookRequest.price());
        book.setUserId(userId);
        book.setState(BookState.PENDING); // lo ponemos inicialmente como pendiente
        book.setUserId(userId); // asociamos el libro al usuario

        Book newBook = bookRepository.save(book);

        return new BookResponse(
                newBook.getId(),
                newBook.getTitle(),
                newBook.getAuthor(),
                newBook.getPages(),
                newBook.getPagesRead(),
                newBook.getPrice(),
                newBook.getState(),
                newBook.getPhotoUrl());
    }

    public BookResponse modifyBook( 
            String userId,
            String bookId,
            ModifyBookRequest request) {
        Book book = bookRepository.findByIdAndUserId(bookId, userId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        if (request.pagesRead() > request.pages()) {
            throw new InvalidBookDataException(
                    "Las páginas leídas no pueden superar las páginas totales");
        }

        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setPages(request.pages());
        book.setPagesRead(request.pagesRead());
        book.setPrice(request.price());
        book.setState(request.state());
        book.setPhotoUrl(request.photoUrl());

        Book savedBook = bookRepository.save(book);

        return new BookResponse(
          book.getId(),
                savedBook.getTitle(),
                savedBook.getAuthor(),
                savedBook.getPages(),
                savedBook.getPagesRead(),
                savedBook.getPrice(),
                savedBook.getState(),
                savedBook.getPhotoUrl());
    }

    public void deleteBook(String userId, String bookId) {
        Optional<Book> optional = bookRepository.findByIdAndUserId(bookId, userId); // encontramos el libro
                                                                                    // perteneciente al usuario
        Book book = optional.orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        bookRepository.delete(book);

    }

}
