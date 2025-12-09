package com.mindolabs.mindo.core.subject.controller;

import com.mindolabs.mindo.core.common.security.annotation.HasAuthority;
import com.mindolabs.mindo.core.common.security.constant.Authority;
import com.mindolabs.mindo.core.subject.dto.CreateSubjectDTO;
import com.mindolabs.mindo.core.subject.dto.RoadmapDTO;
import com.mindolabs.mindo.core.subject.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping
    @HasAuthority(Authority.SUBJECT_CREATE)
    public RoadmapDTO createSubject(@RequestBody @Valid CreateSubjectDTO body) {
        return this.subjectService.generateRoadmap(body);
    }

}
