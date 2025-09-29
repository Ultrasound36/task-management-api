package com.example.taskmanagement.domain.exception;

/**
 * Excepción para credenciales inválidas
 */
public class InvalidCredentialsException extends DomainException {
    
    public InvalidCredentialsException() {
        super("Invalid email or password");
    }
}