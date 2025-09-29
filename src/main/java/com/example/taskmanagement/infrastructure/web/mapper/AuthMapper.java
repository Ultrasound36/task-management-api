package com.example.taskmanagement.infrastructure.web.mapper;

import com.example.taskmanagement.domain.port.inbound.AuthenticationUseCase;
import com.example.taskmanagement.infrastructure.web.dto.AuthResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper para DTOs de autenticación
 */
@Mapper(componentModel = "spring", uses = {UserWebMapper.class})
public interface AuthMapper {

    @Mapping(target = "user", source = "user", qualifiedByName = "userToResponse")
    @Mapping(target = "accessToken", source = "accessToken")
    @Mapping(target = "refreshToken", source = "refreshToken")
    @Mapping(target = "tokenType", source = "tokenType")
    @Mapping(target = "expiresIn", expression = "java(result.getExpiresIn() != null ? result.getExpiresIn().intValue() : null)")
    AuthResponse toAuthResponse(AuthenticationUseCase.AuthenticationResult result);
}