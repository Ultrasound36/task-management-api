package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.infrastructure.persistence.entity.TaskEntity;
import com.example.taskmanagement.infrastructure.persistence.entity.UserEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T20:14:47-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class TaskMapperImpl implements TaskMapper {

    @Autowired
    private UserMapper userMapper;

    @Override
    public Task toDomain(TaskEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Task.TaskBuilder task = Task.builder();

        task.assignedTo( userMapper.toDomain( entity.getAssignedTo() ) );
        task.createdBy( userMapper.toDomain( entity.getCreatedBy() ) );
        task.id( entity.getId() );
        task.title( entity.getTitle() );
        task.description( entity.getDescription() );
        task.status( entity.getStatus() );
        task.priority( entity.getPriority() );
        task.dueDate( entity.getDueDate() );
        task.completed( entity.isCompleted() );
        task.completedAt( entity.getCompletedAt() );
        task.createdAt( entity.getCreatedAt() );
        task.updatedAt( entity.getUpdatedAt() );

        return task.build();
    }

    @Override
    public TaskEntity toEntity(Task domain) {
        if ( domain == null ) {
            return null;
        }

        TaskEntity.TaskEntityBuilder taskEntity = TaskEntity.builder();

        taskEntity.assignedTo( userMapper.toEntity( domain.getAssignedTo() ) );
        taskEntity.createdBy( userMapper.toEntity( domain.getCreatedBy() ) );
        taskEntity.id( domain.getId() );
        taskEntity.title( domain.getTitle() );
        taskEntity.description( domain.getDescription() );
        taskEntity.status( domain.getStatus() );
        taskEntity.priority( domain.getPriority() );
        taskEntity.dueDate( domain.getDueDate() );
        taskEntity.completed( domain.isCompleted() );
        taskEntity.completedAt( domain.getCompletedAt() );
        taskEntity.createdAt( domain.getCreatedAt() );
        taskEntity.updatedAt( domain.getUpdatedAt() );

        return taskEntity.build();
    }

    @Override
    public List<Task> toDomainList(List<TaskEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<Task> list = new ArrayList<Task>( entities.size() );
        for ( TaskEntity taskEntity : entities ) {
            list.add( toDomain( taskEntity ) );
        }

        return list;
    }

    @Override
    public List<TaskEntity> toEntityList(List<Task> domains) {
        if ( domains == null ) {
            return null;
        }

        List<TaskEntity> list = new ArrayList<TaskEntity>( domains.size() );
        for ( Task task : domains ) {
            list.add( toEntity( task ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDomain(Task domain, TaskEntity entity) {
        if ( domain == null ) {
            return;
        }

        if ( domain.getTitle() != null ) {
            entity.setTitle( domain.getTitle() );
        }
        if ( domain.getDescription() != null ) {
            entity.setDescription( domain.getDescription() );
        }
        if ( domain.getStatus() != null ) {
            entity.setStatus( domain.getStatus() );
        }
        if ( domain.getPriority() != null ) {
            entity.setPriority( domain.getPriority() );
        }
        if ( domain.getAssignedTo() != null ) {
            if ( entity.getAssignedTo() == null ) {
                entity.setAssignedTo( UserEntity.builder().build() );
            }
            userMapper.updateEntityFromDomain( domain.getAssignedTo(), entity.getAssignedTo() );
        }
        if ( domain.getDueDate() != null ) {
            entity.setDueDate( domain.getDueDate() );
        }
        entity.setCompleted( domain.isCompleted() );
        if ( domain.getCompletedAt() != null ) {
            entity.setCompletedAt( domain.getCompletedAt() );
        }
        if ( domain.getUpdatedAt() != null ) {
            entity.setUpdatedAt( domain.getUpdatedAt() );
        }
    }
}
