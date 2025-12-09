package com.mindolabs.mindo.core.common.security.handler;

import com.mindolabs.mindo.core.common.security.constant.Authority;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Component("authorityChecker")
public class AuthorityChecker {

    public boolean hasAuthority(Authority required) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return false;

        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(authName -> authName.equals(required.name()));
    }

    public boolean hasAnyAuthority(Authority[] required) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return false;
        Set<String> userAuthorities = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());
        return Arrays.stream(required).anyMatch(a -> userAuthorities.contains(a.name()));
    }

    public boolean hasAllAuthorities(Authority[] required) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return false;
        Set<String> userAuthorities = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());
        return Arrays.stream(required).allMatch(a -> userAuthorities.contains(a.name()));
    }
}
