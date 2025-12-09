package com.mindolabs.mindo.core.common.security.annotation;

import com.mindolabs.mindo.core.common.security.constant.Authority;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface HasAllAuthorities {
    Authority[] value();
}
