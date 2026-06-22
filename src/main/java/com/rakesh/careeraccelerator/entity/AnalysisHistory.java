package com.rakesh.careeraccelerator.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "analysis_history")
public class AnalysisHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    @Column(columnDefinition = "TEXT")
    private String resumeText;

    @Column(columnDefinition = "TEXT")
    private String jobDescription;

    @Column(columnDefinition = "TEXT")
    private String analysisResult;

    private Integer atsScore;

    private LocalDateTime createdAt;

    public AnalysisHistory() {
    }

    public AnalysisHistory(
            String email,
            String resumeText,
            String jobDescription,
            String analysisResult,
            Integer atsScore,
            LocalDateTime createdAt) {

        this.email = email;
        this.resumeText = resumeText;
        this.jobDescription = jobDescription;
        this.analysisResult = analysisResult;
        this.atsScore = atsScore;
        this.createdAt = createdAt;
    }

    // Generate Getters and Setters
}