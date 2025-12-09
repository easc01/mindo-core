package com.mindolabs.mindo.core.common.ai.service;

import java.util.Map;

public interface AIService {

    /**
     * Generate a text completion from a given prompt.
     *
     * @param prompt the input prompt for the LLM
     * @param systemMessage the system message for the LLM
     * @param maxTokens the maximum number of tokens to generate
     * @param temperature sampling temperature for generation (0.0-1.0)
     * @param additionalParams optional parameters for the model (e.g., stop sequences)
     * @return generated text as a string
     */
    String query(String prompt, String systemMessage, int maxTokens, double temperature, Map<String, Object> additionalParams);

}
