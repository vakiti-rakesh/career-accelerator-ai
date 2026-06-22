package com.rakesh.careeraccelerator.service;

public interface AiService {

    String analyzeResume(
            String resumeText,
            String jobDescription);
}