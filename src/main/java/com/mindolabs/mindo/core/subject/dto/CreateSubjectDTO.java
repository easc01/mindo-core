package com.mindolabs.mindo.core.subject.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSubjectDTO {
    @NotEmpty(message = "required")
    private String subjectName;

    @NotNull(message = "required")
    private Integer temperature;
}
