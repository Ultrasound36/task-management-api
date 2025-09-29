package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.User;
import com.example.taskmanagement.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.*;

import java.util.List;

/**
 * Mapper entre User y UserEntity
 */
@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface UserMapper {

    User toDomain(UserEntity entity);

    UserEntity toEntity(User domain);

    // Mapeo manual para el campo active usando AfterMapping
    @AfterMapping
    default void mapActive(UserEntity entity, @MappingTarget User.UserBuilder userBuilder) {
        userBuilder.active(entity.isActive());
    }

    @AfterMapping
    default void mapActive(User domain, @MappingTarget UserEntity.UserEntityBuilder entityBuilder) {
        entityBuilder.isActive(domain.isActive());
    }

    List<User> toDomainList(List<UserEntity> entities);

    List<UserEntity> toEntityList(List<User> domains);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromDomain(User domain, @MappingTarget UserEntity entity);
}