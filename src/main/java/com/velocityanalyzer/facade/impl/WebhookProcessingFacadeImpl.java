package com.velocityanalyzer.facade.impl;

import com.velocityanalyzer.facade.WebhookProcessingFacade;
import com.velocityanalyzer.service.CommitAnalyzerService;
import com.velocityanalyzer.service.PullRequestAnalyzerService;
import com.velocityanalyzer.service.MessageQueueDispatcher;
import com.velocityanalyzer.dto.GithubPayloadDTO;

public class WebhookProcessingFacadeImpl implements WebhookProcessingFacade {

    // Dependencies are typed to INTERFACES, not concrete implementations
    private final MessageQueueDispatcher queueDispatcher;
    private final CommitAnalyzerService commitAnalyzer;
    private final PullRequestAnalyzerService prAnalyzer;

    public WebhookProcessingFacadeImpl(
            MessageQueueDispatcher queueDispatcher,
            CommitAnalyzerService commitAnalyzer,
            PullRequestAnalyzerService prAnalyzer) {
        this.queueDispatcher = queueDispatcher;
        this.commitAnalyzer = commitAnalyzer;
        this.prAnalyzer = prAnalyzer;
    }

    @Override
    public void processIncomingGitHubEvent(String eventType, GithubPayloadDTO payload) {
        // Step 1: Push raw event to message queue buffer
        queueDispatcher.enqueueEvent(payload);

        // Step 2: Route to specific analysis service based on event type
        if ("push".equalsIgnoreCase(eventType)) {
            commitAnalyzer.calculateCodeChurn(payload);
        } else if ("pull_request".equalsIgnoreCase(eventType)) {
            prAnalyzer.calculateReviewTime(payload);
        }
    }
}