package com.example.taskmanagement.infrastructure.persistence.adapter;

import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.domain.model.TaskStatus;
import com.example.taskmanagement.domain.port.outbound.TaskRepository;
import com.example.taskmanagement.infrastructure.persistence.mapper.TaskMapper;
import com.example.taskmanagement.infrastructure.persistence.repository.JpaTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador de TaskRepository
 */
@Component
@RequiredArgsConstructor
public class TaskRepositoryAdapter implements TaskRepository {

    private final JpaTaskRepository jpaTaskRepository;
    private final TaskMapper taskMapper;

    @Override
    public Task save(Task task) {
        var entity = taskMapper.toEntity(task);
        var savedEntity = jpaTaskRepository.save(entity);
        return taskMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return jpaTaskRepository.findById(id)
                .map(taskMapper::toDomain);
    }

    @Override
    public Page<Task> findAll(Pageable pageable) {
        return jpaTaskRepository.findAll(pageable)
                .map(taskMapper::toDomain);
    }

    @Override
    public Page<Task> findByStatus(TaskStatus status, Pageable pageable) {
        return jpaTaskRepository.findByStatus(status, pageable)
                .map(taskMapper::toDomain);
    }

    @Override
    public Page<Task> findByAssignedToId(UUID assignedToId, Pageable pageable) {
        return jpaTaskRepository.findByAssignedToId(assignedToId, pageable)
                .map(taskMapper::toDomain);
    }

    @Override
    public Page<Task> findByCreatedById(UUID createdById, Pageable pageable) {
        return jpaTaskRepository.findByCreatedById(createdById, pageable)
                .map(taskMapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        jpaTaskRepository.deleteById(id);
    }

    @Override
    public long countByStatus(TaskStatus status) {
        return jpaTaskRepository.countByStatus(status);
    }
}