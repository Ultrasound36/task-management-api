package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.model.User;
import com.example.taskmanagement.infrastructure.web.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

/**
 * Mapper para DTOs de usuario
 */
@Mapper(componentModel = "spring", uses = {RoleWebMapper.class})
public interface UserWebMapper {

    @Named("userToResponse")
    @Mapping(target = "id", expression = "java(user.getId() != null ? user.getId().toString() : null)")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "fullName", expression = "java(user.getFullName())")
    @Mapping(target = "role", source = "role")
    @Mapping(target = "isActive", source = "active")
    @Mapping(target = "createdAt", expression = "java(mapToOffsetDateTime(user.getCreatedAt()))")
    UserResponse toUserResponse(User user);

    List<UserResponse> toUserResponseList(List<User> users);
    
    default OffsetDateTime mapToOffsetDateTime(java.time.LocalDateTime localDateTime) {
        if (localDateTime == null) return null;
        return localDateTime.atOffset(ZoneOffset.UTC);
    }
}