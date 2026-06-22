package com.rakesh.careeraccelerator.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rakesh.careeraccelerator.dto.AtsResponse;
import com.rakesh.careeraccelerator.service.AtsService;

@Service
public class AtsServiceImpl
        implements AtsService {

    @Override
    public AtsResponse calculateScore(
            String resumeText,
            String jobDescription) {

        List<String> jdSkills =
                Arrays.asList(
                        jobDescription
                                .toLowerCase()
                                .split("\\s+"));

        List<String> matchedSkills =
                new ArrayList<>();

        List<String> missingSkills =
                new ArrayList<>();

        for (String skill : jdSkills) {

            if (resumeText.toLowerCase()
                    .contains(skill)) {

                matchedSkills.add(skill);

            } else {

                missingSkills.add(skill);
            }
        }

        int score =
                (matchedSkills.size() * 100)
                        / jdSkills.size();

        return new AtsResponse(
                score,
                matchedSkills,
                missingSkills);
    }
}