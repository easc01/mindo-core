package com.mindolabs.mindo.core.user.service;

import com.mindolabs.mindo.core.common.cache.RBACCache;
import com.mindolabs.mindo.core.user.dto.UserDataDTO;
import com.mindolabs.mindo.core.user.model.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final UserService userService;
    private final RBACCache rbacCache;

    public AppUserDetailsService(UserService userService, RBACCache rbacCache) {
        this.userService = userService;
        this.rbacCache = rbacCache;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDataDTO user = userService.getUserById(username);
        Set<SimpleGrantedAuthority> authorities = rbacCache.getGrantedAuthoritiesForRoles(user.getRoles());
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getId())
                .authorities(authorities)
                .build();
    }
}
