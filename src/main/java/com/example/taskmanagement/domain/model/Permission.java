package com.example.taskmanagement.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Entidad Permission del dominio
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    
    private UUID id;
    private String name;
    private String resource;
    private ActionType action;
    
    public enum ActionType {
        CREATE, READ, UPDATE, DELETE, MANAGE
    }
}