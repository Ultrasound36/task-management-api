package com.example.taskmanagement.domain.port.outbound;

/**
 * Puerto de salida para operaciones de encriptación
 */
public interface PasswordEncoder {
    
    String encode(String rawPassword);
    
    boolean matches(String rawPassword, String encodedPassword);
}