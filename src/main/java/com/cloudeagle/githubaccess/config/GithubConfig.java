package com.cloudeagle.githubaccess.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GithubConfig {

    @Value("${github.api.url}")
    private String apiUrl;

    @Value("${github.token}")
    private String token;

    public String getApiUrl() {
        return apiUrl;
    }

    public String getToken() {
        return token;
    }
}