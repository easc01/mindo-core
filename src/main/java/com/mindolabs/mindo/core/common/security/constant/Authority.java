package com.mindolabs.mindo.core.common.security.constant;

public enum Authority {
    // users operations
    ROLE_READ,
    ROLE_CREATE,
    ROLE_UPDATE,
    ROLE_DELETE,

    // users operations
    USER_READ,
    USER_CREATE,
    USER_UPDATE,
    USER_DELETE,

    // subject operations
    SUBJECT_CREATE,
    SUBJECT_SELF_READ,
    SUBJECT_ALL_READ,
    SUBJECT_SELF_UPDATE,
    SUBJECT_ALL_UPDATE,
    SUBJECT_SELF_DELETE,
    SUBJECT_ALL_DELETE,

    // quiz operations
    QUIZ_CREATE,
    QUIZ_SELF_READ,
    QUIZ_ALL_READ,
    QUIZ_SELF_UPDATE,
    QUIZ_ALL_UPDATE,
    QUIZ_SELF_DELETE,
    QUIZ_ALL_DELETE,
}
