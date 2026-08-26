package com.danielcastillo.book_api.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.danielcastillo.book_api.user.dto.CreateUserRequest;
import com.danielcastillo.book_api.user.dto.DeleteUserRequest;
import com.danielcastillo.book_api.user.dto.LoginRequest;
import com.danielcastillo.book_api.user.dto.LoginResponse;
import com.danielcastillo.book_api.user.dto.UpdateUserRequest;
import com.danielcastillo.book_api.user.dto.UserResponse;
import com.danielcastillo.book_api.user.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("api/v1/users")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/createUser")
    public ResponseEntity<UserResponse> createUser(
        @Valid @RequestBody CreateUserRequest createUserRequest
    )
    {
        UserResponse user = userService.createUser(createUserRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(
        @Valid @RequestBody LoginRequest loginRequest
    )
    {
        LoginResponse response = userService.loginUser(loginRequest);

        return ResponseEntity.ok(response);
    }


    @PutMapping("updateUser")
    public ResponseEntity<UserResponse> updateUser(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody UpdateUserRequest 
        updateUserRequest
    ) {
        String userId = jwt.getSubject();
        UserResponse response = userService.updateUser(userId, updateUserRequest);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("deleteUser")
    public ResponseEntity<Void> deleteUser(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody
        DeleteUserRequest deleteUserRequest
    )
    {
        String userId = jwt.getSubject();
        userService.deleteUser(userId, deleteUserRequest);
        return ResponseEntity.noContent().build();
    }





    

    
}
