package com.mindolabs.mindo.core.common.ai.service.impl;

import com.mindolabs.mindo.core.common.ai.service.AIService;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OpenAIService implements AIService {
    private final String modelName;
    private final OpenAIClient client;

    public OpenAIService(
            @Value("${openai.api.key}") String apiKey,
            @Value("${openai.api.model}") String modelName
    ) {
        this.modelName = modelName;
        this.client = OpenAIOkHttpClient.fromApiKey(apiKey);
    }

    @Override
    public String query(String prompt, String systemMessage, int maxTokens, double temperature, Map<String, Object> additionalParams) {
        var params = ResponseCreateParams.builder()
                .input(prompt)
                .model(ChatModel.GPT_4_1) // Replace with your desired model
                .temperature(temperature)
                .maxTokens(maxTokens)
                .build();

        Response response = client.responses().create(params);
        return response.choices().get(0).text();
    }
}
