package com.image.aiverifier.service;

import com.image.aiverifier.model.OpenAIRequest;
import com.image.aiverifier.model.OpenAIResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class OpenAIService {

    @Value("${openai.api.key}")
    private String openaiApiKey;

    @Value("${openai.model}")
    private String openaiModel;

    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";

    public String askQuestion(String userPrompt) {

        RestTemplate restTemplate = new RestTemplate();

        OpenAIRequest request = new OpenAIRequest(
                openaiModel,
                List.of(new OpenAIRequest.Message("user", userPrompt))
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openaiApiKey);

        HttpEntity<OpenAIRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<OpenAIResponse> response =
                restTemplate.exchange(OPENAI_URL, HttpMethod.POST, entity, OpenAIResponse.class);

        if (response.getBody() != null && !response.getBody().getChoices().isEmpty()) {
            return response.getBody().getChoices().get(0).getMessage().getContent();
        } else {
            return "No response from OpenAI.";
        }
    }
}
