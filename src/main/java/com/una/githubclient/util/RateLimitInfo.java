package com.una.githubclient.util;

import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;

public class RateLimitInfo {
    private final boolean rateLimited;
    private final long resetTimestamp;

    public RateLimitInfo(HttpResponse<String> response) {
        String remaining = response.headers().firstValue("X-RateLimit-Remaining").orElse("1");
        this.rateLimited = "0".equals(remaining);
        String reset = response.headers().firstValue("X-RateLimit-Reset").orElse("0");
        this.resetTimestamp = Long.parseLong(reset);
    }

    public boolean isRateLimited() { return rateLimited; }

    public String getResetTimeHumanReadable() {
        if (resetTimestamp <= 0) return "desconocido";
        Instant reset = Instant.ofEpochSecond(resetTimestamp);
        Duration wait = Duration.between(Instant.now(), reset);
        long minutes = wait.toMinutes();
        return minutes > 0 ? minutes + " minuto(s)" : "menos de un minuto";
    }
}