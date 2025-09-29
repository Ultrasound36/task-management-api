package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.model.User;
import com.example.taskmanagement.infrastructure.web.dto.UserResponse;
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
public class UserWebMapperImpl implements UserWebMapper {

    @Autowired
    private RoleWebMapper roleWebMapper;

    @Override
    public UserResponse toUserResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponse userResponse = new UserResponse();

        userResponse.setEmail( user.getEmail() );
        userResponse.setFirstName( user.getFirstName() );
        userResponse.setLastName( user.getLastName() );
        userResponse.setRole( roleWebMapper.toRoleResponse( user.getRole() ) );
        userResponse.setIsActive( user.isActive() );

        userResponse.setId( user.getId() != null ? user.getId().toString() : null );
        userResponse.setFullName( user.getFullName() );
        userResponse.setCreatedAt( mapToOffsetDateTime(user.getCreatedAt()) );

        return userResponse;
    }

    @Override
    public List<UserResponse> toUserResponseList(List<User> users) {
        if ( users == null ) {
            return null;
        }

        List<UserResponse> list = new ArrayList<UserResponse>( users.size() );
        for ( User user : users ) {
            list.add( userToUserResponse( user ) );
        }

        return list;
    }

    protected UserResponse userToUserResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponse userResponse = new UserResponse();

        if ( user.getId() != null ) {
            userResponse.setId( user.getId().toString() );
        }
        userResponse.setEmail( user.getEmail() );
        userResponse.setFirstName( user.getFirstName() );
        userResponse.setLastName( user.getLastName() );
        userResponse.setFullName( user.getFullName() );
        userResponse.setRole( roleWebMapper.toRoleResponse( user.getRole() ) );
        userResponse.setCreatedAt( mapToOffsetDateTime( user.getCreatedAt() ) );

        return userResponse;
    }
}
