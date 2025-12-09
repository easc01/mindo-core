package com.mindolabs.mindo.core.common.security.handler;

import com.mindolabs.mindo.core.common.security.annotation.HasAllAuthorities;
import com.mindolabs.mindo.core.common.security.annotation.HasAnyAuthority;
import com.mindolabs.mindo.core.common.security.annotation.HasAuthority;
import com.mindolabs.mindo.core.common.security.constant.Authority;
import com.mindolabs.mindo.core.common.constant.Messages;
import com.mindolabs.mindo.core.common.exception.ForbiddenException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class AuthorityAspect {

    private final AuthorityChecker authorityChecker;

    public AuthorityAspect(AuthorityChecker authorityChecker) {
        this.authorityChecker = authorityChecker;
    }

    @Before("@annotation(hasAuthority)")
    public void checkAuthority(JoinPoint joinPoint, HasAuthority hasAuthority) {
        Authority required = hasAuthority.value();
        if (!authorityChecker.hasAuthority(required)) {
            throw new ForbiddenException(Messages.FORBIDDEN_RESOURCE);
        }
    }

    @Before("@annotation(hasAny)")
    public void checkAny(JoinPoint joinPoint, HasAnyAuthority hasAny) {
        Authority[] required = hasAny.value();
        if (!authorityChecker.hasAnyAuthority(required)) {
            throw new ForbiddenException(Messages.FORBIDDEN_RESOURCE);
        }
    }

    @Before("@annotation(hasAll)")
    public void checkAll(JoinPoint joinPoint, HasAllAuthorities hasAll) {
        Authority[] required = hasAll.value();
        if (!authorityChecker.hasAllAuthorities(required)) {
            throw new ForbiddenException(Messages.FORBIDDEN_RESOURCE);
        }
    }
}
