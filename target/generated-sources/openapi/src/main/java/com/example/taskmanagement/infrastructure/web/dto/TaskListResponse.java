package com.example.taskmanagement.infrastructure.web.dto;

import java.net.URI;
import java.util.Objects;
import com.example.taskmanagement.infrastructure.web.dto.PaginationInfo;
import com.example.taskmanagement.infrastructure.web.dto.TaskResponse;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * TaskListResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-09-29T20:14:44.170445700-03:00[America/Santiago]")
public class TaskListResponse {

  @Valid
  private List<@Valid TaskResponse> tasks;

  private PaginationInfo pagination;

  private Integer totalCount;

  public TaskListResponse tasks(List<@Valid TaskResponse> tasks) {
    this.tasks = tasks;
    return this;
  }

  public TaskListResponse addTasksItem(TaskResponse tasksItem) {
    if (this.tasks == null) {
      this.tasks = new ArrayList<>();
    }
    this.tasks.add(tasksItem);
    return this;
  }

  /**
   * Get tasks
   * @return tasks
  */
  @Valid 
  @Schema(name = "tasks", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("tasks")
  public List<@Valid TaskResponse> getTasks() {
    return tasks;
  }

  public void setTasks(List<@Valid TaskResponse> tasks) {
    this.tasks = tasks;
  }

  public TaskListResponse pagination(PaginationInfo pagination) {
    this.pagination = pagination;
    return this;
  }

  /**
   * Get pagination
   * @return pagination
  */
  @Valid 
  @Schema(name = "pagination", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("pagination")
  public PaginationInfo getPagination() {
    return pagination;
  }

  public void setPagination(PaginationInfo pagination) {
    this.pagination = pagination;
  }

  public TaskListResponse totalCount(Integer totalCount) {
    this.totalCount = totalCount;
    return this;
  }

  /**
   * Get totalCount
   * @return totalCount
  */
  
  @Schema(name = "totalCount", example = "150", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalCount")
  public Integer getTotalCount() {
    return totalCount;
  }

  public void setTotalCount(Integer totalCount) {
    this.totalCount = totalCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaskListResponse taskListResponse = (TaskListResponse) o;
    return Objects.equals(this.tasks, taskListResponse.tasks) &&
        Objects.equals(this.pagination, taskListResponse.pagination) &&
        Objects.equals(this.totalCount, taskListResponse.totalCount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tasks, pagination, totalCount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaskListResponse {\n");
    sb.append("    tasks: ").append(toIndentedString(tasks)).append("\n");
    sb.append("    pagination: ").append(toIndentedString(pagination)).append("\n");
    sb.append("    totalCount: ").append(toIndentedString(totalCount)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

