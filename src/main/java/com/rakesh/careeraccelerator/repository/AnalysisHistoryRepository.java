package com.rakesh.careeraccelerator.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;

import com.rakesh.careeraccelerator.entity.AnalysisHistory;

public interface AnalysisHistoryRepository
        extends JpaRepository<AnalysisHistory, Long> {

    List<AnalysisHistory>
    findByEmail(String email);

    @Query("""
       SELECT COUNT(a)
       FROM AnalysisHistory a
       """)
Long getTotalAnalyses();

@Query("""
       SELECT AVG(a.atsScore)
       FROM AnalysisHistory a
       """)
Double getAverageScore();

@Query("""
       SELECT MAX(a.atsScore)
       FROM AnalysisHistory a
       """)
Integer getHighestScore();
}