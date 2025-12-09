package com.mindolabs.mindo.core.common.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.*;
import org.springframework.data.domain.Persistable;

import java.time.Instant;

@Getter
@Setter
@SuperBuilder
public abstract class BaseDocument<T> implements Persistable<T> {
    @Id
    private T id;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    @LastModifiedBy
    private String updatedBy;

    @CreatedBy
    private String createdBy;

    protected BaseDocument() {
    }

    @Override
    @JsonIgnore
    public boolean isNew() {
        return this.getCreatedAt() == null;
    }

}
