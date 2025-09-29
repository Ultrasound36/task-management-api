package com.example.taskmanagement.domain.port.outbound;

import com.example.taskmanagement.domain.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Puerto de salida para operaciones con usuarios
 */
public interface UserRepository {
    
    User save(User user);
    
    Optional<User> findById(UUID id);
    
    Optional<User> findByEmail(String email);
    
    List<User> findAll();
    
    void deleteById(UUID id);
    
    boolean existsByEmail(String email);
}