package com.mindolabs.mindo.core.quiz.service;

import com.mindolabs.mindo.core.quiz.dto.QuizDTO;
import com.mindolabs.mindo.core.common.ai.service.AIService;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;

@Service
public class QuizService {
    private final AIService aiService;
    private final ObjectMapper objectMapper;

    private static final String QUIZ_PROMPT = """
                Generate {questionCount} multiple-choice questions on the topic "{topicName}".
                Each question must have exactly 4 answer options labeled A-D, and only one correct option.
                The output must be in this exact JSON format:
                {
                  "topicName": "...",
                  "questions": [
                    {
                      "questionNumber": 1,
                      "question": "...",
                      "options": [
                        {"label": "A", "option": "..."},
                        {"label": "B", "option": "..."},
                        {"label": "C", "option": "..."},
                        {"label": "D", "option": "..."}
                      ],
                      "correctOption": "A"
                    }
                  ]
                }
                Only return valid JSON. Do not include explanations or markdown.
            """;

    public QuizService(AIService aiService, ObjectMapper mapper) {
        this.aiService = aiService;
        this.objectMapper = mapper;
    }


    public QuizDTO generateQuiz(String topicName) {
        try {
            String prompt = QUIZ_PROMPT
                    .replace("{topicName}", topicName)
                    .replace("{questionCount}", String.valueOf(5));
            String response = aiService.query(
                    prompt,
                    "You are an expert in creating multiple choice questions for any subject, as well as you possess the knowledge of all subjects to create the best MCQ type questions.",
                    2000,
                    0.5,
                    new HashMap<>()
            );
            return objectMapper.readValue(response, QuizDTO.class);

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate quiz for topic " + topicName, e);
        }
    }

}
