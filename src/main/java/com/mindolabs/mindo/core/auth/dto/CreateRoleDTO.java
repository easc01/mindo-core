package com.mindolabs.mindo.core.auth.dto;

import com.mindolabs.mindo.core.common.security.constant.Authority;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateRoleDTO {
    @NotEmpty(message = "role name is required")
    private String name;

    @NotNull(message = "authorities cannot be null")
    @NotEmpty(message = "authorities cannot be empty")
    private List<Authority> authorities;
}
