package com.example.taskmanagement.controller;

import com.example.taskmanagement.infrastructure.web.controller.AuthController;
import com.example.taskmanagement.domain.port.inbound.AuthenticationUseCase;
import com.example.taskmanagement.infrastructure.web.mapper.AuthMapper;
import com.example.taskmanagement.infrastructure.web.mapper.UserWebMapper;
import com.example.taskmanagement.infrastructure.web.dto.LoginRequest;
import com.example.taskmanagement.infrastructure.web.dto.AuthResponse;
import com.example.taskmanagement.infrastructure.web.dto.RegisterRequest;
import com.example.taskmanagement.infrastructure.web.dto.UserResponse;
import com.example.taskmanagement.domain.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

public class AuthControllerTest {

    @InjectMocks
    private AuthController authController;

    @Mock
    private AuthenticationUseCase authenticationUseCase;

    @Mock
    private AuthMapper authMapper;

    @Mock
    private UserWebMapper userWebMapper;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testLogin_Success() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail("usuario@ejemplo.com");
        loginRequest.setPassword("contraseña123");

        // Create mock authentication result
        User mockUser = createMockUser();
        AuthenticationUseCase.AuthenticationResult authResult = new AuthenticationUseCase.AuthenticationResult(
                "mockAccessToken",
                "mockRefreshToken",
                "Bearer",
                3600L,
                mockUser
        );

        AuthResponse mockAuthResponse = new AuthResponse();
        mockAuthResponse.setAccessToken("mockAccessToken");
        mockAuthResponse.setRefreshToken("mockRefreshToken");
        mockAuthResponse.setTokenType("Bearer");
        mockAuthResponse.setExpiresIn(3600);

        // Mock behavior
        when(authenticationUseCase.login(anyString(), anyString())).thenReturn(authResult);
        when(authMapper.toAuthResponse(any(AuthenticationUseCase.AuthenticationResult.class))).thenReturn(mockAuthResponse);

        // Act
        ResponseEntity<AuthResponse> response = authController.login(loginRequest);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("mockAccessToken", response.getBody().getAccessToken());
    }

    @Test
    public void testRegister_Success() {
        // Arrange
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setEmail("newuser@ejemplo.com");
        registerRequest.setPassword("password123");
        registerRequest.setFirstName("John");
        registerRequest.setLastName("Doe");
        registerRequest.setRole(RegisterRequest.RoleEnum.USER);

        User mockUser = createMockUser();
        UserResponse mockUserResponse = new UserResponse();
        mockUserResponse.setEmail("newuser@ejemplo.com");
        mockUserResponse.setFirstName("John");
        mockUserResponse.setLastName("Doe");

        // Mock behavior
        when(authenticationUseCase.register(anyString(), anyString(), anyString(), anyString(), anyString()))
                .thenReturn(mockUser);
        when(userWebMapper.toUserResponse(any(User.class))).thenReturn(mockUserResponse);

        // Act
        ResponseEntity<UserResponse> response = authController.register(registerRequest);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("newuser@ejemplo.com", response.getBody().getEmail());
    }

    private User createMockUser() {
        return User.builder()
                .id(UUID.randomUUID())
                .email("usuario@ejemplo.com")
                .firstName("Test")
                .lastName("User")
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();
    }
}