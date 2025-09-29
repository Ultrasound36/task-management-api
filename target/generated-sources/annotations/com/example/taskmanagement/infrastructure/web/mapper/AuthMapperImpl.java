package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.port.inbound.AuthenticationUseCase;
import com.example.taskmanagement.infrastructure.web.dto.AuthResponse;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-29T20:14:47-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class AuthMapperImpl implements AuthMapper {

    @Autowired
    private UserWebMapper userWebMapper;

    @Override
    public AuthResponse toAuthResponse(AuthenticationUseCase.AuthenticationResult result) {
        if ( result == null ) {
            return null;
        }

        AuthResponse authResponse = new AuthResponse();

        authResponse.setUser( userWebMapper.toUserResponse( result.getUser() ) );
        authResponse.setAccessToken( result.getAccessToken() );
        authResponse.setRefreshToken( result.getRefreshToken() );
        authResponse.setTokenType( result.getTokenType() );

        authResponse.setExpiresIn( result.getExpiresIn() != null ? result.getExpiresIn().intValue() : null );

        return authResponse;
    }
}
