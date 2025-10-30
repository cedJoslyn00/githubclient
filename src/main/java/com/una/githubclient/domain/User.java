package com.una.githubclient.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private String login;
    private String name;
    private String bio;
    private String location;
    @JsonProperty("blog")
    private String blogUrl;
    @JsonProperty("avatar_url")
    private String avatarUrl;
    private int followers;
    private int following;
    @JsonProperty("created_at")
    private String createdAt;

    public String getLogin() { return login; }
    public String getName() { return name; }
    public String getBio() { return bio; }
    public String getLocation() { return location; }
    public String getBlogUrl() { return blogUrl; }
    public String getAvatarUrl() { return avatarUrl; }
    public int getFollowers() { return followers; }
    public int getFollowing() { return following; }
    public String getCreatedAt() { return createdAt; }
}