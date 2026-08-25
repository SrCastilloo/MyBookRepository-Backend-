package com.danielcastillo.book_api.user.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.danielcastillo.book_api.user.model.User;
import java.util.Optional;


public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);

    boolean exiexistsByEmail(String email);
    
} 