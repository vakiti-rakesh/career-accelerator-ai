package com.rakesh.careeraccelerator.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.rakesh.careeraccelerator.service.ResumeSuggestionService;

@Service
public class ResumeSuggestionServiceImpl
        implements ResumeSuggestionService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Override
    public String generateSuggestions(
            String resumeText,
            String jobDescription) {

        String prompt = """
        You are an ATS Resume Expert.

        Resume:
        %s

        Job Description:
        %s

        Analyze and provide:

        1. Resume weaknesses
        2. Missing sections
        3. Missing technical skills
        4. ATS improvement suggestions
        5. Final resume score improvement tips
        """
        .formatted(resumeText, jobDescription);

        return prompt;
    }
}