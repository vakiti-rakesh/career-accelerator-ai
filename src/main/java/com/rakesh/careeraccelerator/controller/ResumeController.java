package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.rakesh.careeraccelerator.service.ResumeService;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(
            ResumeService resumeService) {

        this.resumeService = resumeService;
    }

    @PostMapping("/upload")
    public String uploadResume(

            @RequestParam("file")
            MultipartFile file) {

        return resumeService
                .uploadResume(file);
    }

    @PostMapping("/parse")
    public String parseResume(

            @RequestParam("file")
            MultipartFile file) {

        return resumeService
                .extractText(file);
    }
}