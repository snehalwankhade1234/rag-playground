package com.rag.playground.ragplayground.service;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@Service
public class OpenAiClient {
    private final WebClient webClient;

    public OpenAiClient(@Value("${openai.api.key}") String apiKey) {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.openai.com/v1/completions")
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public String generateSplunkQuery(String prompt) {
        Map<String, Object> requestBody = Map.of(
                "model", "text-davinci-003",
                "prompt", prompt,
                "max_tokens", 150,
                "temperature", 0.2
        );

        Mono<Map> response = webClient.post()
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class);

        Map<String, Object> result = response.block();
        var choices = (java.util.List<Map<String, Object>>) result.get("choices");
        if (choices != null && !choices.isEmpty()) {
            return (String) choices.get(0).get("text");
        }
        return "No response from OpenAI";
    }
}
