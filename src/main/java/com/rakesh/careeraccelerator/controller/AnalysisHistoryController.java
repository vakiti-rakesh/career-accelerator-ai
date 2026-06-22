package com.rakesh.careeraccelerator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.rakesh.careeraccelerator.entity.AnalysisHistory;
import com.rakesh.careeraccelerator.service.AnalysisHistoryService;

@RestController
@RequestMapping("/history")
public class AnalysisHistoryController {

    private final AnalysisHistoryService service;

    public AnalysisHistoryController(
            AnalysisHistoryService service) {

        this.service = service;
    }

    @PostMapping("/save")
    public AnalysisHistory save(

            @RequestBody
            AnalysisHistory analysis) {

        return service.saveAnalysis(
                analysis);
    }

    @GetMapping("/{email}")
    public List<AnalysisHistory> getHistory(

            @PathVariable
            String email) {

        return service.getHistoryByEmail(
                email);
    }
}