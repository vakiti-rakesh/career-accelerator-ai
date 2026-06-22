package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.*;

import com.rakesh.careeraccelerator.dto.
        AnalysisRequest;

import com.rakesh.careeraccelerator.service.
        LearningRoadmapService;

@RestController
@RequestMapping("/roadmap")
public class LearningRoadmapController {

    private final LearningRoadmapService
            roadmapService;

    public LearningRoadmapController(
            LearningRoadmapService roadmapService) {

        this.roadmapService = roadmapService;
    }

    @PostMapping("/generate")
    public String generateRoadmap(

            @RequestBody
            AnalysisRequest request) {

        return roadmapService
                .generateRoadmap(
                        request.getResumeText(),
                        request.getJobDescription());
    }
}