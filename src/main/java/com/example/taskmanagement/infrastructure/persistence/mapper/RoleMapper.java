package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.Role;
import com.example.taskmanagement.infrastructure.persistence.entity.RoleEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Mapper entre Role y RoleEntity
 */
@Mapper(componentModel = "spring", uses = {PermissionMapper.class})
public interface RoleMapper {

    @Mapping(target = "permissions", source = "permissions")
    Role toDomain(RoleEntity entity);

    @Mapping(target = "permissions", source = "permissions")
    RoleEntity toEntity(Role domain);

    List<Role> toDomainList(List<RoleEntity> entities);

    List<RoleEntity> toEntityList(List<Role> domains);
}