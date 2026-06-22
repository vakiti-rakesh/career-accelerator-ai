package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rakesh.careeraccelerator.dto.AnalysisRequest;
import com.rakesh.careeraccelerator.service.ResumeSuggestionService;


@RestController
@RequestMapping("/resume")
public class ResumeSuggestionController {

    private final ResumeSuggestionService service;

    public ResumeSuggestionController(
            ResumeSuggestionService service) {

        this.service = service;
    }

    @PostMapping("/suggest")
    public String suggest(
            @RequestBody AnalysisRequest request) {

        return service.generateSuggestions(
                request.getResumeText(),
                request.getJobDescription());
    }
}
    

