package com.rakesh.careeraccelerator.service;

public interface LearningRoadmapService {

    String generateRoadmap(
            String resumeText,
            String jobDescription);
}