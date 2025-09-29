package com.example.taskmanagement.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Entidad Role del dominio
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    
    private UUID id;
    private RoleName name;
    private String displayName;
    private String description;
    private List<Permission> permissions;
    private LocalDateTime createdAt;
    
    public boolean hasPermission(String permission) {
        return permissions != null && 
               permissions.stream()
                          .anyMatch(p -> p.getName().equals(permission));
    }
}