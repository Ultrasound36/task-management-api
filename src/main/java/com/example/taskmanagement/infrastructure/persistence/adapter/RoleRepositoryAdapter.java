package com.example.taskmanagement.infrastructure.persistence.adapter;

import com.example.taskmanagement.domain.model.Role;
import com.example.taskmanagement.domain.model.RoleName;
import com.example.taskmanagement.domain.port.outbound.RoleRepository;
import com.example.taskmanagement.infrastructure.persistence.mapper.RoleMapper;
import com.example.taskmanagement.infrastructure.persistence.repository.JpaRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador de RoleRepository
 */
@Component
@RequiredArgsConstructor
public class RoleRepositoryAdapter implements RoleRepository {

    private final JpaRoleRepository jpaRoleRepository;
    private final RoleMapper roleMapper;

    @Override
    public Role save(Role role) {
        var entity = roleMapper.toEntity(role);
        var savedEntity = jpaRoleRepository.save(entity);
        return roleMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Role> findById(UUID id) {
        return jpaRoleRepository.findById(id)
                .map(roleMapper::toDomain);
    }

    @Override
    public Optional<Role> findByName(RoleName name) {
        return jpaRoleRepository.findByName(name)
                .map(roleMapper::toDomain);
    }
}