package com.velocityanalyzer.repository;

public interface MetricsRepository {
    /**
     * Persists the calculated code churn metric into the database.
     * @param repositoryId The name or ID of the GitHub repository.
     * @param author The developer who made the commits.
     * @param churnRate The calculated churn percentage.
     */
    void saveChurnMetric(String repositoryId, String author, double churnRate);
}