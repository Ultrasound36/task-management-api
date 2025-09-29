package com.example.taskmanagement.domain.exception;

/**
 * Excepción cuando no se encuentra una entidad
 */
public class EntityNotFoundException extends DomainException {
    
    public EntityNotFoundException(String entityName, String identifier) {
        super(String.format("%s with identifier %s not found", entityName, identifier));
    }
}