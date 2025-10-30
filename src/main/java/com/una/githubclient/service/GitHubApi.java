package com.una.githubclient.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.una.githubclient.domain.Repo;
import com.una.githubclient.domain.User;
import com.una.githubclient.util.RateLimitInfo;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;


public class GitHubApi {
    private static final String BASE_URL = "https://api.github.com";
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final HttpClient client = HttpClientFactory.getClient();

    public User fetchUser(String username) throws IOException, InterruptedException {
        String url = BASE_URL + "/users/" + username;
        HttpResponse<String> res = sendRequest(url);
        handleErrors(res);
        return mapper.readValue(res.body(), User.class);
    }

    public List<Repo> fetchRepos(String username) throws IOException, InterruptedException {
        String url = BASE_URL + "/users/" + username + "/repos?per_page=100&sort=updated";
        HttpResponse<String> res = sendRequest(url);
        handleErrors(res);
        return Arrays.asList(mapper.readValue(res.body(), Repo[].class));
    }

    private HttpResponse<String> sendRequest(String url) throws IOException, InterruptedException {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(url))
                .header("Accept", "application/vnd.github+json")
                .header("User-Agent", "java-github-client");

        String token = System.getenv("GITHUB_TOKEN");
        if (token != null && !token.isBlank()) {
            b.header("Authorization", "Bearer " + token);
        }

        return client.send(b.GET().build(), HttpResponse.BodyHandlers.ofString());
    }

    private void handleErrors(HttpResponse<String> res) {
        int code = res.statusCode();
        if (code == 404) throw new RuntimeException("Usuario no encontrado.");
        if (code == 403) {
            RateLimitInfo info = new RateLimitInfo(res);
            if (info.isRateLimited()) {
                throw new RuntimeException("Límite de peticiones alcanzado. Vuelve en " + info.getResetTimeHumanReadable());
            } else {
                throw new RuntimeException("Acceso denegado (403).");
            }
        }
        if (code >= 400) throw new RuntimeException("Error HTTP: " + code);
    }
}