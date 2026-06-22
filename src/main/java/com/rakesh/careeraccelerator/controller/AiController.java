package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rakesh.careeraccelerator.dto.AnalysisRequest;
import com.rakesh.careeraccelerator.service.AiService;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final AiService aiService;

    public AiController(
            AiService aiService) {

        this.aiService = aiService;
    }

    @PostMapping("/analyze")
public String analyze(
        @RequestBody
        AnalysisRequest request) {

    return aiService.analyzeResume(
            request.getResumeText(),
            request.getJobDescription());
}
}