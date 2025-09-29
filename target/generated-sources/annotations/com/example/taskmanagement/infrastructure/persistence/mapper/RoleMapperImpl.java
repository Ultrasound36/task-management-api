package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.Role;
import com.example.taskmanagement.infrastructure.persistence.entity.RoleEntity;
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
public class RoleMapperImpl implements RoleMapper {

    @Autowired
    private PermissionMapper permissionMapper;

    @Override
    public Role toDomain(RoleEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Role.RoleBuilder role = Role.builder();

        role.permissions( permissionMapper.toDomainList( entity.getPermissions() ) );
        role.id( entity.getId() );
        role.name( entity.getName() );
        role.displayName( entity.getDisplayName() );
        role.description( entity.getDescription() );
        role.createdAt( entity.getCreatedAt() );

        return role.build();
    }

    @Override
    public RoleEntity toEntity(Role domain) {
        if ( domain == null ) {
            return null;
        }

        RoleEntity.RoleEntityBuilder roleEntity = RoleEntity.builder();

        roleEntity.permissions( permissionMapper.toEntityList( domain.getPermissions() ) );
        roleEntity.id( domain.getId() );
        roleEntity.name( domain.getName() );
        roleEntity.displayName( domain.getDisplayName() );
        roleEntity.description( domain.getDescription() );
        roleEntity.createdAt( domain.getCreatedAt() );

        return roleEntity.build();
    }

    @Override
    public List<Role> toDomainList(List<RoleEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<Role> list = new ArrayList<Role>( entities.size() );
        for ( RoleEntity roleEntity : entities ) {
            list.add( toDomain( roleEntity ) );
        }

        return list;
    }

    @Override
    public List<RoleEntity> toEntityList(List<Role> domains) {
        if ( domains == null ) {
            return null;
        }

        List<RoleEntity> list = new ArrayList<RoleEntity>( domains.size() );
        for ( Role role : domains ) {
            list.add( toEntity( role ) );
        }

        return list;
    }
}
