package com.rakesh.careeraccelerator.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.rakesh.careeraccelerator.service.SkillGapService;

@Service
public class SkillGapServiceImpl
        implements SkillGapService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Override
    public String analyzeSkillGap(
            String resumeText,
            String jobDescription) {

        String prompt = """
                Compare the following resume and job description.

                Resume:
                %s

                Job Description:
                %s

                Return:
                1. Missing Skills
                2. Important Technologies Missing
                3. Priority Learning Order
                4. Final Recommendation
                """
                .formatted(
                        resumeText,
                        jobDescription);

        RestTemplate restTemplate =
                new RestTemplate();

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                        + apiKey;

        String requestBody = """
        {
          "contents":[
            {
              "parts":[
                {
                  "text":"%s"
                }
              ]
            }
          ]
        }
        """
        .formatted(
                prompt.replace("\"", "\\\""));

        return restTemplate.postForObject(
                url,
                requestBody,
                String.class);
    }
}