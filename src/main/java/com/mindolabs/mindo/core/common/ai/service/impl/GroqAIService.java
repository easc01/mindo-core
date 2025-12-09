package com.mindolabs.mindo.core.common.ai.service.impl;

import com.mindolabs.mindo.core.common.ai.service.AIService;
import groq4j.builders.ChatCompletionRequestBuilder;
import groq4j.services.ChatService;
import groq4j.services.ChatServiceImpl;
import groq4j.models.common.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GroqAIService implements AIService {
    private final String modelName;
    private final ChatService client;

    public GroqAIService(
            @Value("${groq.api.secret-key}") String secretKey,
            @Value("${groq.api.model}") String modelName
    ) {
        this.modelName = modelName;
        this.client = ChatServiceImpl.create(secretKey);
    }

    @Override
    public String query(String prompt, String systemMessage, int maxTokens, double temperature, Map<String, Object> additionalParams) {
        var request = ChatCompletionRequestBuilder.create(modelName)
                .userMessage(prompt)
                .systemMessage(systemMessage)
                .temperature(temperature)
                .maxCompletionTokens(maxTokens)
                .build();

        var response = client.createCompletion(request);
        System.out.println(response.choices().getFirst().message().content().orElse(""));
        return response.choices().getFirst().message().content().orElse("");
    }

}
