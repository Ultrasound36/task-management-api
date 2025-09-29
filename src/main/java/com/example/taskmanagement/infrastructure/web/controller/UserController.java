package com.example.taskmanagement.infrastructure.web.controller;

import com.example.taskmanagement.domain.port.inbound.UserManagementUseCase;
import com.example.taskmanagement.infrastructure.web.dto.UserResponse;
import com.example.taskmanagement.infrastructure.web.mapper.UserWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * Controlador REST para usuarios
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserManagementUseCase userManagementUseCase;
    private final UserWebMapper userWebMapper;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        var users = userManagementUseCase.getAllUsers();
        var response = userWebMapper.toUserResponseList(users);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or @userController.isCurrentUser(#id)")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        var user = userManagementUseCase.getUserById(id);
        var response = userWebMapper.toUserResponse(user);
        return ResponseEntity.ok(response);
    }

    public boolean isCurrentUser(UUID id) {
        try {
            var currentUser = userManagementUseCase.getCurrentUser();
            return currentUser.getId().equals(id);
        } catch (Exception e) {
            return false;
        }
    }
}