package com.example.taskmanagement.domain.port.outbound;

import com.example.taskmanagement.domain.model.User;

/**
 * Puerto de salida para operaciones de JWT
 */
public interface JwtTokenProvider {
    
    String generateAccessToken(User user);
    
    String generateRefreshToken(User user);
    
    boolean validateToken(String token);
    
    String getUserIdFromToken(String token);
    
    String getRoleFromToken(String token);
    
    Long getExpirationFromToken(String token);
}