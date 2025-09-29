package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.User;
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
public class UserMapperImpl implements UserMapper {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public User toDomain(UserEntity entity) {
        if ( entity == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.id( entity.getId() );
        user.email( entity.getEmail() );
        user.password( entity.getPassword() );
        user.firstName( entity.getFirstName() );
        user.lastName( entity.getLastName() );
        user.role( roleMapper.toDomain( entity.getRole() ) );
        user.active( entity.isActive() );
        user.createdAt( entity.getCreatedAt() );
        user.updatedAt( entity.getUpdatedAt() );

        mapActive( entity, user );

        return user.build();
    }

    @Override
    public UserEntity toEntity(User domain) {
        if ( domain == null ) {
            return null;
        }

        UserEntity.UserEntityBuilder userEntity = UserEntity.builder();

        userEntity.id( domain.getId() );
        userEntity.email( domain.getEmail() );
        userEntity.password( domain.getPassword() );
        userEntity.firstName( domain.getFirstName() );
        userEntity.lastName( domain.getLastName() );
        userEntity.role( roleMapper.toEntity( domain.getRole() ) );
        userEntity.createdAt( domain.getCreatedAt() );
        userEntity.updatedAt( domain.getUpdatedAt() );

        mapActive( domain, userEntity );

        return userEntity.build();
    }

    @Override
    public List<User> toDomainList(List<UserEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<User> list = new ArrayList<User>( entities.size() );
        for ( UserEntity userEntity : entities ) {
            list.add( toDomain( userEntity ) );
        }

        return list;
    }

    @Override
    public List<UserEntity> toEntityList(List<User> domains) {
        if ( domains == null ) {
            return null;
        }

        List<UserEntity> list = new ArrayList<UserEntity>( domains.size() );
        for ( User user : domains ) {
            list.add( toEntity( user ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDomain(User domain, UserEntity entity) {
        if ( domain == null ) {
            return;
        }

        if ( domain.getEmail() != null ) {
            entity.setEmail( domain.getEmail() );
        }
        if ( domain.getPassword() != null ) {
            entity.setPassword( domain.getPassword() );
        }
        if ( domain.getFirstName() != null ) {
            entity.setFirstName( domain.getFirstName() );
        }
        if ( domain.getLastName() != null ) {
            entity.setLastName( domain.getLastName() );
        }
        if ( domain.getRole() != null ) {
            entity.setRole( roleMapper.toEntity( domain.getRole() ) );
        }
        entity.setActive( domain.isActive() );
        if ( domain.getUpdatedAt() != null ) {
            entity.setUpdatedAt( domain.getUpdatedAt() );
        }
    }
}
