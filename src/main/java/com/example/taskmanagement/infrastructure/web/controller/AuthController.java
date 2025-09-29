package com.example.taskmanagement.infrastructure.web.controller;

import com.example.taskmanagement.domain.port.inbound.AuthenticationUseCase;
import com.example.taskmanagement.infrastructure.web.dto.*;
import com.example.taskmanagement.infrastructure.web.mapper.AuthMapper;
import com.example.taskmanagement.infrastructure.web.mapper.UserWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

/**
 * Controlador REST para autenticación
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationUseCase authenticationUseCase;
    private final AuthMapper authMapper;
    private final UserWebMapper userWebMapper;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        var result = authenticationUseCase.login(request.getEmail(), request.getPassword());
        var response = authMapper.toAuthResponse(result);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        var user = authenticationUseCase.register(
                request.getEmail(),
                request.getPassword(),
                request.getFirstName(),
                request.getLastName(),
                request.getRole() != null ? request.getRole().toString() : "USER"
        );
        var response = userWebMapper.toUserResponse(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        var result = authenticationUseCase.refreshToken(request.getRefreshToken());
        var response = authMapper.toAuthResponse(result);
        return ResponseEntity.ok(response);
    }
}