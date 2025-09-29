package com.example.taskmanagement.domain.port.inbound;

import com.example.taskmanagement.domain.model.User;

import java.util.List;
import java.util.UUID;

/**
 * Puerto de entrada para operaciones con usuarios
 */
public interface UserManagementUseCase {
    
    List<User> getAllUsers();
    
    User getUserById(UUID id);
    
    User getCurrentUser();
    
    User updateUser(UUID id, String firstName, String lastName, String email);
    
    void deleteUser(UUID id);
}