package com.cloudeagle.githubaccess.client;

import com.cloudeagle.githubaccess.config.GithubConfig;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

@Component
public class GithubClient{

    private final GithubConfig githubConfig;
    private final RestTemplate restTemplate;

    public GithubClient(GithubConfig githubConfig){
        this.githubConfig = githubConfig;
        this.restTemplate = new RestTemplate();
    }

    private HttpHeaders createHeaders(){
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + githubConfig.getToken());
        headers.set("Accept", "application/vnd.github+json");
        return headers;
    }

    public ResponseEntity<String>getOrgRepositories(String org){
        String url = githubConfig.getApiUrl() + "/orgs/" + org + "/repos";
        HttpEntity<String>entity = new HttpEntity<>(createHeaders());
        return restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
    }

    public ResponseEntity<String> getRepoContributors(String org, String repo){
        String url = githubConfig.getApiUrl() + "/repos/" + org + "/" + repo + "/contributors";
        HttpEntity<String> entity = new HttpEntity<>(createHeaders());
        return restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
    }
    
}