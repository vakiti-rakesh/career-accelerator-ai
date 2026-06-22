package com.rakesh.careeraccelerator.service;

public interface SkillGapService {

    String analyzeSkillGap(
            String resumeText,
            String jobDescription);
}