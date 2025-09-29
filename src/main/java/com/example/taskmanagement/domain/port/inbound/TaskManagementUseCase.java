package com.example.taskmanagement.domain.port.inbound;

import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.domain.model.TaskPriority;
import com.example.taskmanagement.domain.model.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Puerto de entrada para operaciones con tareas
 */
public interface TaskManagementUseCase {
    
    Page<Task> getAllTasks(Pageable pageable, TaskStatus status);
    
    Task getTaskById(UUID id);
    
    Task createTask(String title, String description, TaskPriority priority, UUID assignedToId, LocalDateTime dueDate);
    
    Task updateTask(UUID id, String title, String description, TaskStatus status, TaskPriority priority, UUID assignedToId, LocalDateTime dueDate);
    
    void deleteTask(UUID id);
    
    Task completeTask(UUID id);
}