package com.danielcastillo.book_api.book.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.danielcastillo.book_api.book.model.Book;
import java.util.List;
import java.util.Optional;


public interface BookRepository extends MongoRepository<Book,String> {
    List<Book> findByUserId(String userId);

    Optional<Book> findByIdAndUserId(String id, String userId);
    void deleteAllByUserId(String userId);
}
