package com.velocityanalyzer.service;

import com.velocityanalyzer.dto.GithubPayloadDTO;

public interface CommitAnalyzerService {
    /**
     * Analyzes commit diffs to calculate code churn metrics.
     * @param payload The webhook payload containing commit metadata.
     */
    void calculateCodeChurn(GithubPayloadDTO payload);
}