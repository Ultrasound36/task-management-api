package com.example.taskmanagement.infrastructure.persistence.mapper;

import com.example.taskmanagement.domain.model.Permission;
import com.example.taskmanagement.infrastructure.persistence.entity.PermissionEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T20:14:47-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class PermissionMapperImpl implements PermissionMapper {

    @Override
    public Permission toDomain(PermissionEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Permission.PermissionBuilder permission = Permission.builder();

        permission.id( entity.getId() );
        permission.name( entity.getName() );
        permission.resource( entity.getResource() );
        permission.action( entity.getAction() );

        return permission.build();
    }

    @Override
    public PermissionEntity toEntity(Permission domain) {
        if ( domain == null ) {
            return null;
        }

        PermissionEntity.PermissionEntityBuilder permissionEntity = PermissionEntity.builder();

        permissionEntity.id( domain.getId() );
        permissionEntity.name( domain.getName() );
        permissionEntity.resource( domain.getResource() );
        permissionEntity.action( domain.getAction() );

        return permissionEntity.build();
    }

    @Override
    public List<Permission> toDomainList(List<PermissionEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<Permission> list = new ArrayList<Permission>( entities.size() );
        for ( PermissionEntity permissionEntity : entities ) {
            list.add( toDomain( permissionEntity ) );
        }

        return list;
    }

    @Override
    public List<PermissionEntity> toEntityList(List<Permission> domains) {
        if ( domains == null ) {
            return null;
        }

        List<PermissionEntity> list = new ArrayList<PermissionEntity>( domains.size() );
        for ( Permission permission : domains ) {
            list.add( toEntity( permission ) );
        }

        return list;
    }
}
