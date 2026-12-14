
package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.demo.entity.ChatMessage;

@Service
public class GeminiService {

    private final RestClient restClient;
    private final String model;

    public GeminiService(
            RestClient.Builder builder,
            @Value("${gemini.api.url}") String apiUrl,
            @Value("${gemini.api.key}") String apiKey,
            @Value("${gemini.model}") String model) {

        this.model = model;

        this.restClient = builder
                .baseUrl(apiUrl)
                .defaultHeader("x-goog-api-key", apiKey)
                .defaultHeader(
                        "Content-Type",
                        MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    // Send conversation history to Gemini
    public String getGeminiResponse(List<ChatMessage> chatMessages) {

        List<Map<String, Object>> contents = new ArrayList<>();

        for (ChatMessage chatMessage : chatMessages) {

            Map<String, Object> part = Map.of(
                    "text", chatMessage.getContent()
            );

            Map<String, Object> content = Map.of(
                    "role",
                    chatMessage.getRole().equals("assistant")
                            ? "model" : "user",
                    "parts", List.of(part)
            );

            contents.add(content);
        }

        // Prepare request body
        Map<String, Object> requestBody = Map.of(
                "contents", contents
        );

        // Call Gemini API
        Map<?, ?> response = restClient.post()
                .uri("/{model}:generateContent", model)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(Map.class);

        if (response == null) {
            throw new RuntimeException(
                    "Empty response received from Gemini");
        }

        List<?> candidates =
                (List<?>) response.get("candidates");

        if (candidates == null || candidates.isEmpty()) {
            throw new RuntimeException(
                    "No Gemini response found");
        }

        Map<?, ?> firstCandidate =
                (Map<?, ?>) candidates.get(0);

        Map<?, ?> content =
                (Map<?, ?>) firstCandidate.get("content");

        List<?> parts = (List<?>) content.get("parts");

        if (parts == null || parts.isEmpty()) {
            throw new RuntimeException(
                    "Gemini response content is empty");
        }

        Map<?, ?> firstPart = (Map<?, ?>) parts.get(0);

        return firstPart.get("text").toString();
    }
}
