package com.example.taskmanagement.infrastructure.persistence.repository;

import com.example.taskmanagement.domain.model.RoleName;
import com.example.taskmanagement.infrastructure.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio JPA para RoleEntity
 */
@Repository
public interface JpaRoleRepository extends JpaRepository<RoleEntity, UUID> {
    
    Optional<RoleEntity> findByName(RoleName name);
}