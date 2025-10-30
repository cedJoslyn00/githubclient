package com.una.githubclient.service;

import java.net.http.HttpClient;

public class HttpClientFactory {
    private static final HttpClient client = HttpClient.newHttpClient();
    public static HttpClient getClient() { return client; }
}