package com.example.taskmanagement.infrastructure.web.exception;


import com.example.taskmanagement.domain.exception.EntityAlreadyExistsException;
import com.example.taskmanagement.domain.exception.InvalidCredentialsException;
import com.example.taskmanagement.infrastructure.web.dto.ErrorResponse;
import com.example.taskmanagement.infrastructure.web.dto.ErrorResponseError;
import com.example.taskmanagement.infrastructure.web.dto.ErrorResponseErrorDetailsInner;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Manejador global de excepciones para la aplicación.
 * Captura y maneja todas las excepciones de manera centralizada,
 * proporcionando respuestas de error estructuradas y consistentes.
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones cuando una entidad no es encontrada.
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFoundException(
            EntityNotFoundException ex, WebRequest request) {
        
        log.error("Entity not found: {}", ex.getMessage(), ex);
        
        ErrorResponse errorResponse = createErrorResponse(
                "ENTITY_NOT_FOUND",
                ex.getMessage(),
                request.getDescription(false),
                null
        );
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    /**
     * Maneja excepciones cuando una entidad ya existe.
     */
    @ExceptionHandler(EntityAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleEntityAlreadyExistsException(
            EntityAlreadyExistsException ex, WebRequest request) {
        
        log.error("Entity already exists: {}", ex.getMessage(), ex);
        
        ErrorResponse errorResponse = createErrorResponse(
                "ENTITY_ALREADY_EXISTS",
                ex.getMessage(),
                request.getDescription(false),
                null
        );
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    /**
     * Maneja excepciones de credenciales inválidas.
     */
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredentialsException(
            InvalidCredentialsException ex, WebRequest request) {
        
        log.error("Invalid credentials: {}", ex.getMessage(), ex);
        
        ErrorResponse errorResponse = createErrorResponse(
                "INVALID_CREDENTIALS",
                ex.getMessage(),
                request.getDescription(false),
                null
        );
        
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }

    /**
     * Maneja excepciones de acceso denegado.
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDeniedException(
            AccessDeniedException ex, WebRequest request) {
        
        log.error("Access denied: {}", ex.getMessage(), ex);
        
        ErrorResponse errorResponse = createErrorResponse(
                "ACCESS_DENIED",
                "No tienes permisos para acceder a este recurso",
                request.getDescription(false),
                null
        );
        
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
    }

    /**
     * Maneja excepciones de validación de argumentos.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(
            MethodArgumentNotValidException ex, WebRequest request) {
        
        log.error("Validation error: {}", ex.getMessage(), ex);
        
        List<ErrorResponseErrorDetailsInner> details = new ArrayList<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            ErrorResponseErrorDetailsInner detail = new ErrorResponseErrorDetailsInner();
            detail.setField(fieldError.getField());
            detail.setMessage(fieldError.getDefaultMessage());
            details.add(detail);
        }
        
        ErrorResponse errorResponse = createErrorResponse(
                "VALIDATION_ERROR",
                "Error de validación en los datos enviados",
                request.getDescription(false),
                details
        );
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Maneja cualquier excepción no capturada específicamente.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex, WebRequest request) {
        
        log.error("Unexpected error: {}", ex.getMessage(), ex);
        
        ErrorResponse errorResponse = createErrorResponse(
                "INTERNAL_SERVER_ERROR",
                "Ha ocurrido un error interno del servidor",
                request.getDescription(false),
                null
        );
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    /**
     * Crea una respuesta de error estructurada.
     */
    private ErrorResponse createErrorResponse(String code, String message, String path, 
                                            List<ErrorResponseErrorDetailsInner> details) {
        ErrorResponse response = new ErrorResponse();
        ErrorResponseError error = new ErrorResponseError();
        
        error.setCode(code);
        error.setMessage(message);
        error.setTimestamp(OffsetDateTime.now());
        error.setPath(path.replace("uri=", ""));
        error.setDetails(details);
        
        response.setError(error);
        return response;
    }
}