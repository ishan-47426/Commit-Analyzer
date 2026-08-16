package com.velocityanalyzer.controller;

import com.velocityanalyzer.facade.WebhookProcessingFacade;
import com.velocityanalyzer.dto.GithubPayloadDTO;
import com.velocityanalyzer.util.GithubWebhookParser;

public class GithubWebhookController {

    private final WebhookProcessingFacade facade;

    public GithubWebhookController(WebhookProcessingFacade facade) {
        this.facade = facade;
    }

    // Now accepting the raw string payload from the HTTP request
    public void handleWebhook(String eventType, String rawJsonPayload) {

        // 1. Parse the raw JSON into our secure DTO
        GithubPayloadDTO parsedData = GithubWebhookParser.parsePayload(rawJsonPayload);

        // 2. Hand it off to the Facade for processing
        facade.processIncomingGitHubEvent(eventType, parsedData);
    }
}