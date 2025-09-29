package com.example.taskmanagement.application.service;

import com.example.taskmanagement.domain.exception.EntityAlreadyExistsException;
import com.example.taskmanagement.domain.exception.EntityNotFoundException;
import com.example.taskmanagement.domain.exception.InvalidCredentialsException;
import com.example.taskmanagement.domain.model.Role;
import com.example.taskmanagement.domain.model.RoleName;
import com.example.taskmanagement.domain.model.User;
import com.example.taskmanagement.domain.port.inbound.AuthenticationUseCase;
import com.example.taskmanagement.domain.port.outbound.JwtTokenProvider;
import com.example.taskmanagement.domain.port.outbound.PasswordEncoder;
import com.example.taskmanagement.domain.port.outbound.RoleRepository;
import com.example.taskmanagement.domain.port.outbound.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Servicio de aplicación para autenticación
 */
@Service
@RequiredArgsConstructor
@Transactional
public class AuthenticationService implements AuthenticationUseCase {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public AuthenticationResult login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        if (!user.isActive()) {
            throw new InvalidCredentialsException();
        }

        String accessToken = jwtTokenProvider.generateAccessToken(user);
        String refreshToken = jwtTokenProvider.generateRefreshToken(user);
        Long expiresIn = jwtTokenProvider.getExpirationFromToken(accessToken);

        return new AuthenticationResult(accessToken, refreshToken, "Bearer", expiresIn, user);
    }

    @Override
    public User register(String email, String password, String firstName, String lastName, String roleName) {
        if (userRepository.existsByEmail(email)) {
            throw new EntityAlreadyExistsException("User", email);
        }

        // Si no se proporciona rol, usar USER por defecto
        String effectiveRoleName = (roleName != null && !roleName.trim().isEmpty()) ? roleName : "USER";
        RoleName roleNameEnum = RoleName.valueOf(effectiveRoleName.toUpperCase());
        Role role = roleRepository.findByName(roleNameEnum)
                .orElseThrow(() -> new EntityNotFoundException("Role", effectiveRoleName));

        User user = User.builder()
                .id(UUID.randomUUID())
                .email(email)
                .password(passwordEncoder.encode(password))
                .firstName(firstName)
                .lastName(lastName)
                .role(role)
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return userRepository.save(user);
    }

    @Override
    public AuthenticationResult refreshToken(String refreshToken) {
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            throw new InvalidCredentialsException();
        }

        String userId = jwtTokenProvider.getUserIdFromToken(refreshToken);
        User user = userRepository.findById(UUID.fromString(userId))
                .orElseThrow(() -> new EntityNotFoundException("User", userId));

        String newAccessToken = jwtTokenProvider.generateAccessToken(user);
        String newRefreshToken = jwtTokenProvider.generateRefreshToken(user);
        Long expiresIn = jwtTokenProvider.getExpirationFromToken(newAccessToken);

        return new AuthenticationResult(newAccessToken, newRefreshToken, "Bearer", expiresIn, user);
    }
}