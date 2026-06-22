package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.*;

import com.rakesh.careeraccelerator.dto.SkillGapRequest;
import com.rakesh.careeraccelerator.service.SkillGapService;

@RestController
@RequestMapping("/skill-gap")
public class SkillGapController {

    private final SkillGapService skillGapService;

    public SkillGapController(
            SkillGapService skillGapService) {

        this.skillGapService =
                skillGapService;
    }

    @PostMapping("/analyze")
    public String analyze(
            @RequestBody
            SkillGapRequest request) {

        return skillGapService
                .analyzeSkillGap(
                        request.getResumeText(),
                        request.getJobDescription());
    }
}
