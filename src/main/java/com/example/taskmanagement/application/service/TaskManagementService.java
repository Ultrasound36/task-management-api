package com.example.taskmanagement.application.service;

import com.example.taskmanagement.domain.exception.EntityNotFoundException;
import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.domain.model.TaskPriority;
import com.example.taskmanagement.domain.model.TaskStatus;
import com.example.taskmanagement.domain.model.User;
import com.example.taskmanagement.domain.port.inbound.TaskManagementUseCase;
import com.example.taskmanagement.domain.port.outbound.TaskRepository;
import com.example.taskmanagement.domain.port.outbound.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Servicio de aplicación para gestión de tareas
 */
@Service
@RequiredArgsConstructor
@Transactional
public class TaskManagementService implements TaskManagementUseCase {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<Task> getAllTasks(Pageable pageable, TaskStatus status) {
        if (status != null) {
            return taskRepository.findByStatus(status, pageable);
        }
        return taskRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Task getTaskById(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task", id.toString()));
    }

    @Override
    public Task createTask(String title, String description, TaskPriority priority, UUID assignedToId, LocalDateTime dueDate) {
        User createdBy = getCurrentUser();
        User assignedTo = null;
        
        if (assignedToId != null) {
            assignedTo = userRepository.findById(assignedToId)
                    .orElseThrow(() -> new EntityNotFoundException("User", assignedToId.toString()));
        }

        Task task = Task.builder()
                .id(UUID.randomUUID())
                .title(title)
                .description(description)
                .status(TaskStatus.PENDING)
                .priority(priority != null ? priority : TaskPriority.MEDIUM)
                .assignedTo(assignedTo)
                .createdBy(createdBy)
                .dueDate(dueDate)
                .completed(false)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(UUID id, String title, String description, TaskStatus status, TaskPriority priority, UUID assignedToId, LocalDateTime dueDate) {
        Task task = getTaskById(id);
        
        if (title != null) {
            task.setTitle(title);
        }
        if (description != null) {
            task.setDescription(description);
        }
        if (status != null) {
            task.updateStatus(status);
        }
        if (priority != null) {
            task.setPriority(priority);
        }
        if (assignedToId != null) {
            User assignedTo = userRepository.findById(assignedToId)
                    .orElseThrow(() -> new EntityNotFoundException("User", assignedToId.toString()));
            task.setAssignedTo(assignedTo);
        }
        if (dueDate != null) {
            task.setDueDate(dueDate);
        }
        
        task.setUpdatedAt(LocalDateTime.now());
        
        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(UUID id) {
        Task task = getTaskById(id);
        taskRepository.deleteById(task.getId());
    }

    @Override
    public Task completeTask(UUID id) {
        Task task = getTaskById(id);
        task.complete();
        return taskRepository.save(task);
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userId = authentication.getName();
        
        return userRepository.findById(UUID.fromString(userId))
                .orElseThrow(() -> new EntityNotFoundException("User", userId));
    }
}