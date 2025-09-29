package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.domain.model.TaskStatus;
import com.example.taskmanagement.domain.model.TaskPriority;
import com.example.taskmanagement.infrastructure.web.dto.PaginationInfo;
import com.example.taskmanagement.infrastructure.web.dto.TaskListResponse;
import com.example.taskmanagement.infrastructure.web.dto.TaskResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

/**
 * Mapper para DTOs de tarea
 */
@Mapper(componentModel = "spring", uses = {UserWebMapper.class})
public interface TaskWebMapper {

    @Mapping(target = "id", expression = "java(task.getId() != null ? task.getId().toString() : null)")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "status", expression = "java(mapTaskStatus(task.getStatus()))")
    @Mapping(target = "priority", expression = "java(mapTaskPriority(task.getPriority()))")
    @Mapping(target = "assignedTo", source = "assignedTo", qualifiedByName = "userToResponse")
    @Mapping(target = "createdBy", source = "createdBy", qualifiedByName = "userToResponse")
    @Mapping(target = "createdAt", expression = "java(task.getCreatedAt() != null ? task.getCreatedAt().atOffset(java.time.ZoneOffset.UTC) : null)")
    @Mapping(target = "updatedAt", expression = "java(task.getUpdatedAt() != null ? task.getUpdatedAt().atOffset(java.time.ZoneOffset.UTC) : null)")
    @Mapping(target = "dueDate", expression = "java(task.getDueDate() != null ? task.getDueDate().atOffset(java.time.ZoneOffset.UTC) : null)")
    TaskResponse toTaskResponse(Task task);

    List<TaskResponse> toTaskResponseList(List<Task> tasks);
    
    default TaskResponse.StatusEnum mapTaskStatus(TaskStatus status) {
        if (status == null) return null;
        try {
            return TaskResponse.StatusEnum.fromValue(status.name().toLowerCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    
    default TaskResponse.PriorityEnum mapTaskPriority(TaskPriority priority) {
        if (priority == null) return null;
        try {
            return TaskResponse.PriorityEnum.fromValue(priority.name().toLowerCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    
    default JsonNullable<OffsetDateTime> map(java.time.LocalDateTime localDateTime) {
        if (localDateTime == null) return JsonNullable.undefined();
        return JsonNullable.of(localDateTime.atOffset(ZoneOffset.UTC));
    }

    default TaskListResponse toTaskListResponse(Page<Task> taskPage) {
        TaskListResponse response = new TaskListResponse();
        response.setTasks(toTaskResponseList(taskPage.getContent()));
        response.setTotalCount((int) taskPage.getTotalElements());
        
        PaginationInfo pagination = new PaginationInfo();
        pagination.setCurrentPage(taskPage.getNumber() + 1);
        pagination.setTotalPages(taskPage.getTotalPages());
        pagination.setPageSize(taskPage.getSize());
        pagination.setTotalItems((int) taskPage.getTotalElements());
        pagination.setHasNextPage(taskPage.hasNext());
        pagination.setHasPreviousPage(taskPage.hasPrevious());
        
        response.setPagination(pagination);
        
        return response;
    }
}