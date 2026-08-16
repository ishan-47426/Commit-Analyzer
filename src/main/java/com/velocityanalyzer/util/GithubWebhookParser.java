package com.velocityanalyzer.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.velocityanalyzer.dto.GithubPayloadDTO;
import java.io.IOException;

public class GithubWebhookParser {

    // ObjectMapper is thread-safe after configuration, so we reuse one instance
    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Parses the raw JSON string from GitHub into our structured DTO.
     */
    public static GithubPayloadDTO parsePayload(String rawJson) {
        try {
            return objectMapper.readValue(rawJson, GithubPayloadDTO.class);
        } catch (IOException e) {
            // In a production system, this would be logged with a framework like SLF4J
            System.err.println("Failed to parse GitHub webhook JSON: " + e.getMessage());
            throw new IllegalArgumentException("Invalid webhook payload format", e);
        }
    }
}