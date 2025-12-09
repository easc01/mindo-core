package com.mindolabs.mindo.core.auth.controller;

import com.mindolabs.mindo.core.common.security.annotation.HasAuthority;
import com.mindolabs.mindo.core.common.security.constant.Authority;
import com.mindolabs.mindo.core.auth.dto.CreateRoleDTO;
import com.mindolabs.mindo.core.auth.dto.UpdateRoleDTO;
import com.mindolabs.mindo.core.auth.model.Role;
import com.mindolabs.mindo.core.auth.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

@RestController()
@RequestMapping("/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping()
//    @HasAuthority(Authority.ROLE_READ)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<Role> getAllRoles() {
        return this.roleService.findAllRoles();
    }

    @PostMapping()
//    @HasAuthority(Authority.ROLE_CREATE)
    @ResponseStatus(HttpStatus.CREATED)
    public Role createRole(@RequestBody @Valid CreateRoleDTO body) {
        return this.roleService.addRole(body);
    }

    @GetMapping("/{id}")
    @HasAuthority(Authority.ROLE_READ)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Role getRoleById(@PathVariable @Valid String id) {
        return this.roleService.findRoleById(id);
    }

    @PutMapping("/{id}")
    @HasAuthority(Authority.ROLE_UPDATE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Role updateRoleById(@PathVariable String id, @RequestBody @Valid UpdateRoleDTO body) {
        return this.roleService.updateRoleById(id, body);
    }

    @DeleteMapping("/{id}")
    @HasAuthority(Authority.ROLE_DELETE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void deleteRoleById(@PathVariable String id) {
        this.roleService.deleteRoleById(id);
    }
}
