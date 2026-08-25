package com.danielcastillo.book_api.user.service;

import java.util.Locale;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.danielcastillo.book_api.common.exception.EmailAlreadyExistsException;
import com.danielcastillo.book_api.common.exception.EmailDoesntExistsException;
import com.danielcastillo.book_api.common.exception.InvalidCredentialsException;
import com.danielcastillo.book_api.security.JwtService;
import com.danielcastillo.book_api.user.dto.CreateUserRequest;
import com.danielcastillo.book_api.user.dto.LoginRequest;
import com.danielcastillo.book_api.user.dto.LoginResponse;
import com.danielcastillo.book_api.user.dto.UserResponse;
import com.danielcastillo.book_api.user.model.User;
import com.danielcastillo.book_api.user.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository; // spring inyecta el bean
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    //creación de usuario
    public UserResponse createUser(CreateUserRequest userRequest) {

        String normalizedEmail = userRequest.email().trim().toLowerCase(Locale.ROOT);

        if (userRepository.exiexistsByEmail(normalizedEmail)) {
            throw new EmailAlreadyExistsException(
                    "Ya existe un usuario con este correo");
        }
        User user = new User();

        user.setName(userRequest.name());
        user.setLastName(userRequest.lastName());
        user.setEmail(normalizedEmail);

        String encodedPassword = passwordEncoder.encode(userRequest.password());
        user.setPassword(encodedPassword);

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getLastName(),
                savedUser.getEmail());
    }

    //Login de usuario
    public LoginResponse loginUser(LoginRequest loginRequest) {
        String normalizedEmail = loginRequest.email().trim().toLowerCase();

        if (!userRepository.exiexistsByEmail(normalizedEmail)) {
            throw new EmailDoesntExistsException(
                    "Credenciales incorrectas. Revisa correo o contraseña");
        }

        Optional<User> optionalUser = userRepository.findByEmail(normalizedEmail);

        User user = optionalUser.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));



        if (!passwordEncoder.matches(
                loginRequest.password(),
                user.getPassword())) {
            throw new InvalidCredentialsException("Credenciales incorrectas");
        }

        String token = jwtService.generateToken(user);

        UserResponse responseUser = new UserResponse(
            user.getId(),
            user.getName(),
            user.getLastName(),
            user.getEmail()
        );
        //correo y contraseña correctos
        return new LoginResponse(
            token,
            responseUser
        );

    }

}
