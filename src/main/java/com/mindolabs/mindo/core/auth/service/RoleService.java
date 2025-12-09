package com.mindolabs.mindo.core.auth.service;

import com.mindolabs.mindo.core.common.cache.RBACCache;
import com.mindolabs.mindo.core.auth.dto.CreateRoleDTO;
import com.mindolabs.mindo.core.auth.dto.UpdateRoleDTO;
import com.mindolabs.mindo.core.common.exception.ConflictException;
import com.mindolabs.mindo.core.common.exception.NotFoundException;
import com.mindolabs.mindo.core.auth.model.Role;
import com.mindolabs.mindo.core.auth.repository.RoleRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {
    private final RBACCache rbacCache;
    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository, RBACCache rbacCache) {
        this.roleRepository = roleRepository;
        this.rbacCache = rbacCache;
    }

    public List<Role> findAllRoles() {
        return this.roleRepository.findAll();
    }

    public Role addRole(CreateRoleDTO roleDTO) {
        Role role = Role.builder()
                .id(roleDTO.getName())
                .authorities(roleDTO.getAuthorities())
                .build();

        try {
            role = this.roleRepository.insert(role);
            rbacCache.refreshRolesAndAuthorities();
            return role;

        } catch (DuplicateKeyException e) {
            throw new ConflictException("role name already exists");
        }
    }

    public Role findRoleById(String id) {
        return this.roleRepository.findById(id).orElseThrow(() ->
                new NotFoundException("role not found"));
    }

    public Role updateRoleById(String id, UpdateRoleDTO body) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("role not found with id: " + id));

        role.setAuthorities(body.getAuthorities());
        role = roleRepository.save(role);
        rbacCache.refreshRolesAndAuthorities();
        return role;
    }

    public void deleteRoleById(String id) {
        this.roleRepository.deleteById(id);
        rbacCache.refreshRolesAndAuthorities();
    }
}
