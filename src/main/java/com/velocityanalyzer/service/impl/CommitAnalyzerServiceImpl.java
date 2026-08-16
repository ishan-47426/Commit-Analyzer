package com.velocityanalyzer.service.impl;

import com.velocityanalyzer.service.CommitAnalyzerService;
import com.velocityanalyzer.dto.GithubPayloadDTO;
import com.velocityanalyzer.repository.MetricsRepository;

public class CommitAnalyzerServiceImpl implements CommitAnalyzerService {

    private final MetricsRepository metricsRepository;

    public CommitAnalyzerServiceImpl(MetricsRepository metricsRepository) {
        this.metricsRepository = metricsRepository;
    }

    @Override
    public void calculateCodeChurn(GithubPayloadDTO payload) {
        // Core business logic: parse commit additions/deletions and compute churn
        int additions = payload.getAdditions();
        int deletions = payload.getDeletions();

        double churnRate = (double) deletions / (additions + deletions > 0 ? (additions + deletions) : 1);

        // Persist computed analytical data via repository
        metricsRepository.saveChurnMetric(payload.getRepositoryId(), payload.getAuthor(), churnRate);
    }
}