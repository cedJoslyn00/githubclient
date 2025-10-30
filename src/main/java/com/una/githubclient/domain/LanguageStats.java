package com.una.githubclient.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.HashMap;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LanguageStats {
    private final Map<String, Integer> counts = new HashMap<>();

    public void addLanguage(String lang) {
        if (lang != null && !lang.isBlank()) {
            counts.merge(lang, 1, Integer::sum);
        }
    }

    public Map<String, Integer> getCounts() {
        return new HashMap<>(counts);
    }
}