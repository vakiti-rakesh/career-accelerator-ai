package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.*;

import com.rakesh.careeraccelerator.dto.
        JobDescriptionRequest;

import com.rakesh.careeraccelerator.dto.
        JobDescriptionResponse;

import com.rakesh.careeraccelerator.service.
        JobDescriptionService;

@RestController
@RequestMapping("/jd")
public class JobDescriptionController {

    private final JobDescriptionService
            jobDescriptionService;

    public JobDescriptionController(

            JobDescriptionService
                    jobDescriptionService) {

        this.jobDescriptionService =
                jobDescriptionService;
    }

    @PostMapping("/analyze")
    public JobDescriptionResponse analyzeJD(

            @RequestBody
            JobDescriptionRequest request) {

        String result =
                jobDescriptionService
                        .processJD(
                                request.getJdText());

        return new JobDescriptionResponse(
                result);
    }
}