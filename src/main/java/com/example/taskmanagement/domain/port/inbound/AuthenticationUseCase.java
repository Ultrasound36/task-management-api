package com.example.taskmanagement.domain.port.inbound;

import com.example.taskmanagement.domain.model.User;

/**
 * Puerto de entrada para operaciones de autenticación
 */
public interface AuthenticationUseCase {
    
    AuthenticationResult login(String email, String password);
    
    User register(String email, String password, String firstName, String lastName, String roleName);
    
    AuthenticationResult refreshToken(String refreshToken);
    
    class AuthenticationResult {
        private final String accessToken;
        private final String refreshToken;
        private final String tokenType;
        private final Long expiresIn;
        private final User user;
        
        public AuthenticationResult(String accessToken, String refreshToken, String tokenType, Long expiresIn, User user) {
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.tokenType = tokenType;
            this.expiresIn = expiresIn;
            this.user = user;
        }
        
        public String getAccessToken() { return accessToken; }
        public String getRefreshToken() { return refreshToken; }
        public String getTokenType() { return tokenType; }
        public Long getExpiresIn() { return expiresIn; }
        public User getUser() { return user; }
    }
}