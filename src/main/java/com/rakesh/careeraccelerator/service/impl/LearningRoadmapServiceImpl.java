package com.rakesh.careeraccelerator.service.impl;

import org.springframework.stereotype.Service;

import com.rakesh.careeraccelerator.service.
        LearningRoadmapService;

@Service
public class LearningRoadmapServiceImpl
        implements LearningRoadmapService {

    @Override
    public String generateRoadmap(
            String resumeText,
            String jobDescription) {

        String prompt = """
                You are a Career Mentor.

                Resume:
                %s

                Job Description:
                %s

                Generate:

                1. Missing Skills

                2. 30 Day Learning Roadmap

                3. Priority Order

                4. Free Learning Resources

                5. Final Career Advice
                """
                .formatted(
                        resumeText,
                        jobDescription);

        return prompt;
    }
}