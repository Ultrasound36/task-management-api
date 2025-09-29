package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.Permission;
import com.example.taskmanagement.infrastructure.persistence.entity.PermissionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Mapper entre Permission y PermissionEntity
 */
@Mapper(componentModel = "spring")
public interface PermissionMapper {

    Permission toDomain(PermissionEntity entity);

    @Mapping(target = "role", ignore = true)
    PermissionEntity toEntity(Permission domain);

    List<Permission> toDomainList(List<PermissionEntity> entities);

    List<PermissionEntity> toEntityList(List<Permission> domains);
}