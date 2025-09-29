package com.example.taskmanagement.domain.exception;

/**
 * Excepción para cuando ya existe una entidad
 */
public class EntityAlreadyExistsException extends DomainException {
    
    public EntityAlreadyExistsException(String entityName, String identifier) {
        super(String.format("%s with identifier %s already exists", entityName, identifier));
    }
}