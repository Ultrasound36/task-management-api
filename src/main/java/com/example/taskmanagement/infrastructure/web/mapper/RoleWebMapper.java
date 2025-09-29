package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.model.Role;
import com.example.taskmanagement.infrastructure.web.dto.RoleResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Collections;


@Mapper(componentModel = "spring")
public interface RoleWebMapper {

    @Mapping(target = "id", expression = "java(role.getId() != null ? role.getId().toString() : null)")
    @Mapping(target = "name", expression = "java(mapRoleName(role.getName()))")
    @Mapping(target = "displayName", expression = "java(role.getName() != null ? role.getName().name() : null)")
    @Mapping(target = "permissions", expression = "java(role.getPermissions() != null ? role.getPermissions().stream().map(p -> p.getName()).collect(java.util.stream.Collectors.toList()) : java.util.Collections.emptyList())")
    RoleResponse toRoleResponse(Role role);
    
    default RoleResponse.NameEnum mapRoleName(com.example.taskmanagement.domain.model.RoleName roleName) {
        if (roleName == null) return null;
        try {
            return RoleResponse.NameEnum.fromValue(roleName.name().toLowerCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}