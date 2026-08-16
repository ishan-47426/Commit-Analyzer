package com.velocityanalyzer.service.impl;

import com.velocityanalyzer.service.PullRequestAnalyzerService;
import com.velocityanalyzer.dto.GithubPayloadDTO;
import org.springframework.stereotype.Service;

@Service
public class PullRequestAnalyzerServiceImpl implements PullRequestAnalyzerService {

    @Override
    public void calculateReviewTime(GithubPayloadDTO payload) {
        // Placeholder for future business logic.
        // In a full implementation, we would subtract the PR 'created_at' timestamp
        // from the 'merged_at' timestamp to find the bottleneck duration.

        System.out.println("Processing Pull Request from: " + payload.getAuthor());
    }
}