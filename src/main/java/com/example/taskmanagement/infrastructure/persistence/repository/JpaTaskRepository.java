package com.example.taskmanagement.infrastructure.persistence.repository;

import com.example.taskmanagement.domain.model.TaskStatus;
import com.example.taskmanagement.infrastructure.persistence.entity.TaskEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Repositorio JPA para TaskEntity
 */
@Repository
public interface JpaTaskRepository extends JpaRepository<TaskEntity, UUID> {
    
    Page<TaskEntity> findByStatus(TaskStatus status, Pageable pageable);
    
    Page<TaskEntity> findByAssignedToId(UUID assignedToId, Pageable pageable);
    
    Page<TaskEntity> findByCreatedById(UUID createdById, Pageable pageable);
    
    @Query("SELECT COUNT(t) FROM TaskEntity t WHERE t.status = :status")
    long countByStatus(@Param("status") TaskStatus status);
}