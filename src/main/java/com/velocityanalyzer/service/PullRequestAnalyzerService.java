package com.velocityanalyzer.service;

import com.velocityanalyzer.dto.GithubPayloadDTO;

public interface PullRequestAnalyzerService {
    /**
     * Calculates the time taken to review and merge a pull request.
     * @param payload The webhook payload containing PR metadata.
     */
    void calculateReviewTime(GithubPayloadDTO payload);
}