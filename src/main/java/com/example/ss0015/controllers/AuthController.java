package com.example.ss0015.controllers;

import com.example.ss0015.models.dto.req.LoginReq;
import com.example.ss0015.models.dto.req.RegisterReq;
import com.example.ss0015.models.dto.wrapper.ApiResponse;
import com.example.ss0015.models.services.IAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @ModelAttribute RegisterReq req) {
        authService.register(req);
        log.info("User registered successfully: {}", req.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.builder()
                        .message("Register User Successfully")
                        .code(201)
                        .data("Register successfully")
                        .build()
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @ModelAttribute LoginReq req) {
        log.info("Attempting login for user: {}", req.getEmail());
        return ResponseEntity.ok()
                .body(
                        ApiResponse.builder()
                                .message("Login User Successfully")
                                .code(200)
                                .data(authService.login(req))
                                .build()
                );
    }

    }


