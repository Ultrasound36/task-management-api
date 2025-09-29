package com.example.taskmanagement.domain.port.outbound;

import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.domain.model.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Puerto de salida para operaciones con tareas
 */
public interface TaskRepository {
    
    Task save(Task task);
    
    Optional<Task> findById(UUID id);
    
    Page<Task> findAll(Pageable pageable);
    
    Page<Task> findByStatus(TaskStatus status, Pageable pageable);
    
    Page<Task> findByAssignedToId(UUID assignedToId, Pageable pageable);
    
    Page<Task> findByCreatedById(UUID createdById, Pageable pageable);
    
    void deleteById(UUID id);
    
    long countByStatus(TaskStatus status);
}