//
//package com.example.demo.service;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestClient;
//
//import com.example.demo.entity.ChatMessage;
//
//@Service
//public class OpenAIService {
//
//    private final RestClient restClient;
//    private final String model;
//
//    public OpenAIService(
//            RestClient.Builder builder,
//            @Value("${openai.api.url}") String apiUrl,
//            @Value("${openai.api.key}") String apiKey,
//            @Value("${openai.model}") String model) {
//
//        this.model = model;
//
//        this.restClient = builder
//                .baseUrl(apiUrl)
//                .defaultHeader(
//                        HttpHeaders.AUTHORIZATION,
//                        "Bearer " + apiKey)
//                .defaultHeader(
//                        HttpHeaders.CONTENT_TYPE,
//                        MediaType.APPLICATION_JSON_VALUE)
//                .build();
//    }
//
//    // Send complete conversation history to OpenAI
//    public String getAIResponse(List<ChatMessage> chatMessages) {
//
//        List<Map<String, String>> messages = new ArrayList<>();
//
//        // Convert database messages into OpenAI message format
//        for (ChatMessage chatMessage : chatMessages) {
//
//            Map<String, String> message = new HashMap<>();
//
//            message.put("role", chatMessage.getRole());
//            message.put("content", chatMessage.getContent());
//
//            messages.add(message);
//        }
//
//        // Prepare OpenAI request
//        Map<String, Object> requestBody = Map.of(
//                "model", model,
//                "messages", messages
//        );
//
//        // Call OpenAI API
//        Map<?, ?> response = restClient.post()
//                .uri("/chat/completions")
//                .contentType(MediaType.APPLICATION_JSON)
//                .body(requestBody)
//                .retrieve()
//                .body(Map.class);
//
//        if (response == null) {
//            throw new RuntimeException(
//                    "Empty response received from OpenAI");
//        }
//
//        List<?> choices = (List<?>) response.get("choices");
//
//        if (choices == null || choices.isEmpty()) {
//            throw new RuntimeException(
//                    "No AI response found");
//        }
//
//        Map<?, ?> firstChoice = (Map<?, ?>) choices.get(0);
//
//        Map<?, ?> message =
//                (Map<?, ?>) firstChoice.get("message");
//
//        if (message == null || message.get("content") == null) {
//            throw new RuntimeException(
//                    "AI response content is empty");
//        }
//
//        return message.get("content").toString();
//    }
//}
