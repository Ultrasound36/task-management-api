package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.infrastructure.persistence.entity.TaskEntity;
import org.mapstruct.*;

import java.util.List;

/**
 * Mapper entre Task y TaskEntity
 */
@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface TaskMapper {

    @Mapping(target = "assignedTo", source = "assignedTo")
    @Mapping(target = "createdBy", source = "createdBy")
    Task toDomain(TaskEntity entity);

    @Mapping(target = "assignedTo", source = "assignedTo")
    @Mapping(target = "createdBy", source = "createdBy")
    TaskEntity toEntity(Task domain);

    List<Task> toDomainList(List<TaskEntity> entities);

    List<TaskEntity> toEntityList(List<Task> domains);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    void updateEntityFromDomain(Task domain, @MappingTarget TaskEntity entity);
}