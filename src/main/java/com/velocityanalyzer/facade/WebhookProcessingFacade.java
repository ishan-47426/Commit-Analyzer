package com.velocityanalyzer.facade;

import com.velocityanalyzer.dto.GithubPayloadDTO;

public interface WebhookProcessingFacade {
    void processIncomingGitHubEvent(String eventType, GithubPayloadDTO payload);
}