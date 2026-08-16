package com.velocityanalyzer.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// Ignore any fields from GitHub that we don't explicitly define here
@JsonIgnoreProperties(ignoreUnknown = true)
public class GithubPayloadDTO {

    private String action;

    @JsonProperty("repository")
    private Repository repository;

    @JsonProperty("sender")
    private Sender sender;

    // For push events, GitHub sends an array of commits.
    // We will track the total additions and deletions for churn calculation.
    private int totalAdditions;
    private int totalDeletions;

    // --- Getters and Setters omitted for brevity ---

    public String getAction() { return action; }
    public String getRepositoryId() { return repository != null ? repository.name : null; }
    public String getAuthor() { return sender != null ? sender.login : null; }
    public int getAdditions() { return totalAdditions; }
    public int getDeletions() { return totalDeletions; }

    // Nested classes to match GitHub's nested JSON structure
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Repository {
        public String name;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Sender {
        public String login;
    }
}