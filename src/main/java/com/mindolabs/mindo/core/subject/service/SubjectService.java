package com.mindolabs.mindo.core.subject.service;

import com.mindolabs.mindo.core.subject.dto.CreateSubjectDTO;
import com.mindolabs.mindo.core.subject.dto.RoadmapDTO;
import com.mindolabs.mindo.core.common.ai.service.AIService;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;

@Service
public class SubjectService {
    private final AIService aiService;
    private final ObjectMapper objectMapper;

    private static final String ROADMAP_PROMPT = """
Task: Provide a detailed syllabus for the given subject in strict JSON format, adhering to these guidelines:
    -> Generate an extremely detailed and comprehensive syllabus covering ALL possible topics in the subject.
    -> The syllabus should be in JSON format and consist of the subject name, a very short description of the subject, and a list of topics.
    -> The description should be limited to one or two sentences, providing a concise overview of the subject.
    -> Avoid repeating topics or adding redundant information. Limit each topic to a single line.
    -> Ensure no additional text, explanations, or information outside the JSON structure.
Example:
{{
    "subject": "Software Engineering",
    "description": "The study of software development principles, methodologies, and life cycle models.",
    "syllabus": ["Introduction to software engineering", "Software crises", "Software Life Cycle Model", ...]
}}
Output: Provide only the JSON object as per the format above.
""";

    public SubjectService(AIService aiService, ObjectMapper mapper) {
        this.aiService = aiService;
        this.objectMapper = mapper;
    }

    public RoadmapDTO generateRoadmap(CreateSubjectDTO subjectDTO) {
        try {
            String prompt = ROADMAP_PROMPT + "\nSubject to generate: " + subjectDTO.getSubjectName();
            String response = aiService.query(
                    prompt,
                    "",
                    10000,
                    subjectDTO.getTemperature(),
                    new HashMap<>()
            );
            return objectMapper.readValue(response, RoadmapDTO.class);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to generate roadmap for " + subjectDTO.getSubjectName() + ", " + e.getMessage(), e);
        }
    }


}
