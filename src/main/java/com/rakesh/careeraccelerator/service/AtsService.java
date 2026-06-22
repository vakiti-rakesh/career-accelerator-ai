package com.rakesh.careeraccelerator.service;

import com.rakesh.careeraccelerator.dto.AtsResponse;

public interface AtsService {

    AtsResponse calculateScore(
            String resumeText,
            String jobDescription);
}