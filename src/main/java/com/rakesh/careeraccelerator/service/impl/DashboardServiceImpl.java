package com.rakesh.careeraccelerator.service.impl;

import org.springframework.stereotype.Service;

import com.rakesh.careeraccelerator.dto.
        DashboardResponse;

import com.rakesh.careeraccelerator.repository.
        AnalysisHistoryRepository;

import com.rakesh.careeraccelerator.service.
        DashboardService;

@Service
public class DashboardServiceImpl
        implements DashboardService {

    private final AnalysisHistoryRepository
            repository;

    public DashboardServiceImpl(
            AnalysisHistoryRepository repository) {

        this.repository = repository;
    }

    @Override
    public DashboardResponse getDashboard() {

        Long total =
                repository.getTotalAnalyses();

        Double average =
                repository.getAverageScore();

        Integer highest =
                repository.getHighestScore();

        return new DashboardResponse(
                total,
                average,
                highest);
    }
}