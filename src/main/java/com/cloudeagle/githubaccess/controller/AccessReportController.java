package com.cloudeagle.githubaccess.controller;

import com.cloudeagle.githubaccess.service.AccessReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class AccessReportController{

    private AccessReportService accessReportService;

    public AccessReportController(AccessReportService accessReportService){
        this.accessReportService = accessReportService;
    }

    @GetMapping("/access-report")
    public Map<String, List<String>> getAccessReport(@RequestParam String org){
        return accessReportService.generateAccessReport(org);
    }
    
}