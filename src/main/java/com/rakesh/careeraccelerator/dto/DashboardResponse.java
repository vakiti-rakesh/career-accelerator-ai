package com.rakesh.careeraccelerator.dto;

public class DashboardResponse {

    private Long totalAnalyses;

    private Double averageScore;

    private Integer highestScore;

    public DashboardResponse() {
    }

    public DashboardResponse(
            Long totalAnalyses,
            Double averageScore,
            Integer highestScore) {

        this.totalAnalyses = totalAnalyses;
        this.averageScore = averageScore;
        this.highestScore = highestScore;
    }

    public Long getTotalAnalyses() {
        return totalAnalyses;
    }

    public void setTotalAnalyses(
            Long totalAnalyses) {
        this.totalAnalyses = totalAnalyses;
    }

    public Double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(
            Double averageScore) {
        this.averageScore = averageScore;
    }

    public Integer getHighestScore() {
        return highestScore;
    }

    public void setHighestScore(
            Integer highestScore) {
        this.highestScore = highestScore;
    }
}