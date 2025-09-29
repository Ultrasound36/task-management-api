package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.model.Task;
import com.example.taskmanagement.infrastructure.web.dto.TaskResponse;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T20:14:46-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class TaskWebMapperImpl implements TaskWebMapper {

    @Autowired
    private UserWebMapper userWebMapper;

    @Override
    public TaskResponse toTaskResponse(Task task) {
        if ( task == null ) {
            return null;
        }

        TaskResponse taskResponse = new TaskResponse();

        taskResponse.setTitle( task.getTitle() );
        taskResponse.setDescription( task.getDescription() );
        taskResponse.setAssignedTo( userWebMapper.toUserResponse( task.getAssignedTo() ) );
        taskResponse.setCreatedBy( userWebMapper.toUserResponse( task.getCreatedBy() ) );
        taskResponse.setCompleted( task.isCompleted() );
        taskResponse.setCompletedAt( map( task.getCompletedAt() ) );

        taskResponse.setId( task.getId() != null ? task.getId().toString() : null );
        taskResponse.setStatus( mapTaskStatus(task.getStatus()) );
        taskResponse.setPriority( mapTaskPriority(task.getPriority()) );
        taskResponse.setCreatedAt( task.getCreatedAt() != null ? task.getCreatedAt().atOffset(java.time.ZoneOffset.UTC) : null );
        taskResponse.setUpdatedAt( task.getUpdatedAt() != null ? task.getUpdatedAt().atOffset(java.time.ZoneOffset.UTC) : null );
        taskResponse.setDueDate( task.getDueDate() != null ? task.getDueDate().atOffset(java.time.ZoneOffset.UTC) : null );

        return taskResponse;
    }

    @Override
    public List<TaskResponse> toTaskResponseList(List<Task> tasks) {
        if ( tasks == null ) {
            return null;
        }

        List<TaskResponse> list = new ArrayList<TaskResponse>( tasks.size() );
        for ( Task task : tasks ) {
            list.add( toTaskResponse( task ) );
        }

        return list;
    }
}
