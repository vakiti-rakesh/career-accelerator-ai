package com.rakesh.careeraccelerator.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import com.rakesh.careeraccelerator.service.ResumeService;

@Service
public class ResumeServiceImpl
        implements ResumeService {

    private static final String
            UPLOAD_DIR = "uploads";

    @Override
    public String uploadResume(
            MultipartFile file) {

        try {

            Path uploadPath =
                    Paths.get(UPLOAD_DIR);

            if (!Files.exists(uploadPath)) {

                Files.createDirectories(
                        uploadPath);
            }

            Path filePath =
                    uploadPath.resolve(
                            file.getOriginalFilename());

            Files.copy(
                    file.getInputStream(),
                    filePath);

            return "Resume Uploaded Successfully";

        } catch (IOException e) {

            throw new RuntimeException(
                    "File Upload Failed");
        }
    }

    @Override
public String extractText(
        MultipartFile file) {

    try {

        PDDocument document =
                Loader.loadPDF(
                        file.getBytes());

        PDFTextStripper stripper =
                new PDFTextStripper();

        String text =
                stripper.getText(
                        document);

        document.close();

        return text;

    } catch (Exception e) {

        throw new RuntimeException(
                "Unable to extract text");
    }
}
}