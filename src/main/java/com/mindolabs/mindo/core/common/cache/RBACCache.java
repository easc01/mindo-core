package com.mindolabs.mindo.core.common.cache;


import com.mindolabs.mindo.core.common.security.constant.Authority;
import com.mindolabs.mindo.core.common.exception.NotFoundException;
import com.mindolabs.mindo.core.auth.repository.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class RBACCache implements ApplicationListener<ApplicationReadyEvent> {
    private final Logger log = LoggerFactory.getLogger(RBACCache.class);
    private final RoleRepository roleRepository;
    private final Map<String, Set<Authority>> roleToAuthorities;

    public RBACCache(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
        this.roleToAuthorities = new ConcurrentHashMap<>();
    }

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        refreshRolesAndAuthorities();
    }

    public void refreshRolesAndAuthorities() {
        roleToAuthorities.clear();

        roleRepository.findAll().forEach(role ->
                roleToAuthorities.put(
                        role.getId(),
                        Set.copyOf(role.getAuthorities())
                )
        );

        log.info("RBAC Cache Loaded: [{}]", roleToAuthorities);
    }

    public boolean hasAuthority(String roleName, Authority authority) {
        Set<Authority> authorities = roleToAuthorities.get(roleName);

        if (authorities == null) {
            throw new NotFoundException("Role does not exist in cache: " + roleName);
        }

        return authorities.contains(authority);
    }


    public Set<String> getAuthoritiesForRoles(Collection<String> roles) {
        if (roles == null || roles.isEmpty()) return Set.of();

        return roles.stream()
                .flatMap(role -> {
                    Set<Authority> auths = roleToAuthorities.get(role);
                    return auths == null ? Stream.<Authority>empty() : auths.stream();
                })
                .map(Enum::name)
                .collect(Collectors.toSet());
    }

    public Set<SimpleGrantedAuthority> getGrantedAuthoritiesForRoles(Collection<String> roles) {
        return getAuthoritiesForRoles(roles).stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toSet());
    }
}
