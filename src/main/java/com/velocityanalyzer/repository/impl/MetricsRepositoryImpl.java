package com.velocityanalyzer.repository.impl;

import com.velocityanalyzer.repository.MetricsRepository;
import org.springframework.stereotype.Repository;

@Repository
public class MetricsRepositoryImpl implements MetricsRepository {

    @Override
    public void saveChurnMetric(String repositoryId, String author, double churnRate) {
        // Placeholder for actual MySQL database insertion via Spring Data JPA or JDBC.

        System.out.println("-------------------------------------------------");
        System.out.println("DATABASE SAVE MOCK:");
        System.out.println("Repo: " + repositoryId);
        System.out.println("Author: " + author);
        System.out.println("Churn Rate: " + churnRate);
        System.out.println("-------------------------------------------------");
    }
}