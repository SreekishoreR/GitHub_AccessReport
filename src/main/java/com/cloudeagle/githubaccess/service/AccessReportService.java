package com.cloudeagle.githubaccess.service;

import com.cloudeagle.githubaccess.client.GithubClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AccessReportService{

    private GithubClient githubClient;
    private ObjectMapper objectMapper;

    public AccessReportService(GithubClient githubClient){
        this.githubClient = githubClient;
        this.objectMapper = new ObjectMapper();
    }

    public Map<String,List<String>>generateAccessReport(String org){
        Map<String, List<String>> userRepoMap = new HashMap<>();
        try {
            String repoResponse = githubClient.getOrgRepositories(org).getBody();
            JsonNode repos = objectMapper.readTree(repoResponse);
            
            for (JsonNode repo : repos){
                String repoName = repo.get("name").asText();
                String collaboratorResponse = githubClient.getRepoContributors(org, repoName).getBody();
                JsonNode collaborators = objectMapper.readTree(collaboratorResponse);
         
                for (JsonNode user : collaborators){
                    String username = user.get("login").asText();
                    
                    if (!userRepoMap.containsKey(username)) {
                        List<String> repoList = new ArrayList<>();
                        repoList.add(repoName);
                        userRepoMap.put(username, repoList);
                    } else{
                        userRepoMap.get(username).add(repoName);
                    }
                }
            }

        } catch(Exception e){
            throw new RuntimeException("Error generating access report",e);
        }

        return userRepoMap;
    }
}