package com.example.taskmanagement.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidad Task del dominio
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    
    private UUID id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private User assignedTo;
    private User createdBy;
    private LocalDateTime dueDate;
    private boolean completed;
    private LocalDateTime completedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public void complete() {
        this.completed = true;
        this.status = TaskStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateStatus(TaskStatus newStatus) {
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
        
        if (TaskStatus.COMPLETED.equals(newStatus) && !this.completed) {
            complete();
        } else if (!TaskStatus.COMPLETED.equals(newStatus) && this.completed) {
            this.completed = false;
            this.completedAt = null;
        }
    }
    
    public boolean isOverdue() {
        return dueDate != null && 
               LocalDateTime.now().isAfter(dueDate) && 
               !completed;
    }
}