package com.danielcastillo.book_api.user.service;

import java.util.Locale;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.danielcastillo.book_api.book.repository.BookRepository;
import com.danielcastillo.book_api.common.exception.EmailAlreadyExistsException;
import com.danielcastillo.book_api.common.exception.InvalidCredentialsException;
import com.danielcastillo.book_api.common.exception.InvalidUserDataException;
import com.danielcastillo.book_api.security.JwtService;
import com.danielcastillo.book_api.user.dto.ChangePasswordRequest;
import com.danielcastillo.book_api.user.dto.CreateUserRequest;
import com.danielcastillo.book_api.user.dto.DeleteUserRequest;
import com.danielcastillo.book_api.user.dto.LoginRequest;
import com.danielcastillo.book_api.user.dto.LoginResponse;
import com.danielcastillo.book_api.user.dto.UpdateUserRequest;
import com.danielcastillo.book_api.user.dto.UserResponse;
import com.danielcastillo.book_api.user.model.User;
import com.danielcastillo.book_api.user.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final BookRepository bookRepository;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService,
        BookRepository bookRepository
    ) {
        this.userRepository = userRepository; // spring inyecta el bean
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.bookRepository = bookRepository;
    }

    // creación de usuario
    public UserResponse createUser(CreateUserRequest userRequest) {

        String normalizedEmail = userNormalizedEmail(userRequest.email());

        if (userRepository.existsByemail(normalizedEmail)) {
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

    // Login de usuario
    public LoginResponse loginUser(LoginRequest loginRequest) {
        String normalizedEmail = userNormalizedEmail(loginRequest.email());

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
                user.getEmail());
        // correo y contraseña correctos
        return new LoginResponse(
                token,
                responseUser);

    }

    public UserResponse updateUser(String userId, UpdateUserRequest updateUserRequest) {
        
        User user = verifyUser(userId);

        if (updateUserRequest.email().isBlank())
            throw new InvalidUserDataException("El email no puede estar vacío");

        if (updateUserRequest.name().isBlank())
            throw new InvalidUserDataException("El nombre no puede estar vacío");

        if (updateUserRequest.lastName().isBlank())
            throw new InvalidUserDataException("El apellido no puede estar vacío");

        String name = updateUserRequest.name().trim();

        String email = userNormalizedEmail(updateUserRequest.email());

        String lastName = updateUserRequest.lastName();

        // tengo que mirar si el correo ha cambiado
        // si ha cambiado, no puede coincidir con otro que ya exista
        boolean isEqual = email.equals(user.getEmail());

        if (!isEqual) // el correo ha cambiado, tengo que mirar en la BD que no exista otro user con
                      // este correo
        {
            if (userRepository.existsByemail(email))
                throw new EmailAlreadyExistsException("Este correo ya existe");
        }

        user.setEmail(email);
        user.setLastName(lastName);
        user.setName(name);

        userRepository.save(user);

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getLastName(),
                user.getEmail());
    }

    public void changePassword(String userId, ChangePasswordRequest changePasswordRequest) {
        
        User user = verifyUser(userId);

        if (!passwordEncoder.matches(
                changePasswordRequest.currentPassword(),
                user.getPassword())) {
            throw new InvalidCredentialsException(
                    "La contraseña actual es incorrecta");
        }

        user.setPassword(
            passwordEncoder.encode(changePasswordRequest.newPassword())
        );

        userRepository.save(user);
    }

    public void deleteUser(String userId, DeleteUserRequest deleteUserRequest)
    {
        User user = verifyUser(userId);

        //para mayor seguridad, pediremos contraseña del usuario para verificar que quiere
        //eliminar su cuenta

        if(!passwordEncoder.matches(user.getPassword(),deleteUserRequest.currentPassword()))
            throw new InvalidCredentialsException("Contraseña incorrecta.");


        bookRepository.deleteAllByUserId(userId); //eliminamos todos los libros pertenecientes al usuario
        userRepository.delete(user);

    }


    public User verifyUser(String userId)
    {
        Optional<User> userOptional = userRepository.findById(userId);
        User user = userOptional.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return user;
    }

    private String userNormalizedEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);

    }

}
