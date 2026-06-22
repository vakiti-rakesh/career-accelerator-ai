package com.rakesh.careeraccelerator.dto;

public class JobDescriptionResponse {

    private String message;

    public JobDescriptionResponse(
            String message) {

        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(
            String message) {

        this.message = message;
    }
}