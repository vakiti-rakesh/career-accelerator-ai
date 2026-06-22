package com.rakesh.careeraccelerator.service;

public interface ResumeSuggestionService {

    String generateSuggestions(
            String resumeText,
            String jobDescription);
}