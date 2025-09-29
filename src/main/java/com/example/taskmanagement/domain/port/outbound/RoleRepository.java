package com.example.taskmanagement.domain.port.outbound;

import com.example.taskmanagement.domain.model.Role;
import com.example.taskmanagement.domain.model.RoleName;

import java.util.Optional;
import java.util.UUID;

/**
 * Puerto de salida para operaciones con roles
 */
public interface RoleRepository {
    
    Role save(Role role);
    
    Optional<Role> findById(UUID id);
    
    Optional<Role> findByName(RoleName name);
}