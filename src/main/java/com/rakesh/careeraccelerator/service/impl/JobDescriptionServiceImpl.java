package com.rakesh.careeraccelerator.service.impl;

import org.springframework.stereotype.Service;

import com.rakesh.careeraccelerator.service.
        JobDescriptionService;

@Service
public class JobDescriptionServiceImpl
        implements JobDescriptionService {

    @Override
    public String processJD(
            String jdText) {

        return "JD Received Successfully";
    }
}