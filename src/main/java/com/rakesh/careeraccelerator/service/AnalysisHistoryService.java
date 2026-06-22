package com.rakesh.careeraccelerator.service;

import java.util.List;

import com.rakesh.careeraccelerator.entity.AnalysisHistory;

public interface AnalysisHistoryService {

    AnalysisHistory saveAnalysis(
            AnalysisHistory analysis);

    List<AnalysisHistory>
    getHistoryByEmail(
            String email);
}