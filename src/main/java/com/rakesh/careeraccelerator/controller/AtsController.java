package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.*;

import com.rakesh.careeraccelerator.dto.AnalysisRequest;
import com.rakesh.careeraccelerator.dto.AtsResponse;
import com.rakesh.careeraccelerator.service.AtsService;

@RestController
@RequestMapping("/ats")
public class AtsController {

    private final AtsService atsService;

    public AtsController(
            AtsService atsService) {

        this.atsService = atsService;
    }

    @PostMapping("/score")
    public AtsResponse calculateScore(
            @RequestBody
            AnalysisRequest request) {

        return atsService.calculateScore(
                request.getResumeText(),
                request.getJobDescription());
    }
}