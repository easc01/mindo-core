package com.mindolabs.mindo.core.auth.dto;

import com.mindolabs.mindo.core.common.security.constant.Authority;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class UpdateRoleDTO {
    @NotNull(message = "authorities cannot be null")
    @NotEmpty(message = "authorities cannot be empty")
    private List<Authority> authorities;
}
