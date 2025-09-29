package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.model.Role;
import com.example.taskmanagement.infrastructure.web.dto.RoleResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T20:14:47-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class RoleWebMapperImpl implements RoleWebMapper {

    @Override
    public RoleResponse toRoleResponse(Role role) {
        if ( role == null ) {
            return null;
        }

        RoleResponse roleResponse = new RoleResponse();

        roleResponse.setId( role.getId() != null ? role.getId().toString() : null );
        roleResponse.setName( mapRoleName(role.getName()) );
        roleResponse.setDisplayName( role.getName() != null ? role.getName().name() : null );
        roleResponse.setPermissions( role.getPermissions() != null ? role.getPermissions().stream().map(p -> p.getName()).collect(java.util.stream.Collectors.toList()) : java.util.Collections.emptyList() );

        return roleResponse;
    }
}
