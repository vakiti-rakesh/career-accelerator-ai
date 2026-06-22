package com.rakesh.careeraccelerator.dto;

public class JobDescriptionRequest {

    private String jdText;

    public JobDescriptionRequest() {
    }

    public JobDescriptionRequest(
            String jdText) {

        this.jdText = jdText;
    }

    public String getJdText() {
        return jdText;
    }

    public void setJdText(
            String jdText) {

        this.jdText = jdText;
    }
}