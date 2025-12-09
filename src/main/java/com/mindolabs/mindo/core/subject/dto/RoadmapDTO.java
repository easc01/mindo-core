package com.mindolabs.mindo.core.subject.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RoadmapDTO {
    private String subject;
    private String description;
    private List<String> roadmap;
}
