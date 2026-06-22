package com.rakesh.careeraccelerator.service;

import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {

    String uploadResume(
            MultipartFile file);

    String extractText(
            MultipartFile file);
}