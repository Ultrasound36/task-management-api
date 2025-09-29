package com.example.taskmanagement.infrastructure.web.controller;

import com.example.taskmanagement.domain.model.TaskPriority;
import com.example.taskmanagement.domain.model.TaskStatus;
import com.example.taskmanagement.domain.port.inbound.TaskManagementUseCase;
import com.example.taskmanagement.infrastructure.web.dto.*;
import com.example.taskmanagement.infrastructure.web.mapper.TaskWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.UUID;

/**
 * Controlador REST para tareas
 */
@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskManagementUseCase taskManagementUseCase;
    private final TaskWebMapper taskWebMapper;

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<TaskListResponse> getAllTasks(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) String status) {
        
        Pageable pageable = PageRequest.of(page - 1, limit);
        TaskStatus taskStatus = status != null ? TaskStatus.valueOf(status.toUpperCase()) : null;
        
        var tasks = taskManagementUseCase.getAllTasks(pageable, taskStatus);
        var response = taskWebMapper.toTaskListResponse(tasks);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable UUID id) {
        var task = taskManagementUseCase.getTaskById(id);
        var response = taskWebMapper.toTaskResponse(task);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
        TaskPriority priority = request.getPriority() != null ? 
                TaskPriority.valueOf(request.getPriority().toString()) : 
                TaskPriority.MEDIUM;
        
        var task = taskManagementUseCase.createTask(
                request.getTitle(),
                request.getDescription(),
                priority,
                UUID.fromString(request.getAssignedToId()),
                request.getDueDate() != null ? request.getDueDate().toLocalDateTime() : null
        );
        
        var response = taskWebMapper.toTaskResponse(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateTaskRequest request) {
        
        TaskStatus status = request.getStatus() != null ? 
                TaskStatus.valueOf(request.getStatus().toString()) : null;
        TaskPriority priority = request.getPriority() != null ? 
                TaskPriority.valueOf(request.getPriority().toString()) : null;
        UUID assignedToId = request.getAssignedToId() != null ? 
                UUID.fromString(request.getAssignedToId()) : null;
        
        var task = taskManagementUseCase.updateTask(
                id,
                request.getTitle(),
                request.getDescription(),
                status,
                priority,
                assignedToId,
                request.getDueDate() != null ? request.getDueDate().toLocalDateTime() : null
        );
        
        var response = taskWebMapper.toTaskResponse(task);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID id) {
        taskManagementUseCase.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}