package com.rakesh.careeraccelerator.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rakesh.careeraccelerator.entity.AnalysisHistory;
import com.rakesh.careeraccelerator.repository.AnalysisHistoryRepository;
import com.rakesh.careeraccelerator.service.AnalysisHistoryService;

@Service
public class AnalysisHistoryServiceImpl
        implements AnalysisHistoryService {

    private final AnalysisHistoryRepository repository;

    public AnalysisHistoryServiceImpl(
            AnalysisHistoryRepository repository) {

        this.repository = repository;
    }

    @Override
    public AnalysisHistory saveAnalysis(
            AnalysisHistory analysis) {

        return repository.save(analysis);
    }

    @Override
    public List<AnalysisHistory>
    getHistoryByEmail(String email) {

        return repository.findByEmail(email);
    }
}