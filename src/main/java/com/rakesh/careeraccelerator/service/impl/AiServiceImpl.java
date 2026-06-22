package com.rakesh.careeraccelerator.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.rakesh.careeraccelerator.service.AiService;

@Service
public class AiServiceImpl
        implements AiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.url}")
    private String url;

    @Override
    public String analyzeResume(
            String resumeText,
            String jobDescription) {

        String prompt =
"""
You are an ATS Resume Analyzer.

Resume:
%s

Job Description:
%s

Analyze and provide:

1. ATS Score (0-100)

2. Matching Skills

3. Missing Skills

4. Strengths

5. Weaknesses

6. Resume Improvements

7. 10 Interview Questions

8. Personalized Learning Roadmap

Give response in structured format.
"""
.formatted(resumeText, jobDescription);

        RestTemplate restTemplate =
                new RestTemplate();

        HttpHeaders headers =
                new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON);

        String body =
                """
                {
                  "contents": [{
                    "parts": [{
                      "text": "%s"
                    }]
                  }]
                }
                """
                .formatted(
                        prompt.replace("\"", "\\\""));

        HttpEntity<String> request =
                new HttpEntity<>(
                        body,
                        headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(
                        url + "?key=" + apiKey,
                        request,
                        String.class);

        return response.getBody();
    }
}