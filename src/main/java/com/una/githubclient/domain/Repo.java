package com.una.githubclient.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Repo {
    private String name;
    private String description;
    private String language;
    @JsonProperty("stargazers_count")
    private int stars;
    private int forks;
    @JsonProperty("updated_at")
    private String updatedAt;

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getLanguage() { return language; }
    public int getStars() { return stars; }
    public int getForks() { return forks; }
    public String getUpdatedAt() { return updatedAt; }
}